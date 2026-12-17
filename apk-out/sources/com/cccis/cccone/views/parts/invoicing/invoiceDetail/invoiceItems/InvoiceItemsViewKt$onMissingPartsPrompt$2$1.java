package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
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
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onMissingPartsPrompt$2$1", f = "InvoiceItemsView.kt", i = {2}, l = {640, 641, 644}, m = "invokeSuspend", n = {"ex"}, nl = {641, 642, 645}, s = {"L$0"}, v = 2)
final class InvoiceItemsViewKt$onMissingPartsPrompt$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ LoadingViewController $savingDialog;
    final /* synthetic */ InvoiceItemsViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceItemsViewKt$onMissingPartsPrompt$2$1(InvoiceItemsViewModel invoiceItemsViewModel, LoadingViewController loadingViewController, NavHostController navHostController, ApplicationDialog applicationDialog, Continuation<? super InvoiceItemsViewKt$onMissingPartsPrompt$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoiceItemsViewModel;
        this.$savingDialog = loadingViewController;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceItemsViewKt$onMissingPartsPrompt$2$1(this.$viewModel, this.$savingDialog, this.$navController, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceItemsViewKt$onMissingPartsPrompt$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r9.$savingDialog.hideAsync(r9) == r1) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L2c
            if (r0 == r4) goto L25
            if (r0 == r3) goto L21
            if (r0 != r2) goto L19
            java.lang.Object r0 = r9.L$0
            java.lang.Exception r0 = (java.lang.Exception) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6a
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L21:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L29
            goto L4b
        L25:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L29
            goto L3d
        L29:
            r0 = move-exception
            r10 = r0
            goto L5a
        L2c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel r10 = r9.$viewModel     // Catch: java.lang.Exception -> L29
            r0 = r9
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L29
            r9.label = r4     // Catch: java.lang.Exception -> L29
            java.lang.Object r10 = r10.finishInvoiceLater(r0)     // Catch: java.lang.Exception -> L29
            if (r10 != r1) goto L3d
            goto L69
        L3d:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r10 = r9.$savingDialog     // Catch: java.lang.Exception -> L29
            r0 = r9
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L29
            r9.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r10 = r10.hideAsync(r0)     // Catch: java.lang.Exception -> L29
            if (r10 != r1) goto L4b
            goto L69
        L4b:
            androidx.navigation.NavHostController r10 = r9.$navController     // Catch: java.lang.Exception -> L29
            r3 = r10
            androidx.navigation.NavController r3 = (androidx.navigation.NavController) r3     // Catch: java.lang.Exception -> L29
            com.cccis.cccone.views.parts.invoicing.NavigationRoutes$Invoices r4 = com.cccis.cccone.views.parts.invoicing.NavigationRoutes.Invoices.INSTANCE     // Catch: java.lang.Exception -> L29
            r7 = 4
            r8 = 0
            r5 = 0
            r6 = 0
            androidx.navigation.NavController.popBackStack$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L29
            goto L79
        L5a:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r10 = r9.$savingDialog
            r3 = r9
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r9.L$0 = r0
            r9.label = r2
            java.lang.Object r10 = r10.hideAsync(r3)
            if (r10 != r1) goto L6a
        L69:
            return r1
        L6a:
            com.cccis.framework.ui.android.ApplicationDialog r9 = r9.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r10 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Throwable r10 = r10.createError(r0)
            java.lang.String r0 = "Failed to save invoice"
            r9.displayError(r10, r0)
        L79:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onMissingPartsPrompt$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
