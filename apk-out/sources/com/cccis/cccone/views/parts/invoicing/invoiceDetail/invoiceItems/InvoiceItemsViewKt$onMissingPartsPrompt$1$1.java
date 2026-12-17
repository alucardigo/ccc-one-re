package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.FinishInvoicePromptType;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoiceItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onMissingPartsPrompt$1$1", f = "InvoiceItemsView.kt", i = {1, 2}, l = {TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE, 627, 631}, m = "invokeSuspend", n = {"saved", "ex"}, nl = {626, 628, 632}, s = {"Z$0", "L$0"}, v = 2)
final class InvoiceItemsViewKt$onMissingPartsPrompt$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ InvoiceItemsViewModel $viewModel;
    Object L$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceItemsViewKt$onMissingPartsPrompt$1$1(InvoiceItemsViewModel invoiceItemsViewModel, LoadingViewController loadingViewController, NavHostController navHostController, ApplicationDialog applicationDialog, Context context, Continuation<? super InvoiceItemsViewKt$onMissingPartsPrompt$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoiceItemsViewModel;
        this.$loadingView = loadingViewController;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceItemsViewKt$onMissingPartsPrompt$1$1(this.$viewModel, this.$loadingView, this.$navController, this.$appDialog, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceItemsViewKt$onMissingPartsPrompt$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r11.$loadingView.hideAsync(r11) == r1) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L2c
            if (r0 == r4) goto L25
            if (r0 == r3) goto L21
            if (r0 != r2) goto L19
            java.lang.Object r0 = r11.L$0
            java.lang.Exception r0 = (java.lang.Exception) r0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L81
        L19:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L21:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L29
            goto L62
        L25:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L29
            goto L4a
        L29:
            r0 = move-exception
            r12 = r0
            goto L71
        L2c:
            kotlin.ResultKt.throwOnFailure(r12)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel r7 = r11.$viewModel     // Catch: java.lang.Exception -> L29
            android.content.Context r6 = r11.$context     // Catch: java.lang.Exception -> L29
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r8 = r11.$loadingView     // Catch: java.lang.Exception -> L29
            androidx.navigation.NavHostController r9 = r11.$navController     // Catch: java.lang.Exception -> L29
            com.cccis.framework.ui.android.ApplicationDialog r10 = r11.$appDialog     // Catch: java.lang.Exception -> L29
            com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onMissingPartsPrompt$1$1$$ExternalSyntheticLambda0 r5 = new com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onMissingPartsPrompt$1$1$$ExternalSyntheticLambda0     // Catch: java.lang.Exception -> L29
            r5.<init>()     // Catch: java.lang.Exception -> L29
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12     // Catch: java.lang.Exception -> L29
            r11.label = r4     // Catch: java.lang.Exception -> L29
            java.lang.Object r12 = r7.finishInvoiceScan(r4, r5, r12)     // Catch: java.lang.Exception -> L29
            if (r12 != r1) goto L4a
            goto L80
        L4a:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Exception -> L29
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Exception -> L29
            if (r12 == 0) goto L90
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r0 = r11.$loadingView     // Catch: java.lang.Exception -> L29
            r4 = r11
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L29
            r11.Z$0 = r12     // Catch: java.lang.Exception -> L29
            r11.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r12 = r0.hideAsync(r4)     // Catch: java.lang.Exception -> L29
            if (r12 != r1) goto L62
            goto L80
        L62:
            androidx.navigation.NavHostController r12 = r11.$navController     // Catch: java.lang.Exception -> L29
            r3 = r12
            androidx.navigation.NavController r3 = (androidx.navigation.NavController) r3     // Catch: java.lang.Exception -> L29
            com.cccis.cccone.views.parts.invoicing.NavigationRoutes$Invoices r4 = com.cccis.cccone.views.parts.invoicing.NavigationRoutes.Invoices.INSTANCE     // Catch: java.lang.Exception -> L29
            r7 = 4
            r8 = 0
            r5 = 0
            r6 = 0
            androidx.navigation.NavController.popBackStack$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L29
            goto L90
        L71:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r12 = r11.$loadingView
            r3 = r11
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r11.L$0 = r0
            r11.label = r2
            java.lang.Object r12 = r12.hideAsync(r3)
            if (r12 != r1) goto L81
        L80:
            return r1
        L81:
            com.cccis.framework.ui.android.ApplicationDialog r11 = r11.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r12 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Throwable r12 = r12.createError(r0)
            java.lang.String r0 = "Failed to save as draft"
            r11.displayError(r12, r0)
        L90:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onMissingPartsPrompt$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(Context context, InvoiceItemsViewModel invoiceItemsViewModel, LoadingViewController loadingViewController, NavHostController navHostController, ApplicationDialog applicationDialog, FinishInvoicePromptType finishInvoicePromptType) {
        if (finishInvoicePromptType instanceof FinishInvoicePromptType.FinishError) {
            FinishInvoicePromptType.FinishError finishError = (FinishInvoicePromptType.FinishError) finishInvoicePromptType;
            InvoiceItemsViewKt.onFinishErrorPrompt(context, finishError.getTitle(), finishError.getErrorMessage(), invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog, (768 & 128) != 0 ? false : finishError.getAllowEdit(), (768 & 256) != 0, (768 & 512) != 0 ? "CANCEL" : null);
        }
        return Unit.INSTANCE;
    }
}
