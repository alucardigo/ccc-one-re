package com.cccis.cccone.domainObjects.rfcloud.repairOrder;

import androidx.core.app.FrameMetricsAggregator;
import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.xrfmobile.core.math.Double_ExtKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: RepairOrderPartInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0002EFBQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012Bk\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003Jj\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u00107J\u0014\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\tHÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0001¢\u0006\u0002\bDR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010\u001bR\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010\u001bR\u0011\u0010+\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010\u001b¨\u0006G"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "", "partNumber", "", "partDescription", "unitListPrice", "", "unitCost", "estimateUniqueSequenceNumber", "", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "repairOrderItemID", "", "repairOrderQuantity", "", "receivedQuantity", "<init>", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;JSS)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;DDLjava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;JSSLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPartNumber", "()Ljava/lang/String;", "getPartDescription", "getUnitListPrice", "()D", "getUnitCost", "getEstimateUniqueSequenceNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getRepairOrderItemID", "()J", "getRepairOrderQuantity", "()S", "getReceivedQuantity", "extendedCost", "getExtendedCost", "marginCost", "getMarginCost", "vendorDiscountPercent", "getVendorDiscountPercent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;JSS)Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RepairOrderPartInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Account account;
    private final Integer estimateUniqueSequenceNumber;
    private final String partDescription;
    private final String partNumber;
    private final short receivedQuantity;
    private final long repairOrderItemID;
    private final short repairOrderQuantity;
    private final double unitCost;
    private final double unitListPrice;

    public static /* synthetic */ RepairOrderPartInfo copy$default(RepairOrderPartInfo repairOrderPartInfo, String str, String str2, double d, double d2, Integer num, Account account, long j, short s, short s2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = repairOrderPartInfo.partNumber;
        }
        if ((i & 2) != 0) {
            str2 = repairOrderPartInfo.partDescription;
        }
        if ((i & 4) != 0) {
            d = repairOrderPartInfo.unitListPrice;
        }
        if ((i & 8) != 0) {
            d2 = repairOrderPartInfo.unitCost;
        }
        if ((i & 16) != 0) {
            num = repairOrderPartInfo.estimateUniqueSequenceNumber;
        }
        if ((i & 32) != 0) {
            account = repairOrderPartInfo.account;
        }
        if ((i & 64) != 0) {
            j = repairOrderPartInfo.repairOrderItemID;
        }
        if ((i & 128) != 0) {
            s = repairOrderPartInfo.repairOrderQuantity;
        }
        if ((i & 256) != 0) {
            s2 = repairOrderPartInfo.receivedQuantity;
        }
        long j2 = j;
        Integer num2 = num;
        double d3 = d2;
        double d4 = d;
        return repairOrderPartInfo.copy(str, str2, d4, d3, num2, account, j2, s, s2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getEstimateUniqueSequenceNumber() {
        return this.estimateUniqueSequenceNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final short getRepairOrderQuantity() {
        return this.repairOrderQuantity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final short getReceivedQuantity() {
        return this.receivedQuantity;
    }

    public final RepairOrderPartInfo copy(String partNumber, String partDescription, double unitListPrice, double unitCost, Integer estimateUniqueSequenceNumber, Account account, long repairOrderItemID, short repairOrderQuantity, short receivedQuantity) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        return new RepairOrderPartInfo(partNumber, partDescription, unitListPrice, unitCost, estimateUniqueSequenceNumber, account, repairOrderItemID, repairOrderQuantity, receivedQuantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairOrderPartInfo)) {
            return false;
        }
        RepairOrderPartInfo repairOrderPartInfo = (RepairOrderPartInfo) other;
        return Intrinsics.areEqual(this.partNumber, repairOrderPartInfo.partNumber) && Intrinsics.areEqual(this.partDescription, repairOrderPartInfo.partDescription) && Double.compare(this.unitListPrice, repairOrderPartInfo.unitListPrice) == 0 && Double.compare(this.unitCost, repairOrderPartInfo.unitCost) == 0 && Intrinsics.areEqual(this.estimateUniqueSequenceNumber, repairOrderPartInfo.estimateUniqueSequenceNumber) && Intrinsics.areEqual(this.account, repairOrderPartInfo.account) && this.repairOrderItemID == repairOrderPartInfo.repairOrderItemID && this.repairOrderQuantity == repairOrderPartInfo.repairOrderQuantity && this.receivedQuantity == repairOrderPartInfo.receivedQuantity;
    }

    public int hashCode() {
        int iHashCode = ((((((this.partNumber.hashCode() * 31) + this.partDescription.hashCode()) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31;
        Integer num = this.estimateUniqueSequenceNumber;
        return ((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.account.hashCode()) * 31) + Long.hashCode(this.repairOrderItemID)) * 31) + Short.hashCode(this.repairOrderQuantity)) * 31) + Short.hashCode(this.receivedQuantity);
    }

    public String toString() {
        return "RepairOrderPartInfo(partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", estimateUniqueSequenceNumber=" + this.estimateUniqueSequenceNumber + ", account=" + this.account + ", repairOrderItemID=" + this.repairOrderItemID + ", repairOrderQuantity=" + ((int) this.repairOrderQuantity) + ", receivedQuantity=" + ((int) this.receivedQuantity) + ")";
    }

    /* JADX INFO: compiled from: RepairOrderPartInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RepairOrderPartInfo> serializer() {
            return RepairOrderPartInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RepairOrderPartInfo(int i, String str, String str2, double d, double d2, Integer num, Account account, long j, short s, short s2, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & FrameMetricsAggregator.EVERY_DURATION)) {
            PluginExceptionsKt.throwMissingFieldException(i, FrameMetricsAggregator.EVERY_DURATION, RepairOrderPartInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.partNumber = str;
        this.partDescription = str2;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.estimateUniqueSequenceNumber = num;
        this.account = account;
        this.repairOrderItemID = j;
        this.repairOrderQuantity = s;
        this.receivedQuantity = s2;
    }

    public RepairOrderPartInfo(String partNumber, String partDescription, double d, double d2, Integer num, Account account, long j, short s, short s2) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.estimateUniqueSequenceNumber = num;
        this.account = account;
        this.repairOrderItemID = j;
        this.repairOrderQuantity = s;
        this.receivedQuantity = s2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(RepairOrderPartInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.partNumber);
        output.encodeStringElement(serialDesc, 1, self.partDescription);
        output.encodeDoubleElement(serialDesc, 2, self.unitListPrice);
        output.encodeDoubleElement(serialDesc, 3, self.unitCost);
        output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.estimateUniqueSequenceNumber);
        output.encodeSerializableElement(serialDesc, 5, Account$$serializer.INSTANCE, self.account);
        output.encodeLongElement(serialDesc, 6, self.repairOrderItemID);
        output.encodeShortElement(serialDesc, 7, self.repairOrderQuantity);
        output.encodeShortElement(serialDesc, 8, self.receivedQuantity);
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final double getUnitCost() {
        return this.unitCost;
    }

    public final Integer getEstimateUniqueSequenceNumber() {
        return this.estimateUniqueSequenceNumber;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final short getRepairOrderQuantity() {
        return this.repairOrderQuantity;
    }

    public final short getReceivedQuantity() {
        return this.receivedQuantity;
    }

    public final double getExtendedCost() {
        return ((double) this.receivedQuantity) * this.unitCost;
    }

    public final double getMarginCost() {
        return (this.unitListPrice * ((double) this.receivedQuantity)) - getExtendedCost();
    }

    public final double getVendorDiscountPercent() {
        double d = this.unitListPrice;
        if (d == 0.0d) {
            return 0.0d;
        }
        return Double_ExtKt.roundTo(1.0d - (this.unitCost / d), 3);
    }
}
