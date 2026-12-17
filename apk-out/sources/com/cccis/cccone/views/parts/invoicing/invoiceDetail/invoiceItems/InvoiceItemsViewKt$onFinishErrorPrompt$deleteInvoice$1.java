package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: InvoiceItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt", f = "InvoiceItemsView.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {561, 562, 565}, m = "onFinishErrorPrompt$deleteInvoice", n = {"$loadingView", "$viewModel", "$navController", "$appDialog", "$loadingView", "$viewModel", "$navController", "$appDialog", "$loadingView", "$viewModel", "$navController", "$appDialog", "ex"}, nl = {562, 563, 566}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
final class InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1(Continuation<? super InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return InvoiceItemsViewKt.onFinishErrorPrompt$deleteInvoice(null, null, null, null, this);
    }
}
