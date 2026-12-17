package org.hildan.krossbow.stomp;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.hildan.krossbow.stomp.headers.StompConnectHeaders;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: StompClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/StompSession;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "org.hildan.krossbow.stomp.StompClient$connect$session$1", f = "StompClient.kt", i = {1, 1}, l = {60, 68}, m = "invokeSuspend", n = {"wsSession", "connectHeaders"}, nl = {61, -1}, s = {"L$0", "L$1"}, v = 2)
final class StompClient$connect$session$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompSession>, Object> {
    final /* synthetic */ Map<String, String> $customStompConnectHeaders;
    final /* synthetic */ String $host;
    final /* synthetic */ String $login;
    final /* synthetic */ String $passcode;
    final /* synthetic */ String $url;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StompClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StompClient$connect$session$1(StompClient stompClient, String str, String str2, String str3, String str4, Map<String, String> map, Continuation<? super StompClient$connect$session$1> continuation) {
        super(2, continuation);
        this.this$0 = stompClient;
        this.$url = str;
        this.$host = str2;
        this.$login = str3;
        this.$passcode = str4;
        this.$customStompConnectHeaders = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StompClient$connect$session$1(this.this$0, this.$url, this.$host, this.$login, this.$passcode, this.$customStompConnectHeaders, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompSession> continuation) {
        return ((StompClient$connect$session$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws WebSocketConnectionException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.webSocketConnect(this.$url, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        WebSocketConnection webSocketConnection = (WebSocketConnection) obj;
        StompConnectHeaders stompConnectHeaders = new StompConnectHeaders(this.$host, null, this.$login, this.$passcode, this.this$0.config.getHeartBeat(), this.$customStompConnectHeaders, 2, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(webSocketConnection);
        this.L$1 = SpillingKt.nullOutSpilledVariable(stompConnectHeaders);
        this.label = 2;
        Object objStomp = StompClientKt.stomp(webSocketConnection, this.this$0.config, stompConnectHeaders, this);
        return objStomp == coroutine_suspended ? coroutine_suspended : objStomp;
    }
}
