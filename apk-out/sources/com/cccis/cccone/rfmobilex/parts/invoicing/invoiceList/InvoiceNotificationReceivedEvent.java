package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList;

import kotlin.Metadata;

/* JADX INFO: compiled from: InvoicesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceNotificationReceivedEvent;", "", "invoiceExtractId", "", "isSuccess", "", "<init>", "(JZ)V", "getInvoiceExtractId", "()J", "()Z", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceNotificationReceivedEvent {
    private final long invoiceExtractId;
    private final boolean isSuccess;

    public InvoiceNotificationReceivedEvent(long j, boolean z) {
        this.invoiceExtractId = j;
        this.isSuccess = z;
    }

    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }
}
