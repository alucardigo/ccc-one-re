package org.hildan.krossbow.websocket;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lorg/hildan/krossbow/websocket/WebSocketConnectionClosedException;", "Lorg/hildan/krossbow/websocket/WebSocketConnectionException;", ImagesContract.URL, "", "code", "", "reason", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()I", "getReason", "()Ljava/lang/String;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebSocketConnectionClosedException extends WebSocketConnectionException {
    private final int code;
    private final String reason;

    public final int getCode() {
        return this.code;
    }

    public final String getReason() {
        return this.reason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketConnectionClosedException(String url, int i, String str) {
        super(url, "Couldn't connect to web socket at " + url + ". The server closed the connection. Code: " + i + " Reason: " + str, null, 4, null);
        Intrinsics.checkNotNullParameter(url, "url");
        this.code = i;
        this.reason = str;
    }
}
