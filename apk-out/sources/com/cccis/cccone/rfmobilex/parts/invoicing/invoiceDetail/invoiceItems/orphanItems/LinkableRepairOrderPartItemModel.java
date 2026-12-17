package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel$$serializer;
import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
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
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: LinkableRepairOrderPartsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002@ABG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010Bo\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u000f\u0010\u0016J\u0006\u0010)\u001a\u00020\u0007J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003JY\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0012HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0007HÖ\u0081\u0004J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b&\u0010\u001cR\u0011\u0010'\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u001c¨\u0006B"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartItemModel;", "", "roItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "repairOrderItemID", "", "lineNumber", "", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "partNumber", "partDescription", "unitListPrice", "", "unitCost", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;JLjava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;DD)V", "seen0", "", "partTypeWithPartNumber", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;JLjava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRoItem", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "getRepairOrderItemID", "()J", "getLineNumber", "()Ljava/lang/String;", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getPartNumber", "getPartDescription", "getUnitListPrice", "()D", "getUnitCost", "getPartTypeWithPartNumber", "unitListPriceFormatted", "getUnitListPriceFormatted", "unitCostFormatted", "getUnitCostFormatted", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class LinkableRepairOrderPartItemModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Account account;
    private final String lineNumber;
    private final String partDescription;
    private final String partNumber;
    private final String partTypeWithPartNumber;
    private final long repairOrderItemID;
    private final RepairOrderPartItemModel roItem;
    private final double unitCost;
    private final double unitListPrice;

    public static /* synthetic */ LinkableRepairOrderPartItemModel copy$default(LinkableRepairOrderPartItemModel linkableRepairOrderPartItemModel, RepairOrderPartItemModel repairOrderPartItemModel, long j, String str, Account account, String str2, String str3, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            repairOrderPartItemModel = linkableRepairOrderPartItemModel.roItem;
        }
        if ((i & 2) != 0) {
            j = linkableRepairOrderPartItemModel.repairOrderItemID;
        }
        if ((i & 4) != 0) {
            str = linkableRepairOrderPartItemModel.lineNumber;
        }
        if ((i & 8) != 0) {
            account = linkableRepairOrderPartItemModel.account;
        }
        if ((i & 16) != 0) {
            str2 = linkableRepairOrderPartItemModel.partNumber;
        }
        if ((i & 32) != 0) {
            str3 = linkableRepairOrderPartItemModel.partDescription;
        }
        if ((i & 64) != 0) {
            d = linkableRepairOrderPartItemModel.unitListPrice;
        }
        if ((i & 128) != 0) {
            d2 = linkableRepairOrderPartItemModel.unitCost;
        }
        double d3 = d2;
        double d4 = d;
        return linkableRepairOrderPartItemModel.copy(repairOrderPartItemModel, j, str, account, str2, str3, d4, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RepairOrderPartItemModel getRoItem() {
        return this.roItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    public final LinkableRepairOrderPartItemModel copy(RepairOrderPartItemModel roItem, long repairOrderItemID, String lineNumber, Account account, String partNumber, String partDescription, double unitListPrice, double unitCost) {
        Intrinsics.checkNotNullParameter(roItem, "roItem");
        Intrinsics.checkNotNullParameter(lineNumber, "lineNumber");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        return new LinkableRepairOrderPartItemModel(roItem, repairOrderItemID, lineNumber, account, partNumber, partDescription, unitListPrice, unitCost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkableRepairOrderPartItemModel)) {
            return false;
        }
        LinkableRepairOrderPartItemModel linkableRepairOrderPartItemModel = (LinkableRepairOrderPartItemModel) other;
        return Intrinsics.areEqual(this.roItem, linkableRepairOrderPartItemModel.roItem) && this.repairOrderItemID == linkableRepairOrderPartItemModel.repairOrderItemID && Intrinsics.areEqual(this.lineNumber, linkableRepairOrderPartItemModel.lineNumber) && Intrinsics.areEqual(this.account, linkableRepairOrderPartItemModel.account) && Intrinsics.areEqual(this.partNumber, linkableRepairOrderPartItemModel.partNumber) && Intrinsics.areEqual(this.partDescription, linkableRepairOrderPartItemModel.partDescription) && Double.compare(this.unitListPrice, linkableRepairOrderPartItemModel.unitListPrice) == 0 && Double.compare(this.unitCost, linkableRepairOrderPartItemModel.unitCost) == 0;
    }

    public int hashCode() {
        return (((((((((((((this.roItem.hashCode() * 31) + Long.hashCode(this.repairOrderItemID)) * 31) + this.lineNumber.hashCode()) * 31) + this.account.hashCode()) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost);
    }

    public String toString() {
        return "LinkableRepairOrderPartItemModel(roItem=" + this.roItem + ", repairOrderItemID=" + this.repairOrderItemID + ", lineNumber=" + this.lineNumber + ", account=" + this.account + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ")";
    }

    public /* synthetic */ LinkableRepairOrderPartItemModel(int i, RepairOrderPartItemModel repairOrderPartItemModel, long j, String str, Account account, String str2, String str3, double d, double d2, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (255 != (i & 255)) {
            PluginExceptionsKt.throwMissingFieldException(i, 255, LinkableRepairOrderPartItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.roItem = repairOrderPartItemModel;
        this.repairOrderItemID = j;
        this.lineNumber = str;
        this.account = account;
        this.partNumber = str2;
        this.partDescription = str3;
        this.unitListPrice = d;
        this.unitCost = d2;
        if ((i & 256) != 0) {
            this.partTypeWithPartNumber = str4;
            return;
        }
        this.partTypeWithPartNumber = account.getName() + " | " + str2;
    }

    public LinkableRepairOrderPartItemModel(RepairOrderPartItemModel roItem, long j, String lineNumber, Account account, String partNumber, String partDescription, double d, double d2) {
        Intrinsics.checkNotNullParameter(roItem, "roItem");
        Intrinsics.checkNotNullParameter(lineNumber, "lineNumber");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        this.roItem = roItem;
        this.repairOrderItemID = j;
        this.lineNumber = lineNumber;
        this.account = account;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.partTypeWithPartNumber = account.getName() + " | " + partNumber;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(LinkableRepairOrderPartItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, RepairOrderPartItemModel$$serializer.INSTANCE, self.roItem);
        output.encodeLongElement(serialDesc, 1, self.repairOrderItemID);
        output.encodeStringElement(serialDesc, 2, self.lineNumber);
        output.encodeSerializableElement(serialDesc, 3, Account$$serializer.INSTANCE, self.account);
        output.encodeStringElement(serialDesc, 4, self.partNumber);
        output.encodeStringElement(serialDesc, 5, self.partDescription);
        output.encodeDoubleElement(serialDesc, 6, self.unitListPrice);
        output.encodeDoubleElement(serialDesc, 7, self.unitCost);
        if (!output.shouldEncodeElementDefault(serialDesc, 8)) {
            if (Intrinsics.areEqual(self.partTypeWithPartNumber, self.account.getName() + " | " + self.partNumber)) {
                return;
            }
        }
        output.encodeStringElement(serialDesc, 8, self.partTypeWithPartNumber);
    }

    public final RepairOrderPartItemModel getRoItem() {
        return this.roItem;
    }

    public final long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final String getLineNumber() {
        return this.lineNumber;
    }

    public final Account getAccount() {
        return this.account;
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

    public final String getPartTypeWithPartNumber() {
        return this.partTypeWithPartNumber;
    }

    public final String getUnitListPriceFormatted() {
        return new CurrencyFormatter().format(this.unitListPrice);
    }

    public final String getUnitCostFormatted() {
        return new CurrencyFormatter().format(this.unitCost);
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: LinkableRepairOrderPartsModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartItemModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartItemModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<LinkableRepairOrderPartItemModel> serializer() {
            return LinkableRepairOrderPartItemModel$$serializer.INSTANCE;
        }

        public final LinkableRepairOrderPartItemModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (LinkableRepairOrderPartItemModel) companion.decodeFromString(LinkableRepairOrderPartItemModel.INSTANCE.serializer(), json);
        }
    }
}
