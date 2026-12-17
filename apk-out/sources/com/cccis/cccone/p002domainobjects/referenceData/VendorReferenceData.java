package com.cccis.cccone.p002domainobjects.referenceData;

import com.cccis.cccone.p002domainobjects.invoice.InvoicePaymentType;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VendorReferenceData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\t\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\u0006\u0010\u001a\u001a\u00020\t\u0012\u0006\u0010\u001b\u001a\u00020\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010<\u001a\u00020\tHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J\t\u0010>\u001a\u00020\rHÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0010HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010F\u001a\u00020\tHÆ\u0003J\t\u0010G\u001a\u00020\tHÆ\u0003J\t\u0010H\u001a\u00020\tHÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00106J\u0010\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00106Jú\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010OJ\u0014\u0010P\u001a\u00020\t2\b\u0010Q\u001a\u0004\u0018\u00010RHÖ\u0083\u0004J\n\u0010S\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010T\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b2\u0010%R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b3\u0010%R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b4\u0010%R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b5\u0010%R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010)R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010)R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010)R\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010)R\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010)R\u0011\u0010\u001b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010)R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u00107\u001a\u0004\b\u001c\u00106R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u00107\u001a\u0004\b\u001d\u00106¨\u0006U"}, d2 = {"Lcom/cccis/cccone/domainobjects/referenceData/VendorReferenceData;", "Ljava/io/Serializable;", "vendorID", "", "averageDeliveryDays", "", "masterVendorLocationID", "masterVendorID", "allowElectronicOrdering", "", "defaultInvoicePaymentType", "Lcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType;", "vendorName", "", "repairFacilityID", "discountPercent", "Ljava/math/BigDecimal;", "rebatePercent", "aftermarketSupplierID", "reconditionedSupplierID", "optionalOemSupplierID", "recycledSupplierID", "isPartOrSubletVendor", "isPartVendor", "isSubletVendor", "isRentalVendor", "isTowVendor", "isOtherVendor", "isPreferredVendor", "isOemVendor", "<init>", "(JILjava/lang/Long;Ljava/lang/Long;ZLcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType;Ljava/lang/String;ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZZZZZZLjava/lang/Boolean;Ljava/lang/Boolean;)V", "getVendorID", "()J", "getAverageDeliveryDays", "()I", "getMasterVendorLocationID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMasterVendorID", "getAllowElectronicOrdering", "()Z", "getDefaultInvoicePaymentType", "()Lcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType;", "getVendorName", "()Ljava/lang/String;", "getRepairFacilityID", "getDiscountPercent", "()Ljava/math/BigDecimal;", "getRebatePercent", "getAftermarketSupplierID", "getReconditionedSupplierID", "getOptionalOemSupplierID", "getRecycledSupplierID", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(JILjava/lang/Long;Ljava/lang/Long;ZLcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType;Ljava/lang/String;ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ZZZZZZLjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/cccis/cccone/domainobjects/referenceData/VendorReferenceData;", "equals", "other", "", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VendorReferenceData implements Serializable {
    private final Long aftermarketSupplierID;
    private final boolean allowElectronicOrdering;
    private final int averageDeliveryDays;
    private final InvoicePaymentType defaultInvoicePaymentType;
    private final BigDecimal discountPercent;
    private final Boolean isOemVendor;
    private final boolean isOtherVendor;
    private final boolean isPartOrSubletVendor;
    private final boolean isPartVendor;
    private final Boolean isPreferredVendor;
    private final boolean isRentalVendor;
    private final boolean isSubletVendor;
    private final boolean isTowVendor;
    private final Long masterVendorID;
    private final Long masterVendorLocationID;
    private final Long optionalOemSupplierID;
    private final BigDecimal rebatePercent;
    private final Long reconditionedSupplierID;
    private final Long recycledSupplierID;
    private final int repairFacilityID;
    private final long vendorID;
    private final String vendorName;

    public static /* synthetic */ VendorReferenceData copy$default(VendorReferenceData vendorReferenceData, long j, int i, Long l, Long l2, boolean z, InvoicePaymentType invoicePaymentType, String str, int i2, BigDecimal bigDecimal, BigDecimal bigDecimal2, Long l3, Long l4, Long l5, Long l6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Boolean bool, Boolean bool2, int i3, Object obj) {
        Boolean bool3;
        Boolean bool4;
        long j2 = (i3 & 1) != 0 ? vendorReferenceData.vendorID : j;
        int i4 = (i3 & 2) != 0 ? vendorReferenceData.averageDeliveryDays : i;
        Long l7 = (i3 & 4) != 0 ? vendorReferenceData.masterVendorLocationID : l;
        Long l8 = (i3 & 8) != 0 ? vendorReferenceData.masterVendorID : l2;
        boolean z8 = (i3 & 16) != 0 ? vendorReferenceData.allowElectronicOrdering : z;
        InvoicePaymentType invoicePaymentType2 = (i3 & 32) != 0 ? vendorReferenceData.defaultInvoicePaymentType : invoicePaymentType;
        String str2 = (i3 & 64) != 0 ? vendorReferenceData.vendorName : str;
        int i5 = (i3 & 128) != 0 ? vendorReferenceData.repairFacilityID : i2;
        BigDecimal bigDecimal3 = (i3 & 256) != 0 ? vendorReferenceData.discountPercent : bigDecimal;
        BigDecimal bigDecimal4 = (i3 & 512) != 0 ? vendorReferenceData.rebatePercent : bigDecimal2;
        Long l9 = (i3 & 1024) != 0 ? vendorReferenceData.aftermarketSupplierID : l3;
        Long l10 = (i3 & 2048) != 0 ? vendorReferenceData.reconditionedSupplierID : l4;
        Long l11 = (i3 & 4096) != 0 ? vendorReferenceData.optionalOemSupplierID : l5;
        long j3 = j2;
        Long l12 = (i3 & 8192) != 0 ? vendorReferenceData.recycledSupplierID : l6;
        boolean z9 = (i3 & 16384) != 0 ? vendorReferenceData.isPartOrSubletVendor : z2;
        boolean z10 = (i3 & 32768) != 0 ? vendorReferenceData.isPartVendor : z3;
        boolean z11 = (i3 & 65536) != 0 ? vendorReferenceData.isSubletVendor : z4;
        boolean z12 = (i3 & 131072) != 0 ? vendorReferenceData.isRentalVendor : z5;
        boolean z13 = (i3 & 262144) != 0 ? vendorReferenceData.isTowVendor : z6;
        boolean z14 = (i3 & 524288) != 0 ? vendorReferenceData.isOtherVendor : z7;
        Boolean bool5 = (i3 & 1048576) != 0 ? vendorReferenceData.isPreferredVendor : bool;
        if ((i3 & 2097152) != 0) {
            bool4 = bool5;
            bool3 = vendorReferenceData.isOemVendor;
        } else {
            bool3 = bool2;
            bool4 = bool5;
        }
        return vendorReferenceData.copy(j3, i4, l7, l8, z8, invoicePaymentType2, str2, i5, bigDecimal3, bigDecimal4, l9, l10, l11, l12, z9, z10, z11, z12, z13, z14, bool4, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getVendorID() {
        return this.vendorID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final BigDecimal getRebatePercent() {
        return this.rebatePercent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getAftermarketSupplierID() {
        return this.aftermarketSupplierID;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getReconditionedSupplierID() {
        return this.reconditionedSupplierID;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getOptionalOemSupplierID() {
        return this.optionalOemSupplierID;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Long getRecycledSupplierID() {
        return this.recycledSupplierID;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsPartOrSubletVendor() {
        return this.isPartOrSubletVendor;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsPartVendor() {
        return this.isPartVendor;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsSubletVendor() {
        return this.isSubletVendor;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsRentalVendor() {
        return this.isRentalVendor;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsTowVendor() {
        return this.isTowVendor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAverageDeliveryDays() {
        return this.averageDeliveryDays;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsOtherVendor() {
        return this.isOtherVendor;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getIsPreferredVendor() {
        return this.isPreferredVendor;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getIsOemVendor() {
        return this.isOemVendor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getMasterVendorLocationID() {
        return this.masterVendorLocationID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getMasterVendorID() {
        return this.masterVendorID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAllowElectronicOrdering() {
        return this.allowElectronicOrdering;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InvoicePaymentType getDefaultInvoicePaymentType() {
        return this.defaultInvoicePaymentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVendorName() {
        return this.vendorName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BigDecimal getDiscountPercent() {
        return this.discountPercent;
    }

    public final VendorReferenceData copy(long vendorID, int averageDeliveryDays, Long masterVendorLocationID, Long masterVendorID, boolean allowElectronicOrdering, InvoicePaymentType defaultInvoicePaymentType, String vendorName, int repairFacilityID, BigDecimal discountPercent, BigDecimal rebatePercent, Long aftermarketSupplierID, Long reconditionedSupplierID, Long optionalOemSupplierID, Long recycledSupplierID, boolean isPartOrSubletVendor, boolean isPartVendor, boolean isSubletVendor, boolean isRentalVendor, boolean isTowVendor, boolean isOtherVendor, Boolean isPreferredVendor, Boolean isOemVendor) {
        Intrinsics.checkNotNullParameter(defaultInvoicePaymentType, "defaultInvoicePaymentType");
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        Intrinsics.checkNotNullParameter(discountPercent, "discountPercent");
        Intrinsics.checkNotNullParameter(rebatePercent, "rebatePercent");
        return new VendorReferenceData(vendorID, averageDeliveryDays, masterVendorLocationID, masterVendorID, allowElectronicOrdering, defaultInvoicePaymentType, vendorName, repairFacilityID, discountPercent, rebatePercent, aftermarketSupplierID, reconditionedSupplierID, optionalOemSupplierID, recycledSupplierID, isPartOrSubletVendor, isPartVendor, isSubletVendor, isRentalVendor, isTowVendor, isOtherVendor, isPreferredVendor, isOemVendor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorReferenceData)) {
            return false;
        }
        VendorReferenceData vendorReferenceData = (VendorReferenceData) other;
        return this.vendorID == vendorReferenceData.vendorID && this.averageDeliveryDays == vendorReferenceData.averageDeliveryDays && Intrinsics.areEqual(this.masterVendorLocationID, vendorReferenceData.masterVendorLocationID) && Intrinsics.areEqual(this.masterVendorID, vendorReferenceData.masterVendorID) && this.allowElectronicOrdering == vendorReferenceData.allowElectronicOrdering && this.defaultInvoicePaymentType == vendorReferenceData.defaultInvoicePaymentType && Intrinsics.areEqual(this.vendorName, vendorReferenceData.vendorName) && this.repairFacilityID == vendorReferenceData.repairFacilityID && Intrinsics.areEqual(this.discountPercent, vendorReferenceData.discountPercent) && Intrinsics.areEqual(this.rebatePercent, vendorReferenceData.rebatePercent) && Intrinsics.areEqual(this.aftermarketSupplierID, vendorReferenceData.aftermarketSupplierID) && Intrinsics.areEqual(this.reconditionedSupplierID, vendorReferenceData.reconditionedSupplierID) && Intrinsics.areEqual(this.optionalOemSupplierID, vendorReferenceData.optionalOemSupplierID) && Intrinsics.areEqual(this.recycledSupplierID, vendorReferenceData.recycledSupplierID) && this.isPartOrSubletVendor == vendorReferenceData.isPartOrSubletVendor && this.isPartVendor == vendorReferenceData.isPartVendor && this.isSubletVendor == vendorReferenceData.isSubletVendor && this.isRentalVendor == vendorReferenceData.isRentalVendor && this.isTowVendor == vendorReferenceData.isTowVendor && this.isOtherVendor == vendorReferenceData.isOtherVendor && Intrinsics.areEqual(this.isPreferredVendor, vendorReferenceData.isPreferredVendor) && Intrinsics.areEqual(this.isOemVendor, vendorReferenceData.isOemVendor);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.vendorID) * 31) + Integer.hashCode(this.averageDeliveryDays)) * 31;
        Long l = this.masterVendorLocationID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.masterVendorID;
        int iHashCode3 = (((((((((((((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31) + Boolean.hashCode(this.allowElectronicOrdering)) * 31) + this.defaultInvoicePaymentType.hashCode()) * 31) + this.vendorName.hashCode()) * 31) + Integer.hashCode(this.repairFacilityID)) * 31) + this.discountPercent.hashCode()) * 31) + this.rebatePercent.hashCode()) * 31;
        Long l3 = this.aftermarketSupplierID;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.reconditionedSupplierID;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.optionalOemSupplierID;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.recycledSupplierID;
        int iHashCode7 = (((((((((((((iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31) + Boolean.hashCode(this.isPartOrSubletVendor)) * 31) + Boolean.hashCode(this.isPartVendor)) * 31) + Boolean.hashCode(this.isSubletVendor)) * 31) + Boolean.hashCode(this.isRentalVendor)) * 31) + Boolean.hashCode(this.isTowVendor)) * 31) + Boolean.hashCode(this.isOtherVendor)) * 31;
        Boolean bool = this.isPreferredVendor;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isOemVendor;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "VendorReferenceData(vendorID=" + this.vendorID + ", averageDeliveryDays=" + this.averageDeliveryDays + ", masterVendorLocationID=" + this.masterVendorLocationID + ", masterVendorID=" + this.masterVendorID + ", allowElectronicOrdering=" + this.allowElectronicOrdering + ", defaultInvoicePaymentType=" + this.defaultInvoicePaymentType + ", vendorName=" + this.vendorName + ", repairFacilityID=" + this.repairFacilityID + ", discountPercent=" + this.discountPercent + ", rebatePercent=" + this.rebatePercent + ", aftermarketSupplierID=" + this.aftermarketSupplierID + ", reconditionedSupplierID=" + this.reconditionedSupplierID + ", optionalOemSupplierID=" + this.optionalOemSupplierID + ", recycledSupplierID=" + this.recycledSupplierID + ", isPartOrSubletVendor=" + this.isPartOrSubletVendor + ", isPartVendor=" + this.isPartVendor + ", isSubletVendor=" + this.isSubletVendor + ", isRentalVendor=" + this.isRentalVendor + ", isTowVendor=" + this.isTowVendor + ", isOtherVendor=" + this.isOtherVendor + ", isPreferredVendor=" + this.isPreferredVendor + ", isOemVendor=" + this.isOemVendor + ")";
    }

    public VendorReferenceData(long j, int i, Long l, Long l2, boolean z, InvoicePaymentType defaultInvoicePaymentType, String vendorName, int i2, BigDecimal discountPercent, BigDecimal rebatePercent, Long l3, Long l4, Long l5, Long l6, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(defaultInvoicePaymentType, "defaultInvoicePaymentType");
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        Intrinsics.checkNotNullParameter(discountPercent, "discountPercent");
        Intrinsics.checkNotNullParameter(rebatePercent, "rebatePercent");
        this.vendorID = j;
        this.averageDeliveryDays = i;
        this.masterVendorLocationID = l;
        this.masterVendorID = l2;
        this.allowElectronicOrdering = z;
        this.defaultInvoicePaymentType = defaultInvoicePaymentType;
        this.vendorName = vendorName;
        this.repairFacilityID = i2;
        this.discountPercent = discountPercent;
        this.rebatePercent = rebatePercent;
        this.aftermarketSupplierID = l3;
        this.reconditionedSupplierID = l4;
        this.optionalOemSupplierID = l5;
        this.recycledSupplierID = l6;
        this.isPartOrSubletVendor = z2;
        this.isPartVendor = z3;
        this.isSubletVendor = z4;
        this.isRentalVendor = z5;
        this.isTowVendor = z6;
        this.isOtherVendor = z7;
        this.isPreferredVendor = bool;
        this.isOemVendor = bool2;
    }

    public final long getVendorID() {
        return this.vendorID;
    }

    public final int getAverageDeliveryDays() {
        return this.averageDeliveryDays;
    }

    public final Long getMasterVendorLocationID() {
        return this.masterVendorLocationID;
    }

    public final Long getMasterVendorID() {
        return this.masterVendorID;
    }

    public final boolean getAllowElectronicOrdering() {
        return this.allowElectronicOrdering;
    }

    public final InvoicePaymentType getDefaultInvoicePaymentType() {
        return this.defaultInvoicePaymentType;
    }

    public final String getVendorName() {
        return this.vendorName;
    }

    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    public final BigDecimal getDiscountPercent() {
        return this.discountPercent;
    }

    public final BigDecimal getRebatePercent() {
        return this.rebatePercent;
    }

    public final Long getAftermarketSupplierID() {
        return this.aftermarketSupplierID;
    }

    public final Long getReconditionedSupplierID() {
        return this.reconditionedSupplierID;
    }

    public final Long getOptionalOemSupplierID() {
        return this.optionalOemSupplierID;
    }

    public final Long getRecycledSupplierID() {
        return this.recycledSupplierID;
    }

    public final boolean isPartOrSubletVendor() {
        return this.isPartOrSubletVendor;
    }

    public final boolean isPartVendor() {
        return this.isPartVendor;
    }

    public final boolean isSubletVendor() {
        return this.isSubletVendor;
    }

    public final boolean isRentalVendor() {
        return this.isRentalVendor;
    }

    public final boolean isTowVendor() {
        return this.isTowVendor;
    }

    public final boolean isOtherVendor() {
        return this.isOtherVendor;
    }

    public final Boolean isPreferredVendor() {
        return this.isPreferredVendor;
    }

    public final Boolean isOemVendor() {
        return this.isOemVendor;
    }
}
