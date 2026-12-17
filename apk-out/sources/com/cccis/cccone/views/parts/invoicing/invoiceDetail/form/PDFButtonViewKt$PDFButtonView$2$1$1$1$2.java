package com.cccis.cccone.views.parts.invoicing.invoiceDetail.form;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PDFButtonView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.form.PDFButtonViewKt$PDFButtonView$2$1$1$1$2", f = "PDFButtonView.kt", i = {2}, l = {86, 88, 90}, m = "invokeSuspend", n = {"ex"}, nl = {87, 89, 91}, s = {"L$0"}, v = 2)
final class PDFButtonViewKt$PDFButtonView$2$1$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ Function1<Exception, Unit> $onError;
    final /* synthetic */ Function1<PDFDocumentModel, Unit> $onShowPDF;
    final /* synthetic */ MutableState<PDFDocumentModel> $pdfDocument$delegate;
    final /* synthetic */ PDFViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PDFButtonViewKt$PDFButtonView$2$1$1$1$2(PDFViewModel pDFViewModel, LoadingViewController loadingViewController, Function1<? super Exception, Unit> function1, MutableState<PDFDocumentModel> mutableState, Function1<? super PDFDocumentModel, Unit> function2, Continuation<? super PDFButtonViewKt$PDFButtonView$2$1$1$1$2> continuation) {
        super(2, continuation);
        this.$viewModel = pDFViewModel;
        this.$loadingView = loadingViewController;
        this.$onError = function1;
        this.$pdfDocument$delegate = mutableState;
        this.$onShowPDF = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PDFButtonViewKt$PDFButtonView$2$1$1$1$2(this.$viewModel, this.$loadingView, this.$onError, this.$pdfDocument$delegate, this.$onShowPDF, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PDFButtonViewKt$PDFButtonView$2$1$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r8.$loadingView.hideAsync(r8) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L30
            if (r1 == r5) goto L28
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1a
            java.lang.Object r0 = r8.L$0
            java.lang.Exception r0 = (java.lang.Exception) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L79
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L22:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L26
            goto L7e
        L26:
            r9 = move-exception
            goto L68
        L28:
            java.lang.Object r1 = r8.L$0
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L26
            goto L46
        L30:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.runtime.MutableState<com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel> r1 = r8.$pdfDocument$delegate     // Catch: java.lang.Exception -> L26
            com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel r9 = r8.$viewModel     // Catch: java.lang.Exception -> L26
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L26
            r8.L$0 = r1     // Catch: java.lang.Exception -> L26
            r8.label = r5     // Catch: java.lang.Exception -> L26
            r7 = 0
            java.lang.Object r9 = com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel.downloadPDF$default(r9, r7, r6, r5, r2)     // Catch: java.lang.Exception -> L26
            if (r9 != r0) goto L46
            goto L77
        L46:
            com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel r9 = (com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel) r9     // Catch: java.lang.Exception -> L26
            com.cccis.cccone.views.parts.invoicing.invoiceDetail.form.PDFButtonViewKt.access$PDFButtonView$lambda$2(r1, r9)     // Catch: java.lang.Exception -> L26
            androidx.compose.runtime.MutableState<com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel> r9 = r8.$pdfDocument$delegate     // Catch: java.lang.Exception -> L26
            com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel r9 = com.cccis.cccone.views.parts.invoicing.invoiceDetail.form.PDFButtonViewKt.access$PDFButtonView$lambda$1(r9)     // Catch: java.lang.Exception -> L26
            if (r9 == 0) goto L58
            kotlin.jvm.functions.Function1<com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel, kotlin.Unit> r1 = r8.$onShowPDF     // Catch: java.lang.Exception -> L26
            r1.invoke(r9)     // Catch: java.lang.Exception -> L26
        L58:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r9 = r8.$loadingView     // Catch: java.lang.Exception -> L26
            r1 = r8
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L26
            r8.L$0 = r2     // Catch: java.lang.Exception -> L26
            r8.label = r4     // Catch: java.lang.Exception -> L26
            java.lang.Object r8 = r9.hideAsync(r1)     // Catch: java.lang.Exception -> L26
            if (r8 != r0) goto L7e
            goto L77
        L68:
            com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r1 = r8.$loadingView
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.L$0 = r9
            r8.label = r3
            java.lang.Object r1 = r1.hideAsync(r2)
            if (r1 != r0) goto L78
        L77:
            return r0
        L78:
            r0 = r9
        L79:
            kotlin.jvm.functions.Function1<java.lang.Exception, kotlin.Unit> r8 = r8.$onError
            r8.invoke(r0)
        L7e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.invoiceDetail.form.PDFButtonViewKt$PDFButtonView$2$1$1$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
