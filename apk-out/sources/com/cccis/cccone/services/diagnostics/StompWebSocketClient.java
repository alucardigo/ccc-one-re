package com.cccis.cccone.services.diagnostics;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import org.hildan.krossbow.stomp.StompClient;
import org.hildan.krossbow.stomp.StompSession;
import org.hildan.krossbow.stomp.StompSessionKt;
import org.hildan.krossbow.stomp.config.HeartBeat;
import org.hildan.krossbow.stomp.config.StompConfig;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.AckMode;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;
import org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation;
import org.hildan.krossbow.websocket.WebSocketFrame;
import org.hildan.krossbow.websocket.okhttp.OkHttpWebSocketClient;

/* JADX INFO: compiled from: StompWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010\u001cJ$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/cccis/cccone/services/diagnostics/StompWebSocketClient;", "Lcom/cccis/cccone/services/diagnostics/IStompClient;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "delegate", "Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;", "getDelegate", "()Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;", "setDelegate", "(Lcom/cccis/cccone/services/diagnostics/IStompClientDelegate;)V", "job", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "stompSession", "Lorg/hildan/krossbow/stomp/StompSession;", "connectAsync", "", ImagesContract.URL, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnectAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessage", "destination", "message", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeTopic", "Lkotlinx/coroutines/flow/Flow;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "ackMode", "Lorg/hildan/krossbow/stomp/headers/AckMode;", "(Ljava/lang/String;Lorg/hildan/krossbow/stomp/headers/AckMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HeaderNames.ACK, "ackId", "StompClientListener", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompWebSocketClient implements IStompClient, CoroutineScope {
    public static final int $stable = 8;
    private IStompClientDelegate delegate;
    private final CoroutineContext job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault());
    private StompSession stompSession;

    /* JADX INFO: renamed from: com.cccis.cccone.services.diagnostics.StompWebSocketClient$connectAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: StompWebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.diagnostics.StompWebSocketClient", f = "StompWebSocketClient.kt", i = {0, 0}, l = {68}, m = "connectAsync", n = {ImagesContract.URL, "client"}, nl = {69}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompWebSocketClient.this.connectAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.diagnostics.StompWebSocketClient$disconnectAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StompWebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.diagnostics.StompWebSocketClient", f = "StompWebSocketClient.kt", i = {}, l = {72}, m = "disconnectAsync", n = {}, nl = {73}, s = {}, v = 2)
    static final class C09701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09701(Continuation<? super C09701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StompWebSocketClient.this.disconnectAsync(this);
        }
    }

    /* JADX INFO: compiled from: StompWebSocketClient.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/services/diagnostics/StompWebSocketClient$StompClientListener;", "Lorg/hildan/krossbow/stomp/instrumentation/KrossbowInstrumentation;", "<init>", "(Lcom/cccis/cccone/services/diagnostics/StompWebSocketClient;)V", "onStompFrameSent", "", TypedValues.AttributesType.S_FRAME, "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "(Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFrameDecoded", "originalFrame", "Lorg/hildan/krossbow/websocket/WebSocketFrame;", "decodedFrame", "(Lorg/hildan/krossbow/websocket/WebSocketFrame;Lorg/hildan/krossbow/stomp/frame/StompFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWebSocketClientError", "exception", "", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class StompClientListener implements KrossbowInstrumentation {
        public StompClientListener() {
        }

        @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
        public /* bridge */ Object onWebSocketClosed(Throwable th, Continuation<? super Unit> continuation) {
            return super.onWebSocketClosed(th, continuation);
        }

        @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
        public /* bridge */ Object onWebSocketFrameReceived(WebSocketFrame webSocketFrame, Continuation<? super Unit> continuation) {
            return super.onWebSocketFrameReceived(webSocketFrame, continuation);
        }

        @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
        public /* bridge */ KrossbowInstrumentation plus(KrossbowInstrumentation krossbowInstrumentation) {
            return super.plus(krossbowInstrumentation);
        }

        @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
        public Object onStompFrameSent(StompFrame stompFrame, Continuation<? super Unit> continuation) {
            IStompClientDelegate delegate = StompWebSocketClient.this.getDelegate();
            if (delegate != null) {
                delegate.onStompFrameSent(stompFrame);
            }
            return Unit.INSTANCE;
        }

        @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
        public Object onFrameDecoded(WebSocketFrame webSocketFrame, StompFrame stompFrame, Continuation<? super Unit> continuation) {
            IStompClientDelegate delegate = StompWebSocketClient.this.getDelegate();
            if (delegate != null) {
                delegate.onStompFrameReceived(stompFrame);
            }
            return Unit.INSTANCE;
        }

        @Override // org.hildan.krossbow.stomp.instrumentation.KrossbowInstrumentation
        public Object onWebSocketClientError(Throwable th, Continuation<? super Unit> continuation) {
            IStompClientDelegate delegate = StompWebSocketClient.this.getDelegate();
            if (delegate != null) {
                delegate.onWebSocketClientError(th);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public IStompClientDelegate getDelegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public void setDelegate(IStompClientDelegate iStompClientDelegate) {
        this.delegate = iStompClientDelegate;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public CoroutineContext getJob() {
        return this.job;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public Object connectAsync(String str, Continuation<? super Unit> continuation) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objConnect$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objConnect$default);
            StompClient stompClient = new StompClient(new OkHttpWebSocketClient(null, 1, null), (Function1<? super StompConfig, Unit>) new Function1() { // from class: com.cccis.cccone.services.diagnostics.StompWebSocketClient$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StompWebSocketClient.connectAsync$lambda$0(this.f$0, (StompConfig) obj);
                }
            });
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(stompClient);
            anonymousClass2.L$2 = this;
            anonymousClass2.label = 1;
            objConnect$default = StompClient.connect$default(stompClient, str, null, null, null, null, anonymousClass2, 30, null);
            if (objConnect$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (StompWebSocketClient) anonymousClass2.L$2;
            ResultKt.throwOnFailure(objConnect$default);
        }
        this.stompSession = (StompSession) objConnect$default;
        return Unit.INSTANCE;
    }

    static final Unit connectAsync$lambda$0(StompWebSocketClient stompWebSocketClient, StompConfig StompClient) {
        Intrinsics.checkNotNullParameter(StompClient, "$this$StompClient");
        StompClient.setInstrumentation(stompWebSocketClient.new StompClientListener());
        StompClient.setAutoReceipt(false);
        StompClient.setGracefulDisconnect(true);
        StompClient.setConnectionTimeoutMillis(60000L);
        StompClient.setDisconnectTimeoutMillis(100L);
        StompClient.setHeartBeat(new HeartBeat(300000, AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public Object disconnectAsync(Continuation<? super Unit> continuation) {
        C09701 c09701;
        if (continuation instanceof C09701) {
            c09701 = (C09701) continuation;
            if ((c09701.label & Integer.MIN_VALUE) != 0) {
                c09701.label -= Integer.MIN_VALUE;
            } else {
                c09701 = new C09701(continuation);
            }
        } else {
            c09701 = new C09701(continuation);
        }
        Object obj = c09701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09701.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StompSession stompSession = this.stompSession;
            if (stompSession != null) {
                c09701.label = 1;
                if (stompSession.disconnect(c09701) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.stompSession = null;
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public Object sendMessage(String str, String str2, Continuation<? super Unit> continuation) {
        StompSession stompSession = this.stompSession;
        if (stompSession == null) {
            return Unit.INSTANCE;
        }
        Object objSendText = StompSessionKt.sendText(stompSession, str, str2, continuation);
        return objSendText == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendText : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public Object subscribeTopic(String str, AckMode ackMode, Continuation<? super Flow<StompFrame.Message>> continuation) {
        StompSession stompSession = this.stompSession;
        Intrinsics.checkNotNull(stompSession);
        return stompSession.subscribe(new StompSubscribeHeaders(str, null, ackMode, null, null, 26, null), continuation);
    }

    @Override // com.cccis.cccone.services.diagnostics.IStompClient
    public Object ack(String str, Continuation<? super Unit> continuation) {
        StompSession stompSession = this.stompSession;
        if (stompSession == null) {
            return Unit.INSTANCE;
        }
        Object objAck$default = StompSession.ack$default(stompSession, str, null, continuation, 2, null);
        return objAck$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAck$default : Unit.INSTANCE;
    }
}
