package com.cccis.cccone.services.diagnostics;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.AckMode;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: StompWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/diagnostics/IStompClient;", "", "delegate", "Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;", "getDelegate", "()Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;", "setDelegate", "(Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;)V", "connectAsync", "", ImagesContract.URL, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnectAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessage", "destination", "message", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeTopic", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "ackMode", "Lorg/hildan/krossbow/stomp/headers/AckMode;", "(Ljava/lang/String;Lorg/hildan/krossbow/stomp/headers/AckMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HeaderNames.ACK, "ackId", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IStompClient {
    Object ack(String str, Continuation<? super Unit> continuation);

    Object connectAsync(String str, Continuation<? super Unit> continuation);

    Object disconnectAsync(Continuation<? super Unit> continuation);

    IStompClientDelegate getDelegate();

    Object sendMessage(String str, String str2, Continuation<? super Unit> continuation);

    void setDelegate(IStompClientDelegate iStompClientDelegate);

    Object subscribeTopic(String str, AckMode ackMode, Continuation<? super Flow<StompFrame.Message>> continuation);

    /* JADX INFO: compiled from: StompWebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object sendMessage$default(IStompClient iStompClient, String str, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMessage");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return iStompClient.sendMessage(str, str2, continuation);
    }

    static /* synthetic */ Object subscribeTopic$default(IStompClient iStompClient, String str, AckMode ackMode, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeTopic");
        }
        if ((i & 2) != 0) {
            ackMode = AckMode.AUTO;
        }
        return iStompClient.subscribeTopic(str, ackMode, continuation);
    }
}
