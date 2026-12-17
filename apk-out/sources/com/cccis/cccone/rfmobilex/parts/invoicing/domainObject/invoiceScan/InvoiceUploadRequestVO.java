package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: InvoiceUploadRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\u0006\u0010\"\u001a\u00020\u0006J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003JN\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0018\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u001bR\u001c\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0012\u001a\u0004\b\t\u0010!¨\u00069"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequestVO;", "", "repairFacilityId", "", "supplierId", "repairOrderNumber", "", "userId", "source", "isSynchronous", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairFacilityId$annotations", "()V", "getRepairFacilityId", "()I", "getSupplierId$annotations", "getSupplierId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRepairOrderNumber$annotations", "getRepairOrderNumber", "()Ljava/lang/String;", "getUserId$annotations", "getUserId", "getSource$annotations", "getSource", "isSynchronous$annotations", "()Z", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequestVO;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceUploadRequestVO {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isSynchronous;
    private final int repairFacilityId;
    private final String repairOrderNumber;
    private final String source;
    private final Integer supplierId;
    private final String userId;

    public static /* synthetic */ InvoiceUploadRequestVO copy$default(InvoiceUploadRequestVO invoiceUploadRequestVO, int i, Integer num, String str, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = invoiceUploadRequestVO.repairFacilityId;
        }
        if ((i2 & 2) != 0) {
            num = invoiceUploadRequestVO.supplierId;
        }
        if ((i2 & 4) != 0) {
            str = invoiceUploadRequestVO.repairOrderNumber;
        }
        if ((i2 & 8) != 0) {
            str2 = invoiceUploadRequestVO.userId;
        }
        if ((i2 & 16) != 0) {
            str3 = invoiceUploadRequestVO.source;
        }
        if ((i2 & 32) != 0) {
            z = invoiceUploadRequestVO.isSynchronous;
        }
        String str4 = str3;
        boolean z2 = z;
        return invoiceUploadRequestVO.copy(i, num, str, str2, str4, z2);
    }

    @SerialName("repair_facility_id")
    public static /* synthetic */ void getRepairFacilityId$annotations() {
    }

    @SerialName("repair_order_number")
    public static /* synthetic */ void getRepairOrderNumber$annotations() {
    }

    @SerialName("source")
    public static /* synthetic */ void getSource$annotations() {
    }

    @SerialName("supplier_id")
    public static /* synthetic */ void getSupplierId$annotations() {
    }

    @SerialName("user_id")
    public static /* synthetic */ void getUserId$annotations() {
    }

    @SerialName("is_synchronous")
    public static /* synthetic */ void isSynchronous$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSupplierId() {
        return this.supplierId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsSynchronous() {
        return this.isSynchronous;
    }

    public final InvoiceUploadRequestVO copy(int repairFacilityId, Integer supplierId, String repairOrderNumber, String userId, String source, boolean isSynchronous) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(source, "source");
        return new InvoiceUploadRequestVO(repairFacilityId, supplierId, repairOrderNumber, userId, source, isSynchronous);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceUploadRequestVO)) {
            return false;
        }
        InvoiceUploadRequestVO invoiceUploadRequestVO = (InvoiceUploadRequestVO) other;
        return this.repairFacilityId == invoiceUploadRequestVO.repairFacilityId && Intrinsics.areEqual(this.supplierId, invoiceUploadRequestVO.supplierId) && Intrinsics.areEqual(this.repairOrderNumber, invoiceUploadRequestVO.repairOrderNumber) && Intrinsics.areEqual(this.userId, invoiceUploadRequestVO.userId) && Intrinsics.areEqual(this.source, invoiceUploadRequestVO.source) && this.isSynchronous == invoiceUploadRequestVO.isSynchronous;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.repairFacilityId) * 31;
        Integer num = this.supplierId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.repairOrderNumber;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.userId.hashCode()) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.isSynchronous);
    }

    public String toString() {
        return "InvoiceUploadRequestVO(repairFacilityId=" + this.repairFacilityId + ", supplierId=" + this.supplierId + ", repairOrderNumber=" + this.repairOrderNumber + ", userId=" + this.userId + ", source=" + this.source + ", isSynchronous=" + this.isSynchronous + ")";
    }

    /* JADX INFO: compiled from: InvoiceUploadRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequestVO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequestVO;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceUploadRequestVO> serializer() {
            return InvoiceUploadRequestVO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceUploadRequestVO(int i, int i2, Integer num, String str, String str2, String str3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (57 != (i & 57)) {
            PluginExceptionsKt.throwMissingFieldException(i, 57, InvoiceUploadRequestVO$$serializer.INSTANCE.getDescriptor());
        }
        this.repairFacilityId = i2;
        if ((i & 2) == 0) {
            this.supplierId = null;
        } else {
            this.supplierId = num;
        }
        if ((i & 4) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str;
        }
        this.userId = str2;
        this.source = str3;
        this.isSynchronous = z;
    }

    public InvoiceUploadRequestVO(int i, Integer num, String str, String userId, String source, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(source, "source");
        this.repairFacilityId = i;
        this.supplierId = num;
        this.repairOrderNumber = str;
        this.userId = userId;
        this.source = source;
        this.isSynchronous = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceUploadRequestVO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.repairFacilityId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.supplierId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.supplierId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        output.encodeStringElement(serialDesc, 3, self.userId);
        output.encodeStringElement(serialDesc, 4, self.source);
        output.encodeBooleanElement(serialDesc, 5, self.isSynchronous);
    }

    public /* synthetic */ InvoiceUploadRequestVO(int i, Integer num, String str, String str2, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : str, str2, str3, z);
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final Integer getSupplierId() {
        return this.supplierId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getSource() {
        return this.source;
    }

    public final boolean isSynchronous() {
        return this.isSynchronous;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }
}
