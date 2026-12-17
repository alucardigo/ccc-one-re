package org.hildan.krossbow.websocket.reconnection;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.websocket.WebSocketClient;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lorg/hildan/krossbow/websocket/reconnection/ReconnectingWebSocketClient;", "Lorg/hildan/krossbow/websocket/WebSocketClient;", "baseClient", "reconnectConfig", "Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;", "<init>", "(Lorg/hildan/krossbow/websocket/WebSocketClient;Lorg/hildan/krossbow/websocket/reconnection/ReconnectConfig;)V", "getBaseClient", "()Lorg/hildan/krossbow/websocket/WebSocketClient;", "connect", "Lorg/hildan/krossbow/websocket/WebSocketConnection;", ImagesContract.URL, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ReconnectingWebSocketClient implements WebSocketClient {
    private final WebSocketClient baseClient;
    private final ReconnectConfig reconnectConfig;

    /* JADX INFO: renamed from: org.hildan.krossbow.websocket.reconnection.ReconnectingWebSocketClient$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReconnectingWebSocketClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "org.hildan.krossbow.websocket.reconnection.ReconnectingWebSocketClient", f = "ReconnectingWebSocketClient.kt", i = {0}, l = {62}, m = "connect", n = {ImagesContract.URL}, nl = {63}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReconnectingWebSocketClient.this.connect(null, this);
        }
    }

    public ReconnectingWebSocketClient(WebSocketClient baseClient, ReconnectConfig reconnectConfig) {
        Intrinsics.checkNotNullParameter(baseClient, "baseClient");
        Intrinsics.checkNotNullParameter(reconnectConfig, "reconnectConfig");
        this.baseClient = baseClient;
        this.reconnectConfig = reconnectConfig;
    }

    public final WebSocketClient getBaseClient() {
        return this.baseClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // org.hildan.krossbow.websocket.WebSocketClient
    public Object connect(String str, Continuation<? super WebSocketConnection> continuation) {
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
        Object objConnect = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objConnect);
            WebSocketClient webSocketClient = this.baseClient;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objConnect = webSocketClient.connect(str, anonymousClass1);
            if (objConnect == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objConnect);
        }
        return new WebSocketConnectionProxy(this.baseClient, this.reconnectConfig, (WebSocketConnection) objConnect);
    }
}
