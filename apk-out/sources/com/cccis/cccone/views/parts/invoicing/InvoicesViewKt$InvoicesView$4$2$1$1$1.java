package com.cccis.cccone.views.parts.invoicing;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicesView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$4$2$1$1$1", f = "InvoicesView.kt", i = {1, 1, 2}, l = {101, 117, 121}, m = "invokeSuspend", n = {"it", "$i$a$-let-InvoicesViewKt$InvoicesView$4$2$1$1$1$3", "ex"}, nl = {116, 118, 123}, s = {"L$1", "I$0", "L$0"}, v = 2)
final class InvoicesViewKt$InvoicesView$4$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<String> $capturedInvoiceGUID;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ InvoiceSearchResultViewModel $item;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ State<InvoicesModel> $model;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ PhotoPicker $photoPicker;
    final /* synthetic */ InvoicesViewModel $viewModel;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoicesViewKt$InvoicesView$4$2$1$1$1(InvoicesViewModel invoicesViewModel, InvoiceSearchResultViewModel invoiceSearchResultViewModel, State<InvoicesModel> state, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, CoroutineScope coroutineScope, PhotoPicker photoPicker, MutableState<String> mutableState, NavHostController navHostController, Continuation<? super InvoicesViewKt$InvoicesView$4$2$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoicesViewModel;
        this.$item = invoiceSearchResultViewModel;
        this.$model = state;
        this.$loadingView = loadingViewController;
        this.$appDialog = applicationDialog;
        this.$coroutineScope = coroutineScope;
        this.$photoPicker = photoPicker;
        this.$capturedInvoiceGUID = mutableState;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicesViewKt$InvoicesView$4$2$1$1$1(this.$viewModel, this.$item, this.$model, this.$loadingView, this.$appDialog, this.$coroutineScope, this.$photoPicker, this.$capturedInvoiceGUID, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicesViewKt$InvoicesView$4$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
    
        if (r12.$loadingView.hideAsync(r12) == r1) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L36
            if (r0 == r5) goto L2f
            if (r0 == r4) goto L23
            if (r0 != r3) goto L1b
            java.lang.Object r0 = r12.L$0
            java.lang.Exception r0 = (java.lang.Exception) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto La6
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L23:
            java.lang.Object r0 = r12.L$1
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel r0 = (com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel) r0
            java.lang.Object r4 = r12.L$0
            androidx.navigation.NavHostController r4 = (androidx.navigation.NavHostController) r4
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L33
            goto L80
        L2f:
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> L33
            goto L5d
        L33:
            r0 = move-exception
            r13 = r0
            goto L94
        L36:
            kotlin.ResultKt.throwOnFailure(r13)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel r13 = r12.$viewModel     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel r0 = r12.$item     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r6 = r12.$loadingView     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$4$2$1$1$1$$ExternalSyntheticLambda0 r7 = new com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$4$2$1$1$1$$ExternalSyntheticLambda0     // Catch: java.lang.Exception -> L33
            r7.<init>()     // Catch: java.lang.Exception -> L33
            kotlinx.coroutines.CoroutineScope r6 = r12.$coroutineScope     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.app.photoCapture.PhotoPicker r8 = r12.$photoPicker     // Catch: java.lang.Exception -> L33
            androidx.compose.runtime.MutableState<java.lang.String> r9 = r12.$capturedInvoiceGUID     // Catch: java.lang.Exception -> L33
            androidx.navigation.NavHostController r10 = r12.$navController     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$4$2$1$1$1$$ExternalSyntheticLambda1 r11 = new com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$4$2$1$1$1$$ExternalSyntheticLambda1     // Catch: java.lang.Exception -> L33
            r11.<init>()     // Catch: java.lang.Exception -> L33
            r6 = r12
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L33
            r12.label = r5     // Catch: java.lang.Exception -> L33
            java.lang.Object r13 = r13.onInvoiceSelected(r0, r7, r11, r6)     // Catch: java.lang.Exception -> L33
            if (r13 != r1) goto L5d
            goto La5
        L5d:
            androidx.compose.runtime.State<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesModel> r13 = r12.$model     // Catch: java.lang.Exception -> L33
            java.lang.Object r13 = r13.getValue()     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesModel r13 = (com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesModel) r13     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel r0 = r13.getSelectedInvoiceDetail()     // Catch: java.lang.Exception -> L33
            if (r0 == 0) goto Lc4
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r13 = r12.$loadingView     // Catch: java.lang.Exception -> L33
            androidx.navigation.NavHostController r5 = r12.$navController     // Catch: java.lang.Exception -> L33
            r12.L$0 = r5     // Catch: java.lang.Exception -> L33
            r12.L$1 = r0     // Catch: java.lang.Exception -> L33
            r6 = 0
            r12.I$0 = r6     // Catch: java.lang.Exception -> L33
            r12.label = r4     // Catch: java.lang.Exception -> L33
            java.lang.Object r13 = r13.hideAsync(r12)     // Catch: java.lang.Exception -> L33
            if (r13 != r1) goto L7f
            goto La5
        L7f:
            r4 = r5
        L80:
            r5 = r4
            androidx.navigation.NavController r5 = (androidx.navigation.NavController) r5     // Catch: java.lang.Exception -> L33
            com.cccis.cccone.views.parts.invoicing.NavigationRoutes$InvoiceDetail r6 = new com.cccis.cccone.views.parts.invoicing.NavigationRoutes$InvoiceDetail     // Catch: java.lang.Exception -> L33
            java.lang.String r13 = r0.toJson()     // Catch: java.lang.Exception -> L33
            r6.<init>(r13)     // Catch: java.lang.Exception -> L33
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            androidx.navigation.NavController.navigate$default(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L33
            goto Lc4
        L94:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r13 = r12.$loadingView
            r4 = r12
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r12.L$0 = r0
            r12.L$1 = r2
            r12.label = r3
            java.lang.Object r13 = r13.hideAsync(r4)
            if (r13 != r1) goto La6
        La5:
            return r1
        La6:
            boolean r13 = r0 instanceof com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException
            if (r13 == 0) goto Lad
            r2 = r0
            com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException r2 = (com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException) r2
        Lad:
            if (r2 == 0) goto Lb5
            java.lang.String r13 = r2.getMessage()
            if (r13 != 0) goto Lb7
        Lb5:
            java.lang.String r13 = "Failed to get invoice detail"
        Lb7:
            com.cccis.framework.ui.android.ApplicationDialog r12 = r12.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r1 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Throwable r0 = r1.createError(r0)
            r12.displayError(r0, r13)
        Lc4:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$InvoicesView$4$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(CoroutineScope coroutineScope, PhotoPicker photoPicker, MutableState mutableState, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicesViewKt$InvoicesView$4$2$1$1$1$2$1(photoPicker, mutableState, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }
}
