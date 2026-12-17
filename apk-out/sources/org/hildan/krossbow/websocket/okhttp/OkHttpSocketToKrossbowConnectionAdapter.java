package org.hildan.krossbow.websocket.okhttp;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;
import okhttp3.WebSocket;
import okio.ByteString;
import org.hildan.krossbow.websocket.WebSocketConnection;
import org.hildan.krossbow.websocket.WebSocketFrame;

/* JADX INFO: compiled from: OkHttpWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lorg/hildan/krossbow/websocket/okhttp/OkHttpSocketToKrossbowConnectionAdapter;", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "okSocket", "Lokhttp3/WebSocket;", "framesChannel", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "<init>", "(Lokhttp3/WebSocket;Lkotlinx/coroutines/channels/ReceiveChannel;)V", ImagesContract.URL, "", "getUrl", "()Ljava/lang/String;", "canSend", "", "getCanSend", "()Z", "incomingFrames", "getIncomingFrames", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "sendText", "", "frameText", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBinary", "frameData", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "code", "", "reason", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class OkHttpSocketToKrossbowConnectionAdapter implements WebSocketConnection {
    private final ReceiveChannel<WebSocketFrame> incomingFrames;
    private final WebSocket okSocket;

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public boolean getCanSend() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OkHttpSocketToKrossbowConnectionAdapter(WebSocket okSocket, ReceiveChannel<? extends WebSocketFrame> framesChannel) {
        Intrinsics.checkNotNullParameter(okSocket, "okSocket");
        Intrinsics.checkNotNullParameter(framesChannel, "framesChannel");
        this.okSocket = okSocket;
        this.incomingFrames = framesChannel;
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public /* bridge */ String getHost() {
        return super.getHost();
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public String getUrl() {
        return this.okSocket.getOriginalRequest().url().getUrl();
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public ReceiveChannel<WebSocketFrame> getIncomingFrames() {
        return this.incomingFrames;
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public Object sendText(String str, Continuation<? super Unit> continuation) {
        this.okSocket.send(str);
        return Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public Object sendBinary(byte[] bArr, Continuation<? super Unit> continuation) {
        this.okSocket.send(ByteString.Companion.of$default(ByteString.INSTANCE, bArr, 0, 0, 3, null));
        return Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.websocket.WebSocketConnection
    public Object close(int i, String str, Continuation<? super Unit> continuation) {
        this.okSocket.close(i, str);
        return Unit.INSTANCE;
    }
}
