package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: RepairOrderPartItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0002UVB\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bB§\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001a\u0010\u001fJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010&J\t\u0010:\u001a\u00020\tHÆ\u0003J\t\u0010;\u001a\u00020\tHÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u0011HÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0011HÆ\u0003J\t\u0010B\u001a\u00020\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0017HÆ\u0003J\t\u0010E\u001a\u00020\u0017HÆ\u0003J\t\u0010F\u001a\u00020\u0017HÆ\u0003J²\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0017HÆ\u0001¢\u0006\u0002\u0010HJ\u0014\u0010I\u001a\u00020\u00172\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010K\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010L\u001a\u00020\tHÖ\u0081\u0004J%\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00002\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SH\u0001¢\u0006\u0002\bTR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00106R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u00106R\u0011\u0010\u0019\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u00106¨\u0006W"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "", "roPartInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "repairOrderItemID", "", "lineNumber", "", "partNumber", "", "partDescription", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "receiveQuantity", "", "repairOrderQuantity", "unitListPrice", "", "unitCost", "extendedCost", "marginCost", "vendorDiscountPercentage", "isFlagged", "", "isError", "isReceived", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;SSDDDDDZZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;SSDDDDDZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRoPartInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "getRepairOrderItemID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPartNumber", "()Ljava/lang/String;", "getPartDescription", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getReceiveQuantity", "()S", "getRepairOrderQuantity", "getUnitListPrice", "()D", "getUnitCost", "getExtendedCost", "getMarginCost", "getVendorDiscountPercentage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;SSDDDDDZZZ)Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RepairOrderPartItemModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Account account;
    private final double extendedCost;
    private final boolean isError;
    private final boolean isFlagged;
    private final boolean isReceived;
    private final Integer lineNumber;
    private final double marginCost;
    private final String partDescription;
    private final String partNumber;
    private final short receiveQuantity;
    private final Long repairOrderItemID;
    private final short repairOrderQuantity;
    private final RepairOrderPartInfo roPartInfo;
    private final double unitCost;
    private final double unitListPrice;
    private final double vendorDiscountPercentage;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RepairOrderPartInfo getRoPartInfo() {
        return this.roPartInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getExtendedCost() {
        return this.extendedCost;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getMarginCost() {
        return this.marginCost;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getVendorDiscountPercentage() {
        return this.vendorDiscountPercentage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsFlagged() {
        return this.isFlagged;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsReceived() {
        return this.isReceived;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final short getReceiveQuantity() {
        return this.receiveQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final short getRepairOrderQuantity() {
        return this.repairOrderQuantity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final RepairOrderPartItemModel copy(RepairOrderPartInfo roPartInfo, Long repairOrderItemID, Integer lineNumber, String partNumber, String partDescription, Account account, short receiveQuantity, short repairOrderQuantity, double unitListPrice, double unitCost, double extendedCost, double marginCost, double vendorDiscountPercentage, boolean isFlagged, boolean isError, boolean isReceived) {
        Intrinsics.checkNotNullParameter(roPartInfo, "roPartInfo");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        return new RepairOrderPartItemModel(roPartInfo, repairOrderItemID, lineNumber, partNumber, partDescription, account, receiveQuantity, repairOrderQuantity, unitListPrice, unitCost, extendedCost, marginCost, vendorDiscountPercentage, isFlagged, isError, isReceived);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairOrderPartItemModel)) {
            return false;
        }
        RepairOrderPartItemModel repairOrderPartItemModel = (RepairOrderPartItemModel) other;
        return Intrinsics.areEqual(this.roPartInfo, repairOrderPartItemModel.roPartInfo) && Intrinsics.areEqual(this.repairOrderItemID, repairOrderPartItemModel.repairOrderItemID) && Intrinsics.areEqual(this.lineNumber, repairOrderPartItemModel.lineNumber) && Intrinsics.areEqual(this.partNumber, repairOrderPartItemModel.partNumber) && Intrinsics.areEqual(this.partDescription, repairOrderPartItemModel.partDescription) && Intrinsics.areEqual(this.account, repairOrderPartItemModel.account) && this.receiveQuantity == repairOrderPartItemModel.receiveQuantity && this.repairOrderQuantity == repairOrderPartItemModel.repairOrderQuantity && Double.compare(this.unitListPrice, repairOrderPartItemModel.unitListPrice) == 0 && Double.compare(this.unitCost, repairOrderPartItemModel.unitCost) == 0 && Double.compare(this.extendedCost, repairOrderPartItemModel.extendedCost) == 0 && Double.compare(this.marginCost, repairOrderPartItemModel.marginCost) == 0 && Double.compare(this.vendorDiscountPercentage, repairOrderPartItemModel.vendorDiscountPercentage) == 0 && this.isFlagged == repairOrderPartItemModel.isFlagged && this.isError == repairOrderPartItemModel.isError && this.isReceived == repairOrderPartItemModel.isReceived;
    }

    public int hashCode() {
        int iHashCode = this.roPartInfo.hashCode() * 31;
        Long l = this.repairOrderItemID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.lineNumber;
        return ((((((((((((((((((((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + this.account.hashCode()) * 31) + Short.hashCode(this.receiveQuantity)) * 31) + Short.hashCode(this.repairOrderQuantity)) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31) + Double.hashCode(this.extendedCost)) * 31) + Double.hashCode(this.marginCost)) * 31) + Double.hashCode(this.vendorDiscountPercentage)) * 31) + Boolean.hashCode(this.isFlagged)) * 31) + Boolean.hashCode(this.isError)) * 31) + Boolean.hashCode(this.isReceived);
    }

    public String toString() {
        RepairOrderPartInfo repairOrderPartInfo = this.roPartInfo;
        Long l = this.repairOrderItemID;
        Integer num = this.lineNumber;
        String str = this.partNumber;
        String str2 = this.partDescription;
        Account account = this.account;
        short s = this.receiveQuantity;
        short s2 = this.repairOrderQuantity;
        return "RepairOrderPartItemModel(roPartInfo=" + repairOrderPartInfo + ", repairOrderItemID=" + l + ", lineNumber=" + num + ", partNumber=" + str + ", partDescription=" + str2 + ", account=" + account + ", receiveQuantity=" + ((int) s) + ", repairOrderQuantity=" + ((int) s2) + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", extendedCost=" + this.extendedCost + ", marginCost=" + this.marginCost + ", vendorDiscountPercentage=" + this.vendorDiscountPercentage + ", isFlagged=" + this.isFlagged + ", isError=" + this.isError + ", isReceived=" + this.isReceived + ")";
    }

    public /* synthetic */ RepairOrderPartItemModel(int i, RepairOrderPartInfo repairOrderPartInfo, Long l, Integer num, String str, String str2, Account account, short s, short s2, double d, double d2, double d3, double d4, double d5, boolean z, boolean z2, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        if (8185 != (i & 8185)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8185, RepairOrderPartItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.roPartInfo = repairOrderPartInfo;
        if ((i & 2) == 0) {
            this.repairOrderItemID = null;
        } else {
            this.repairOrderItemID = l;
        }
        if ((i & 4) == 0) {
            this.lineNumber = null;
        } else {
            this.lineNumber = num;
        }
        this.partNumber = str;
        this.partDescription = str2;
        this.account = account;
        this.receiveQuantity = s;
        this.repairOrderQuantity = s2;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.extendedCost = d3;
        this.marginCost = d4;
        this.vendorDiscountPercentage = d5;
        if ((i & 8192) == 0) {
            this.isFlagged = false;
        } else {
            this.isFlagged = z;
        }
        if ((i & 16384) == 0) {
            this.isError = false;
        } else {
            this.isError = z2;
        }
        if ((i & 32768) == 0) {
            this.isReceived = false;
        } else {
            this.isReceived = z3;
        }
    }

    public RepairOrderPartItemModel(RepairOrderPartInfo roPartInfo, Long l, Integer num, String partNumber, String partDescription, Account account, short s, short s2, double d, double d2, double d3, double d4, double d5, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(roPartInfo, "roPartInfo");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        this.roPartInfo = roPartInfo;
        this.repairOrderItemID = l;
        this.lineNumber = num;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.account = account;
        this.receiveQuantity = s;
        this.repairOrderQuantity = s2;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.extendedCost = d3;
        this.marginCost = d4;
        this.vendorDiscountPercentage = d5;
        this.isFlagged = z;
        this.isError = z2;
        this.isReceived = z3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(RepairOrderPartItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, RepairOrderPartInfo$$serializer.INSTANCE, self.roPartInfo);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairOrderItemID != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.repairOrderItemID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.lineNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.lineNumber);
        }
        output.encodeStringElement(serialDesc, 3, self.partNumber);
        output.encodeStringElement(serialDesc, 4, self.partDescription);
        output.encodeSerializableElement(serialDesc, 5, Account$$serializer.INSTANCE, self.account);
        output.encodeShortElement(serialDesc, 6, self.receiveQuantity);
        output.encodeShortElement(serialDesc, 7, self.repairOrderQuantity);
        output.encodeDoubleElement(serialDesc, 8, self.unitListPrice);
        output.encodeDoubleElement(serialDesc, 9, self.unitCost);
        output.encodeDoubleElement(serialDesc, 10, self.extendedCost);
        output.encodeDoubleElement(serialDesc, 11, self.marginCost);
        output.encodeDoubleElement(serialDesc, 12, self.vendorDiscountPercentage);
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.isFlagged) {
            output.encodeBooleanElement(serialDesc, 13, self.isFlagged);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.isError) {
            output.encodeBooleanElement(serialDesc, 14, self.isError);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.isReceived) {
            output.encodeBooleanElement(serialDesc, 15, self.isReceived);
        }
    }

    public /* synthetic */ RepairOrderPartItemModel(RepairOrderPartInfo repairOrderPartInfo, Long l, Integer num, String str, String str2, Account account, short s, short s2, double d, double d2, double d3, double d4, double d5, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(repairOrderPartInfo, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : num, str, str2, account, s, s2, d, d2, d3, d4, d5, (i & 8192) != 0 ? false : z, (i & 16384) != 0 ? false : z2, (i & 32768) != 0 ? false : z3);
    }

    public final RepairOrderPartInfo getRoPartInfo() {
        return this.roPartInfo;
    }

    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final short getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final short getRepairOrderQuantity() {
        return this.repairOrderQuantity;
    }

    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final double getUnitCost() {
        return this.unitCost;
    }

    public final double getExtendedCost() {
        return this.extendedCost;
    }

    public final double getMarginCost() {
        return this.marginCost;
    }

    public final double getVendorDiscountPercentage() {
        return this.vendorDiscountPercentage;
    }

    public final boolean isFlagged() {
        return this.isFlagged;
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean isReceived() {
        return this.isReceived;
    }

    /* JADX INFO: compiled from: RepairOrderPartItemModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel$Companion;", "", "<init>", "()V", "fromRepairOrderPart", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", PartDetailViewKt.REPAIR_ORDER_PART_KEY, "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "vendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RepairOrderPartItemModel> serializer() {
            return RepairOrderPartItemModel$$serializer.INSTANCE;
        }

        public static /* synthetic */ RepairOrderPartItemModel fromRepairOrderPart$default(Companion companion, RepairOrderPartInfo repairOrderPartInfo, Vendor vendor, int i, Object obj) {
            if ((i & 2) != 0) {
                vendor = null;
            }
            return companion.fromRepairOrderPart(repairOrderPartInfo, vendor);
        }

        public final RepairOrderPartItemModel fromRepairOrderPart(RepairOrderPartInfo repairOrderPart, Vendor vendor) {
            Intrinsics.checkNotNullParameter(repairOrderPart, "repairOrderPart");
            long repairOrderItemID = repairOrderPart.getRepairOrderItemID();
            Integer estimateUniqueSequenceNumber = repairOrderPart.getEstimateUniqueSequenceNumber();
            String partNumber = repairOrderPart.getPartNumber();
            String partDescription = repairOrderPart.getPartDescription();
            short receivedQuantity = repairOrderPart.getReceivedQuantity();
            short repairOrderQuantity = repairOrderPart.getRepairOrderQuantity();
            double unitListPrice = repairOrderPart.getUnitListPrice();
            double unitCost = repairOrderPart.getUnitCost();
            double extendedCost = repairOrderPart.getExtendedCost();
            return new RepairOrderPartItemModel(repairOrderPart, Long.valueOf(repairOrderItemID), estimateUniqueSequenceNumber, partNumber, partDescription, repairOrderPart.getAccount(), receivedQuantity, repairOrderQuantity, unitListPrice, unitCost, extendedCost, repairOrderPart.getMarginCost(), vendor != null ? vendor.getDiscountPercent() : 0.0d, false, false, false, 57344, (DefaultConstructorMarker) null);
        }
    }
}
