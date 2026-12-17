package com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoicePartScanSearchRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eBm\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJn\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001a¨\u00067"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchRequest;", "", "repairFacilityID", "", "bcrSearchTokens", "", "", "ocrSearchTokens", "repairOrderID", "", "vendorID", "invoiceID", "invoiceExtractID", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairFacilityID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBcrSearchTokens", "()Ljava/util/List;", "getOcrSearchTokens", "getRepairOrderID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVendorID", "getInvoiceID", "getInvoiceExtractID", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchRequest;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoicePartScanSearchRequest {
    private final List<String> bcrSearchTokens;
    private final Long invoiceExtractID;
    private final Long invoiceID;
    private final List<String> ocrSearchTokens;
    private final Integer repairFacilityID;
    private final Long repairOrderID;
    private final Long vendorID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoicePartScanSearchRequest._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchRequest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoicePartScanSearchRequest._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null};

    public InvoicePartScanSearchRequest() {
        this((Integer) null, (List) null, (List) null, (Long) null, (Long) null, (Long) null, (Long) null, 127, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvoicePartScanSearchRequest copy$default(InvoicePartScanSearchRequest invoicePartScanSearchRequest, Integer num, List list, List list2, Long l, Long l2, Long l3, Long l4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = invoicePartScanSearchRequest.repairFacilityID;
        }
        if ((i & 2) != 0) {
            list = invoicePartScanSearchRequest.bcrSearchTokens;
        }
        if ((i & 4) != 0) {
            list2 = invoicePartScanSearchRequest.ocrSearchTokens;
        }
        if ((i & 8) != 0) {
            l = invoicePartScanSearchRequest.repairOrderID;
        }
        if ((i & 16) != 0) {
            l2 = invoicePartScanSearchRequest.vendorID;
        }
        if ((i & 32) != 0) {
            l3 = invoicePartScanSearchRequest.invoiceID;
        }
        if ((i & 64) != 0) {
            l4 = invoicePartScanSearchRequest.invoiceExtractID;
        }
        Long l5 = l3;
        Long l6 = l4;
        Long l7 = l2;
        List list3 = list2;
        return invoicePartScanSearchRequest.copy(num, list, list3, l, l7, l5, l6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRepairFacilityID() {
        return this.repairFacilityID;
    }

    public final List<String> component2() {
        return this.bcrSearchTokens;
    }

    public final List<String> component3() {
        return this.ocrSearchTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getVendorID() {
        return this.vendorID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    public final InvoicePartScanSearchRequest copy(Integer repairFacilityID, List<String> bcrSearchTokens, List<String> ocrSearchTokens, Long repairOrderID, Long vendorID, Long invoiceID, Long invoiceExtractID) {
        return new InvoicePartScanSearchRequest(repairFacilityID, bcrSearchTokens, ocrSearchTokens, repairOrderID, vendorID, invoiceID, invoiceExtractID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoicePartScanSearchRequest)) {
            return false;
        }
        InvoicePartScanSearchRequest invoicePartScanSearchRequest = (InvoicePartScanSearchRequest) other;
        return Intrinsics.areEqual(this.repairFacilityID, invoicePartScanSearchRequest.repairFacilityID) && Intrinsics.areEqual(this.bcrSearchTokens, invoicePartScanSearchRequest.bcrSearchTokens) && Intrinsics.areEqual(this.ocrSearchTokens, invoicePartScanSearchRequest.ocrSearchTokens) && Intrinsics.areEqual(this.repairOrderID, invoicePartScanSearchRequest.repairOrderID) && Intrinsics.areEqual(this.vendorID, invoicePartScanSearchRequest.vendorID) && Intrinsics.areEqual(this.invoiceID, invoicePartScanSearchRequest.invoiceID) && Intrinsics.areEqual(this.invoiceExtractID, invoicePartScanSearchRequest.invoiceExtractID);
    }

    public int hashCode() {
        Integer num = this.repairFacilityID;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.bcrSearchTokens;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.ocrSearchTokens;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.repairOrderID;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.vendorID;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.invoiceID;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.invoiceExtractID;
        return iHashCode6 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        return "InvoicePartScanSearchRequest(repairFacilityID=" + this.repairFacilityID + ", bcrSearchTokens=" + this.bcrSearchTokens + ", ocrSearchTokens=" + this.ocrSearchTokens + ", repairOrderID=" + this.repairOrderID + ", vendorID=" + this.vendorID + ", invoiceID=" + this.invoiceID + ", invoiceExtractID=" + this.invoiceExtractID + ")";
    }

    /* JADX INFO: compiled from: InvoicePartScanSearchRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchRequest;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoicePartScanSearchRequest> serializer() {
            return InvoicePartScanSearchRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoicePartScanSearchRequest(int i, Integer num, List list, List list2, Long l, Long l2, Long l3, Long l4, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.repairFacilityID = null;
        } else {
            this.repairFacilityID = num;
        }
        if ((i & 2) == 0) {
            this.bcrSearchTokens = null;
        } else {
            this.bcrSearchTokens = list;
        }
        if ((i & 4) == 0) {
            this.ocrSearchTokens = null;
        } else {
            this.ocrSearchTokens = list2;
        }
        if ((i & 8) == 0) {
            this.repairOrderID = null;
        } else {
            this.repairOrderID = l;
        }
        if ((i & 16) == 0) {
            this.vendorID = null;
        } else {
            this.vendorID = l2;
        }
        if ((i & 32) == 0) {
            this.invoiceID = null;
        } else {
            this.invoiceID = l3;
        }
        if ((i & 64) == 0) {
            this.invoiceExtractID = null;
        } else {
            this.invoiceExtractID = l4;
        }
    }

    public InvoicePartScanSearchRequest(Integer num, List<String> list, List<String> list2, Long l, Long l2, Long l3, Long l4) {
        this.repairFacilityID = num;
        this.bcrSearchTokens = list;
        this.ocrSearchTokens = list2;
        this.repairOrderID = l;
        this.vendorID = l2;
        this.invoiceID = l3;
        this.invoiceExtractID = l4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoicePartScanSearchRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.repairFacilityID != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.repairFacilityID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.bcrSearchTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.bcrSearchTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.ocrSearchTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.ocrSearchTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.repairOrderID != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.repairOrderID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.vendorID != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.vendorID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.invoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.invoiceID);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.invoiceExtractID == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.invoiceExtractID);
    }

    public /* synthetic */ InvoicePartScanSearchRequest(Integer num, List list, List list2, Long l, Long l2, Long l3, Long l4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : l4);
    }

    public final Integer getRepairFacilityID() {
        return this.repairFacilityID;
    }

    public final List<String> getBcrSearchTokens() {
        return this.bcrSearchTokens;
    }

    public final List<String> getOcrSearchTokens() {
        return this.ocrSearchTokens;
    }

    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final Long getVendorID() {
        return this.vendorID;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }
}
