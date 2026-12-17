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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: UpsertInvoiceScanResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JN\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00066"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "", "invoiceScanChangeResultCode", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanChangeResultCode;", "invoiceExtractID", "", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "invoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "repairOrderParts", "", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanChangeResultCode;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanChangeResultCode;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScanChangeResultCode", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanChangeResultCode;", "getInvoiceExtractID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceScan", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "getInvoice", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "getRepairOrderParts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanChangeResultCode;Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class UpsertInvoiceScanResponse {
    private final WorkfileInvoiceDetail invoice;
    private final Long invoiceExtractID;
    private final InvoiceScan invoiceScan;
    private final InvoiceScanChangeResultCode invoiceScanChangeResultCode;
    private final List<RepairOrderPartInfo> repairOrderParts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.UpsertInvoiceScanResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpsertInvoiceScanResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.UpsertInvoiceScanResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpsertInvoiceScanResponse._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoiceScanChangeResultCode.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(RepairOrderPartInfo$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpsertInvoiceScanResponse copy$default(UpsertInvoiceScanResponse upsertInvoiceScanResponse, InvoiceScanChangeResultCode invoiceScanChangeResultCode, Long l, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            invoiceScanChangeResultCode = upsertInvoiceScanResponse.invoiceScanChangeResultCode;
        }
        if ((i & 2) != 0) {
            l = upsertInvoiceScanResponse.invoiceExtractID;
        }
        if ((i & 4) != 0) {
            invoiceScan = upsertInvoiceScanResponse.invoiceScan;
        }
        if ((i & 8) != 0) {
            workfileInvoiceDetail = upsertInvoiceScanResponse.invoice;
        }
        if ((i & 16) != 0) {
            list = upsertInvoiceScanResponse.repairOrderParts;
        }
        List list2 = list;
        InvoiceScan invoiceScan2 = invoiceScan;
        return upsertInvoiceScanResponse.copy(invoiceScanChangeResultCode, l, invoiceScan2, workfileInvoiceDetail, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InvoiceScanChangeResultCode getInvoiceScanChangeResultCode() {
        return this.invoiceScanChangeResultCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    public final List<RepairOrderPartInfo> component5() {
        return this.repairOrderParts;
    }

    public final UpsertInvoiceScanResponse copy(InvoiceScanChangeResultCode invoiceScanChangeResultCode, Long invoiceExtractID, InvoiceScan invoiceScan, WorkfileInvoiceDetail invoice, List<RepairOrderPartInfo> repairOrderParts) {
        Intrinsics.checkNotNullParameter(invoiceScanChangeResultCode, "invoiceScanChangeResultCode");
        return new UpsertInvoiceScanResponse(invoiceScanChangeResultCode, invoiceExtractID, invoiceScan, invoice, repairOrderParts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsertInvoiceScanResponse)) {
            return false;
        }
        UpsertInvoiceScanResponse upsertInvoiceScanResponse = (UpsertInvoiceScanResponse) other;
        return this.invoiceScanChangeResultCode == upsertInvoiceScanResponse.invoiceScanChangeResultCode && Intrinsics.areEqual(this.invoiceExtractID, upsertInvoiceScanResponse.invoiceExtractID) && Intrinsics.areEqual(this.invoiceScan, upsertInvoiceScanResponse.invoiceScan) && Intrinsics.areEqual(this.invoice, upsertInvoiceScanResponse.invoice) && Intrinsics.areEqual(this.repairOrderParts, upsertInvoiceScanResponse.repairOrderParts);
    }

    public int hashCode() {
        int iHashCode = this.invoiceScanChangeResultCode.hashCode() * 31;
        Long l = this.invoiceExtractID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        InvoiceScan invoiceScan = this.invoiceScan;
        int iHashCode3 = (iHashCode2 + (invoiceScan == null ? 0 : invoiceScan.hashCode())) * 31;
        WorkfileInvoiceDetail workfileInvoiceDetail = this.invoice;
        int iHashCode4 = (iHashCode3 + (workfileInvoiceDetail == null ? 0 : workfileInvoiceDetail.hashCode())) * 31;
        List<RepairOrderPartInfo> list = this.repairOrderParts;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "UpsertInvoiceScanResponse(invoiceScanChangeResultCode=" + this.invoiceScanChangeResultCode + ", invoiceExtractID=" + this.invoiceExtractID + ", invoiceScan=" + this.invoiceScan + ", invoice=" + this.invoice + ", repairOrderParts=" + this.repairOrderParts + ")";
    }

    /* JADX INFO: compiled from: UpsertInvoiceScanResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<UpsertInvoiceScanResponse> serializer() {
            return UpsertInvoiceScanResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UpsertInvoiceScanResponse(int i, InvoiceScanChangeResultCode invoiceScanChangeResultCode, Long l, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, UpsertInvoiceScanResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceScanChangeResultCode = invoiceScanChangeResultCode;
        if ((i & 2) == 0) {
            this.invoiceExtractID = null;
        } else {
            this.invoiceExtractID = l;
        }
        if ((i & 4) == 0) {
            this.invoiceScan = null;
        } else {
            this.invoiceScan = invoiceScan;
        }
        if ((i & 8) == 0) {
            this.invoice = null;
        } else {
            this.invoice = workfileInvoiceDetail;
        }
        if ((i & 16) == 0) {
            this.repairOrderParts = null;
        } else {
            this.repairOrderParts = list;
        }
    }

    public UpsertInvoiceScanResponse(InvoiceScanChangeResultCode invoiceScanChangeResultCode, Long l, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List<RepairOrderPartInfo> list) {
        Intrinsics.checkNotNullParameter(invoiceScanChangeResultCode, "invoiceScanChangeResultCode");
        this.invoiceScanChangeResultCode = invoiceScanChangeResultCode;
        this.invoiceExtractID = l;
        this.invoiceScan = invoiceScan;
        this.invoice = workfileInvoiceDetail;
        this.repairOrderParts = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(UpsertInvoiceScanResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.invoiceScanChangeResultCode);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.invoiceExtractID != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.invoiceExtractID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.invoiceScan != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, InvoiceScan$$serializer.INSTANCE, self.invoiceScan);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.invoice != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, WorkfileInvoiceDetail$$serializer.INSTANCE, self.invoice);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.repairOrderParts == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.repairOrderParts);
    }

    public /* synthetic */ UpsertInvoiceScanResponse(InvoiceScanChangeResultCode invoiceScanChangeResultCode, Long l, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(invoiceScanChangeResultCode, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : invoiceScan, (i & 8) != 0 ? null : workfileInvoiceDetail, (i & 16) != 0 ? null : list);
    }

    public final InvoiceScanChangeResultCode getInvoiceScanChangeResultCode() {
        return this.invoiceScanChangeResultCode;
    }

    public final Long getInvoiceExtractID() {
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
