package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList;

import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoicesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoicesModel;", "", "selectedInvoiceDetail", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "hasAccess", "", "maxInvoicePages", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;ZI)V", "getSelectedInvoiceDetail", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "getHasAccess", "()Z", "getMaxInvoicePages", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InvoicesModel {
    private final boolean hasAccess;
    private final int maxInvoicePages;
    private final InvoiceDetailModel selectedInvoiceDetail;

    public InvoicesModel() {
        this(null, false, 0, 7, null);
    }

    public static /* synthetic */ InvoicesModel copy$default(InvoicesModel invoicesModel, InvoiceDetailModel invoiceDetailModel, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            invoiceDetailModel = invoicesModel.selectedInvoiceDetail;
        }
        if ((i2 & 2) != 0) {
            z = invoicesModel.hasAccess;
        }
        if ((i2 & 4) != 0) {
            i = invoicesModel.maxInvoicePages;
        }
        return invoicesModel.copy(invoiceDetailModel, z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InvoiceDetailModel getSelectedInvoiceDetail() {
        return this.selectedInvoiceDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasAccess() {
        return this.hasAccess;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxInvoicePages() {
        return this.maxInvoicePages;
    }

    public final InvoicesModel copy(InvoiceDetailModel selectedInvoiceDetail, boolean hasAccess, int maxInvoicePages) {
        return new InvoicesModel(selectedInvoiceDetail, hasAccess, maxInvoicePages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoicesModel)) {
            return false;
        }
        InvoicesModel invoicesModel = (InvoicesModel) other;
        return Intrinsics.areEqual(this.selectedInvoiceDetail, invoicesModel.selectedInvoiceDetail) && this.hasAccess == invoicesModel.hasAccess && this.maxInvoicePages == invoicesModel.maxInvoicePages;
    }

    public int hashCode() {
        InvoiceDetailModel invoiceDetailModel = this.selectedInvoiceDetail;
        return ((((invoiceDetailModel == null ? 0 : invoiceDetailModel.hashCode()) * 31) + Boolean.hashCode(this.hasAccess)) * 31) + Integer.hashCode(this.maxInvoicePages);
    }

    public String toString() {
        return "InvoicesModel(selectedInvoiceDetail=" + this.selectedInvoiceDetail + ", hasAccess=" + this.hasAccess + ", maxInvoicePages=" + this.maxInvoicePages + ")";
    }

    public InvoicesModel(InvoiceDetailModel invoiceDetailModel, boolean z, int i) {
        this.selectedInvoiceDetail = invoiceDetailModel;
        this.hasAccess = z;
        this.maxInvoicePages = i;
    }

    public /* synthetic */ InvoicesModel(InvoiceDetailModel invoiceDetailModel, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : invoiceDetailModel, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? 10 : i);
    }

    public final InvoiceDetailModel getSelectedInvoiceDetail() {
        return this.selectedInvoiceDetail;
    }

    public final boolean getHasAccess() {
        return this.hasAccess;
    }

    public final int getMaxInvoicePages() {
        return this.maxInvoicePages;
    }
}
