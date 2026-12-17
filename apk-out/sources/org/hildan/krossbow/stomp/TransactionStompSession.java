package org.hildan.krossbow.stomp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.hildan.krossbow.stomp.frame.FrameBody;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;

/* JADX INFO: compiled from: TransactionStompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0002\u0010\u0011J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0096A¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0096A¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0096A¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0017\u001a\u00020\u000fH\u0096A¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\t\u001a\u00020\u001cH\u0096A¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lorg/hildan/krossbow/stomp/TransactionStompSession;", "Lorg/hildan/krossbow/stomp/StompSession;", HeaderNames.SESSION, "transactionId", "", "<init>", "(Lorg/hildan/krossbow/stomp/StompSession;Ljava/lang/String;)V", "send", "Lorg/hildan/krossbow/stomp/StompReceipt;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HeaderNames.ACK, "", "ackId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nack", "abort", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", "commit", "disconnect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransactionStompSession implements StompSession {
    private final StompSession session;
    private final String transactionId;

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object abort(String str, Continuation<? super Unit> continuation) {
        return this.session.abort(str, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object begin(String str, Continuation<? super Unit> continuation) {
        return this.session.begin(str, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object commit(String str, Continuation<? super Unit> continuation) {
        return this.session.commit(str, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object disconnect(Continuation<? super Unit> continuation) {
        return this.session.disconnect(continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object subscribe(StompSubscribeHeaders stompSubscribeHeaders, Continuation<? super Flow<StompFrame.Message>> continuation) {
        return this.session.subscribe(stompSubscribeHeaders, continuation);
    }

    public TransactionStompSession(StompSession session, String transactionId) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        this.session = session;
        this.transactionId = transactionId;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object send(StompSendHeaders stompSendHeaders, FrameBody frameBody, Continuation<? super StompReceipt> continuation) {
        String transaction = stompSendHeaders.getTransaction();
        if (transaction == null) {
            transaction = this.transactionId;
        }
        stompSendHeaders.setTransaction(transaction);
        return this.session.send(stompSendHeaders, frameBody, continuation);
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object ack(String str, String str2, Continuation<? super Unit> continuation) {
        StompSession stompSession = this.session;
        if (str2 == null) {
            str2 = this.transactionId;
        }
        Object objAck = stompSession.ack(str, str2, continuation);
        return objAck == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAck : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object nack(String str, String str2, Continuation<? super Unit> continuation) {
        StompSession stompSession = this.session;
        if (str2 == null) {
            str2 = this.transactionId;
        }
        Object objNack = stompSession.nack(str, str2, continuation);
        return objNack == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNack : Unit.INSTANCE;
    }
}
