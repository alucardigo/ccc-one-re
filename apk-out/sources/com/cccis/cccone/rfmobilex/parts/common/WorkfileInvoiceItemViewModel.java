package com.cccis.cccone.rfmobilex.parts.common;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceItem;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: WorkfileInvoiceItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010D\u001a\u00020EJ\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\t\u0010K\u001a\u00020\bHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\t\u0010N\u001a\u00020\u000eHÆ\u0003J\t\u0010O\u001a\u00020\u0010HÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003J\t\u0010R\u001a\u00020\u000eHÆ\u0003J\t\u0010S\u001a\u00020\u0015HÆ\u0003J\t\u0010T\u001a\u00020\u0015HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010V\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010W\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010X\u001a\u00020\u0015HÆ\u0003J\t\u0010Y\u001a\u00020\bHÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010>Jî\u0001\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010\\J\u0014\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010`HÖ\u0083\u0004J\n\u0010a\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010b\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b+\u0010'R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00108\u001a\u0004\b9\u00107R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b;\u00104R\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010?\u001a\u0004\b=\u0010>R\u0011\u0010@\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010%R\u0011\u0010B\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010%¨\u0006c"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/common/WorkfileInvoiceItemViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "invoiceItemID", "", "invoiceID", "invoiceNumber", "", "repairOrderItemID", "repairOrderNumber", "purchaseOrderItemID", "poItemIDLinkedToRo", "accountId", "", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "partNumber", "partDescription", "receiveQuantity", "unitListPrice", "", "unitCost", "repairOrderListAmount", "repairOrderSaleAmount", "repairOrderItemDescription", "vendorDiscountPercent", "clientItemCorrellationGuid", "lineNumber", "<init>", "(Lkotlinx/datetime/LocalDateTime;JJLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;)V", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getInvoiceItemID", "()J", "getInvoiceID", "getInvoiceNumber", "()Ljava/lang/String;", "getRepairOrderItemID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRepairOrderNumber", "getPurchaseOrderItemID", "getPoItemIDLinkedToRo", "getAccountId", "()I", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getPartNumber", "getPartDescription", "getReceiveQuantity", "getUnitListPrice", "()D", "getUnitCost", "getRepairOrderListAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getRepairOrderSaleAmount", "getRepairOrderItemDescription", "getVendorDiscountPercent", "getClientItemCorrellationGuid", "getLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "unitCostFormatted", "getUnitCostFormatted", "receiveQuantityText", "getReceiveQuantityText", "toModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Lkotlinx/datetime/LocalDateTime;JJLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;IDDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;)Lcom/cccis/cccone/rfmobilex/parts/common/WorkfileInvoiceItemViewModel;", "equals", "", "other", "", "hashCode", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileInvoiceItemViewModel extends CCCSharedViewModelBase {
    private final Account account;
    private final int accountId;
    private final String clientItemCorrellationGuid;
    private final LocalDateTime createdDateTime;
    private final long invoiceID;
    private final long invoiceItemID;
    private final String invoiceNumber;
    private final Integer lineNumber;
    private final String partDescription;
    private final String partNumber;
    private final Long poItemIDLinkedToRo;
    private final Long purchaseOrderItemID;
    private final int receiveQuantity;
    private final String receiveQuantityText;
    private final String repairOrderItemDescription;
    private final Long repairOrderItemID;
    private final Double repairOrderListAmount;
    private final String repairOrderNumber;
    private final Double repairOrderSaleAmount;
    private final double unitCost;
    private final String unitCostFormatted;
    private final double unitListPrice;
    private final double vendorDiscountPercent;

    public static /* synthetic */ WorkfileInvoiceItemViewModel copy$default(WorkfileInvoiceItemViewModel workfileInvoiceItemViewModel, LocalDateTime localDateTime, long j, long j2, String str, Long l, String str2, Long l2, Long l3, int i, Account account, String str3, String str4, int i2, double d, double d2, Double d3, Double d4, String str5, double d5, String str6, Integer num, int i3, Object obj) {
        LocalDateTime localDateTime2 = (i3 & 1) != 0 ? workfileInvoiceItemViewModel.createdDateTime : localDateTime;
        long j3 = (i3 & 2) != 0 ? workfileInvoiceItemViewModel.invoiceItemID : j;
        long j4 = (i3 & 4) != 0 ? workfileInvoiceItemViewModel.invoiceID : j2;
        String str7 = (i3 & 8) != 0 ? workfileInvoiceItemViewModel.invoiceNumber : str;
        Long l4 = (i3 & 16) != 0 ? workfileInvoiceItemViewModel.repairOrderItemID : l;
        String str8 = (i3 & 32) != 0 ? workfileInvoiceItemViewModel.repairOrderNumber : str2;
        Long l5 = (i3 & 64) != 0 ? workfileInvoiceItemViewModel.purchaseOrderItemID : l2;
        Long l6 = (i3 & 128) != 0 ? workfileInvoiceItemViewModel.poItemIDLinkedToRo : l3;
        int i4 = (i3 & 256) != 0 ? workfileInvoiceItemViewModel.accountId : i;
        Account account2 = (i3 & 512) != 0 ? workfileInvoiceItemViewModel.account : account;
        String str9 = (i3 & 1024) != 0 ? workfileInvoiceItemViewModel.partNumber : str3;
        String str10 = (i3 & 2048) != 0 ? workfileInvoiceItemViewModel.partDescription : str4;
        LocalDateTime localDateTime3 = localDateTime2;
        int i5 = (i3 & 4096) != 0 ? workfileInvoiceItemViewModel.receiveQuantity : i2;
        long j5 = j3;
        double d6 = (i3 & 8192) != 0 ? workfileInvoiceItemViewModel.unitListPrice : d;
        double d7 = (i3 & 16384) != 0 ? workfileInvoiceItemViewModel.unitCost : d2;
        return workfileInvoiceItemViewModel.copy(localDateTime3, j5, j4, str7, l4, str8, l5, l6, i4, account2, str9, str10, i5, d6, d7, (i3 & 32768) != 0 ? workfileInvoiceItemViewModel.repairOrderListAmount : d3, (i3 & 65536) != 0 ? workfileInvoiceItemViewModel.repairOrderSaleAmount : d4, (i3 & 131072) != 0 ? workfileInvoiceItemViewModel.repairOrderItemDescription : str5, (i3 & 262144) != 0 ? workfileInvoiceItemViewModel.vendorDiscountPercent : d5, (i3 & 524288) != 0 ? workfileInvoiceItemViewModel.clientItemCorrellationGuid : str6, (i3 & 1048576) != 0 ? workfileInvoiceItemViewModel.lineNumber : num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getReceiveQuantity() {
        return this.receiveQuantity;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getRepairOrderListAmount() {
        return this.repairOrderListAmount;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getRepairOrderSaleAmount() {
        return this.repairOrderSaleAmount;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRepairOrderItemDescription() {
        return this.repairOrderItemDescription;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getInvoiceItemID() {
        return this.invoiceItemID;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getClientItemCorrellationGuid() {
        return this.clientItemCorrellationGuid;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getPoItemIDLinkedToRo() {
        return this.poItemIDLinkedToRo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAccountId() {
        return this.accountId;
    }

    public final WorkfileInvoiceItemViewModel copy(LocalDateTime createdDateTime, long invoiceItemID, long invoiceID, String invoiceNumber, Long repairOrderItemID, String repairOrderNumber, Long purchaseOrderItemID, Long poItemIDLinkedToRo, int accountId, Account account, String partNumber, String partDescription, int receiveQuantity, double unitListPrice, double unitCost, Double repairOrderListAmount, Double repairOrderSaleAmount, String repairOrderItemDescription, double vendorDiscountPercent, String clientItemCorrellationGuid, Integer lineNumber) {
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(invoiceNumber, "invoiceNumber");
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(clientItemCorrellationGuid, "clientItemCorrellationGuid");
        return new WorkfileInvoiceItemViewModel(createdDateTime, invoiceItemID, invoiceID, invoiceNumber, repairOrderItemID, repairOrderNumber, purchaseOrderItemID, poItemIDLinkedToRo, accountId, account, partNumber, partDescription, receiveQuantity, unitListPrice, unitCost, repairOrderListAmount, repairOrderSaleAmount, repairOrderItemDescription, vendorDiscountPercent, clientItemCorrellationGuid, lineNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileInvoiceItemViewModel)) {
            return false;
        }
        WorkfileInvoiceItemViewModel workfileInvoiceItemViewModel = (WorkfileInvoiceItemViewModel) other;
        return Intrinsics.areEqual(this.createdDateTime, workfileInvoiceItemViewModel.createdDateTime) && this.invoiceItemID == workfileInvoiceItemViewModel.invoiceItemID && this.invoiceID == workfileInvoiceItemViewModel.invoiceID && Intrinsics.areEqual(this.invoiceNumber, workfileInvoiceItemViewModel.invoiceNumber) && Intrinsics.areEqual(this.repairOrderItemID, workfileInvoiceItemViewModel.repairOrderItemID) && Intrinsics.areEqual(this.repairOrderNumber, workfileInvoiceItemViewModel.repairOrderNumber) && Intrinsics.areEqual(this.purchaseOrderItemID, workfileInvoiceItemViewModel.purchaseOrderItemID) && Intrinsics.areEqual(this.poItemIDLinkedToRo, workfileInvoiceItemViewModel.poItemIDLinkedToRo) && this.accountId == workfileInvoiceItemViewModel.accountId && Intrinsics.areEqual(this.account, workfileInvoiceItemViewModel.account) && Intrinsics.areEqual(this.partNumber, workfileInvoiceItemViewModel.partNumber) && Intrinsics.areEqual(this.partDescription, workfileInvoiceItemViewModel.partDescription) && this.receiveQuantity == workfileInvoiceItemViewModel.receiveQuantity && Double.compare(this.unitListPrice, workfileInvoiceItemViewModel.unitListPrice) == 0 && Double.compare(this.unitCost, workfileInvoiceItemViewModel.unitCost) == 0 && Intrinsics.areEqual((Object) this.repairOrderListAmount, (Object) workfileInvoiceItemViewModel.repairOrderListAmount) && Intrinsics.areEqual((Object) this.repairOrderSaleAmount, (Object) workfileInvoiceItemViewModel.repairOrderSaleAmount) && Intrinsics.areEqual(this.repairOrderItemDescription, workfileInvoiceItemViewModel.repairOrderItemDescription) && Double.compare(this.vendorDiscountPercent, workfileInvoiceItemViewModel.vendorDiscountPercent) == 0 && Intrinsics.areEqual(this.clientItemCorrellationGuid, workfileInvoiceItemViewModel.clientItemCorrellationGuid) && Intrinsics.areEqual(this.lineNumber, workfileInvoiceItemViewModel.lineNumber);
    }

    public int hashCode() {
        int iHashCode = ((((((this.createdDateTime.hashCode() * 31) + Long.hashCode(this.invoiceItemID)) * 31) + Long.hashCode(this.invoiceID)) * 31) + this.invoiceNumber.hashCode()) * 31;
        Long l = this.repairOrderItemID;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.repairOrderNumber.hashCode()) * 31;
        Long l2 = this.purchaseOrderItemID;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.poItemIDLinkedToRo;
        int iHashCode4 = (((((((((((((((iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31) + Integer.hashCode(this.accountId)) * 31) + this.account.hashCode()) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + Integer.hashCode(this.receiveQuantity)) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31;
        Double d = this.repairOrderListAmount;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.repairOrderSaleAmount;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.repairOrderItemDescription;
        int iHashCode7 = (((((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31) + Double.hashCode(this.vendorDiscountPercent)) * 31) + this.clientItemCorrellationGuid.hashCode()) * 31;
        Integer num = this.lineNumber;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileInvoiceItemViewModel(createdDateTime=" + this.createdDateTime + ", invoiceItemID=" + this.invoiceItemID + ", invoiceID=" + this.invoiceID + ", invoiceNumber=" + this.invoiceNumber + ", repairOrderItemID=" + this.repairOrderItemID + ", repairOrderNumber=" + this.repairOrderNumber + ", purchaseOrderItemID=" + this.purchaseOrderItemID + ", poItemIDLinkedToRo=" + this.poItemIDLinkedToRo + ", accountId=" + this.accountId + ", account=" + this.account + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", receiveQuantity=" + this.receiveQuantity + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", repairOrderListAmount=" + this.repairOrderListAmount + ", repairOrderSaleAmount=" + this.repairOrderSaleAmount + ", repairOrderItemDescription=" + this.repairOrderItemDescription + ", vendorDiscountPercent=" + this.vendorDiscountPercent + ", clientItemCorrellationGuid=" + this.clientItemCorrellationGuid + ", lineNumber=" + this.lineNumber + ")";
    }

    public WorkfileInvoiceItemViewModel(LocalDateTime createdDateTime, long j, long j2, String invoiceNumber, Long l, String repairOrderNumber, Long l2, Long l3, int i, Account account, String partNumber, String partDescription, int i2, double d, double d2, Double d3, Double d4, String str, double d5, String clientItemCorrellationGuid, Integer num) {
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(invoiceNumber, "invoiceNumber");
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(clientItemCorrellationGuid, "clientItemCorrellationGuid");
        this.createdDateTime = createdDateTime;
        this.invoiceItemID = j;
        this.invoiceID = j2;
        this.invoiceNumber = invoiceNumber;
        this.repairOrderItemID = l;
        this.repairOrderNumber = repairOrderNumber;
        this.purchaseOrderItemID = l2;
        this.poItemIDLinkedToRo = l3;
        this.accountId = i;
        this.account = account;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.receiveQuantity = i2;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.repairOrderListAmount = d3;
        this.repairOrderSaleAmount = d4;
        this.repairOrderItemDescription = str;
        this.vendorDiscountPercent = d5;
        this.clientItemCorrellationGuid = clientItemCorrellationGuid;
        this.lineNumber = num;
        this.unitCostFormatted = new CurrencyFormatter().format(d2);
        this.receiveQuantityText = "QTY: " + i2;
    }

    public /* synthetic */ WorkfileInvoiceItemViewModel(LocalDateTime localDateTime, long j, long j2, String str, Long l, String str2, Long l2, Long l3, int i, Account account, String str3, String str4, int i2, double d, double d2, Double d3, Double d4, String str5, double d5, String str6, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? DateTime_ExtKt.now(LocalDateTime.INSTANCE) : localDateTime, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0L : j2, str, (i3 & 16) != 0 ? null : l, str2, (i3 & 64) != 0 ? null : l2, (i3 & 128) != 0 ? null : l3, i, account, str3, str4, (i3 & 4096) != 0 ? 0 : i2, (i3 & 8192) != 0 ? 0.0d : d, (i3 & 16384) != 0 ? 0.0d : d2, (32768 & i3) != 0 ? null : d3, (65536 & i3) != 0 ? null : d4, (131072 & i3) != 0 ? null : str5, (262144 & i3) != 0 ? 0.0d : d5, (524288 & i3) != 0 ? "" : str6, (i3 & 1048576) != 0 ? null : num);
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final long getInvoiceItemID() {
        return this.invoiceItemID;
    }

    public final long getInvoiceID() {
        return this.invoiceID;
    }

    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    public final Long getPoItemIDLinkedToRo() {
        return this.poItemIDLinkedToRo;
    }

    public final int getAccountId() {
        return this.accountId;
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

    public final String getUnitCostFormatted() {
        return this.unitCostFormatted;
    }

    public final String getReceiveQuantityText() {
        return this.receiveQuantityText;
    }

    public final WorkfileInvoiceItem toModel() {
        return new WorkfileInvoiceItem(this.invoiceItemID, this.invoiceID, this.repairOrderItemID, this.purchaseOrderItemID, this.poItemIDLinkedToRo, this.account, this.partNumber, this.partDescription, this.receiveQuantity, this.unitListPrice, this.unitCost, this.repairOrderListAmount, this.repairOrderSaleAmount, this.repairOrderItemDescription, this.vendorDiscountPercent, this.clientItemCorrellationGuid, this.lineNumber);
    }
}
