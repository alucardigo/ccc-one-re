package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: InvoiceScanUploadRecord.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;", "", "invoiceExtractId", "", "uploadedDateTime", "Lkotlinx/datetime/LocalDateTime;", "repairFacilityId", "", "<init>", "(JLkotlinx/datetime/LocalDateTime;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLkotlinx/datetime/LocalDateTime;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceExtractId", "()J", "getUploadedDateTime$annotations", "()V", "getUploadedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getRepairFacilityId", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceScanUploadRecord {
    private final long invoiceExtractId;
    private final int repairFacilityId;
    private final LocalDateTime uploadedDateTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScanUploadRecord._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ InvoiceScanUploadRecord copy$default(InvoiceScanUploadRecord invoiceScanUploadRecord, long j, LocalDateTime localDateTime, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = invoiceScanUploadRecord.invoiceExtractId;
        }
        if ((i2 & 2) != 0) {
            localDateTime = invoiceScanUploadRecord.uploadedDateTime;
        }
        if ((i2 & 4) != 0) {
            i = invoiceScanUploadRecord.repairFacilityId;
        }
        return invoiceScanUploadRecord.copy(j, localDateTime, i);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getUploadedDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getUploadedDateTime() {
        return this.uploadedDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final InvoiceScanUploadRecord copy(long invoiceExtractId, LocalDateTime uploadedDateTime, int repairFacilityId) {
        Intrinsics.checkNotNullParameter(uploadedDateTime, "uploadedDateTime");
        return new InvoiceScanUploadRecord(invoiceExtractId, uploadedDateTime, repairFacilityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceScanUploadRecord)) {
            return false;
        }
        InvoiceScanUploadRecord invoiceScanUploadRecord = (InvoiceScanUploadRecord) other;
        return this.invoiceExtractId == invoiceScanUploadRecord.invoiceExtractId && Intrinsics.areEqual(this.uploadedDateTime, invoiceScanUploadRecord.uploadedDateTime) && this.repairFacilityId == invoiceScanUploadRecord.repairFacilityId;
    }

    public int hashCode() {
        return (((Long.hashCode(this.invoiceExtractId) * 31) + this.uploadedDateTime.hashCode()) * 31) + Integer.hashCode(this.repairFacilityId);
    }

    public String toString() {
        return "InvoiceScanUploadRecord(invoiceExtractId=" + this.invoiceExtractId + ", uploadedDateTime=" + this.uploadedDateTime + ", repairFacilityId=" + this.repairFacilityId + ")";
    }

    /* JADX INFO: compiled from: InvoiceScanUploadRecord.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceScanUploadRecord> serializer() {
            return InvoiceScanUploadRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceScanUploadRecord(int i, long j, LocalDateTime localDateTime, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, InvoiceScanUploadRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceExtractId = j;
        this.uploadedDateTime = localDateTime;
        this.repairFacilityId = i2;
    }

    public InvoiceScanUploadRecord(long j, LocalDateTime uploadedDateTime, int i) {
        Intrinsics.checkNotNullParameter(uploadedDateTime, "uploadedDateTime");
        this.invoiceExtractId = j;
        this.uploadedDateTime = uploadedDateTime;
        this.repairFacilityId = i;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceScanUploadRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.invoiceExtractId);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.uploadedDateTime);
        output.encodeIntElement(serialDesc, 2, self.repairFacilityId);
    }

    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    public final LocalDateTime getUploadedDateTime() {
        return this.uploadedDateTime;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }
}
