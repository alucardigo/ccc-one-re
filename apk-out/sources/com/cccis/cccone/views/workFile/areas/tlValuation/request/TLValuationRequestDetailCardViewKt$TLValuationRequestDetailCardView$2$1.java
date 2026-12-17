package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import android.content.DialogInterface;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.RequiredFieldValidationError;
import com.cccis.framework.ui.android.ApplicationDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationRequestDetailCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1", f = "TLValuationRequestDetailCardView.kt", i = {1, 2}, l = {145, 160, Token.LETEXPR}, m = "invokeSuspend", n = {"ex", "ex"}, nl = {158, Token.LETEXPR, Token.DEBUGGER}, s = {"L$0", "L$0"}, v = 2)
final class TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ TLValuationRequestViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1(TLValuationRequestViewModel tLValuationRequestViewModel, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, NavHostController navHostController, Continuation<? super TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationRequestViewModel;
        this.$loadingView = loadingViewController;
        this.$appDialog = applicationDialog;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1(this.$viewModel, this.$loadingView, this.$appDialog, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r10 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to load vehicle conditions", null, r10, 4, null) == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L31
            if (r0 == r4) goto L2a
            if (r0 == r3) goto L22
            if (r0 != r2) goto L1a
            java.lang.Object r10 = r10.L$0
            java.lang.Exception r10 = (java.lang.Exception) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L93
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L22:
            java.lang.Object r0 = r10.L$0
            java.lang.Exception r0 = (java.lang.Exception) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L71
        L2a:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L2e
            goto L93
        L2e:
            r0 = move-exception
            r11 = r0
            goto L59
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel r11 = r10.$viewModel     // Catch: java.lang.Exception -> L2e
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r0 = r10.$loadingView     // Catch: java.lang.Exception -> L2e
            com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1$$ExternalSyntheticLambda0 r5 = new com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1$$ExternalSyntheticLambda0     // Catch: java.lang.Exception -> L2e
            r5.<init>()     // Catch: java.lang.Exception -> L2e
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r0 = r10.$loadingView     // Catch: java.lang.Exception -> L2e
            androidx.navigation.NavHostController r6 = r10.$navController     // Catch: java.lang.Exception -> L2e
            com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1$$ExternalSyntheticLambda1 r7 = new com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1$$ExternalSyntheticLambda1     // Catch: java.lang.Exception -> L2e
            r7.<init>()     // Catch: java.lang.Exception -> L2e
            com.cccis.framework.ui.android.ApplicationDialog r0 = r10.$appDialog     // Catch: java.lang.Exception -> L2e
            com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1$$ExternalSyntheticLambda2 r6 = new com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1$$ExternalSyntheticLambda2     // Catch: java.lang.Exception -> L2e
            r6.<init>()     // Catch: java.lang.Exception -> L2e
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L2e
            r10.label = r4     // Catch: java.lang.Exception -> L2e
            java.lang.Object r10 = r11.onVehicleConditionSelected(r5, r7, r6, r0)     // Catch: java.lang.Exception -> L2e
            if (r10 != r1) goto L93
            goto L92
        L59:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r11 = r10.$loadingView
            boolean r11 = r11.isShowing()
            if (r11 == 0) goto L71
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r11 = r10.$loadingView
            r4 = r10
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r10.L$0 = r0
            r10.label = r3
            java.lang.Object r11 = r11.hideAsync(r4)
            if (r11 != r1) goto L71
            goto L92
        L71:
            com.cccis.framework.ui.android.ApplicationDialog r3 = r10.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r11 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r4 = r0
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r4 = r11.createError(r4)
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r10.L$0 = r11
            r10.label = r2
            java.lang.String r5 = "Failed to load vehicle conditions"
            r6 = 0
            r8 = 4
            r9 = 0
            java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L93
        L92:
            return r1
        L93:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestDetailCardViewKt$TLValuationRequestDetailCardView$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(LoadingViewController loadingViewController, NavHostController navHostController) {
        LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        NavController.navigate$default(navHostController, NavigationRoutes.VehicleConditionView.INSTANCE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(ApplicationDialog applicationDialog, RequiredFieldValidationError requiredFieldValidationError) {
        applicationDialog.displayOkAlert(requiredFieldValidationError.getValidationMessage(), requiredFieldValidationError.getValidationTitle(), (DialogInterface.OnClickListener) null);
        return Unit.INSTANCE;
    }
}
