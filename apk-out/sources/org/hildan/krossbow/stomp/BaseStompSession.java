package org.hildan.krossbow.stomp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.hildan.krossbow.stomp.config.StompConfig;
import org.hildan.krossbow.stomp.frame.FrameBody;
import org.hildan.krossbow.stomp.frame.StompCommand;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.stomp.headers.StompAbortHeaders;
import org.hildan.krossbow.stomp.headers.StompAckHeaders;
import org.hildan.krossbow.stomp.headers.StompBeginHeaders;
import org.hildan.krossbow.stomp.headers.StompCommitHeaders;
import org.hildan.krossbow.stomp.headers.StompConnectHeaders;
import org.hildan.krossbow.stomp.headers.StompDisconnectHeaders;
import org.hildan.krossbow.stomp.headers.StompHeaders;
import org.hildan.krossbow.stomp.headers.StompNackHeaders;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;
import org.hildan.krossbow.stomp.headers.StompUnsubscribeHeaders;
import org.hildan.krossbow.utils.UtilsKt;

/* JADX INFO: compiled from: BaseStompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\tH\u0082H¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010#J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010\n\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010#J \u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0002\u00102J \u00103\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0002\u00102J\u0016\u00104\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010#J\u0016\u00105\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010#J\u0016\u00106\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010#J\u000e\u00107\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u000fJ\u000e\u00108\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010$\u001a\u00020%*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lorg/hildan/krossbow/stomp/BaseStompSession;", "Lorg/hildan/krossbow/stomp/StompSession;", "config", "Lorg/hildan/krossbow/stomp/config/StompConfig;", "stompSocket", "Lorg/hildan/krossbow/stomp/StompSocket;", "<init>", "(Lorg/hildan/krossbow/stomp/config/StompConfig;Lorg/hildan/krossbow/stomp/StompSocket;)V", "connect", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Connected;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "connect$FrameworkStompClient", "(Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForConnectedFrame", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "Lorg/hildan/krossbow/stomp/StompReceipt;", "Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareHeadersAndSendFrame", TypedValues.AttributesType.S_FRAME, "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "(Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maybeSetContentLength", "", "maybeSetAutoReceipt", "sendAndWaitForReceipt", "receiptId", "", "(Ljava/lang/String;Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForReceipt", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiptTimeout", "", "getReceiptTimeout", "(Lorg/hildan/krossbow/stomp/frame/StompFrame;)J", "subscribe", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsubscribe", "subscriptionId", HeaderNames.ACK, "ackId", "transactionId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nack", "begin", "commit", "abort", "disconnect", "sendDisconnectFrameAndWaitForReceipt", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BaseStompSession implements StompSession {
    private final StompConfig config;
    private final StompSocket stompSocket;

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$disconnect$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession", f = "BaseStompSession.kt", i = {}, l = {144, 146}, m = "disconnect", n = {}, nl = {146, 147}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseStompSession.this.disconnect(this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$prepareHeadersAndSendFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession", f = "BaseStompSession.kt", i = {0, 0, 1, 1}, l = {48, 51}, m = "prepareHeadersAndSendFrame", n = {TypedValues.AttributesType.S_FRAME, "receiptId", TypedValues.AttributesType.S_FRAME, "receiptId"}, nl = {49, 52}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C15861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15861(Continuation<? super C15861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseStompSession.this.prepareHeadersAndSendFrame(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$sendDisconnectFrameAndWaitForReceipt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession", f = "BaseStompSession.kt", i = {0, 0}, l = {153}, m = "sendDisconnectFrameAndWaitForReceipt", n = {"receiptId", "disconnectFrame"}, nl = {154}, s = {"L$0", "L$1"}, v = 2)
    static final class C15871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15871(Continuation<? super C15871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseStompSession.this.sendDisconnectFrameAndWaitForReceipt(this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$subscribe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession", f = "BaseStompSession.kt", i = {0, 0, 0, 0}, l = {97}, m = "subscribe", n = {"headers", "headersWithId", "id", "allFrames"}, nl = {99}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C15881 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15881(Continuation<? super C15881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseStompSession.this.subscribe(null, this);
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession", f = "BaseStompSession.kt", i = {0}, l = {79}, m = "waitForReceipt", n = {"receiptId"}, nl = {80}, s = {"L$0"}, v = 2)
    static final class C15891 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15891(Continuation<? super C15891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseStompSession.this.waitForReceipt(null, this);
        }
    }

    public BaseStompSession(StompConfig config, StompSocket stompSocket) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stompSocket, "stompSocket");
        this.config = config;
        this.stompSocket = stompSocket;
    }

    public final Object connect$FrameworkStompClient(StompConnectHeaders stompConnectHeaders, Continuation<? super StompFrame.Connected> continuation) {
        return CoroutineScopeKt.coroutineScope(new BaseStompSession$connect$2(this, stompConnectHeaders, null), continuation);
    }

    private final Object waitForConnectedFrame(Continuation<? super StompFrame.Connected> continuation) {
        StompFrame.Connected connected = (StompFrame.Connected) FlowKt.firstOrNull(new BaseStompSession$waitForConnectedFrame$$inlined$filterIsInstance$1(this.stompSocket.getStompFramesFlow()), continuation);
        if (connected != null) {
            return connected;
        }
        throw new IllegalStateException("Frames channel closed unexpectedly while expecting the CONNECTED frame".toString());
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object send(StompSendHeaders stompSendHeaders, FrameBody frameBody, Continuation<? super StompReceipt> continuation) {
        return prepareHeadersAndSendFrame(new StompFrame.Send(stompSendHeaders, frameBody), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepareHeadersAndSendFrame(StompFrame stompFrame, Continuation<? super StompReceipt> continuation) {
        C15861 c15861;
        String str;
        if (continuation instanceof C15861) {
            c15861 = (C15861) continuation;
            if ((c15861.label & Integer.MIN_VALUE) != 0) {
                c15861.label -= Integer.MIN_VALUE;
            } else {
                c15861 = new C15861(continuation);
            }
        } else {
            c15861 = new C15861(continuation);
        }
        Object obj = c15861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15861.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            maybeSetContentLength(stompFrame);
            maybeSetAutoReceipt(stompFrame);
            String receipt = stompFrame.getHeaders().getReceipt();
            if (receipt == null) {
                StompSocket stompSocket = this.stompSocket;
                c15861.L$0 = SpillingKt.nullOutSpilledVariable(stompFrame);
                c15861.L$1 = SpillingKt.nullOutSpilledVariable(receipt);
                c15861.label = 1;
                if (stompSocket.sendStompFrame(stompFrame, c15861) != coroutine_suspended) {
                    return null;
                }
            } else {
                c15861.L$0 = SpillingKt.nullOutSpilledVariable(stompFrame);
                c15861.L$1 = receipt;
                c15861.label = 2;
                if (sendAndWaitForReceipt(receipt, stompFrame, c15861) != coroutine_suspended) {
                    str = receipt;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return null;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) c15861.L$1;
        ResultKt.throwOnFailure(obj);
        return new StompReceipt(str);
    }

    private final void maybeSetContentLength(StompFrame frame) {
        byte[] bytes;
        if (this.config.getAutoContentLength() && frame.getHeaders().getContentLength() == null) {
            StompHeaders headers = frame.getHeaders();
            FrameBody body = frame.getBody();
            headers.setContentLength(Integer.valueOf((body == null || (bytes = body.getBytes()) == null) ? 0 : bytes.length));
        }
    }

    private final void maybeSetAutoReceipt(StompFrame frame) {
        if (this.config.getAutoReceipt() && frame.getHeaders().getReceipt() == null) {
            frame.getHeaders().setReceipt(UtilsKt.generateUuid());
        }
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2", f = "BaseStompSession.kt", i = {0, 0, 1, 1}, l = {72, 73}, m = "invokeSuspend", n = {"$this$coroutineScope", "deferredReceipt", "$this$coroutineScope", "deferredReceipt"}, nl = {73, 74}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompFrame.Receipt>, Object> {
        final /* synthetic */ StompFrame $frame;
        final /* synthetic */ String $receiptId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(StompFrame stompFrame, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$frame = stompFrame;
            this.$receiptId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BaseStompSession.this.new AnonymousClass2(this.$frame, this.$receiptId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompFrame.Receipt> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0084, code lost:
        
            if (r11 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws org.hildan.krossbow.stomp.LostReceiptException {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                r1 = r0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r7 = 0
                r8 = 2
                r9 = 1
                if (r2 == 0) goto L2c
                if (r2 == r9) goto L24
                if (r2 != r8) goto L1c
                java.lang.Object r0 = r10.L$1
                kotlinx.coroutines.Deferred r0 = (kotlinx.coroutines.Deferred) r0
                kotlin.ResultKt.throwOnFailure(r11)
                goto L87
            L1c:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L24:
                java.lang.Object r2 = r10.L$1
                kotlinx.coroutines.Deferred r2 = (kotlinx.coroutines.Deferred) r2
                kotlin.ResultKt.throwOnFailure(r11)
                goto L60
            L2c:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.CoroutineStart r3 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
                org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1 r11 = new org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1
                org.hildan.krossbow.stomp.BaseStompSession r2 = org.hildan.krossbow.stomp.BaseStompSession.this
                java.lang.String r4 = r10.$receiptId
                r11.<init>(r2, r4, r7)
                r4 = r11
                kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
                r5 = 1
                r6 = 0
                r2 = 0
                kotlinx.coroutines.Deferred r2 = kotlinx.coroutines.BuildersKt.async$default(r1, r2, r3, r4, r5, r6)
                org.hildan.krossbow.stomp.BaseStompSession r11 = org.hildan.krossbow.stomp.BaseStompSession.this
                org.hildan.krossbow.stomp.StompSocket r11 = org.hildan.krossbow.stomp.BaseStompSession.access$getStompSocket$p(r11)
                org.hildan.krossbow.stomp.frame.StompFrame r3 = r10.$frame
                r4 = r10
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r10.L$0 = r5
                r10.L$1 = r2
                r10.label = r9
                java.lang.Object r11 = r11.sendStompFrame(r3, r4)
                if (r11 != r0) goto L60
                goto L86
            L60:
                org.hildan.krossbow.stomp.BaseStompSession r11 = org.hildan.krossbow.stomp.BaseStompSession.this
                org.hildan.krossbow.stomp.frame.StompFrame r3 = r10.$frame
                long r3 = org.hildan.krossbow.stomp.BaseStompSession.access$getReceiptTimeout(r11, r3)
                org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$1 r11 = new org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$1
                r11.<init>(r2, r7)
                kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
                r5 = r10
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r10.L$0 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r10.L$1 = r1
                r10.label = r8
                java.lang.Object r11 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r3, r11, r5)
                if (r11 != r0) goto L87
            L86:
                return r0
            L87:
                org.hildan.krossbow.stomp.frame.StompFrame$Receipt r11 = (org.hildan.krossbow.stomp.frame.StompFrame.Receipt) r11
                if (r11 == 0) goto L8c
                return r11
            L8c:
                org.hildan.krossbow.stomp.LostReceiptException r11 = new org.hildan.krossbow.stomp.LostReceiptException
                java.lang.String r0 = r10.$receiptId
                org.hildan.krossbow.stomp.BaseStompSession r1 = org.hildan.krossbow.stomp.BaseStompSession.this
                org.hildan.krossbow.stomp.frame.StompFrame r2 = r10.$frame
                long r1 = org.hildan.krossbow.stomp.BaseStompSession.access$getReceiptTimeout(r1, r2)
                org.hildan.krossbow.stomp.frame.StompFrame r10 = r10.$frame
                r11.<init>(r0, r1, r10)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.stomp.BaseStompSession.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BaseStompSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$1", f = "BaseStompSession.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompFrame.Receipt>, Object> {
            final /* synthetic */ Deferred<StompFrame.Receipt> $deferredReceipt;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Deferred<StompFrame.Receipt> deferred, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$deferredReceipt = deferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$deferredReceipt, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompFrame.Receipt> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object objAwait = this.$deferredReceipt.await(this);
                return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendAndWaitForReceipt(String str, StompFrame stompFrame, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(stompFrame, str, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$2", f = "BaseStompSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C15902 extends SuspendLambda implements Function2<StompFrame.Receipt, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $receiptId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15902(String str, Continuation<? super C15902> continuation) {
            super(2, continuation);
            this.$receiptId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15902 c15902 = new C15902(this.$receiptId, continuation);
            c15902.L$0 = obj;
            return c15902;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(StompFrame.Receipt receipt, Continuation<? super Boolean> continuation) {
            return ((C15902) create(receipt, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StompFrame.Receipt receipt = (StompFrame.Receipt) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(Intrinsics.areEqual(receipt.getHeaders().getReceiptId(), this.$receiptId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object waitForReceipt(String str, Continuation<? super StompFrame.Receipt> continuation) {
        C15891 c15891;
        if (continuation instanceof C15891) {
            c15891 = (C15891) continuation;
            if ((c15891.label & Integer.MIN_VALUE) != 0) {
                c15891.label -= Integer.MIN_VALUE;
            } else {
                c15891 = new C15891(continuation);
            }
        } else {
            c15891 = new C15891(continuation);
        }
        Object objFirstOrNull = c15891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15891.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirstOrNull);
            final Flow<StompFrame> stompFramesFlow = this.stompSocket.getStompFramesFlow();
            Flow<Object> flow = new Flow<Object>() { // from class: org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$$inlined$filterIsInstance$1

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$$inlined$filterIsInstance$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$waitForReceipt$$inlined$filterIsInstance$1$2", f = "BaseStompSession.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {219}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = anonymousClass1.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            if (obj instanceof StompFrame.Receipt) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i2 = anonymousClass1.I$0;
                            Object obj3 = anonymousClass1.L$2;
                            Object obj4 = anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation2) {
                    Object objCollect = stompFramesFlow.collect(new AnonymousClass2(flowCollector), continuation2);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            C15902 c15902 = new C15902(str, null);
            c15891.L$0 = str;
            c15891.label = 1;
            objFirstOrNull = FlowKt.firstOrNull(flow, c15902, c15891);
            if (objFirstOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c15891.L$0;
            ResultKt.throwOnFailure(objFirstOrNull);
        }
        StompFrame.Receipt receipt = (StompFrame.Receipt) objFirstOrNull;
        if (receipt != null) {
            return receipt;
        }
        throw new IllegalStateException(("Frames channel closed unexpectedly while waiting for RECEIPT frame with id='" + str + "'").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getReceiptTimeout(StompFrame stompFrame) {
        StompCommand command = stompFrame.getCommand();
        StompCommand stompCommand = StompCommand.DISCONNECT;
        StompConfig stompConfig = this.config;
        if (command == stompCommand) {
            return stompConfig.getDisconnectTimeoutMillis();
        }
        return stompConfig.getReceiptTimeoutMillis();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.stomp.StompSession
    public Object subscribe(StompSubscribeHeaders stompSubscribeHeaders, Continuation<? super Flow<StompFrame.Message>> continuation) {
        C15881 c15881;
        final String str;
        final Flow<StompFrame> flow;
        if (continuation instanceof C15881) {
            c15881 = (C15881) continuation;
            if ((c15881.label & Integer.MIN_VALUE) != 0) {
                c15881.label -= Integer.MIN_VALUE;
            } else {
                c15881 = new C15881(continuation);
            }
        } else {
            c15881 = new C15881(continuation);
        }
        Object obj = c15881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15881.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StompSubscribeHeaders stompSubscribeHeadersWithId = BaseStompSessionKt.withId(stompSubscribeHeaders);
            String id = stompSubscribeHeadersWithId.getId();
            Flow<StompFrame> stompFramesFlow = this.stompSocket.getStompFramesFlow();
            StompFrame subscribe = new StompFrame.Subscribe(stompSubscribeHeadersWithId);
            c15881.L$0 = SpillingKt.nullOutSpilledVariable(stompSubscribeHeaders);
            c15881.L$1 = SpillingKt.nullOutSpilledVariable(stompSubscribeHeadersWithId);
            c15881.L$2 = id;
            c15881.L$3 = stompFramesFlow;
            c15881.label = 1;
            if (prepareHeadersAndSendFrame(subscribe, c15881) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = id;
            flow = stompFramesFlow;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flow = (Flow) c15881.L$3;
            str = (String) c15881.L$2;
            ResultKt.throwOnFailure(obj);
        }
        final Flow<Object> flow2 = new Flow<Object>() { // from class: org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filterIsInstance$1$2", f = "BaseStompSession.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {219}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (obj instanceof StompFrame.Message) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        return FlowKt.onCompletion(new Flow<StompFrame.Message>() { // from class: org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filter$1

            /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $id$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$subscribe$$inlined$filter$1$2", f = "BaseStompSession.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {219}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$id$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (Intrinsics.areEqual(((StompFrame.Message) obj).getHeaders().getSubscription(), this.$id$inlined)) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super StompFrame.Message> flowCollector, Continuation continuation2) {
                Object objCollect = flow2.collect(new AnonymousClass2(flowCollector, str), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass3(str, null));
    }

    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.BaseStompSession$subscribe$3, reason: invalid class name */
    /* JADX INFO: compiled from: BaseStompSession.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$subscribe$3", f = "BaseStompSession.kt", i = {0}, l = {108}, m = "invokeSuspend", n = {"it"}, nl = {113}, s = {"L$0"}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super StompFrame.Message>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$id = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super StompFrame.Message> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = BaseStompSession.this.new AnonymousClass3(this.$id, continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (BaseStompSession.this.unsubscribe(this.$id, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object unsubscribe(String str, Continuation<? super Unit> continuation) throws IOException {
        Object objSendStompFrame = this.stompSocket.sendStompFrame(new StompFrame.Unsubscribe(new StompUnsubscribeHeaders(str)), continuation);
        return objSendStompFrame == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendStompFrame : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object ack(String str, String str2, Continuation<? super Unit> continuation) throws IOException {
        Object objSendStompFrame = this.stompSocket.sendStompFrame(new StompFrame.Ack(new StompAckHeaders(str, str2)), continuation);
        return objSendStompFrame == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendStompFrame : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object nack(String str, String str2, Continuation<? super Unit> continuation) throws IOException {
        Object objSendStompFrame = this.stompSocket.sendStompFrame(new StompFrame.Nack(new StompNackHeaders(str, str2)), continuation);
        return objSendStompFrame == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendStompFrame : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object begin(String str, Continuation<? super Unit> continuation) throws IOException {
        Object objSendStompFrame = this.stompSocket.sendStompFrame(new StompFrame.Begin(new StompBeginHeaders(str)), continuation);
        return objSendStompFrame == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendStompFrame : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object commit(String str, Continuation<? super Unit> continuation) throws IOException {
        Object objSendStompFrame = this.stompSocket.sendStompFrame(new StompFrame.Commit(new StompCommitHeaders(str)), continuation);
        return objSendStompFrame == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendStompFrame : Unit.INSTANCE;
    }

    @Override // org.hildan.krossbow.stomp.StompSession
    public Object abort(String str, Continuation<? super Unit> continuation) throws IOException {
        Object objSendStompFrame = this.stompSocket.sendStompFrame(new StompFrame.Abort(new StompAbortHeaders(str)), continuation);
        return objSendStompFrame == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendStompFrame : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (org.hildan.krossbow.stomp.StompSocket.close$default(r5, null, r0, 1, null) == r1) goto L23;
     */
    @Override // org.hildan.krossbow.stomp.StompSession
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object disconnect(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof org.hildan.krossbow.stomp.BaseStompSession.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r6
            org.hildan.krossbow.stomp.BaseStompSession$disconnect$1 r0 = (org.hildan.krossbow.stomp.BaseStompSession.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            org.hildan.krossbow.stomp.BaseStompSession$disconnect$1 r0 = new org.hildan.krossbow.stomp.BaseStompSession$disconnect$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L59
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            org.hildan.krossbow.stomp.config.StompConfig r6 = r5.config
            boolean r6 = r6.getGracefulDisconnect()
            if (r6 == 0) goto L4d
            r0.label = r4
            java.lang.Object r6 = r5.sendDisconnectFrameAndWaitForReceipt(r0)
            if (r6 != r1) goto L4d
            goto L58
        L4d:
            org.hildan.krossbow.stomp.StompSocket r5 = r5.stompSocket
            r0.label = r3
            r6 = 0
            java.lang.Object r5 = org.hildan.krossbow.stomp.StompSocket.close$default(r5, r6, r0, r4, r6)
            if (r5 != r1) goto L59
        L58:
            return r1
        L59:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.hildan.krossbow.stomp.BaseStompSession.disconnect(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sendDisconnectFrameAndWaitForReceipt(Continuation<? super Unit> continuation) {
        C15871 c15871;
        if (continuation instanceof C15871) {
            c15871 = (C15871) continuation;
            if ((c15871.label & Integer.MIN_VALUE) != 0) {
                c15871.label -= Integer.MIN_VALUE;
            } else {
                c15871 = new C15871(continuation);
            }
        } else {
            c15871 = new C15871(continuation);
        }
        Object obj = c15871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15871.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strGenerateUuid = UtilsKt.generateUuid();
                StompFrame disconnect = new StompFrame.Disconnect(new StompDisconnectHeaders(strGenerateUuid));
                StompFrame stompFrame = disconnect;
                c15871.L$0 = SpillingKt.nullOutSpilledVariable(strGenerateUuid);
                c15871.L$1 = SpillingKt.nullOutSpilledVariable(disconnect);
                c15871.label = 1;
                if (sendAndWaitForReceipt(strGenerateUuid, stompFrame, c15871) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (LostReceiptException unused) {
        }
        return Unit.INSTANCE;
    }
}
