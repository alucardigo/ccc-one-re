package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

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

/* JADX INFO: compiled from: GetInvoiceResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse;", "", "invoiceID", "", "invoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "<init>", "(JLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceID", "()J", "getInvoice", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetInvoiceResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WorkfileInvoiceDetail invoice;
    private final long invoiceID;

    public static /* synthetic */ GetInvoiceResponse copy$default(GetInvoiceResponse getInvoiceResponse, long j, WorkfileInvoiceDetail workfileInvoiceDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            j = getInvoiceResponse.invoiceID;
        }
        if ((i & 2) != 0) {
            workfileInvoiceDetail = getInvoiceResponse.invoice;
        }
        return getInvoiceResponse.copy(j, workfileInvoiceDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    public final GetInvoiceResponse copy(long invoiceID, WorkfileInvoiceDetail invoice) {
        Intrinsics.checkNotNullParameter(invoice, "invoice");
        return new GetInvoiceResponse(invoiceID, invoice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetInvoiceResponse)) {
            return false;
        }
        GetInvoiceResponse getInvoiceResponse = (GetInvoiceResponse) other;
        return this.invoiceID == getInvoiceResponse.invoiceID && Intrinsics.areEqual(this.invoice, getInvoiceResponse.invoice);
    }

    public int hashCode() {
        return (Long.hashCode(this.invoiceID) * 31) + this.invoice.hashCode();
    }

    public String toString() {
        return "GetInvoiceResponse(invoiceID=" + this.invoiceID + ", invoice=" + this.invoice + ")";
    }

    /* JADX INFO: compiled from: GetInvoiceResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetInvoiceResponse> serializer() {
            return GetInvoiceResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetInvoiceResponse(int i, long j, WorkfileInvoiceDetail workfileInvoiceDetail, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, GetInvoiceResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceID = j;
        this.invoice = workfileInvoiceDetail;
    }

    public GetInvoiceResponse(long j, WorkfileInvoiceDetail invoice) {
        Intrinsics.checkNotNullParameter(invoice, "invoice");
        this.invoiceID = j;
        this.invoice = invoice;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(GetInvoiceResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.invoiceID);
        output.encodeSerializableElement(serialDesc, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, self.invoice);
    }

    public final long getInvoiceID() {
        return this.invoiceID;
    }

    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }
}
