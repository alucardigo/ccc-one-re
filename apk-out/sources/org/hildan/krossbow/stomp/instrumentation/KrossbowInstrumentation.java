package org.hildan.krossbow.stomp.instrumentation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.websocket.WebSocketFrame;

/* JADX INFO: compiled from: KrossbowInstrumentation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0096\u0002¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentation;", "", "onWebSocketFrameReceived", "", TypedValues.AttributesType.S_FRAME, "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "(Lorg/hildan/krossbow/websocket/WebSocketFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFrameDecoded", "originalFrame", "decodedFrame", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "(Lorg/hildan/krossbow/websocket/WebSocketFrame;Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStompFrameSent", "(Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWebSocketClosed", "cause", "", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWebSocketClientError", "exception", "plus", "instrumentation", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KrossbowInstrumentation {
    default Object onFrameDecoded(WebSocketFrame webSocketFrame, StompFrame stompFrame, Continuation<? super Unit> continuation) {
        return onFrameDecoded$suspendImpl(this, webSocketFrame, stompFrame, continuation);
    }

    default Object onStompFrameSent(StompFrame stompFrame, Continuation<? super Unit> continuation) {
        return onStompFrameSent$suspendImpl(this, stompFrame, continuation);
    }

    default Object onWebSocketClientError(Throwable th, Continuation<? super Unit> continuation) {
        return onWebSocketClientError$suspendImpl(this, th, continuation);
    }

    default Object onWebSocketClosed(Throwable th, Continuation<? super Unit> continuation) {
        return onWebSocketClosed$suspendImpl(this, th, continuation);
    }

    default Object onWebSocketFrameReceived(WebSocketFrame webSocketFrame, Continuation<? super Unit> continuation) {
        return onWebSocketFrameReceived$suspendImpl(this, webSocketFrame, continuation);
    }

    /* JADX INFO: compiled from: KrossbowInstrumentation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object onWebSocketFrameReceived(KrossbowInstrumentation krossbowInstrumentation, WebSocketFrame webSocketFrame, Continuation<? super Unit> continuation) {
            return KrossbowInstrumentation.super.onWebSocketFrameReceived(webSocketFrame, continuation);
        }

        @Deprecated
        public static Object onFrameDecoded(KrossbowInstrumentation krossbowInstrumentation, WebSocketFrame webSocketFrame, StompFrame stompFrame, Continuation<? super Unit> continuation) {
            return KrossbowInstrumentation.super.onFrameDecoded(webSocketFrame, stompFrame, continuation);
        }

        @Deprecated
        public static Object onStompFrameSent(KrossbowInstrumentation krossbowInstrumentation, StompFrame stompFrame, Continuation<? super Unit> continuation) {
            return KrossbowInstrumentation.super.onStompFrameSent(stompFrame, continuation);
        }

        @Deprecated
        public static Object onWebSocketClosed(KrossbowInstrumentation krossbowInstrumentation, Throwable th, Continuation<? super Unit> continuation) {
            return KrossbowInstrumentation.super.onWebSocketClosed(th, continuation);
        }

        @Deprecated
        public static Object onWebSocketClientError(KrossbowInstrumentation krossbowInstrumentation, Throwable th, Continuation<? super Unit> continuation) {
            return KrossbowInstrumentation.super.onWebSocketClientError(th, continuation);
        }

        @Deprecated
        public static KrossbowInstrumentation plus(KrossbowInstrumentation krossbowInstrumentation, KrossbowInstrumentation instrumentation) {
            Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
            return KrossbowInstrumentation.super.plus(instrumentation);
        }
    }

    static /* synthetic */ Object onWebSocketFrameReceived$suspendImpl(KrossbowInstrumentation krossbowInstrumentation, WebSocketFrame webSocketFrame, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object onFrameDecoded$suspendImpl(KrossbowInstrumentation krossbowInstrumentation, WebSocketFrame webSocketFrame, StompFrame stompFrame, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object onStompFrameSent$suspendImpl(KrossbowInstrumentation krossbowInstrumentation, StompFrame stompFrame, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object onWebSocketClosed$suspendImpl(KrossbowInstrumentation krossbowInstrumentation, Throwable th, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object onWebSocketClientError$suspendImpl(KrossbowInstrumentation krossbowInstrumentation, Throwable th, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default KrossbowInstrumentation plus(KrossbowInstrumentation instrumentation) {
        Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
        return new KrossbowInstrumentationChain(CollectionsKt.listOf((Object[]) new KrossbowInstrumentation[]{this, instrumentation}));
    }
}
