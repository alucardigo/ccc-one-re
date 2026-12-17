package org.hildan.krossbow.websocket.reconnection;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: ReconnectConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0010\u001a\u00020\u00142\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0002\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR,\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006\u001b"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfigBuilder;", "", "<init>", "()V", "maxAttempts", "", "getMaxAttempts", "()I", "setMaxAttempts", "(I)V", "delayStrategy", "Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "getDelayStrategy", "()Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;", "setDelayStrategy", "(Lorg/hildan/krossbow/websocket/reconnection/RetryDelayStrategy;)V", "afterReconnect", "Lkotlin/Function2;", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "body", "(Lkotlin/jvm/functions/Function2;)V", "build", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "build$FrameworkStompClient", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReconnectConfigBuilder {
    private int maxAttempts = 5;
    private RetryDelayStrategy delayStrategy = ReconnectConfigKt.getDEFAULT_DELAY_STRATEGY();
    private Function2<? super WebSocketConnection, ? super Continuation<? super Unit>, ? extends Object> afterReconnect = new AnonymousClass1(null);

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final void setMaxAttempts(int i) {
        this.maxAttempts = i;
    }

    public final RetryDelayStrategy getDelayStrategy() {
        return this.delayStrategy;
    }

    public final void setDelayStrategy(RetryDelayStrategy retryDelayStrategy) {
        Intrinsics.checkNotNullParameter(retryDelayStrategy, "<set-?>");
        this.delayStrategy = retryDelayStrategy;
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.reconnection.ReconnectConfigBuilder$afterReconnect$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReconnectConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lorg/hildan/krossbow/websocket/WebSocketConnection;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.reconnection.ReconnectConfigBuilder$afterReconnect$1", f = "ReconnectConfig.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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

    public final void afterReconnect(Function2<? super WebSocketConnection, ? super Continuation<? super Unit>, ? extends Object> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.afterReconnect = body;
    }

    public final ReconnectConfig build$FrameworkStompClient() {
        return new ReconnectConfig(this.maxAttempts, this.delayStrategy, this.afterReconnect);
    }
}
