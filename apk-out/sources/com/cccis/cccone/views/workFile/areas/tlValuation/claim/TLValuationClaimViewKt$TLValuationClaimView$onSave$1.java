package com.cccis.cccone.views.workFile.areas.tlValuation.claim;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationClaimView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$onSave$1", f = "TLValuationClaimView.kt", i = {2, 3, 4, 5}, l = {83, 84, 91, 98, 107, 108}, m = "invokeSuspend", n = {"<unused var>", "validationEx", "ex", "ex"}, nl = {84, 86, 92, 99, 108, 114}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 2)
final class TLValuationClaimViewKt$TLValuationClaimView$onSave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationClaimViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationClaimViewKt$TLValuationClaimView$onSave$1(LoadingViewController loadingViewController, TLValuationClaimViewModel tLValuationClaimViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog, Continuation<? super TLValuationClaimViewKt$TLValuationClaimView$onSave$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$viewModel = tLValuationClaimViewModel;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$context = context;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationClaimViewKt$TLValuationClaimView$onSave$1(this.$loadingView, this.$viewModel, this.$isNavigating, this.$navController, this.$context, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationClaimViewKt$TLValuationClaimView$onSave$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b0, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r9.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to save Insurance information", null, r9, 4, null) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        if (r9.$loadingView.hideAsync(r9) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010e, code lost:
    
        if (r9.$loadingView.hideAsync(r9) == r1) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$onSave$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(TLValuationClaimViewModel tLValuationClaimViewModel, MutableState mutableState, NavHostController navHostController) {
        tLValuationClaimViewModel.onResetAndDismiss();
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(TLValuationClaimViewModel tLValuationClaimViewModel, MutableState mutableState, NavHostController navHostController, LoadingViewController loadingViewController, Context context, ApplicationDialog applicationDialog) {
        TLValuationClaimViewKt.TLValuationClaimView$onSave(tLValuationClaimViewModel, mutableState, navHostController, loadingViewController, context, applicationDialog);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(TLValuationClaimViewModel tLValuationClaimViewModel, MutableState mutableState, NavHostController navHostController) {
        tLValuationClaimViewModel.onResetAndDismiss();
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }
}
