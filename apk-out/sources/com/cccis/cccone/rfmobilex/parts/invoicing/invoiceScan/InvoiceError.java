package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoicePreviewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\tB#\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoiceError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "UploadInvoiceScanFailedError", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoiceError$UploadInvoiceScanFailedError;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InvoiceError extends CCCException {
    public /* synthetic */ InvoiceError(String str, Exception exc, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, exc);
    }

    /* JADX INFO: compiled from: InvoicePreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoiceError$UploadInvoiceScanFailedError;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoiceError;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UploadInvoiceScanFailedError extends InvoiceError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UploadInvoiceScanFailedError(String message, Exception exc) {
            super(message, exc, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ UploadInvoiceScanFailedError(String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "Failed to upload invoice scan processing record" : str, exc);
        }
    }

    private InvoiceError(String str, Exception exc) {
        super(str, exc);
    }

    public /* synthetic */ InvoiceError(String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : exc, null);
    }
}
