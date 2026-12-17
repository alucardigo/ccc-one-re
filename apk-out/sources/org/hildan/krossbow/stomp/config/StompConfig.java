package org.hildan.krossbow.stomp.config;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation;

/* JADX INFO: compiled from: StompConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010%\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lorg/hildan/krossbow/stomp/config/StompConfig;", "", "<init>", "()V", "autoReceipt", "", "getAutoReceipt", "()Z", "setAutoReceipt", "(Z)V", "autoContentLength", "getAutoContentLength", "setAutoContentLength", "connectWithStompCommand", "getConnectWithStompCommand", "setConnectWithStompCommand", "heartBeat", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "getHeartBeat", "()Lorg/hildan/krossbow/stomp/config/HeartBeat;", "setHeartBeat", "(Lorg/hildan/krossbow/stomp/config/HeartBeat;)V", "heartBeatTolerance", "Lorg/hildan/krossbow/stomp/config/HeartBeatTolerance;", "getHeartBeatTolerance", "()Lorg/hildan/krossbow/stomp/config/HeartBeatTolerance;", "setHeartBeatTolerance", "(Lorg/hildan/krossbow/stomp/config/HeartBeatTolerance;)V", "connectionTimeoutMillis", "", "getConnectionTimeoutMillis", "()J", "setConnectionTimeoutMillis", "(J)V", "receiptTimeoutMillis", "getReceiptTimeoutMillis", "setReceiptTimeoutMillis", "disconnectTimeoutMillis", "getDisconnectTimeoutMillis", "setDisconnectTimeoutMillis", "gracefulDisconnect", "getGracefulDisconnect", "setGracefulDisconnect", "instrumentation", "Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentation;", "getInstrumentation", "()Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentation;", "setInstrumentation", "(Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentation;)V", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompConfig {
    private boolean autoReceipt;
    private boolean connectWithStompCommand;
    private KrossbowInstrumentation instrumentation;
    private boolean autoContentLength = true;
    private HeartBeat heartBeat = new HeartBeat(0, 0, 3, null);
    private HeartBeatTolerance heartBeatTolerance = new HeartBeatTolerance(0, 0, 3, null);
    private long connectionTimeoutMillis = 15000;
    private long receiptTimeoutMillis = 1000;
    private long disconnectTimeoutMillis = 200;
    private boolean gracefulDisconnect = true;

    public final boolean getAutoReceipt() {
        return this.autoReceipt;
    }

    public final void setAutoReceipt(boolean z) {
        this.autoReceipt = z;
    }

    public final boolean getAutoContentLength() {
        return this.autoContentLength;
    }

    public final void setAutoContentLength(boolean z) {
        this.autoContentLength = z;
    }

    public final boolean getConnectWithStompCommand() {
        return this.connectWithStompCommand;
    }

    public final void setConnectWithStompCommand(boolean z) {
        this.connectWithStompCommand = z;
    }

    public final HeartBeat getHeartBeat() {
        return this.heartBeat;
    }

    public final void setHeartBeat(HeartBeat heartBeat) {
        Intrinsics.checkNotNullParameter(heartBeat, "<set-?>");
        this.heartBeat = heartBeat;
    }

    public final HeartBeatTolerance getHeartBeatTolerance() {
        return this.heartBeatTolerance;
    }

    public final void setHeartBeatTolerance(HeartBeatTolerance heartBeatTolerance) {
        Intrinsics.checkNotNullParameter(heartBeatTolerance, "<set-?>");
        this.heartBeatTolerance = heartBeatTolerance;
    }

    public final long getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }

    public final void setConnectionTimeoutMillis(long j) {
        this.connectionTimeoutMillis = j;
    }

    public final long getReceiptTimeoutMillis() {
        return this.receiptTimeoutMillis;
    }

    public final void setReceiptTimeoutMillis(long j) {
        this.receiptTimeoutMillis = j;
    }

    public final long getDisconnectTimeoutMillis() {
        return this.disconnectTimeoutMillis;
    }

    public final void setDisconnectTimeoutMillis(long j) {
        this.disconnectTimeoutMillis = j;
    }

    public final boolean getGracefulDisconnect() {
        return this.gracefulDisconnect;
    }

    public final void setGracefulDisconnect(boolean z) {
        this.gracefulDisconnect = z;
    }

    public final KrossbowInstrumentation getInstrumentation() {
        return this.instrumentation;
    }

    public final void setInstrumentation(KrossbowInstrumentation krossbowInstrumentation) {
        this.instrumentation = krossbowInstrumentation;
    }
}
