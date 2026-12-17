package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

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

/* JADX INFO: compiled from: FinalizeInvoiceScanRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 +2\u00020\u0001:\u0002*+B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB=\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanRequest;", "", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "invoiceExtractId", "", "repairFacilityId", "", "saveAsDraft", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;JIZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;JIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScan", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "getInvoiceExtractId", "()J", "getRepairFacilityId", "()I", "getSaveAsDraft", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FinalizeInvoiceScanRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long invoiceExtractId;
    private final InvoiceScan invoiceScan;
    private final int repairFacilityId;
    private final boolean saveAsDraft;

    public static /* synthetic */ FinalizeInvoiceScanRequest copy$default(FinalizeInvoiceScanRequest finalizeInvoiceScanRequest, InvoiceScan invoiceScan, long j, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            invoiceScan = finalizeInvoiceScanRequest.invoiceScan;
        }
        if ((i2 & 2) != 0) {
            j = finalizeInvoiceScanRequest.invoiceExtractId;
        }
        if ((i2 & 4) != 0) {
            i = finalizeInvoiceScanRequest.repairFacilityId;
        }
        if ((i2 & 8) != 0) {
            z = finalizeInvoiceScanRequest.saveAsDraft;
        }
        return finalizeInvoiceScanRequest.copy(invoiceScan, j, i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSaveAsDraft() {
        return this.saveAsDraft;
    }

    public final FinalizeInvoiceScanRequest copy(InvoiceScan invoiceScan, long invoiceExtractId, int repairFacilityId, boolean saveAsDraft) {
        Intrinsics.checkNotNullParameter(invoiceScan, "invoiceScan");
        return new FinalizeInvoiceScanRequest(invoiceScan, invoiceExtractId, repairFacilityId, saveAsDraft);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinalizeInvoiceScanRequest)) {
            return false;
        }
        FinalizeInvoiceScanRequest finalizeInvoiceScanRequest = (FinalizeInvoiceScanRequest) other;
        return Intrinsics.areEqual(this.invoiceScan, finalizeInvoiceScanRequest.invoiceScan) && this.invoiceExtractId == finalizeInvoiceScanRequest.invoiceExtractId && this.repairFacilityId == finalizeInvoiceScanRequest.repairFacilityId && this.saveAsDraft == finalizeInvoiceScanRequest.saveAsDraft;
    }

    public int hashCode() {
        return (((((this.invoiceScan.hashCode() * 31) + Long.hashCode(this.invoiceExtractId)) * 31) + Integer.hashCode(this.repairFacilityId)) * 31) + Boolean.hashCode(this.saveAsDraft);
    }

    public String toString() {
        return "FinalizeInvoiceScanRequest(invoiceScan=" + this.invoiceScan + ", invoiceExtractId=" + this.invoiceExtractId + ", repairFacilityId=" + this.repairFacilityId + ", saveAsDraft=" + this.saveAsDraft + ")";
    }

    /* JADX INFO: compiled from: FinalizeInvoiceScanRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanRequest;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FinalizeInvoiceScanRequest> serializer() {
            return FinalizeInvoiceScanRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FinalizeInvoiceScanRequest(int i, InvoiceScan invoiceScan, long j, int i2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, FinalizeInvoiceScanRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceScan = invoiceScan;
        this.invoiceExtractId = j;
        this.repairFacilityId = i2;
        this.saveAsDraft = z;
    }

    public FinalizeInvoiceScanRequest(InvoiceScan invoiceScan, long j, int i, boolean z) {
        Intrinsics.checkNotNullParameter(invoiceScan, "invoiceScan");
        this.invoiceScan = invoiceScan;
        this.invoiceExtractId = j;
        this.repairFacilityId = i;
        this.saveAsDraft = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(FinalizeInvoiceScanRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, InvoiceScan$$serializer.INSTANCE, self.invoiceScan);
        output.encodeLongElement(serialDesc, 1, self.invoiceExtractId);
        output.encodeIntElement(serialDesc, 2, self.repairFacilityId);
        output.encodeBooleanElement(serialDesc, 3, self.saveAsDraft);
    }

    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final boolean getSaveAsDraft() {
        return this.saveAsDraft;
    }
}
