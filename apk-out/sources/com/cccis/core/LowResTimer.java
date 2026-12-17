package com.cccis.core;

import com.cccis.framework.core.common.system.Guid;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDateTime;
import org.threeten.bp.temporal.ChronoUnit;

/* JADX INFO: compiled from: LowResTimer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ\b\u0010\u0013\u001a\u00020\u0010H\u0002J\r\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\r\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\r\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/cccis/core/LowResTimer;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "startTime", "Lorg/threeten/bp/LocalDateTime;", "stopTime", "start", "", "stop", "reset", "isRunning", "", "()Z", "isValid", "checkValid", "elapsedTotalMillis", "", "()Ljava/lang/Long;", "elapsedTotalSeconds", "elapsedTotalMinutes", "libCCCAppKit"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LowResTimer {
    private final String id;
    private LocalDateTime startTime;
    private LocalDateTime stopTime;

    /* JADX WARN: Multi-variable type inference failed */
    public LowResTimer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LowResTimer(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LowResTimer(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(str, "newGuid(...)");
        }
        this(str);
    }

    public final String getId() {
        return this.id;
    }

    public final void start() {
        this.startTime = LocalDateTime.now();
    }

    public final void stop() {
        this.stopTime = LocalDateTime.now();
    }

    public final void reset() {
        this.startTime = null;
        this.stopTime = null;
    }

    public final boolean isRunning() {
        return this.startTime != null && this.stopTime == null;
    }

    public final boolean isValid() {
        return (this.startTime == null || this.stopTime == null) ? false : true;
    }

    private final boolean checkValid() throws IllegalStateException {
        LocalDateTime localDateTime = this.startTime;
        if (localDateTime == null) {
            throw new IllegalStateException(("LowResTimer(" + this.id + ") has not been started").toString());
        }
        if (this.stopTime == null) {
            throw new IllegalStateException(("LowResTimer(" + this.id + ") has not been stopped").toString());
        }
        Intrinsics.checkNotNull(localDateTime);
        if (localDateTime.isBefore(this.stopTime)) {
            return true;
        }
        throw new IllegalStateException(("LowResTimer(" + this.id + ") start/end times out of order").toString());
    }

    public final Long elapsedTotalMillis() {
        Long lValueOf = Long.valueOf(ChronoUnit.MILLIS.between(this.startTime, this.stopTime));
        lValueOf.longValue();
        if (checkValid()) {
            return lValueOf;
        }
        return null;
    }

    public final Long elapsedTotalSeconds() {
        Long lValueOf = Long.valueOf(ChronoUnit.SECONDS.between(this.startTime, this.stopTime));
        lValueOf.longValue();
        if (checkValid()) {
            return lValueOf;
        }
        return null;
    }

    public final Long elapsedTotalMinutes() {
        Long lValueOf = Long.valueOf(ChronoUnit.MINUTES.between(this.startTime, this.stopTime));
        lValueOf.longValue();
        if (checkValid()) {
            return lValueOf;
        }
        return null;
    }
}
