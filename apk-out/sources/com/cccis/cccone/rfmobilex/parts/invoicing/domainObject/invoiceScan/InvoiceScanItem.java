package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceScanItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0002abB¥\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eBÁ\u0001\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010\"J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010H\u001a\u00020\fHÆ\u0003J\t\u0010I\u001a\u00020\u000eHÆ\u0003J\t\u0010J\u001a\u00020\u000eHÆ\u0003J\t\u0010K\u001a\u00020\u000eHÆ\u0003J\t\u0010L\u001a\u00020\u000eHÆ\u0003J\t\u0010M\u001a\u00020\u000eHÆ\u0003J\t\u0010N\u001a\u00020\u0014HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u00108J\t\u0010P\u001a\u00020\u0018HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010R\u001a\u00020\u001cHÆ\u0003JÐ\u0001\u0010S\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cHÆ\u0001¢\u0006\u0002\u0010TJ\u0014\u0010U\u001a\u00020\u00182\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010W\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010X\u001a\u00020\bHÖ\u0081\u0004J%\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u00002\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_H\u0001¢\u0006\u0002\b`R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b'\u0010$R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010%\u001a\u0004\b(\u0010$R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010:R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010?\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b@\u00100¨\u0006c"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "", "invoiceScanItemID", "", "invoiceScanID", "repairOrderItemID", "purchaseOrderItemID", "partNumber", "", "partDescription", "partType", "receiveQuantity", "", "unitListPrice", "", "unitCost", "vendorDiscountPercent", "extendedCost", "discountPercent", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "lineNumber", "", "isReceived", "", "flagReasonID", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", "invoiceScanItemStatus", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SDDDDDLcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/Integer;ZLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SDDDDDLcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/Integer;ZLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScanItemID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceScanID", "getRepairOrderItemID", "getPurchaseOrderItemID", "getPartNumber", "()Ljava/lang/String;", "getPartDescription", "getPartType", "getReceiveQuantity", "()S", "getUnitListPrice", "()D", "getUnitCost", "getVendorDiscountPercent", "getExtendedCost", "getDiscountPercent", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getFlagReasonID", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", "getInvoiceScanItemStatus", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;", "marginCost", "getMarginCost", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SDDDDDLcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/Integer;ZLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceScanItem {
    private final Account account;
    private final double discountPercent;
    private final double extendedCost;
    private final InvoiceScanFlagReason flagReasonID;
    private final Long invoiceScanID;
    private final Long invoiceScanItemID;
    private final InvoiceScanItemStatus invoiceScanItemStatus;
    private final boolean isReceived;
    private final Integer lineNumber;
    private final String partDescription;
    private final String partNumber;
    private final String partType;
    private final Long purchaseOrderItemID;
    private final short receiveQuantity;
    private final Long repairOrderItemID;
    private final double unitCost;
    private final double unitListPrice;
    private final double vendorDiscountPercent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScanItem._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScanItem._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoiceScanFlagReason.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return InvoiceScanItemStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ InvoiceScanItem copy$default(InvoiceScanItem invoiceScanItem, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, short s, double d, double d2, double d3, double d4, double d5, Account account, Integer num, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus invoiceScanItemStatus, int i, Object obj) {
        InvoiceScanItemStatus invoiceScanItemStatus2;
        InvoiceScanFlagReason invoiceScanFlagReason2;
        Long l5 = (i & 1) != 0 ? invoiceScanItem.invoiceScanItemID : l;
        Long l6 = (i & 2) != 0 ? invoiceScanItem.invoiceScanID : l2;
        Long l7 = (i & 4) != 0 ? invoiceScanItem.repairOrderItemID : l3;
        Long l8 = (i & 8) != 0 ? invoiceScanItem.purchaseOrderItemID : l4;
        String str4 = (i & 16) != 0 ? invoiceScanItem.partNumber : str;
        String str5 = (i & 32) != 0 ? invoiceScanItem.partDescription : str2;
        String str6 = (i & 64) != 0 ? invoiceScanItem.partType : str3;
        short s2 = (i & 128) != 0 ? invoiceScanItem.receiveQuantity : s;
        double d6 = (i & 256) != 0 ? invoiceScanItem.unitListPrice : d;
        double d7 = (i & 512) != 0 ? invoiceScanItem.unitCost : d2;
        double d8 = (i & 1024) != 0 ? invoiceScanItem.vendorDiscountPercent : d3;
        Long l9 = l5;
        Long l10 = l6;
        double d9 = (i & 2048) != 0 ? invoiceScanItem.extendedCost : d4;
        double d10 = (i & 4096) != 0 ? invoiceScanItem.discountPercent : d5;
        Account account2 = (i & 8192) != 0 ? invoiceScanItem.account : account;
        Integer num2 = (i & 16384) != 0 ? invoiceScanItem.lineNumber : num;
        boolean z2 = (i & 32768) != 0 ? invoiceScanItem.isReceived : z;
        InvoiceScanFlagReason invoiceScanFlagReason3 = (i & 65536) != 0 ? invoiceScanItem.flagReasonID : invoiceScanFlagReason;
        if ((i & 131072) != 0) {
            invoiceScanFlagReason2 = invoiceScanFlagReason3;
            invoiceScanItemStatus2 = invoiceScanItem.invoiceScanItemStatus;
        } else {
            invoiceScanItemStatus2 = invoiceScanItemStatus;
            invoiceScanFlagReason2 = invoiceScanFlagReason3;
        }
        return invoiceScanItem.copy(l9, l10, l7, l8, str4, str5, str6, s2, d6, d7, d8, d9, d10, account2, num2, z2, invoiceScanFlagReason2, invoiceScanItemStatus2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getInvoiceScanItemID() {
        return this.invoiceScanItemID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getExtendedCost() {
        return this.extendedCost;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getDiscountPercent() {
        return this.discountPercent;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsReceived() {
        return this.isReceived;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final InvoiceScanFlagReason getFlagReasonID() {
        return this.flagReasonID;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final InvoiceScanItemStatus getInvoiceScanItemStatus() {
        return this.invoiceScanItemStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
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
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPartType() {
        return this.partType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final short getReceiveQuantity() {
        return this.receiveQuantity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final InvoiceScanItem copy(Long invoiceScanItemID, Long invoiceScanID, Long repairOrderItemID, Long purchaseOrderItemID, String partNumber, String partDescription, String partType, short receiveQuantity, double unitListPrice, double unitCost, double vendorDiscountPercent, double extendedCost, double discountPercent, Account account, Integer lineNumber, boolean isReceived, InvoiceScanFlagReason flagReasonID, InvoiceScanItemStatus invoiceScanItemStatus) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(invoiceScanItemStatus, "invoiceScanItemStatus");
        return new InvoiceScanItem(invoiceScanItemID, invoiceScanID, repairOrderItemID, purchaseOrderItemID, partNumber, partDescription, partType, receiveQuantity, unitListPrice, unitCost, vendorDiscountPercent, extendedCost, discountPercent, account, lineNumber, isReceived, flagReasonID, invoiceScanItemStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceScanItem)) {
            return false;
        }
        InvoiceScanItem invoiceScanItem = (InvoiceScanItem) other;
        return Intrinsics.areEqual(this.invoiceScanItemID, invoiceScanItem.invoiceScanItemID) && Intrinsics.areEqual(this.invoiceScanID, invoiceScanItem.invoiceScanID) && Intrinsics.areEqual(this.repairOrderItemID, invoiceScanItem.repairOrderItemID) && Intrinsics.areEqual(this.purchaseOrderItemID, invoiceScanItem.purchaseOrderItemID) && Intrinsics.areEqual(this.partNumber, invoiceScanItem.partNumber) && Intrinsics.areEqual(this.partDescription, invoiceScanItem.partDescription) && Intrinsics.areEqual(this.partType, invoiceScanItem.partType) && this.receiveQuantity == invoiceScanItem.receiveQuantity && Double.compare(this.unitListPrice, invoiceScanItem.unitListPrice) == 0 && Double.compare(this.unitCost, invoiceScanItem.unitCost) == 0 && Double.compare(this.vendorDiscountPercent, invoiceScanItem.vendorDiscountPercent) == 0 && Double.compare(this.extendedCost, invoiceScanItem.extendedCost) == 0 && Double.compare(this.discountPercent, invoiceScanItem.discountPercent) == 0 && Intrinsics.areEqual(this.account, invoiceScanItem.account) && Intrinsics.areEqual(this.lineNumber, invoiceScanItem.lineNumber) && this.isReceived == invoiceScanItem.isReceived && this.flagReasonID == invoiceScanItem.flagReasonID && this.invoiceScanItemStatus == invoiceScanItem.invoiceScanItemStatus;
    }

    public int hashCode() {
        Long l = this.invoiceScanItemID;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.invoiceScanID;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.repairOrderItemID;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.purchaseOrderItemID;
        int iHashCode4 = (((((iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31;
        String str = this.partType;
        int iHashCode5 = (((((((((((((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + Short.hashCode(this.receiveQuantity)) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31) + Double.hashCode(this.vendorDiscountPercent)) * 31) + Double.hashCode(this.extendedCost)) * 31) + Double.hashCode(this.discountPercent)) * 31) + this.account.hashCode()) * 31;
        Integer num = this.lineNumber;
        int iHashCode6 = (((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isReceived)) * 31;
        InvoiceScanFlagReason invoiceScanFlagReason = this.flagReasonID;
        return ((iHashCode6 + (invoiceScanFlagReason != null ? invoiceScanFlagReason.hashCode() : 0)) * 31) + this.invoiceScanItemStatus.hashCode();
    }

    public String toString() {
        Long l = this.invoiceScanItemID;
        Long l2 = this.invoiceScanID;
        Long l3 = this.repairOrderItemID;
        Long l4 = this.purchaseOrderItemID;
        String str = this.partNumber;
        String str2 = this.partDescription;
        String str3 = this.partType;
        short s = this.receiveQuantity;
        return "InvoiceScanItem(invoiceScanItemID=" + l + ", invoiceScanID=" + l2 + ", repairOrderItemID=" + l3 + ", purchaseOrderItemID=" + l4 + ", partNumber=" + str + ", partDescription=" + str2 + ", partType=" + str3 + ", receiveQuantity=" + ((int) s) + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", vendorDiscountPercent=" + this.vendorDiscountPercent + ", extendedCost=" + this.extendedCost + ", discountPercent=" + this.discountPercent + ", account=" + this.account + ", lineNumber=" + this.lineNumber + ", isReceived=" + this.isReceived + ", flagReasonID=" + this.flagReasonID + ", invoiceScanItemStatus=" + this.invoiceScanItemStatus + ")";
    }

    /* JADX INFO: compiled from: InvoiceScanItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceScanItem> serializer() {
            return InvoiceScanItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceScanItem(int i, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, short s, double d, double d2, double d3, double d4, double d5, Account account, Integer num, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus invoiceScanItemStatus, SerializationConstructorMarker serializationConstructorMarker) {
        if (262143 != (i & 262143)) {
            PluginExceptionsKt.throwMissingFieldException(i, 262143, InvoiceScanItem$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceScanItemID = l;
        this.invoiceScanID = l2;
        this.repairOrderItemID = l3;
        this.purchaseOrderItemID = l4;
        this.partNumber = str;
        this.partDescription = str2;
        this.partType = str3;
        this.receiveQuantity = s;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.vendorDiscountPercent = d3;
        this.extendedCost = d4;
        this.discountPercent = d5;
        this.account = account;
        this.lineNumber = num;
        this.isReceived = z;
        this.flagReasonID = invoiceScanFlagReason;
        this.invoiceScanItemStatus = invoiceScanItemStatus;
    }

    public InvoiceScanItem(Long l, Long l2, Long l3, Long l4, String partNumber, String partDescription, String str, short s, double d, double d2, double d3, double d4, double d5, Account account, Integer num, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus invoiceScanItemStatus) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(invoiceScanItemStatus, "invoiceScanItemStatus");
        this.invoiceScanItemID = l;
        this.invoiceScanID = l2;
        this.repairOrderItemID = l3;
        this.purchaseOrderItemID = l4;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.partType = str;
        this.receiveQuantity = s;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.vendorDiscountPercent = d3;
        this.extendedCost = d4;
        this.discountPercent = d5;
        this.account = account;
        this.lineNumber = num;
        this.isReceived = z;
        this.flagReasonID = invoiceScanFlagReason;
        this.invoiceScanItemStatus = invoiceScanItemStatus;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceScanItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.invoiceScanItemID);
        output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.invoiceScanID);
        output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.repairOrderItemID);
        output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.purchaseOrderItemID);
        output.encodeStringElement(serialDesc, 4, self.partNumber);
        output.encodeStringElement(serialDesc, 5, self.partDescription);
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.partType);
        output.encodeShortElement(serialDesc, 7, self.receiveQuantity);
        output.encodeDoubleElement(serialDesc, 8, self.unitListPrice);
        output.encodeDoubleElement(serialDesc, 9, self.unitCost);
        output.encodeDoubleElement(serialDesc, 10, self.vendorDiscountPercent);
        output.encodeDoubleElement(serialDesc, 11, self.extendedCost);
        output.encodeDoubleElement(serialDesc, 12, self.discountPercent);
        output.encodeSerializableElement(serialDesc, 13, Account$$serializer.INSTANCE, self.account);
        output.encodeNullableSerializableElement(serialDesc, 14, IntSerializer.INSTANCE, self.lineNumber);
        output.encodeBooleanElement(serialDesc, 15, self.isReceived);
        output.encodeNullableSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.flagReasonID);
        output.encodeSerializableElement(serialDesc, 17, lazyArr[17].getValue(), self.invoiceScanItemStatus);
    }

    public final Long getInvoiceScanItemID() {
        return this.invoiceScanItemID;
    }

    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final String getPartType() {
        return this.partType;
    }

    public final short getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final double getUnitCost() {
        return this.unitCost;
    }

    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    public final double getExtendedCost() {
        return this.extendedCost;
    }

    public final double getDiscountPercent() {
        return this.discountPercent;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    public final boolean isReceived() {
        return this.isReceived;
    }

    public final InvoiceScanFlagReason getFlagReasonID() {
        return this.flagReasonID;
    }

    public final InvoiceScanItemStatus getInvoiceScanItemStatus() {
        return this.invoiceScanItemStatus;
    }

    public final double getMarginCost() {
        return (this.unitListPrice * ((double) this.receiveQuantity)) - this.extendedCost;
    }
}
