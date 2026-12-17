package org.hildan.krossbow.websocket;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: WebSocketListenerChannelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0011J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0011J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0014J\u0010\u0010!\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lorg/hildan/krossbow/websocket/UnboundedWsListenerChannelAdapter;", "", "<init>", "()V", "incomingFrames", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "getIncomingFrames", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "frames", "Lkotlinx/coroutines/channels/Channel;", "onBinaryMessage", "Lkotlinx/coroutines/channels/ChannelResult;", "", "bytes", "", "onBinaryMessage-JP2dKIU", "([B)Ljava/lang/Object;", "onTextMessage", "text", "", "onTextMessage-JP2dKIU", "(Ljava/lang/String;)Ljava/lang/Object;", "onPing", "onPing-JP2dKIU", "onPong", "onPong-JP2dKIU", "onClose", "code", "", "reason", "onClose-Mj0NB7M", "(ILjava/lang/String;)Ljava/lang/Object;", "onError", "message", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnboundedWsListenerChannelAdapter {
    private final Channel<WebSocketFrame> frames = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);

    public final ReceiveChannel<WebSocketFrame> getIncomingFrames() {
        return this.frames;
    }

    /* JADX INFO: renamed from: onBinaryMessage-JP2dKIU, reason: not valid java name */
    public final Object m13921onBinaryMessageJP2dKIU(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.frames.mo11935trySendJP2dKIU(new WebSocketFrame.Binary(bytes));
    }

    /* JADX INFO: renamed from: onTextMessage-JP2dKIU, reason: not valid java name */
    public final Object m13925onTextMessageJP2dKIU(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.frames.mo11935trySendJP2dKIU(new WebSocketFrame.Text(text));
    }

    /* JADX INFO: renamed from: onPing-JP2dKIU, reason: not valid java name */
    public final Object m13923onPingJP2dKIU(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.frames.mo11935trySendJP2dKIU(new WebSocketFrame.Ping(bytes));
    }

    /* JADX INFO: renamed from: onPong-JP2dKIU, reason: not valid java name */
    public final Object m13924onPongJP2dKIU(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.frames.mo11935trySendJP2dKIU(new WebSocketFrame.Pong(bytes));
    }

    /* JADX INFO: renamed from: onClose-Mj0NB7M, reason: not valid java name */
    public final Object m13922onCloseMj0NB7M(int code, String reason) {
        Object obj = this.frames.mo11935trySendJP2dKIU(new WebSocketFrame.Close(code, reason));
        SendChannel.close$default(this.frames, null, 1, null);
        return obj;
    }

    public final void onError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.frames.close(new WebSocketException(message, null, 2, null));
    }

    public final void onError(Throwable error) {
        String message;
        Channel<WebSocketFrame> channel = this.frames;
        if (error == null || (message = error.getMessage()) == null) {
            message = "web socket error";
        }
        channel.close(new WebSocketException(message, error));
    }
}
