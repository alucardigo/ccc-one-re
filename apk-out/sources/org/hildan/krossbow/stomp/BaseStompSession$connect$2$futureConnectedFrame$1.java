package org.hildan.krossbow.stomp;

import external.sdk.pendo.io.mozilla.javascript.Token;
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
import kotlinx.coroutines.flow.FlowKt;
import org.hildan.krossbow.stomp.frame.StompFrame;

/* JADX INFO: compiled from: BaseStompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Connected;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$connect$2$futureConnectedFrame$1", f = "BaseStompSession.kt", i = {0, 0}, l = {Token.TEMPLATE_LITERAL_SUBST}, m = "invokeSuspend", n = {"this_$iv", "$i$f$waitForConnectedFrame"}, nl = {179}, s = {"L$0", "I$0"}, v = 2)
final class BaseStompSession$connect$2$futureConnectedFrame$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompFrame.Connected>, Object> {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ BaseStompSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseStompSession$connect$2$futureConnectedFrame$1(BaseStompSession baseStompSession, Continuation<? super BaseStompSession$connect$2$futureConnectedFrame$1> continuation) {
        super(2, continuation);
        this.this$0 = baseStompSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseStompSession$connect$2$futureConnectedFrame$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompFrame.Connected> continuation) {
        return ((BaseStompSession$connect$2$futureConnectedFrame$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BaseStompSession baseStompSession = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(baseStompSession);
            this.I$0 = 0;
            this.label = 1;
            obj = FlowKt.firstOrNull(new BaseStompSession$waitForConnectedFrame$$inlined$filterIsInstance$1(baseStompSession.stompSocket.getStompFramesFlow()), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StompFrame.Connected connected = (StompFrame.Connected) obj;
        if (connected != null) {
            return connected;
        }
        throw new IllegalStateException("Frames channel closed unexpectedly while expecting the CONNECTED frame".toString());
    }
}
