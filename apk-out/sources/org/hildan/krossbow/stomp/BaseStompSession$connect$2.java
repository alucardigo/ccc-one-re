package org.hildan.krossbow.stomp;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.hildan.krossbow.stomp.frame.StompFrame;
import org.hildan.krossbow.stomp.headers.StompConnectHeaders;

/* JADX INFO: compiled from: BaseStompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Connected;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$connect$2", f = "BaseStompSession.kt", i = {0, 0, 0, 1, 1, 1}, l = {31, 32}, m = "invokeSuspend", n = {"$this$coroutineScope", "futureConnectedFrame", "connectFrame", "$this$coroutineScope", "futureConnectedFrame", "connectFrame"}, nl = {32, -1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
final class BaseStompSession$connect$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompFrame.Connected>, Object> {
    final /* synthetic */ StompConnectHeaders $headers;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BaseStompSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseStompSession$connect$2(BaseStompSession baseStompSession, StompConnectHeaders stompConnectHeaders, Continuation<? super BaseStompSession$connect$2> continuation) {
        super(2, continuation);
        this.this$0 = baseStompSession;
        this.$headers = stompConnectHeaders;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseStompSession$connect$2 baseStompSession$connect$2 = new BaseStompSession$connect$2(this.this$0, this.$headers, continuation);
        baseStompSession$connect$2.L$0 = obj;
        return baseStompSession$connect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompFrame.Connected> continuation) {
        return ((BaseStompSession$connect$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        StompFrame.Connect connect;
        StompFrame stompFrame;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new BaseStompSession$connect$2$futureConnectedFrame$1(this.this$0, null), 1, null);
            if (this.this$0.config.getConnectWithStompCommand()) {
                connect = new StompFrame.Stomp(this.$headers);
            } else {
                connect = new StompFrame.Connect(this.$headers);
            }
            stompFrame = connect;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = deferredAsync$default;
            this.L$2 = SpillingKt.nullOutSpilledVariable(stompFrame);
            this.label = 1;
            if (this.this$0.stompSocket.sendStompFrame(stompFrame, this) != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        stompFrame = (StompFrame) this.L$2;
        deferredAsync$default = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$2 = SpillingKt.nullOutSpilledVariable(stompFrame);
        this.label = 2;
        Object objAwait = deferredAsync$default.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
