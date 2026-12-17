package com.cccis.cccone.views.workFile.areas.tlValuation.detail;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.framework.ui.android.ApplicationDialog;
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

/* JADX INFO: compiled from: TLValuationDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1", f = "TLValuationDetailView.kt", i = {0}, l = {Token.TEMPLATE_LITERAL_SUBST}, m = "invokeSuspend", n = {"ex"}, nl = {177}, s = {"L$0"}, v = 2)
final class TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationDetailViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1(TLValuationDetailViewModel tLValuationDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Continuation<? super TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationDetailViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1(this.$viewModel, this.$isNavigating, this.$navController, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                this.$viewModel.onResetAndDismiss();
                ComposeNavigationUtilsKt.dismiss(this.$isNavigating, this.$navController);
            } catch (Exception e) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 1;
                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(this.$appDialog, KMPErrorFactory.INSTANCE.createError(e), "Failed to dismiss detail view", null, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
