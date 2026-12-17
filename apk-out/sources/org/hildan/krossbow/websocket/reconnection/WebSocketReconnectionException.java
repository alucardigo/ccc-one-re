package org.hildan.krossbow.websocket.reconnection;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.WebSocketConnectionException;

/* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/WebSocketReconnectionException;", "Lorg/hildan/krossbow/websocket/WebSocketConnectionException;", ImagesContract.URL, "", "nAttemptedReconnections", "", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "<init>", "(Ljava/lang/String;ILjava/lang/Exception;Ljava/lang/String;)V", "getNAttemptedReconnections", "()I", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebSocketReconnectionException extends WebSocketConnectionException {
    private final int nAttemptedReconnections;

    public final int getNAttemptedReconnections() {
        return this.nAttemptedReconnections;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebSocketReconnectionException(String str, int i, Exception exc, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            str2 = "Could not reconnect to web socket at " + str + " after " + i + " attempts. Giving up.";
        }
        this(str, i, exc, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketReconnectionException(String url, int i, Exception cause, String message) {
        super(url, message, cause);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(message, "message");
        this.nAttemptedReconnections = i;
    }
}
