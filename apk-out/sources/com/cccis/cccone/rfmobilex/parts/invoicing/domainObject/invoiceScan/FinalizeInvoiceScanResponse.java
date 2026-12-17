package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: FinalizeInvoiceScanResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "", "invoiceExtractID", "", "invoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "invoiceScanMatchResult", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanMatchResult;", "<init>", "(JLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanMatchResult;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanMatchResult;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceExtractID", "()J", "getInvoice", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "getInvoiceScanMatchResult", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanMatchResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FinalizeInvoiceScanResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WorkfileInvoiceDetail invoice;
    private final long invoiceExtractID;
    private final InvoiceScanMatchResult invoiceScanMatchResult;

    public static /* synthetic */ FinalizeInvoiceScanResponse copy$default(FinalizeInvoiceScanResponse finalizeInvoiceScanResponse, long j, WorkfileInvoiceDetail workfileInvoiceDetail, InvoiceScanMatchResult invoiceScanMatchResult, int i, Object obj) {
        if ((i & 1) != 0) {
            j = finalizeInvoiceScanResponse.invoiceExtractID;
        }
        if ((i & 2) != 0) {
            workfileInvoiceDetail = finalizeInvoiceScanResponse.invoice;
        }
        if ((i & 4) != 0) {
            invoiceScanMatchResult = finalizeInvoiceScanResponse.invoiceScanMatchResult;
        }
        return finalizeInvoiceScanResponse.copy(j, workfileInvoiceDetail, invoiceScanMatchResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InvoiceScanMatchResult getInvoiceScanMatchResult() {
        return this.invoiceScanMatchResult;
    }

    public final FinalizeInvoiceScanResponse copy(long invoiceExtractID, WorkfileInvoiceDetail invoice, InvoiceScanMatchResult invoiceScanMatchResult) {
        Intrinsics.checkNotNullParameter(invoice, "invoice");
        Intrinsics.checkNotNullParameter(invoiceScanMatchResult, "invoiceScanMatchResult");
        return new FinalizeInvoiceScanResponse(invoiceExtractID, invoice, invoiceScanMatchResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinalizeInvoiceScanResponse)) {
            return false;
        }
        FinalizeInvoiceScanResponse finalizeInvoiceScanResponse = (FinalizeInvoiceScanResponse) other;
        return this.invoiceExtractID == finalizeInvoiceScanResponse.invoiceExtractID && Intrinsics.areEqual(this.invoice, finalizeInvoiceScanResponse.invoice) && Intrinsics.areEqual(this.invoiceScanMatchResult, finalizeInvoiceScanResponse.invoiceScanMatchResult);
    }

    public int hashCode() {
        return (((Long.hashCode(this.invoiceExtractID) * 31) + this.invoice.hashCode()) * 31) + this.invoiceScanMatchResult.hashCode();
    }

    public String toString() {
        return "FinalizeInvoiceScanResponse(invoiceExtractID=" + this.invoiceExtractID + ", invoice=" + this.invoice + ", invoiceScanMatchResult=" + this.invoiceScanMatchResult + ")";
    }

    /* JADX INFO: compiled from: FinalizeInvoiceScanResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FinalizeInvoiceScanResponse> serializer() {
            return FinalizeInvoiceScanResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FinalizeInvoiceScanResponse(int i, long j, WorkfileInvoiceDetail workfileInvoiceDetail, InvoiceScanMatchResult invoiceScanMatchResult, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, FinalizeInvoiceScanResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceExtractID = j;
        this.invoice = workfileInvoiceDetail;
        this.invoiceScanMatchResult = invoiceScanMatchResult;
    }

    public FinalizeInvoiceScanResponse(long j, WorkfileInvoiceDetail invoice, InvoiceScanMatchResult invoiceScanMatchResult) {
        Intrinsics.checkNotNullParameter(invoice, "invoice");
        Intrinsics.checkNotNullParameter(invoiceScanMatchResult, "invoiceScanMatchResult");
        this.invoiceExtractID = j;
        this.invoice = invoice;
        this.invoiceScanMatchResult = invoiceScanMatchResult;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(FinalizeInvoiceScanResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.invoiceExtractID);
        output.encodeSerializableElement(serialDesc, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, self.invoice);
        output.encodeSerializableElement(serialDesc, 2, InvoiceScanMatchResult$$serializer.INSTANCE, self.invoiceScanMatchResult);
    }

    public final long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    public final InvoiceScanMatchResult getInvoiceScanMatchResult() {
        return this.invoiceScanMatchResult;
    }
}
