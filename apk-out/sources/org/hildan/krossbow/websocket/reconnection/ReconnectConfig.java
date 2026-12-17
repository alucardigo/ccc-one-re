package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: ReconnectConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012$\b\u0002\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J*\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012JH\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052$\b\u0002\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R/\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "", "maxAttempts", "", "delayStrategy", "Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "afterReconnect", "Lkotlin/Function2;", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(ILorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;Lkotlin/jvm/functions/Function2;)V", "getMaxAttempts", "()I", "getDelayStrategy", "()Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "getAfterReconnect", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "copy", "(ILorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;Lkotlin/jvm/functions/Function2;)Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "equals", "", "other", "hashCode", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReconnectConfig {
    private final Function2<WebSocketConnection, Continuation<? super Unit>, Object> afterReconnect;
    private final RetryDelayStrategy delayStrategy;
    private final int maxAttempts;

    public ReconnectConfig() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReconnectConfig copy$default(ReconnectConfig reconnectConfig, int i, RetryDelayStrategy retryDelayStrategy, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reconnectConfig.maxAttempts;
        }
        if ((i2 & 2) != 0) {
            retryDelayStrategy = reconnectConfig.delayStrategy;
        }
        if ((i2 & 4) != 0) {
            function2 = reconnectConfig.afterReconnect;
        }
        return reconnectConfig.copy(i, retryDelayStrategy, function2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RetryDelayStrategy getDelayStrategy() {
        return this.delayStrategy;
    }

    public final Function2<WebSocketConnection, Continuation<? super Unit>, Object> component3() {
        return this.afterReconnect;
    }

    public final ReconnectConfig copy(int maxAttempts, RetryDelayStrategy delayStrategy, Function2<? super WebSocketConnection, ? super Continuation<? super Unit>, ? extends Object> afterReconnect) {
        Intrinsics.checkNotNullParameter(delayStrategy, "delayStrategy");
        Intrinsics.checkNotNullParameter(afterReconnect, "afterReconnect");
        return new ReconnectConfig(maxAttempts, delayStrategy, afterReconnect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReconnectConfig)) {
            return false;
        }
        ReconnectConfig reconnectConfig = (ReconnectConfig) other;
        return this.maxAttempts == reconnectConfig.maxAttempts && Intrinsics.areEqual(this.delayStrategy, reconnectConfig.delayStrategy) && Intrinsics.areEqual(this.afterReconnect, reconnectConfig.afterReconnect);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.maxAttempts) * 31) + this.delayStrategy.hashCode()) * 31) + this.afterReconnect.hashCode();
    }

    public String toString() {
        return "ReconnectConfig(maxAttempts=" + this.maxAttempts + ", delayStrategy=" + this.delayStrategy + ", afterReconnect=" + this.afterReconnect + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReconnectConfig(int i, RetryDelayStrategy delayStrategy, Function2<? super WebSocketConnection, ? super Continuation<? super Unit>, ? extends Object> afterReconnect) {
        Intrinsics.checkNotNullParameter(delayStrategy, "delayStrategy");
        Intrinsics.checkNotNullParameter(afterReconnect, "afterReconnect");
        this.maxAttempts = i;
        this.delayStrategy = delayStrategy;
        this.afterReconnect = afterReconnect;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Max number of attempts must not be negative, got " + i).toString());
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public /* synthetic */ ReconnectConfig(int i, FixedDelay fixedDelay, AnonymousClass1 anonymousClass1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? ReconnectConfigKt.getDEFAULT_DELAY_STRATEGY() : fixedDelay, (i2 & 4) != 0 ? new AnonymousClass1(null) : anonymousClass1);
    }

    public final RetryDelayStrategy getDelayStrategy() {
        return this.delayStrategy;
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.reconnection.ReconnectConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReconnectConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lorg/hildan/krossbow/websocket/WebSocketConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.reconnection.ReconnectConfig$1", f = "ReconnectConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WebSocketConnection, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WebSocketConnection webSocketConnection, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(webSocketConnection, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public final Function2<WebSocketConnection, Continuation<? super Unit>, Object> getAfterReconnect() {
        return this.afterReconnect;
    }
}
