package org.hildan.krossbow.stomp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import org.hildan.krossbow.stomp.frame.FrameBody;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;

/* JADX INFO: compiled from: StompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0004\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H¦@¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H¦@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0019\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lorg/hildan/krossbow/stomp/StompSession;", "", "send", "Lorg/hildan/krossbow/stomp/StompReceipt;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HeaderNames.ACK, "", "ackId", "", "transactionId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nack", "begin", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commit", "abort", "disconnect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StompSession {
    Object abort(String str, Continuation<? super Unit> continuation);

    Object ack(String str, String str2, Continuation<? super Unit> continuation);

    Object begin(String str, Continuation<? super Unit> continuation);

    Object commit(String str, Continuation<? super Unit> continuation);

    Object disconnect(Continuation<? super Unit> continuation);

    Object nack(String str, String str2, Continuation<? super Unit> continuation);

    Object send(StompSendHeaders stompSendHeaders, FrameBody frameBody, Continuation<? super StompReceipt> continuation);

    Object subscribe(StompSubscribeHeaders stompSubscribeHeaders, Continuation<? super Flow<StompFrame.Message>> continuation);

    /* JADX INFO: compiled from: StompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object ack$default(StompSession stompSession, String str, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ack");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return stompSession.ack(str, str2, continuation);
    }

    static /* synthetic */ Object nack$default(StompSession stompSession, String str, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nack");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return stompSession.nack(str, str2, continuation);
    }
}
