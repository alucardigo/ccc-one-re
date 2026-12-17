package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceScanHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002KLB\u009b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014B¥\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0013\u0010\u001bJ\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u00103\u001a\u00020\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010:\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010-J¦\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010>J\u0014\u0010?\u001a\u00020\u00182\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010A\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010B\u001a\u00020\fHÖ\u0081\u0004J%\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0001¢\u0006\u0002\bJR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010/¨\u0006M"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "", "invoiceScanID", "", "invoiceID", "invoiceExtractID", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "modifiedDateTime", "receivedDate", "repairOrderID", "repairOrderNumber", "", "invoiceStatus", "vendorID", "vendorName", "invoiceNumber", "invoiceAmount", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "seen0", "", "isProcessing", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScanID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceID", "getInvoiceExtractID", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getModifiedDateTime", "getReceivedDate", "getRepairOrderID", "getRepairOrderNumber", "()Ljava/lang/String;", "getInvoiceStatus", "getVendorID", "getVendorName", "getInvoiceNumber", "getInvoiceAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceScanHeader {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LocalDateTime createdDateTime;
    private final Double invoiceAmount;
    private final Long invoiceExtractID;
    private final Long invoiceID;
    private final String invoiceNumber;
    private final Long invoiceScanID;
    private final String invoiceStatus;
    private final boolean isProcessing;
    private final LocalDateTime modifiedDateTime;
    private final LocalDateTime receivedDate;
    private final Long repairOrderID;
    private final String repairOrderNumber;
    private final Long vendorID;
    private final String vendorName;

    public static /* synthetic */ InvoiceScanHeader copy$default(InvoiceScanHeader invoiceScanHeader, Long l, Long l2, Long l3, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, Long l4, String str, String str2, Long l5, String str3, String str4, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            l = invoiceScanHeader.invoiceScanID;
        }
        return invoiceScanHeader.copy(l, (i & 2) != 0 ? invoiceScanHeader.invoiceID : l2, (i & 4) != 0 ? invoiceScanHeader.invoiceExtractID : l3, (i & 8) != 0 ? invoiceScanHeader.createdDateTime : localDateTime, (i & 16) != 0 ? invoiceScanHeader.modifiedDateTime : localDateTime2, (i & 32) != 0 ? invoiceScanHeader.receivedDate : localDateTime3, (i & 64) != 0 ? invoiceScanHeader.repairOrderID : l4, (i & 128) != 0 ? invoiceScanHeader.repairOrderNumber : str, (i & 256) != 0 ? invoiceScanHeader.invoiceStatus : str2, (i & 512) != 0 ? invoiceScanHeader.vendorID : l5, (i & 1024) != 0 ? invoiceScanHeader.vendorName : str3, (i & 2048) != 0 ? invoiceScanHeader.invoiceNumber : str4, (i & 4096) != 0 ? invoiceScanHeader.invoiceAmount : d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getVendorID() {
        return this.vendorID;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVendorName() {
        return this.vendorName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getInvoiceAmount() {
        return this.invoiceAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInvoiceStatus() {
        return this.invoiceStatus;
    }

    public final InvoiceScanHeader copy(Long invoiceScanID, Long invoiceID, Long invoiceExtractID, LocalDateTime createdDateTime, LocalDateTime modifiedDateTime, LocalDateTime receivedDate, Long repairOrderID, String repairOrderNumber, String invoiceStatus, Long vendorID, String vendorName, String invoiceNumber, Double invoiceAmount) {
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(invoiceStatus, "invoiceStatus");
        return new InvoiceScanHeader(invoiceScanID, invoiceID, invoiceExtractID, createdDateTime, modifiedDateTime, receivedDate, repairOrderID, repairOrderNumber, invoiceStatus, vendorID, vendorName, invoiceNumber, invoiceAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceScanHeader)) {
            return false;
        }
        InvoiceScanHeader invoiceScanHeader = (InvoiceScanHeader) other;
        return Intrinsics.areEqual(this.invoiceScanID, invoiceScanHeader.invoiceScanID) && Intrinsics.areEqual(this.invoiceID, invoiceScanHeader.invoiceID) && Intrinsics.areEqual(this.invoiceExtractID, invoiceScanHeader.invoiceExtractID) && Intrinsics.areEqual(this.createdDateTime, invoiceScanHeader.createdDateTime) && Intrinsics.areEqual(this.modifiedDateTime, invoiceScanHeader.modifiedDateTime) && Intrinsics.areEqual(this.receivedDate, invoiceScanHeader.receivedDate) && Intrinsics.areEqual(this.repairOrderID, invoiceScanHeader.repairOrderID) && Intrinsics.areEqual(this.repairOrderNumber, invoiceScanHeader.repairOrderNumber) && Intrinsics.areEqual(this.invoiceStatus, invoiceScanHeader.invoiceStatus) && Intrinsics.areEqual(this.vendorID, invoiceScanHeader.vendorID) && Intrinsics.areEqual(this.vendorName, invoiceScanHeader.vendorName) && Intrinsics.areEqual(this.invoiceNumber, invoiceScanHeader.invoiceNumber) && Intrinsics.areEqual((Object) this.invoiceAmount, (Object) invoiceScanHeader.invoiceAmount);
    }

    public int hashCode() {
        Long l = this.invoiceScanID;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.invoiceID;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.invoiceExtractID;
        int iHashCode3 = (((iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31) + this.createdDateTime.hashCode()) * 31;
        LocalDateTime localDateTime = this.modifiedDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.receivedDate;
        int iHashCode5 = (iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        Long l4 = this.repairOrderID;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.repairOrderNumber;
        int iHashCode7 = (((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31) + this.invoiceStatus.hashCode()) * 31;
        Long l5 = this.vendorID;
        int iHashCode8 = (iHashCode7 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str2 = this.vendorName;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.invoiceNumber;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.invoiceAmount;
        return iHashCode10 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        return "InvoiceScanHeader(invoiceScanID=" + this.invoiceScanID + ", invoiceID=" + this.invoiceID + ", invoiceExtractID=" + this.invoiceExtractID + ", createdDateTime=" + this.createdDateTime + ", modifiedDateTime=" + this.modifiedDateTime + ", receivedDate=" + this.receivedDate + ", repairOrderID=" + this.repairOrderID + ", repairOrderNumber=" + this.repairOrderNumber + ", invoiceStatus=" + this.invoiceStatus + ", vendorID=" + this.vendorID + ", vendorName=" + this.vendorName + ", invoiceNumber=" + this.invoiceNumber + ", invoiceAmount=" + this.invoiceAmount + ")";
    }

    /* JADX INFO: compiled from: InvoiceScanHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceScanHeader> serializer() {
            return InvoiceScanHeader$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceScanHeader(int i, Long l, Long l2, Long l3, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, Long l4, String str, String str2, Long l5, String str3, String str4, Double d, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (264 != (i & 264)) {
            PluginExceptionsKt.throwMissingFieldException(i, 264, InvoiceScanHeader$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.invoiceScanID = null;
        } else {
            this.invoiceScanID = l;
        }
        if ((i & 2) == 0) {
            this.invoiceID = null;
        } else {
            this.invoiceID = l2;
        }
        if ((i & 4) == 0) {
            this.invoiceExtractID = null;
        } else {
            this.invoiceExtractID = l3;
        }
        this.createdDateTime = localDateTime;
        if ((i & 16) == 0) {
            this.modifiedDateTime = null;
        } else {
            this.modifiedDateTime = localDateTime2;
        }
        if ((i & 32) == 0) {
            this.receivedDate = null;
        } else {
            this.receivedDate = localDateTime3;
        }
        if ((i & 64) == 0) {
            this.repairOrderID = null;
        } else {
            this.repairOrderID = l4;
        }
        if ((i & 128) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str;
        }
        this.invoiceStatus = str2;
        if ((i & 512) == 0) {
            this.vendorID = null;
        } else {
            this.vendorID = l5;
        }
        if ((i & 1024) == 0) {
            this.vendorName = null;
        } else {
            this.vendorName = str3;
        }
        if ((i & 2048) == 0) {
            this.invoiceNumber = null;
        } else {
            this.invoiceNumber = str4;
        }
        if ((i & 4096) == 0) {
            this.invoiceAmount = null;
        } else {
            this.invoiceAmount = d;
        }
        if ((i & 8192) == 0) {
            this.isProcessing = InvoiceScanStatus.INSTANCE.fromString(str2) == InvoiceScanStatus.Processing;
        } else {
            this.isProcessing = z;
        }
    }

    public InvoiceScanHeader(Long l, Long l2, Long l3, LocalDateTime createdDateTime, LocalDateTime localDateTime, LocalDateTime localDateTime2, Long l4, String str, String invoiceStatus, Long l5, String str2, String str3, Double d) {
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(invoiceStatus, "invoiceStatus");
        this.invoiceScanID = l;
        this.invoiceID = l2;
        this.invoiceExtractID = l3;
        this.createdDateTime = createdDateTime;
        this.modifiedDateTime = localDateTime;
        this.receivedDate = localDateTime2;
        this.repairOrderID = l4;
        this.repairOrderNumber = str;
        this.invoiceStatus = invoiceStatus;
        this.vendorID = l5;
        this.vendorName = str2;
        this.invoiceNumber = str3;
        this.invoiceAmount = d;
        this.isProcessing = InvoiceScanStatus.INSTANCE.fromString(invoiceStatus) == InvoiceScanStatus.Processing;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceScanHeader self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.invoiceScanID != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.invoiceScanID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.invoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.invoiceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.invoiceExtractID != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.invoiceExtractID);
        }
        output.encodeSerializableElement(serialDesc, 3, LocalDateTimeSerializer.INSTANCE, self.createdDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.modifiedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LocalDateTimeSerializer.INSTANCE, self.modifiedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.receivedDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LocalDateTimeSerializer.INSTANCE, self.receivedDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.repairOrderID != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.repairOrderID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        output.encodeStringElement(serialDesc, 8, self.invoiceStatus);
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.vendorID != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, LongSerializer.INSTANCE, self.vendorID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.vendorName != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.vendorName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.invoiceNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.invoiceNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.invoiceAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, DoubleSerializer.INSTANCE, self.invoiceAmount);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13)) {
            if (self.isProcessing == (InvoiceScanStatus.INSTANCE.fromString(self.invoiceStatus) == InvoiceScanStatus.Processing)) {
                return;
            }
        }
        output.encodeBooleanElement(serialDesc, 13, self.isProcessing);
    }

    public /* synthetic */ InvoiceScanHeader(Long l, Long l2, Long l3, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, Long l4, String str, String str2, Long l5, String str3, String str4, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3, localDateTime, (i & 16) != 0 ? null : localDateTime2, (i & 32) != 0 ? null : localDateTime3, (i & 64) != 0 ? null : l4, (i & 128) != 0 ? null : str, str2, (i & 512) != 0 ? null : l5, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : d);
    }

    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getInvoiceStatus() {
        return this.invoiceStatus;
    }

    public final Long getVendorID() {
        return this.vendorID;
    }

    public final String getVendorName() {
        return this.vendorName;
    }

    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final Double getInvoiceAmount() {
        return this.invoiceAmount;
    }

    /* JADX INFO: renamed from: isProcessing, reason: from getter */
    public final boolean getIsProcessing() {
        return this.isProcessing;
    }
}
