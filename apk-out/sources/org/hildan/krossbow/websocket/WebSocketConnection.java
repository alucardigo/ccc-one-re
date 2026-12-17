package org.hildan.krossbow.websocket;

import com.google.android.gms.common.internal.ImagesContract;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: WebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0018J$\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u001dR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lorg/hildan/krossbow/websocket/WebSocketConnection;", "", ImagesContract.URL, "", "getUrl", "()Ljava/lang/String;", HeaderNames.HOST, "getHost", "canSend", "", "getCanSend", "()Z", "incomingFrames", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "getIncomingFrames", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "sendText", "", "frameText", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBinary", "frameData", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "code", "", "reason", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WebSocketConnection {
    Object close(int i, String str, Continuation<? super Unit> continuation);

    boolean getCanSend();

    ReceiveChannel<WebSocketFrame> getIncomingFrames();

    String getUrl();

    Object sendBinary(byte[] bArr, Continuation<? super Unit> continuation);

    Object sendText(String str, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: WebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getHost(WebSocketConnection webSocketConnection) {
            return WebSocketConnection.super.getHost();
        }
    }

    default String getHost() {
        return StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(getUrl(), "://", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null), ServerSentEventKt.COLON, (String) null, 2, (Object) null);
    }

    static /* synthetic */ Object close$default(WebSocketConnection webSocketConnection, int i, String str, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
        if ((i2 & 1) != 0) {
            i = 1000;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return webSocketConnection.close(i, str, continuation);
    }
}
