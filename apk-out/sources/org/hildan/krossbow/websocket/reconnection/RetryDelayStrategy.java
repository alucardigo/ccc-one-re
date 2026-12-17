package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;

/* JADX INFO: compiled from: RetryDelayStrategy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "", "computeDelay", "Lkotlin/time/Duration;", "attempt", "", "computeDelay-5sfh64U", "(I)J", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RetryDelayStrategy {
    /* JADX INFO: renamed from: computeDelay-5sfh64U */
    long mo13926computeDelay5sfh64U(int attempt);
}
