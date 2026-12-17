package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: RetryDelayStrategy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/ExponentialBackOff;", "Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "initialDelay", "Lkotlin/time/Duration;", "factor", "", "<init>", "(JDLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "computeDelay", "attempt", "", "computeDelay-5sfh64U", "(I)J", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExponentialBackOff implements RetryDelayStrategy {
    private final double factor;
    private final long initialDelay;

    public /* synthetic */ ExponentialBackOff(long j, double d, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, d);
    }

    private ExponentialBackOff(long j, double d) {
        this.initialDelay = j;
        this.factor = d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ExponentialBackOff(long j, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            Duration.Companion companion = Duration.INSTANCE;
            j = DurationKt.toDuration(1, DurationUnit.SECONDS);
        }
        this(j, (i & 2) != 0 ? 2.0d : d, null);
    }

    @Override // org.hildan.krossbow.websocket.reconnection.RetryDelayStrategy
    /* JADX INFO: renamed from: computeDelay-5sfh64U, reason: not valid java name */
    public long mo13926computeDelay5sfh64U(int attempt) {
        return Duration.m13441timesUwyO8pc(this.initialDelay, Math.pow(this.factor, attempt));
    }
}
