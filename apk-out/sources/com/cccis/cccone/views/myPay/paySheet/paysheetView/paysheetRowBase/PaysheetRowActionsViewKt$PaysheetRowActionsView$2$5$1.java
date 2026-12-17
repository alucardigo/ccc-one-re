package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.views.myPay.paySheet.NavPaths;
import com.cccis.cccone.views.myPay.paySheet.PaysheetContext;
import com.cccis.cccone.views.myPay.paySheet.payHistory.PaysheetPayHistoryViewModel;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.requests.PayRequestRowViewModel;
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
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1", f = "PaysheetRowActionsView.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, nl = {192}, s = {}, v = 2)
final class PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ PaysheetRowViewModelBase $model;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ PaysheetContext $paysheetContext;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1(PaysheetRowViewModelBase paysheetRowViewModelBase, PaysheetContext paysheetContext, NavHostController navHostController, Continuation<? super PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1> continuation) {
        super(1, continuation);
        this.$model = paysheetRowViewModelBase;
        this.$paysheetContext = paysheetContext;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1(this.$model, this.$paysheetContext, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PaysheetRowActionsViewKt$PaysheetRowActionsView$2$5$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaysheetContext paysheetContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ((PayRequestRowViewModel) this.$model).trackOtherPayRequestHistoryEvent();
            PaysheetContext paysheetContext2 = this.$paysheetContext;
            this.L$0 = paysheetContext2;
            this.label = 1;
            Object objOnViewPayHistory = ((PayRequestRowViewModel) this.$model).onViewPayHistory(this);
            if (objOnViewPayHistory == coroutine_suspended) {
                return coroutine_suspended;
            }
            paysheetContext = paysheetContext2;
            obj = objOnViewPayHistory;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paysheetContext = (PaysheetContext) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        paysheetContext.setPayHistoryVM((PaysheetPayHistoryViewModel) obj);
        NavController.navigate$default((NavController) this.$navController, NavPaths.PayHistory, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }
}
