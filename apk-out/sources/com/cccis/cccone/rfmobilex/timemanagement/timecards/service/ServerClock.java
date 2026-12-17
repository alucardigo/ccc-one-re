package com.cccis.cccone.rfmobilex.timemanagement.timecards.service;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.xrfmobile.core.time.ISleepResistantTimeSource;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.Clock;
import kotlin.time.ComparableTimeMark;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlin.time.TimeMark;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ServerClock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u0012J\u0017\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ServerClock;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "observation", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ServerClock$Observation;", "timeSource", "Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "getTimeSource", "()Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "observe", "", "serverDate", "Lkotlin/time/Instant;", "requestStartMark", "Lkotlin/time/TimeMark;", "invalidate", "nowUtcOrNull", "Lkotlinx/datetime/LocalDateTime;", "maxAge", "Lkotlin/time/Duration;", "nowUtcOrNull-LRDsOJo", "(J)Lkotlinx/datetime/LocalDateTime;", "nowUtc", "nowLocal", "shouldWarnForOffset", "", TypedValues.CycleType.S_WAVE_OFFSET, "shouldWarnForOffset-LRDsOJo$timemanagement", "(J)Z", "Observation", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServerClock implements KoinComponent {
    public static final ServerClock INSTANCE = new ServerClock();
    private static volatile Observation observation;

    private ServerClock() {
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX INFO: compiled from: ServerClock.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ServerClock$Observation;", "", "serverInstant", "Lkotlin/time/Instant;", "mark", "Lkotlin/time/TimeMark;", "<init>", "(Lkotlin/time/Instant;Lkotlin/time/TimeMark;)V", "getServerInstant", "()Lkotlin/time/Instant;", "getMark", "()Lkotlin/time/TimeMark;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final /* data */ class Observation {
        private final TimeMark mark;
        private final Instant serverInstant;

        public static /* synthetic */ Observation copy$default(Observation observation, Instant instant, TimeMark timeMark, int i, Object obj) {
            if ((i & 1) != 0) {
                instant = observation.serverInstant;
            }
            if ((i & 2) != 0) {
                timeMark = observation.mark;
            }
            return observation.copy(instant, timeMark);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Instant getServerInstant() {
            return this.serverInstant;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TimeMark getMark() {
            return this.mark;
        }

        public final Observation copy(Instant serverInstant, TimeMark mark) {
            Intrinsics.checkNotNullParameter(serverInstant, "serverInstant");
            Intrinsics.checkNotNullParameter(mark, "mark");
            return new Observation(serverInstant, mark);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Observation)) {
                return false;
            }
            Observation observation = (Observation) other;
            return Intrinsics.areEqual(this.serverInstant, observation.serverInstant) && Intrinsics.areEqual(this.mark, observation.mark);
        }

        public int hashCode() {
            return (this.serverInstant.hashCode() * 31) + this.mark.hashCode();
        }

        public String toString() {
            return "Observation(serverInstant=" + this.serverInstant + ", mark=" + this.mark + ")";
        }

        public Observation(Instant serverInstant, TimeMark mark) {
            Intrinsics.checkNotNullParameter(serverInstant, "serverInstant");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.serverInstant = serverInstant;
            this.mark = mark;
        }

        public final TimeMark getMark() {
            return this.mark;
        }

        public final Instant getServerInstant() {
            return this.serverInstant;
        }
    }

    private final ISleepResistantTimeSource getTimeSource() {
        Scope rootScope;
        ServerClock serverClock = this;
        if (serverClock instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) serverClock).getScope();
        } else {
            rootScope = serverClock.getKoin().getScopeRegistry().getRootScope();
        }
        return (ISleepResistantTimeSource) rootScope.get(Reflection.getOrCreateKotlinClass(ISleepResistantTimeSource.class), null, null);
    }

    public final void observe(Instant serverDate, TimeMark requestStartMark) {
        Intrinsics.checkNotNullParameter(serverDate, "serverDate");
        Intrinsics.checkNotNullParameter(requestStartMark, "requestStartMark");
        ComparableTimeMark comparableTimeMarkMarkNow = getTimeSource().markNow();
        long jM13414divUwyO8pc = Duration.m13414divUwyO8pc(requestStartMark.mo13399elapsedNowUwyO8pc(), 2);
        Instant instantM13516plusLRDsOJo = serverDate.m13516plusLRDsOJo(jM13414divUwyO8pc);
        long jM13515minusUwyO8pc = serverDate.m13515minusUwyO8pc(Clock.System.INSTANCE.now().m13514minusLRDsOJo(jM13414divUwyO8pc));
        if (m10884shouldWarnForOffsetLRDsOJo$timemanagement(jM13515minusUwyO8pc)) {
            TracerKt.getTracerX().traceWarning("Device clock differs from server by " + Duration.m13451toStringimpl(jM13515minusUwyO8pc));
        }
        observation = new Observation(instantM13516plusLRDsOJo, comparableTimeMarkMarkNow);
    }

    public final void invalidate() {
        observation = null;
    }

    /* JADX INFO: renamed from: nowUtcOrNull-LRDsOJo$default, reason: not valid java name */
    public static /* synthetic */ LocalDateTime m10882nowUtcOrNullLRDsOJo$default(ServerClock serverClock, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            Duration.Companion companion = Duration.INSTANCE;
            j = DurationKt.toDuration(15, DurationUnit.MINUTES);
        }
        return serverClock.m10883nowUtcOrNullLRDsOJo(j);
    }

    /* JADX INFO: renamed from: nowUtcOrNull-LRDsOJo, reason: not valid java name */
    public final LocalDateTime m10883nowUtcOrNullLRDsOJo(long maxAge) {
        Observation observation2 = observation;
        if (observation2 == null) {
            return null;
        }
        long jMo13399elapsedNowUwyO8pc = observation2.getMark().mo13399elapsedNowUwyO8pc();
        if (Duration.m13410compareToLRDsOJo(jMo13399elapsedNowUwyO8pc, maxAge) >= 0) {
            return null;
        }
        return TimeZoneKt.toLocalDateTime(observation2.getServerInstant().m13516plusLRDsOJo(jMo13399elapsedNowUwyO8pc), TimeZone.INSTANCE.getUTC());
    }

    public final LocalDateTime nowUtc() {
        Observation observation2 = observation;
        if (observation2 != null) {
            return TimeZoneKt.toLocalDateTime(observation2.getServerInstant().m13516plusLRDsOJo(observation2.getMark().mo13399elapsedNowUwyO8pc()), TimeZone.INSTANCE.getUTC());
        }
        return TimeZoneKt.toLocalDateTime(Clock.System.INSTANCE.now(), TimeZone.INSTANCE.getUTC());
    }

    public final LocalDateTime nowLocal() {
        Observation observation2 = observation;
        if (observation2 != null) {
            return TimeZoneKt.toLocalDateTime(observation2.getServerInstant().m13516plusLRDsOJo(observation2.getMark().mo13399elapsedNowUwyO8pc()), TimeZone.INSTANCE.currentSystemDefault());
        }
        return TimeZoneKt.toLocalDateTime(Clock.System.INSTANCE.now(), TimeZone.INSTANCE.currentSystemDefault());
    }

    /* JADX INFO: renamed from: shouldWarnForOffset-LRDsOJo$timemanagement, reason: not valid java name */
    public final boolean m10884shouldWarnForOffsetLRDsOJo$timemanagement(long offset) {
        long jM13417getAbsoluteValueUwyO8pc = Duration.m13417getAbsoluteValueUwyO8pc(offset);
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m13410compareToLRDsOJo(jM13417getAbsoluteValueUwyO8pc, DurationKt.toDuration(2, DurationUnit.MINUTES)) > 0;
    }
}
