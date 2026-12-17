package org.hildan.krossbow.websocket;

import kotlin.Metadata;

/* JADX INFO: compiled from: WebSocketCloseCodes.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lorg/hildan/krossbow/websocket/WebSocketCloseCodes;", "", "<init>", "()V", "NORMAL_CLOSURE", "", "GOING_AWAY", "PROTOCOL_ERROR", "NOT_ACCEPTABLE", "NO_STATUS_CODE", "NO_CLOSE_FRAME", "BAD_DATA", "POLICY_VIOLATION", "TOO_BIG_TO_PROCESS", "REQUIRED_EXTENSION", "SERVER_ERROR", "SERVICE_RESTARTED", "SERVICE_OVERLOAD", "TLS_HANDSHAKE_FAILURE", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebSocketCloseCodes {
    public static final int BAD_DATA = 1007;
    public static final int GOING_AWAY = 1001;
    public static final WebSocketCloseCodes INSTANCE = new WebSocketCloseCodes();
    public static final int NORMAL_CLOSURE = 1000;
    public static final int NOT_ACCEPTABLE = 1003;
    public static final int NO_CLOSE_FRAME = 1006;
    public static final int NO_STATUS_CODE = 1005;
    public static final int POLICY_VIOLATION = 1008;
    public static final int PROTOCOL_ERROR = 1002;
    public static final int REQUIRED_EXTENSION = 1010;
    public static final int SERVER_ERROR = 1011;
    public static final int SERVICE_OVERLOAD = 1013;
    public static final int SERVICE_RESTARTED = 1012;
    public static final int TLS_HANDSHAKE_FAILURE = 1015;
    public static final int TOO_BIG_TO_PROCESS = 1009;

    private WebSocketCloseCodes() {
    }
}
