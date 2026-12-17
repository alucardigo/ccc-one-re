package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import androidx.compose.runtime.State;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoicePreviewView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1", f = "InvoicePreviewView.kt", i = {}, l = {Token.LETEXPR, Token.TEMPLATE_CHARS}, m = "invokeSuspend", n = {}, nl = {Token.TEMPLATE_CHARS, Token.TAGGED_TEMPLATE_LITERAL}, s = {}, v = 2)
final class InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ Function1<Long, Unit> $onInvoiceUploaded;
    final /* synthetic */ State<List<InvoicePageViewModel>> $pages;
    final /* synthetic */ IAndroidPendoService $pendoService;
    final /* synthetic */ PhotoPicker $photoPicker;
    final /* synthetic */ InvoicePreviewViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1(InvoicePreviewViewModel invoicePreviewViewModel, LoadingViewController loadingViewController, State<? extends List<InvoicePageViewModel>> state, NavHostController navHostController, ApplicationDialog applicationDialog, Function1<? super Long, Unit> function1, PhotoPicker photoPicker, IAndroidPendoService iAndroidPendoService, Continuation<? super InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = invoicePreviewViewModel;
        this.$loadingView = loadingViewController;
        this.$pages = state;
        this.$navController = navHostController;
        this.$appDialog = applicationDialog;
        this.$onInvoiceUploaded = function1;
        this.$photoPicker = photoPicker;
        this.$pendoService = iAndroidPendoService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1(this.$viewModel, this.$loadingView, this.$pages, this.$navController, this.$appDialog, this.$onInvoiceUploaded, this.$photoPicker, this.$pendoService, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt.showInvoiceScanner(r16.$photoPicker, r16.$pendoService, r16.$navController, r16) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L22
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r17)
            goto L61
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            kotlin.ResultKt.throwOnFailure(r17)
            r2 = r17
            goto L47
        L22:
            kotlin.ResultKt.throwOnFailure(r17)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel r2 = r0.$viewModel
            r2.onNextInvoicePressed()
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r5 = r0.$loadingView
            androidx.compose.runtime.State<java.util.List<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel>> r6 = r0.$pages
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel r7 = r0.$viewModel
            androidx.navigation.NavHostController r8 = r0.$navController
            com.cccis.framework.ui.android.ApplicationDialog r10 = r0.$appDialog
            kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> r11 = r0.$onInvoiceUploaded
            r13 = r0
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r0.label = r4
            r9 = 0
            r12 = 0
            r14 = 128(0x80, float:1.8E-43)
            r15 = 0
            java.lang.Object r2 = com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt.uploadInvoice$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            if (r2 != r1) goto L47
            goto L60
        L47:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L61
            com.cccis.cccone.app.photoCapture.PhotoPicker r2 = r0.$photoPicker
            com.cccis.cccone.app.pendo.IAndroidPendoService r4 = r0.$pendoService
            androidx.navigation.NavHostController r5 = r0.$navController
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r0.label = r3
            java.lang.Object r0 = com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt.showInvoiceScanner(r2, r4, r5, r6)
            if (r0 != r1) goto L61
        L60:
            return r1
        L61:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
