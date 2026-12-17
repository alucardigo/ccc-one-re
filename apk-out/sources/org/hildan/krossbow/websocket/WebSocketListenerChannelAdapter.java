package org.hildan.krossbow.websocket;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: WebSocketListenerChannelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001fJ \u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020$J\u0010\u0010&\u001a\u00020\u00142\b\u0010(\u001a\u0004\u0018\u00010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lorg/hildan/krossbow/websocket/WebSocketListenerChannelAdapter;", "", "bufferSize", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;)V", "incomingFrames", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "getIncomingFrames", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "frames", "Lkotlinx/coroutines/channels/Channel;", "partialTextMessageHandler", "Lorg/hildan/krossbow/websocket/PartialTextMessageHandler;", "partialBinaryMessageHandler", "Lorg/hildan/krossbow/websocket/PartialBinaryMessageHandler;", "onBinaryMessage", "", "bytes", "", "isLast", "", "([BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTextMessage", "text", "", "(Ljava/lang/CharSequence;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPing", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPong", "onClose", "code", "reason", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onError", "message", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebSocketListenerChannelAdapter {
    private final Channel<WebSocketFrame> frames;
    private final PartialBinaryMessageHandler partialBinaryMessageHandler;
    private final PartialTextMessageHandler partialTextMessageHandler;

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.WebSocketListenerChannelAdapter$onClose$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebSocketListenerChannelAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.WebSocketListenerChannelAdapter", f = "WebSocketListenerChannelAdapter.kt", i = {0, 0}, l = {59}, m = "onClose", n = {"reason", "code"}, nl = {60}, s = {"L$0", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketListenerChannelAdapter.this.onClose(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebSocketListenerChannelAdapter() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public WebSocketListenerChannelAdapter(int i, BufferOverflow onBufferOverflow) {
        Intrinsics.checkNotNullParameter(onBufferOverflow, "onBufferOverflow");
        this.frames = ChannelKt.Channel$default(i, onBufferOverflow, null, 4, null);
        this.partialTextMessageHandler = new PartialTextMessageHandler(new WebSocketListenerChannelAdapter$partialTextMessageHandler$1(this, null));
        this.partialBinaryMessageHandler = new PartialBinaryMessageHandler(new WebSocketListenerChannelAdapter$partialBinaryMessageHandler$1(this, null));
    }

    public /* synthetic */ WebSocketListenerChannelAdapter(int i, BufferOverflow bufferOverflow, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -2 : i, (i2 & 2) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    public final ReceiveChannel<WebSocketFrame> getIncomingFrames() {
        return this.frames;
    }

    public static /* synthetic */ Object onBinaryMessage$default(WebSocketListenerChannelAdapter webSocketListenerChannelAdapter, byte[] bArr, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return webSocketListenerChannelAdapter.onBinaryMessage(bArr, z, continuation);
    }

    public final Object onBinaryMessage(byte[] bArr, boolean z, Continuation<? super Unit> continuation) {
        Object objProcessMessage = this.partialBinaryMessageHandler.processMessage(bArr, z, continuation);
        return objProcessMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessMessage : Unit.INSTANCE;
    }

    public static /* synthetic */ Object onTextMessage$default(WebSocketListenerChannelAdapter webSocketListenerChannelAdapter, CharSequence charSequence, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return webSocketListenerChannelAdapter.onTextMessage(charSequence, z, continuation);
    }

    public final Object onTextMessage(CharSequence charSequence, boolean z, Continuation<? super Unit> continuation) {
        Object objProcessMessage = this.partialTextMessageHandler.processMessage(charSequence, z, continuation);
        return objProcessMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessMessage : Unit.INSTANCE;
    }

    public final Object onPing(byte[] bArr, Continuation<? super Unit> continuation) {
        Object objSend = this.frames.send(new WebSocketFrame.Ping(bArr), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    public final Object onPong(byte[] bArr, Continuation<? super Unit> continuation) {
        Object objSend = this.frames.send(new WebSocketFrame.Pong(bArr), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onClose(int i, String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.frames.isClosedForSend()) {
                return Unit.INSTANCE;
            }
            Channel<WebSocketFrame> channel = this.frames;
            WebSocketFrame.Close close = new WebSocketFrame.Close(i, str);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 1;
            if (channel.send(close, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        SendChannel.close$default(this.frames, null, 1, null);
        this.partialBinaryMessageHandler.close();
        return Unit.INSTANCE;
    }

    public final void onError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.frames.close(new WebSocketException(message, null, 2, null));
        this.partialBinaryMessageHandler.close();
    }

    public final void onError(Throwable error) {
        String message;
        Channel<WebSocketFrame> channel = this.frames;
        if (error == null || (message = error.getMessage()) == null) {
            message = "web socket error";
        }
        channel.close(new WebSocketException(message, error));
        this.partialBinaryMessageHandler.close();
    }
}
