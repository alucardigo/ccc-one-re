package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetInvoiceScanResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBG\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse;", "", "invoiceExtractID", "", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "invoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "repairOrderParts", "", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "<init>", "(JLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceExtractID", "()J", "getInvoiceScan", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "getInvoice", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "getRepairOrderParts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetInvoiceScanResponse {
    private final WorkfileInvoiceDetail invoice;
    private final long invoiceExtractID;
    private final InvoiceScan invoiceScan;
    private final List<RepairOrderPartInfo> repairOrderParts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.GetInvoiceScanResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetInvoiceScanResponse._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(RepairOrderPartInfo$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetInvoiceScanResponse copy$default(GetInvoiceScanResponse getInvoiceScanResponse, long j, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = getInvoiceScanResponse.invoiceExtractID;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            invoiceScan = getInvoiceScanResponse.invoiceScan;
        }
        InvoiceScan invoiceScan2 = invoiceScan;
        if ((i & 4) != 0) {
            workfileInvoiceDetail = getInvoiceScanResponse.invoice;
        }
        WorkfileInvoiceDetail workfileInvoiceDetail2 = workfileInvoiceDetail;
        if ((i & 8) != 0) {
            list = getInvoiceScanResponse.repairOrderParts;
        }
        return getInvoiceScanResponse.copy(j2, invoiceScan2, workfileInvoiceDetail2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    public final List<RepairOrderPartInfo> component4() {
        return this.repairOrderParts;
    }

    public final GetInvoiceScanResponse copy(long invoiceExtractID, InvoiceScan invoiceScan, WorkfileInvoiceDetail invoice, List<RepairOrderPartInfo> repairOrderParts) {
        return new GetInvoiceScanResponse(invoiceExtractID, invoiceScan, invoice, repairOrderParts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetInvoiceScanResponse)) {
            return false;
        }
        GetInvoiceScanResponse getInvoiceScanResponse = (GetInvoiceScanResponse) other;
        return this.invoiceExtractID == getInvoiceScanResponse.invoiceExtractID && Intrinsics.areEqual(this.invoiceScan, getInvoiceScanResponse.invoiceScan) && Intrinsics.areEqual(this.invoice, getInvoiceScanResponse.invoice) && Intrinsics.areEqual(this.repairOrderParts, getInvoiceScanResponse.repairOrderParts);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.invoiceExtractID) * 31;
        InvoiceScan invoiceScan = this.invoiceScan;
        int iHashCode2 = (iHashCode + (invoiceScan == null ? 0 : invoiceScan.hashCode())) * 31;
        WorkfileInvoiceDetail workfileInvoiceDetail = this.invoice;
        int iHashCode3 = (iHashCode2 + (workfileInvoiceDetail == null ? 0 : workfileInvoiceDetail.hashCode())) * 31;
        List<RepairOrderPartInfo> list = this.repairOrderParts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetInvoiceScanResponse(invoiceExtractID=" + this.invoiceExtractID + ", invoiceScan=" + this.invoiceScan + ", invoice=" + this.invoice + ", repairOrderParts=" + this.repairOrderParts + ")";
    }

    /* JADX INFO: compiled from: GetInvoiceScanResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetInvoiceScanResponse> serializer() {
            return GetInvoiceScanResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetInvoiceScanResponse(int i, long j, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, GetInvoiceScanResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceExtractID = j;
        if ((i & 2) == 0) {
            this.invoiceScan = null;
        } else {
            this.invoiceScan = invoiceScan;
        }
        if ((i & 4) == 0) {
            this.invoice = null;
        } else {
            this.invoice = workfileInvoiceDetail;
        }
        if ((i & 8) == 0) {
            this.repairOrderParts = null;
        } else {
            this.repairOrderParts = list;
        }
    }

    public GetInvoiceScanResponse(long j, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List<RepairOrderPartInfo> list) {
        this.invoiceExtractID = j;
        this.invoiceScan = invoiceScan;
        this.invoice = workfileInvoiceDetail;
        this.repairOrderParts = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(GetInvoiceScanResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.invoiceExtractID);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.invoiceScan != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, InvoiceScan$$serializer.INSTANCE, self.invoiceScan);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.invoice != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, WorkfileInvoiceDetail$$serializer.INSTANCE, self.invoice);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.repairOrderParts == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.repairOrderParts);
    }

    public /* synthetic */ GetInvoiceScanResponse(long j, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : invoiceScan, (i & 4) != 0 ? null : workfileInvoiceDetail, (i & 8) != 0 ? null : list);
    }

    public final long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    public final List<RepairOrderPartInfo> getRepairOrderParts() {
        return this.repairOrderParts;
    }
}
