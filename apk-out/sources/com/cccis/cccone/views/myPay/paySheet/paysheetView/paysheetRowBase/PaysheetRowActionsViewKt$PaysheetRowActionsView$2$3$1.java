package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import com.cccis.cccone.views.myPay.paySheet.PaysheetContext;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PaysheetRowActionsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1", f = "PaysheetRowActionsView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ PaysheetRowViewModelBase $model;
    final /* synthetic */ PaysheetContext $paysheetContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1(PaysheetRowViewModelBase paysheetRowViewModelBase, PaysheetContext paysheetContext, Continuation<? super PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1> continuation) {
        super(1, continuation);
        this.$model = paysheetRowViewModelBase;
        this.$paysheetContext = paysheetContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1(this.$model, this.$paysheetContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PaysheetRowActionsViewKt$PaysheetRowActionsView$2$3$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((PaysheetFlatRateRowViewModel) this.$model).trackPayAdjustmentSelectedEvent();
        this.$paysheetContext.getViewPayChangeRequest().invoke(this.$model);
        return Unit.INSTANCE;
    }
}
