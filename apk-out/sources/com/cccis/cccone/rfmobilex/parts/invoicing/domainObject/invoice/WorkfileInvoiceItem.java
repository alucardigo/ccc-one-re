package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkfileInvoiceItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 a2\u00020\u0001:\u0002`aB¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0019BÁ\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u001b\u001a\u00020\u0010\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0018\u0010\u001eJ\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010E\u001a\u00020\tHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010H\u001a\u00020\u000eHÆ\u0003J\t\u0010I\u001a\u00020\u0010HÆ\u0003J\t\u0010J\u001a\u00020\u0010HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00102J\u0010\u0010L\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010N\u001a\u00020\u0010HÆ\u0003J\t\u0010O\u001a\u00020\u000bHÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00109JÊ\u0001\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010RJ\u0014\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010V\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010W\u001a\u00020\u000bHÖ\u0081\u0004J%\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00002\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^H\u0001¢\u0006\u0002\b_R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u00103\u001a\u0004\b4\u00102R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0011\u0010\u001b\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010<\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b=\u0010/R\u0011\u0010>\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b?\u0010/¨\u0006b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "", "invoiceItemID", "", "invoiceID", "repairOrderItemID", "purchaseOrderItemID", "poItemIDLinkedToRo", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "partNumber", "", "partDescription", "receiveQuantity", "", "unitListPrice", "", "unitCost", "repairOrderListAmount", "repairOrderSaleAmount", "repairOrderItemDescription", "vendorDiscountPercent", "clientItemCorrellationGuid", "lineNumber", "<init>", "(JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;)V", "seen0", "extendedCost", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;DLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceItemID", "()J", "getInvoiceID", "getRepairOrderItemID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPurchaseOrderItemID", "getPoItemIDLinkedToRo", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getPartNumber", "()Ljava/lang/String;", "getPartDescription", "getReceiveQuantity", "()I", "getUnitListPrice", "()D", "getUnitCost", "getRepairOrderListAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRepairOrderSaleAmount", "getRepairOrderItemDescription", "getVendorDiscountPercent", "getClientItemCorrellationGuid", "getLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExtendedCost", "marginPrice", "getMarginPrice", "discountPercent", "getDiscountPercent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileInvoiceItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Account account;
    private final String clientItemCorrellationGuid;
    private final double extendedCost;
    private final long invoiceID;
    private final long invoiceItemID;
    private final Integer lineNumber;
    private final String partDescription;
    private final String partNumber;
    private final Long poItemIDLinkedToRo;
    private final Long purchaseOrderItemID;
    private final int receiveQuantity;
    private final String repairOrderItemDescription;
    private final Long repairOrderItemID;
    private final Double repairOrderListAmount;
    private final Double repairOrderSaleAmount;
    private final double unitCost;
    private final double unitListPrice;
    private final double vendorDiscountPercent;

    public static /* synthetic */ WorkfileInvoiceItem copy$default(WorkfileInvoiceItem workfileInvoiceItem, long j, long j2, Long l, Long l2, Long l3, Account account, String str, String str2, int i, double d, double d2, Double d3, Double d4, String str3, double d5, String str4, Integer num, int i2, Object obj) {
        long j3 = (i2 & 1) != 0 ? workfileInvoiceItem.invoiceItemID : j;
        long j4 = (i2 & 2) != 0 ? workfileInvoiceItem.invoiceID : j2;
        Long l4 = (i2 & 4) != 0 ? workfileInvoiceItem.repairOrderItemID : l;
        Long l5 = (i2 & 8) != 0 ? workfileInvoiceItem.purchaseOrderItemID : l2;
        Long l6 = (i2 & 16) != 0 ? workfileInvoiceItem.poItemIDLinkedToRo : l3;
        Account account2 = (i2 & 32) != 0 ? workfileInvoiceItem.account : account;
        String str5 = (i2 & 64) != 0 ? workfileInvoiceItem.partNumber : str;
        String str6 = (i2 & 128) != 0 ? workfileInvoiceItem.partDescription : str2;
        int i3 = (i2 & 256) != 0 ? workfileInvoiceItem.receiveQuantity : i;
        double d6 = (i2 & 512) != 0 ? workfileInvoiceItem.unitListPrice : d;
        double d7 = (i2 & 1024) != 0 ? workfileInvoiceItem.unitCost : d2;
        Double d8 = (i2 & 2048) != 0 ? workfileInvoiceItem.repairOrderListAmount : d3;
        return workfileInvoiceItem.copy(j3, j4, l4, l5, l6, account2, str5, str6, i3, d6, d7, d8, (i2 & 4096) != 0 ? workfileInvoiceItem.repairOrderSaleAmount : d4, (i2 & 8192) != 0 ? workfileInvoiceItem.repairOrderItemDescription : str3, (i2 & 16384) != 0 ? workfileInvoiceItem.vendorDiscountPercent : d5, (i2 & 32768) != 0 ? workfileInvoiceItem.clientItemCorrellationGuid : str4, (i2 & 65536) != 0 ? workfileInvoiceItem.lineNumber : num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInvoiceItemID() {
        return this.invoiceItemID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getRepairOrderListAmount() {
        return this.repairOrderListAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getRepairOrderSaleAmount() {
        return this.repairOrderSaleAmount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRepairOrderItemDescription() {
        return this.repairOrderItemDescription;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getClientItemCorrellationGuid() {
        return this.clientItemCorrellationGuid;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getPoItemIDLinkedToRo() {
        return this.poItemIDLinkedToRo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final WorkfileInvoiceItem copy(long invoiceItemID, long invoiceID, Long repairOrderItemID, Long purchaseOrderItemID, Long poItemIDLinkedToRo, Account account, String partNumber, String partDescription, int receiveQuantity, double unitListPrice, double unitCost, Double repairOrderListAmount, Double repairOrderSaleAmount, String repairOrderItemDescription, double vendorDiscountPercent, String clientItemCorrellationGuid, Integer lineNumber) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(clientItemCorrellationGuid, "clientItemCorrellationGuid");
        return new WorkfileInvoiceItem(invoiceItemID, invoiceID, repairOrderItemID, purchaseOrderItemID, poItemIDLinkedToRo, account, partNumber, partDescription, receiveQuantity, unitListPrice, unitCost, repairOrderListAmount, repairOrderSaleAmount, repairOrderItemDescription, vendorDiscountPercent, clientItemCorrellationGuid, lineNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileInvoiceItem)) {
            return false;
        }
        WorkfileInvoiceItem workfileInvoiceItem = (WorkfileInvoiceItem) other;
        return this.invoiceItemID == workfileInvoiceItem.invoiceItemID && this.invoiceID == workfileInvoiceItem.invoiceID && Intrinsics.areEqual(this.repairOrderItemID, workfileInvoiceItem.repairOrderItemID) && Intrinsics.areEqual(this.purchaseOrderItemID, workfileInvoiceItem.purchaseOrderItemID) && Intrinsics.areEqual(this.poItemIDLinkedToRo, workfileInvoiceItem.poItemIDLinkedToRo) && Intrinsics.areEqual(this.account, workfileInvoiceItem.account) && Intrinsics.areEqual(this.partNumber, workfileInvoiceItem.partNumber) && Intrinsics.areEqual(this.partDescription, workfileInvoiceItem.partDescription) && this.receiveQuantity == workfileInvoiceItem.receiveQuantity && Double.compare(this.unitListPrice, workfileInvoiceItem.unitListPrice) == 0 && Double.compare(this.unitCost, workfileInvoiceItem.unitCost) == 0 && Intrinsics.areEqual((Object) this.repairOrderListAmount, (Object) workfileInvoiceItem.repairOrderListAmount) && Intrinsics.areEqual((Object) this.repairOrderSaleAmount, (Object) workfileInvoiceItem.repairOrderSaleAmount) && Intrinsics.areEqual(this.repairOrderItemDescription, workfileInvoiceItem.repairOrderItemDescription) && Double.compare(this.vendorDiscountPercent, workfileInvoiceItem.vendorDiscountPercent) == 0 && Intrinsics.areEqual(this.clientItemCorrellationGuid, workfileInvoiceItem.clientItemCorrellationGuid) && Intrinsics.areEqual(this.lineNumber, workfileInvoiceItem.lineNumber);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.invoiceItemID) * 31) + Long.hashCode(this.invoiceID)) * 31;
        Long l = this.repairOrderItemID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.purchaseOrderItemID;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.poItemIDLinkedToRo;
        int iHashCode4 = (((iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31) + this.account.hashCode()) * 31;
        String str = this.partNumber;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.partDescription;
        int iHashCode6 = (((((((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.receiveQuantity)) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31;
        Double d = this.repairOrderListAmount;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.repairOrderSaleAmount;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str3 = this.repairOrderItemDescription;
        int iHashCode9 = (((((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31) + Double.hashCode(this.vendorDiscountPercent)) * 31) + this.clientItemCorrellationGuid.hashCode()) * 31;
        Integer num = this.lineNumber;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileInvoiceItem(invoiceItemID=" + this.invoiceItemID + ", invoiceID=" + this.invoiceID + ", repairOrderItemID=" + this.repairOrderItemID + ", purchaseOrderItemID=" + this.purchaseOrderItemID + ", poItemIDLinkedToRo=" + this.poItemIDLinkedToRo + ", account=" + this.account + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", receiveQuantity=" + this.receiveQuantity + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", repairOrderListAmount=" + this.repairOrderListAmount + ", repairOrderSaleAmount=" + this.repairOrderSaleAmount + ", repairOrderItemDescription=" + this.repairOrderItemDescription + ", vendorDiscountPercent=" + this.vendorDiscountPercent + ", clientItemCorrellationGuid=" + this.clientItemCorrellationGuid + ", lineNumber=" + this.lineNumber + ")";
    }

    /* JADX INFO: compiled from: WorkfileInvoiceItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileInvoiceItem> serializer() {
            return WorkfileInvoiceItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkfileInvoiceItem(int i, long j, long j2, Long l, Long l2, Long l3, Account account, String str, String str2, int i2, double d, double d2, Double d3, Double d4, String str3, double d5, String str4, Integer num, double d6, SerializationConstructorMarker serializationConstructorMarker) {
        if (131071 != (i & 131071)) {
            PluginExceptionsKt.throwMissingFieldException(i, 131071, WorkfileInvoiceItem$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceItemID = j;
        this.invoiceID = j2;
        this.repairOrderItemID = l;
        this.purchaseOrderItemID = l2;
        this.poItemIDLinkedToRo = l3;
        this.account = account;
        this.partNumber = str;
        this.partDescription = str2;
        this.receiveQuantity = i2;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.repairOrderListAmount = d3;
        this.repairOrderSaleAmount = d4;
        this.repairOrderItemDescription = str3;
        this.vendorDiscountPercent = d5;
        this.clientItemCorrellationGuid = str4;
        this.lineNumber = num;
        this.extendedCost = (i & 131072) == 0 ? ((double) i2) * d2 : d6;
    }

    public WorkfileInvoiceItem(long j, long j2, Long l, Long l2, Long l3, Account account, String str, String str2, int i, double d, double d2, Double d3, Double d4, String str3, double d5, String clientItemCorrellationGuid, Integer num) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(clientItemCorrellationGuid, "clientItemCorrellationGuid");
        this.invoiceItemID = j;
        this.invoiceID = j2;
        this.repairOrderItemID = l;
        this.purchaseOrderItemID = l2;
        this.poItemIDLinkedToRo = l3;
        this.account = account;
        this.partNumber = str;
        this.partDescription = str2;
        this.receiveQuantity = i;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.repairOrderListAmount = d3;
        this.repairOrderSaleAmount = d4;
        this.repairOrderItemDescription = str3;
        this.vendorDiscountPercent = d5;
        this.clientItemCorrellationGuid = clientItemCorrellationGuid;
        this.lineNumber = num;
        this.extendedCost = ((double) i) * d2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(WorkfileInvoiceItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.invoiceItemID);
        output.encodeLongElement(serialDesc, 1, self.invoiceID);
        output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.repairOrderItemID);
        output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.purchaseOrderItemID);
        output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.poItemIDLinkedToRo);
        output.encodeSerializableElement(serialDesc, 5, Account$$serializer.INSTANCE, self.account);
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.partNumber);
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.partDescription);
        output.encodeIntElement(serialDesc, 8, self.receiveQuantity);
        output.encodeDoubleElement(serialDesc, 9, self.unitListPrice);
        output.encodeDoubleElement(serialDesc, 10, self.unitCost);
        output.encodeNullableSerializableElement(serialDesc, 11, DoubleSerializer.INSTANCE, self.repairOrderListAmount);
        output.encodeNullableSerializableElement(serialDesc, 12, DoubleSerializer.INSTANCE, self.repairOrderSaleAmount);
        output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.repairOrderItemDescription);
        output.encodeDoubleElement(serialDesc, 14, self.vendorDiscountPercent);
        output.encodeStringElement(serialDesc, 15, self.clientItemCorrellationGuid);
        output.encodeNullableSerializableElement(serialDesc, 16, IntSerializer.INSTANCE, self.lineNumber);
        if (!output.shouldEncodeElementDefault(serialDesc, 17) && Double.compare(self.extendedCost, self.unitCost * ((double) self.receiveQuantity)) == 0) {
            return;
        }
        output.encodeDoubleElement(serialDesc, 17, self.extendedCost);
    }

    public final long getInvoiceItemID() {
        return this.invoiceItemID;
    }

    public final long getInvoiceID() {
        return this.invoiceID;
    }

    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    public final Long getPoItemIDLinkedToRo() {
        return this.poItemIDLinkedToRo;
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

    public final int getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final double getUnitCost() {
        return this.unitCost;
    }

    public final Double getRepairOrderListAmount() {
        return this.repairOrderListAmount;
    }

    public final Double getRepairOrderSaleAmount() {
        return this.repairOrderSaleAmount;
    }

    public final String getRepairOrderItemDescription() {
        return this.repairOrderItemDescription;
    }

    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    public final String getClientItemCorrellationGuid() {
        return this.clientItemCorrellationGuid;
    }

    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    public final double getExtendedCost() {
        return this.extendedCost;
    }

    public final double getMarginPrice() {
        return (this.unitListPrice * ((double) this.receiveQuantity)) - this.extendedCost;
    }

    public final double getDiscountPercent() {
        double d = this.unitListPrice;
        if (d > 0.0d) {
            return (this.unitCost / d) * 100.0d;
        }
        return 0.0d;
    }
}
