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
import org.hildan.krossbow.stomp.config.StompConfig;
import org.hildan.krossbow.stomp.headers.StompConnectHeaders;
import org.hildan.krossbow.websocket.WebSocketConnection;

/* JADX INFO: compiled from: StompClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/StompSession;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "org.hildan.krossbow.stomp.StompClientKt$stomp$session$1", f = "StompClient.kt", i = {0}, l = {112}, m = "invokeSuspend", n = {"connectHeaders"}, nl = {-1}, s = {"L$0"}, v = 2)
final class StompClientKt$stomp$session$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompSession>, Object> {
    final /* synthetic */ StompConfig $config;
    final /* synthetic */ Map<String, String> $customHeaders;
    final /* synthetic */ String $host;
    final /* synthetic */ String $login;
    final /* synthetic */ String $passcode;
    final /* synthetic */ WebSocketConnection $this_stomp;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StompClientKt$stomp$session$1(String str, String str2, String str3, StompConfig stompConfig, Map<String, String> map, WebSocketConnection webSocketConnection, Continuation<? super StompClientKt$stomp$session$1> continuation) {
        super(2, continuation);
        this.$host = str;
        this.$login = str2;
        this.$passcode = str3;
        this.$config = stompConfig;
        this.$customHeaders = map;
        this.$this_stomp = webSocketConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StompClientKt$stomp$session$1(this.$host, this.$login, this.$passcode, this.$config, this.$customHeaders, this.$this_stomp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompSession> continuation) {
        return ((StompClientKt$stomp$session$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        StompConnectHeaders stompConnectHeaders = new StompConnectHeaders(this.$host, null, this.$login, this.$passcode, this.$config.getHeartBeat(), this.$customHeaders, 2, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(stompConnectHeaders);
        this.label = 1;
        Object objStomp = StompClientKt.stomp(this.$this_stomp, this.$config, stompConnectHeaders, this);
        return objStomp == coroutine_suspended ? coroutine_suspended : objStomp;
    }
}
