package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import androidx.compose.runtime.State;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel;
import com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationRefurbishmentsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1", f = "TLValuationRefurbishmentsView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<TLValuationRefurbishmentsModel> $model$delegate;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationRefurbishmentsViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1(TLValuationRefurbishmentsViewModel tLValuationRefurbishmentsViewModel, State<TLValuationRefurbishmentsModel> state, NavHostController navHostController, Continuation<? super TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationRefurbishmentsViewModel;
        this.$model$delegate = state;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1(this.$viewModel, this.$model$delegate, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRefurbishmentsViewKt$TLValuationRefurbishmentsView$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$viewModel.onAddRefurbishmentPressed();
        TLValuationRefurbishmentDetailModel selectedRefurbishment = TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView$lambda$0(this.$model$delegate).getSelectedRefurbishment();
        if (selectedRefurbishment != null) {
            NavController.navigate$default(this.$navController, new NavigationRoutes.RefurbishmentsDetailView(selectedRefurbishment.toJson()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
