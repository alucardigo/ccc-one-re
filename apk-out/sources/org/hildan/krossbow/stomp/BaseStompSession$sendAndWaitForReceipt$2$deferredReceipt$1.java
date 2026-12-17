package org.hildan.krossbow.stomp;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.hildan.krossbow.stomp.frame.StompFrame;

/* JADX INFO: compiled from: BaseStompSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "org.hildan.krossbow.stomp.BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1", f = "BaseStompSession.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StompFrame.Receipt>, Object> {
    final /* synthetic */ String $receiptId;
    int label;
    final /* synthetic */ BaseStompSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1(BaseStompSession baseStompSession, String str, Continuation<? super BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1> continuation) {
        super(2, continuation);
        this.this$0 = baseStompSession;
        this.$receiptId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1(this.this$0, this.$receiptId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StompFrame.Receipt> continuation) {
        return ((BaseStompSession$sendAndWaitForReceipt$2$deferredReceipt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object objWaitForReceipt = this.this$0.waitForReceipt(this.$receiptId, this);
        return objWaitForReceipt == coroutine_suspended ? coroutine_suspended : objWaitForReceipt;
    }
}
