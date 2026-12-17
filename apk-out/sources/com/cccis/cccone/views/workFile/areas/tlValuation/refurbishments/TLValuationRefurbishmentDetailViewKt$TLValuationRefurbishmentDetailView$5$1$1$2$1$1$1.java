package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1", f = "TLValuationRefurbishmentDetailView.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, nl = {302}, s = {}, v = 2)
final class TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationRefurbishmentDetailViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState<Boolean> mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog, Continuation<? super TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationRefurbishmentDetailViewModel;
        this.$loadingView = loadingViewController;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$context = context;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1(this.$viewModel, this.$loadingView, this.$isNavigating, this.$navController, this.$context, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$save(this.$viewModel, this.$loadingView, this.$isNavigating, this.$navController, this.$context, this.$appDialog, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
