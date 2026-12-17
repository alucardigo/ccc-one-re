package com.cccis.cccone.services.diagnostics;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import org.hildan.krossbow.stomp.frame.StompFrame;

/* JADX INFO: compiled from: StompWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;", "", "onStompFrameReceived", "", "stompFrame", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "onWebSocketClientError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onStompFrameSent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IStompClientDelegate {
    void onStompFrameReceived(StompFrame stompFrame);

    void onStompFrameSent(StompFrame stompFrame);

    void onWebSocketClientError(Throwable error);
}
