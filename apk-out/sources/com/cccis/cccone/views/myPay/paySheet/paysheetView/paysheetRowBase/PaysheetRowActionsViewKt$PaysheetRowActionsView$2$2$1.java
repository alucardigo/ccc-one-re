package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import com.cccis.cccone.views.myPay.paySheet.PaysheetContext;
import com.cccis.cccone.views.myPay.paySheet.assignments.PaysheetAssignmentViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.flatRate.PaysheetFlatRateRowViewModel;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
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
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1", f = "PaysheetRowActionsView.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, nl = {144}, s = {}, v = 2)
final class PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ PaysheetRowViewModelBase $model;
    final /* synthetic */ PaysheetContext $paysheetContext;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1(PaysheetContext paysheetContext, PaysheetRowViewModelBase paysheetRowViewModelBase, Continuation<? super PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1> continuation) {
        super(1, continuation);
        this.$paysheetContext = paysheetContext;
        this.$model = paysheetRowViewModelBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1(this.$paysheetContext, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PaysheetRowActionsViewKt$PaysheetRowActionsView$2$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CCCBusinessLogicException {
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<PaysheetAssignmentViewModel, Unit> viewAssignment = this.$paysheetContext.getViewAssignment();
            this.L$0 = viewAssignment;
            this.label = 1;
            Object objOnViewAssignment = ((PaysheetFlatRateRowViewModel) this.$model).onViewAssignment(this);
            if (objOnViewAssignment == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objOnViewAssignment;
            function1 = viewAssignment;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        function1.invoke(obj);
        return Unit.INSTANCE;
    }
}
