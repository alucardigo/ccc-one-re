package org.hildan.krossbow.stomp;

import kotlin.Metadata;

/* JADX INFO: compiled from: StompExceptions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lorg/hildan/krossbow/stomp/WebSocketClosedUnexpectedly;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", "reason", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getReason", "()Ljava/lang/String;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebSocketClosedUnexpectedly extends Exception {
    private final int code;
    private final String reason;

    public final int getCode() {
        return this.code;
    }

    public final String getReason() {
        return this.reason;
    }

    public WebSocketClosedUnexpectedly(int i, String str) {
        super("the WebSocket was closed while subscriptions were still active. Code: " + i + " Reason: " + str);
        this.code = i;
        this.reason = str;
    }
}
