package org.hildan.krossbow.stomp.heartbeats;

import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.WebSocketConnection;
import org.hildan.krossbow.websocket.WebSocketFrame;

/* JADX INFO: compiled from: WebSocketHeartBeats.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080@¢\u0006\u0002\u0010\u0003\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0000\u001a\f\u0010\n\u001a\u00020\u0005*\u00020\u000bH\u0002\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"sendHeartBeat", "", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", "(Lorg/hildan/krossbow/websocket/WebSocketConnection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isHeartBeat", "", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "CR", "", "LF", "isEOL", "", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WebSocketHeartBeatsKt {
    private static final byte CR = 13;
    private static final byte LF = 10;

    public static final Object sendHeartBeat(WebSocketConnection webSocketConnection, Continuation<? super Unit> continuation) {
        Object objSendText = webSocketConnection.sendText("\n", continuation);
        return objSendText == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendText : Unit.INSTANCE;
    }

    public static final boolean isHeartBeat(WebSocketFrame webSocketFrame) {
        Intrinsics.checkNotNullParameter(webSocketFrame, "<this>");
        if (webSocketFrame instanceof WebSocketFrame.Text) {
            WebSocketFrame.Text text = (WebSocketFrame.Text) webSocketFrame;
            return Intrinsics.areEqual(text.getText(), "\n") || Intrinsics.areEqual(text.getText(), ServerSentEventKt.END_OF_LINE);
        }
        if (webSocketFrame instanceof WebSocketFrame.Binary) {
            return isEOL(((WebSocketFrame.Binary) webSocketFrame).getBytes());
        }
        return false;
    }

    private static final boolean isEOL(byte[] bArr) {
        int length = bArr.length;
        if (length != 1) {
            return length == 2 && bArr[0] == 13 && bArr[1] == 10;
        }
        return bArr[0] == 10;
    }
}
