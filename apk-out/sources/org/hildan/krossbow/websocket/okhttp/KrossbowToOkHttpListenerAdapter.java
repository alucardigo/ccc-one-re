package org.hildan.krossbow.websocket.okhttp;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.hildan.krossbow.websocket.WebSocketConnection;
import org.hildan.krossbow.websocket.WebSocketConnectionException;
import org.hildan.krossbow.websocket.WebSocketListenerChannelAdapter;

/* JADX INFO: compiled from: OkHttpWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000e\u001a\u00020\u000f2\u001d\u0010\u0010\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0002\b\u0012H\u0082\bJ\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001cH\u0016J\"\u0010!\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006$"}, d2 = {"Lorg/hildan/krossbow/websocket/okhttp/KrossbowToOkHttpListenerAdapter;", "Lokhttp3/WebSocketListener;", "connectionContinuation", "Lkotlin/coroutines/Continuation;", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "channelListener", "Lorg/hildan/krossbow/websocket/WebSocketListenerChannelAdapter;", "<init>", "(Lkotlin/coroutines/Continuation;Lorg/hildan/krossbow/websocket/WebSocketListenerChannelAdapter;)V", "isConnecting", "", "()Z", "setConnecting", "(Z)V", "completeConnection", "", "resume", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "onOpen", "webSocket", "Lokhttp3/WebSocket;", "response", "Lokhttp3/Response;", "onMessage", "bytes", "Lokio/ByteString;", "text", "", "onClosing", "code", "", "reason", "onFailure", "t", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class KrossbowToOkHttpListenerAdapter extends WebSocketListener {
    private final WebSocketListenerChannelAdapter channelListener;
    private Continuation<? super WebSocketConnection> connectionContinuation;
    private volatile boolean isConnecting;

    public KrossbowToOkHttpListenerAdapter(Continuation<? super WebSocketConnection> connectionContinuation, WebSocketListenerChannelAdapter channelListener) {
        Intrinsics.checkNotNullParameter(connectionContinuation, "connectionContinuation");
        Intrinsics.checkNotNullParameter(channelListener, "channelListener");
        this.channelListener = channelListener;
        this.connectionContinuation = connectionContinuation;
    }

    /* JADX INFO: renamed from: isConnecting, reason: from getter */
    public final boolean getIsConnecting() {
        return this.isConnecting;
    }

    public final void setConnecting(boolean z) {
        this.isConnecting = z;
    }

    private final void completeConnection(Function1<? super Continuation<? super WebSocketConnection>, Unit> resume) {
        Continuation<? super WebSocketConnection> continuation = this.connectionContinuation;
        if (continuation == null) {
            throw new IllegalStateException("OkHttp connection continuation already consumed".toString());
        }
        this.connectionContinuation = null;
        this.isConnecting = false;
        resume.invoke(continuation);
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(response, "response");
        OkHttpSocketToKrossbowConnectionAdapter okHttpSocketToKrossbowConnectionAdapter = new OkHttpSocketToKrossbowConnectionAdapter(webSocket, this.channelListener.getIncomingFrames());
        Continuation<? super WebSocketConnection> continuation = this.connectionContinuation;
        if (continuation == null) {
            throw new IllegalStateException("OkHttp connection continuation already consumed".toString());
        }
        this.connectionContinuation = null;
        this.isConnecting = false;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m12054constructorimpl(okHttpSocketToKrossbowConnectionAdapter));
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.okhttp.KrossbowToOkHttpListenerAdapter$onMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OkHttpWebSocketClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.okhttp.KrossbowToOkHttpListenerAdapter$onMessage$1", f = "OkHttpWebSocketClient.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C16051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteString $bytes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16051(ByteString byteString, Continuation<? super C16051> continuation) {
            super(2, continuation);
            this.$bytes = byteString;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KrossbowToOkHttpListenerAdapter.this.new C16051(this.$bytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebSocketListenerChannelAdapter.onBinaryMessage$default(KrossbowToOkHttpListenerAdapter.this.channelListener, this.$bytes.toByteArray(), false, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, ByteString bytes) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new C16051(bytes, null), 1, null);
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.okhttp.KrossbowToOkHttpListenerAdapter$onMessage$2, reason: invalid class name */
    /* JADX INFO: compiled from: OkHttpWebSocketClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.okhttp.KrossbowToOkHttpListenerAdapter$onMessage$2", f = "OkHttpWebSocketClient.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KrossbowToOkHttpListenerAdapter.this.new AnonymousClass2(this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebSocketListenerChannelAdapter.onTextMessage$default(KrossbowToOkHttpListenerAdapter.this.channelListener, this.$text, false, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String text) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(text, "text");
        BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass2(text, null), 1, null);
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.okhttp.KrossbowToOkHttpListenerAdapter$onClosing$1, reason: invalid class name */
    /* JADX INFO: compiled from: OkHttpWebSocketClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.okhttp.KrossbowToOkHttpListenerAdapter$onClosing$1", f = "OkHttpWebSocketClient.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $code;
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$code = i;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KrossbowToOkHttpListenerAdapter.this.new AnonymousClass1(this.$code, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (KrossbowToOkHttpListenerAdapter.this.channelListener.onClose(this.$code, this.$reason, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int code, String reason) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(reason, "reason");
        BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(code, reason, null), 1, null);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable t, Response response) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(t, "t");
        if (this.isConnecting) {
            this.isConnecting = false;
            Continuation<? super WebSocketConnection> continuation = this.connectionContinuation;
            if (continuation == null) {
                throw new IllegalStateException("OkHttp connection continuation already consumed".toString());
            }
            this.connectionContinuation = null;
            this.isConnecting = false;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(new WebSocketConnectionException(webSocket.getOriginalRequest().url().getUrl(), null, t, 2, null))));
            return;
        }
        this.channelListener.onError(t);
    }
}
