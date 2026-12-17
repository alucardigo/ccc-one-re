package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RetryDelayStrategy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\f"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/FixedDelay;", "Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "delay", "Lkotlin/time/Duration;", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "computeDelay", "attempt", "", "computeDelay-5sfh64U", "(I)J", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FixedDelay implements RetryDelayStrategy {
    private final long delay;

    public /* synthetic */ FixedDelay(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }

    private FixedDelay(long j) {
        this.delay = j;
    }

    @Override // org.hildan.krossbow.websocket.reconnection.RetryDelayStrategy
    /* JADX INFO: renamed from: computeDelay-5sfh64U */
    public long mo13926computeDelay5sfh64U(int attempt) {
        return this.delay;
    }
}
