package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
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
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1", f = "TLValuationRefurbishmentDetailView.kt", i = {2}, l = {309, 310, TypedValues.AttributesType.TYPE_PATH_ROTATE}, m = "invokeSuspend", n = {"ex"}, nl = {310, 312, TypedValues.AttributesType.TYPE_EASING}, s = {"L$0"}, v = 2)
final class TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationRefurbishmentDetailViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1(LoadingViewController loadingViewController, TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Continuation<? super TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$viewModel = tLValuationRefurbishmentDetailViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1(this.$loadingView, this.$viewModel, this.$isNavigating, this.$navController, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$loadingView.show();
                this.label = 1;
                if (this.$viewModel.onDeletePressed(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.$appDialog.displayError(KMPErrorFactory.INSTANCE.createError(exc), "Failed to delete refurbishment");
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ComposeNavigationUtilsKt.dismiss(this.$isNavigating, this.$navController);
            return Unit.INSTANCE;
            this.label = 2;
            if (this.$loadingView.hideAsync(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            ComposeNavigationUtilsKt.dismiss(this.$isNavigating, this.$navController);
        } catch (Exception e) {
            this.L$0 = e;
            this.label = 3;
            if (this.$loadingView.hideAsync(this) != coroutine_suspended) {
                exc = e;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
