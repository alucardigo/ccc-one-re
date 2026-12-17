package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetAssignmentItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\bP\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B³\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\u0006\u0010\u0019\u001a\u00020\u000b\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0007HÆ\u0003J\t\u0010W\u001a\u00020\tHÆ\u0003J\t\u0010X\u001a\u00020\u000bHÆ\u0003J\t\u0010Y\u001a\u00020\u000bHÆ\u0003J\t\u0010Z\u001a\u00020\u000bHÆ\u0003J\t\u0010[\u001a\u00020\u000bHÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00109J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\u0007HÆ\u0003J\t\u0010c\u001a\u00020\u0005HÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010e\u001a\u00020\u000bHÆ\u0003J\t\u0010f\u001a\u00020\u000bHÆ\u0003J\t\u0010g\u001a\u00020\u001bHÆ\u0003JÜ\u0001\u0010h\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u001bHÆ\u0001¢\u0006\u0002\u0010iJ\u0014\u0010j\u001a\u00020\u00072\b\u0010k\u001a\u0004\u0018\u00010lHÖ\u0083\u0004J\n\u0010m\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010n\u001a\u00020\u000bHÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010'\"\u0004\b(\u0010)R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010$\"\u0004\b@\u0010&R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010$\"\u0004\bB\u0010&R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010$\"\u0004\bF\u0010&R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010'\"\u0004\bG\u0010)R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010$\"\u0004\bI\u0010&R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R\u001a\u0010\u0018\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010/\"\u0004\bM\u00101R\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006o"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetAssignmentItem;", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;", "id", "", "payAmount", "", "isSelected", "", "repairOrderId", "", "repairOrderNumber", "", "vehicleDescription", "vehicleVin", "currentRepairPhaseName", "compositePayRateAmount", "assignedHours", "assignedAmount", "unpaidHours", "unpaidAmount", "payHours", "isComplete", "flaggedPercent", "repairFacilityId", "repairFacilityNumber", "payerType", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "<init>", "(Ljava/lang/Integer;DZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;DDDDDZDLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPayAmount", "()D", "setPayAmount", "(D)V", "()Z", "setSelected", "(Z)V", "getRepairOrderId", "()J", "setRepairOrderId", "(J)V", "getRepairOrderNumber", "()Ljava/lang/String;", "setRepairOrderNumber", "(Ljava/lang/String;)V", "getVehicleDescription", "setVehicleDescription", "getVehicleVin", "setVehicleVin", "getCurrentRepairPhaseName", "setCurrentRepairPhaseName", "getCompositePayRateAmount", "()Ljava/lang/Double;", "setCompositePayRateAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getAssignedHours", "setAssignedHours", "getAssignedAmount", "setAssignedAmount", "getUnpaidHours", "setUnpaidHours", "getUnpaidAmount", "setUnpaidAmount", "getPayHours", "setPayHours", "setComplete", "getFlaggedPercent", "setFlaggedPercent", "getRepairFacilityId", "setRepairFacilityId", "getRepairFacilityNumber", "setRepairFacilityNumber", "getPayerType", "setPayerType", "getLaborAccount", "()Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "setLaborAccount", "(Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/Integer;DZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;DDDDDZDLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;)Lcom/cccis/cccone/domainobjects/payroll/PaysheetAssignmentItem;", "equals", "other", "", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetAssignmentItem extends PaysheetItemBase {
    private double assignedAmount;
    private double assignedHours;
    private Double compositePayRateAmount;
    private String currentRepairPhaseName;
    private double flaggedPercent;
    private Integer id;
    private boolean isComplete;
    private boolean isSelected;
    private LaborAccount laborAccount;
    private double payAmount;
    private double payHours;
    private String payerType;
    private Integer repairFacilityId;
    private String repairFacilityNumber;
    private long repairOrderId;
    private String repairOrderNumber;
    private double unpaidAmount;
    private double unpaidHours;
    private String vehicleDescription;
    private String vehicleVin;

    public static /* synthetic */ PaysheetAssignmentItem copy$default(PaysheetAssignmentItem paysheetAssignmentItem, Integer num, double d, boolean z, long j, String str, String str2, String str3, String str4, Double d2, double d3, double d4, double d5, double d6, double d7, boolean z2, double d8, Integer num2, String str5, String str6, LaborAccount laborAccount, int i, Object obj) {
        LaborAccount laborAccount2;
        String str7;
        Integer num3 = (i & 1) != 0 ? paysheetAssignmentItem.id : num;
        double d9 = (i & 2) != 0 ? paysheetAssignmentItem.payAmount : d;
        boolean z3 = (i & 4) != 0 ? paysheetAssignmentItem.isSelected : z;
        long j2 = (i & 8) != 0 ? paysheetAssignmentItem.repairOrderId : j;
        String str8 = (i & 16) != 0 ? paysheetAssignmentItem.repairOrderNumber : str;
        String str9 = (i & 32) != 0 ? paysheetAssignmentItem.vehicleDescription : str2;
        String str10 = (i & 64) != 0 ? paysheetAssignmentItem.vehicleVin : str3;
        String str11 = (i & 128) != 0 ? paysheetAssignmentItem.currentRepairPhaseName : str4;
        Double d10 = (i & 256) != 0 ? paysheetAssignmentItem.compositePayRateAmount : d2;
        double d11 = (i & 512) != 0 ? paysheetAssignmentItem.assignedHours : d3;
        Integer num4 = num3;
        double d12 = (i & 1024) != 0 ? paysheetAssignmentItem.assignedAmount : d4;
        double d13 = (i & 2048) != 0 ? paysheetAssignmentItem.unpaidHours : d5;
        double d14 = (i & 4096) != 0 ? paysheetAssignmentItem.unpaidAmount : d6;
        double d15 = (i & 8192) != 0 ? paysheetAssignmentItem.payHours : d7;
        boolean z4 = (i & 16384) != 0 ? paysheetAssignmentItem.isComplete : z2;
        double d16 = d15;
        double d17 = (i & 32768) != 0 ? paysheetAssignmentItem.flaggedPercent : d8;
        Integer num5 = (i & 65536) != 0 ? paysheetAssignmentItem.repairFacilityId : num2;
        double d18 = d17;
        String str12 = (i & 131072) != 0 ? paysheetAssignmentItem.repairFacilityNumber : str5;
        String str13 = (i & 262144) != 0 ? paysheetAssignmentItem.payerType : str6;
        if ((i & 524288) != 0) {
            str7 = str12;
            laborAccount2 = paysheetAssignmentItem.laborAccount;
        } else {
            laborAccount2 = laborAccount;
            str7 = str12;
        }
        return paysheetAssignmentItem.copy(num4, d9, z3, j2, str8, str9, str10, str11, d10, d11, d12, d13, d14, d16, z4, d18, num5, str7, str13, laborAccount2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getAssignedHours() {
        return this.assignedHours;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getAssignedAmount() {
        return this.assignedAmount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getUnpaidHours() {
        return this.unpaidHours;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getUnpaidAmount() {
        return this.unpaidAmount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getPayHours() {
        return this.payHours;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsComplete() {
        return this.isComplete;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final double getFlaggedPercent() {
        return this.flaggedPercent;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRepairFacilityNumber() {
        return this.repairFacilityNumber;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPayerType() {
        return this.payerType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getPayAmount() {
        return this.payAmount;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final LaborAccount getLaborAccount() {
        return this.laborAccount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCurrentRepairPhaseName() {
        return this.currentRepairPhaseName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getCompositePayRateAmount() {
        return this.compositePayRateAmount;
    }

    public final PaysheetAssignmentItem copy(Integer id, double payAmount, boolean isSelected, long repairOrderId, String repairOrderNumber, String vehicleDescription, String vehicleVin, String currentRepairPhaseName, Double compositePayRateAmount, double assignedHours, double assignedAmount, double unpaidHours, double unpaidAmount, double payHours, boolean isComplete, double flaggedPercent, Integer repairFacilityId, String repairFacilityNumber, String payerType, LaborAccount laborAccount) {
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(vehicleDescription, "vehicleDescription");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(currentRepairPhaseName, "currentRepairPhaseName");
        Intrinsics.checkNotNullParameter(repairFacilityNumber, "repairFacilityNumber");
        Intrinsics.checkNotNullParameter(payerType, "payerType");
        Intrinsics.checkNotNullParameter(laborAccount, "laborAccount");
        return new PaysheetAssignmentItem(id, payAmount, isSelected, repairOrderId, repairOrderNumber, vehicleDescription, vehicleVin, currentRepairPhaseName, compositePayRateAmount, assignedHours, assignedAmount, unpaidHours, unpaidAmount, payHours, isComplete, flaggedPercent, repairFacilityId, repairFacilityNumber, payerType, laborAccount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetAssignmentItem)) {
            return false;
        }
        PaysheetAssignmentItem paysheetAssignmentItem = (PaysheetAssignmentItem) other;
        return Intrinsics.areEqual(this.id, paysheetAssignmentItem.id) && Double.compare(this.payAmount, paysheetAssignmentItem.payAmount) == 0 && this.isSelected == paysheetAssignmentItem.isSelected && this.repairOrderId == paysheetAssignmentItem.repairOrderId && Intrinsics.areEqual(this.repairOrderNumber, paysheetAssignmentItem.repairOrderNumber) && Intrinsics.areEqual(this.vehicleDescription, paysheetAssignmentItem.vehicleDescription) && Intrinsics.areEqual(this.vehicleVin, paysheetAssignmentItem.vehicleVin) && Intrinsics.areEqual(this.currentRepairPhaseName, paysheetAssignmentItem.currentRepairPhaseName) && Intrinsics.areEqual((Object) this.compositePayRateAmount, (Object) paysheetAssignmentItem.compositePayRateAmount) && Double.compare(this.assignedHours, paysheetAssignmentItem.assignedHours) == 0 && Double.compare(this.assignedAmount, paysheetAssignmentItem.assignedAmount) == 0 && Double.compare(this.unpaidHours, paysheetAssignmentItem.unpaidHours) == 0 && Double.compare(this.unpaidAmount, paysheetAssignmentItem.unpaidAmount) == 0 && Double.compare(this.payHours, paysheetAssignmentItem.payHours) == 0 && this.isComplete == paysheetAssignmentItem.isComplete && Double.compare(this.flaggedPercent, paysheetAssignmentItem.flaggedPercent) == 0 && Intrinsics.areEqual(this.repairFacilityId, paysheetAssignmentItem.repairFacilityId) && Intrinsics.areEqual(this.repairFacilityNumber, paysheetAssignmentItem.repairFacilityNumber) && Intrinsics.areEqual(this.payerType, paysheetAssignmentItem.payerType) && Intrinsics.areEqual(this.laborAccount, paysheetAssignmentItem.laborAccount);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((((((((((((((num == null ? 0 : num.hashCode()) * 31) + Double.hashCode(this.payAmount)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Long.hashCode(this.repairOrderId)) * 31) + this.repairOrderNumber.hashCode()) * 31) + this.vehicleDescription.hashCode()) * 31) + this.vehicleVin.hashCode()) * 31) + this.currentRepairPhaseName.hashCode()) * 31;
        Double d = this.compositePayRateAmount;
        int iHashCode2 = (((((((((((((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + Double.hashCode(this.assignedHours)) * 31) + Double.hashCode(this.assignedAmount)) * 31) + Double.hashCode(this.unpaidHours)) * 31) + Double.hashCode(this.unpaidAmount)) * 31) + Double.hashCode(this.payHours)) * 31) + Boolean.hashCode(this.isComplete)) * 31) + Double.hashCode(this.flaggedPercent)) * 31;
        Integer num2 = this.repairFacilityId;
        return ((((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.repairFacilityNumber.hashCode()) * 31) + this.payerType.hashCode()) * 31) + this.laborAccount.hashCode();
    }

    public String toString() {
        return "PaysheetAssignmentItem(id=" + this.id + ", payAmount=" + this.payAmount + ", isSelected=" + this.isSelected + ", repairOrderId=" + this.repairOrderId + ", repairOrderNumber=" + this.repairOrderNumber + ", vehicleDescription=" + this.vehicleDescription + ", vehicleVin=" + this.vehicleVin + ", currentRepairPhaseName=" + this.currentRepairPhaseName + ", compositePayRateAmount=" + this.compositePayRateAmount + ", assignedHours=" + this.assignedHours + ", assignedAmount=" + this.assignedAmount + ", unpaidHours=" + this.unpaidHours + ", unpaidAmount=" + this.unpaidAmount + ", payHours=" + this.payHours + ", isComplete=" + this.isComplete + ", flaggedPercent=" + this.flaggedPercent + ", repairFacilityId=" + this.repairFacilityId + ", repairFacilityNumber=" + this.repairFacilityNumber + ", payerType=" + this.payerType + ", laborAccount=" + this.laborAccount + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaysheetAssignmentItem(Integer num, double d, boolean z, long j, String repairOrderNumber, String vehicleDescription, String vehicleVin, String currentRepairPhaseName, Double d2, double d3, double d4, double d5, double d6, double d7, boolean z2, double d8, Integer num2, String repairFacilityNumber, String payerType, LaborAccount laborAccount) {
        super(null);
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(vehicleDescription, "vehicleDescription");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(currentRepairPhaseName, "currentRepairPhaseName");
        Intrinsics.checkNotNullParameter(repairFacilityNumber, "repairFacilityNumber");
        Intrinsics.checkNotNullParameter(payerType, "payerType");
        Intrinsics.checkNotNullParameter(laborAccount, "laborAccount");
        this.id = num;
        this.payAmount = d;
        this.isSelected = z;
        this.repairOrderId = j;
        this.repairOrderNumber = repairOrderNumber;
        this.vehicleDescription = vehicleDescription;
        this.vehicleVin = vehicleVin;
        this.currentRepairPhaseName = currentRepairPhaseName;
        this.compositePayRateAmount = d2;
        this.assignedHours = d3;
        this.assignedAmount = d4;
        this.unpaidHours = d5;
        this.unpaidAmount = d6;
        this.payHours = d7;
        this.isComplete = z2;
        this.flaggedPercent = d8;
        this.repairFacilityId = num2;
        this.repairFacilityNumber = repairFacilityNumber;
        this.payerType = payerType;
        this.laborAccount = laborAccount;
    }

    public /* synthetic */ PaysheetAssignmentItem(Integer num, double d, boolean z, long j, String str, String str2, String str3, String str4, Double d2, double d3, double d4, double d5, double d6, double d7, boolean z2, double d8, Integer num2, String str5, String str6, LaborAccount laborAccount, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? 0.0d : d, (i & 4) != 0 ? false : z, j, str, str2, str3, str4, d2, d3, d4, d5, d6, d7, z2, d8, num2, str5, str6, laborAccount);
    }

    @Override // com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase
    public Integer getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase
    public void setId(Integer num) {
        this.id = num;
    }

    @Override // com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase
    public double getPayAmount() {
        return this.payAmount;
    }

    @Override // com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase
    public void setPayAmount(double d) {
        this.payAmount = d;
    }

    @Override // com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase
    public boolean isSelected() {
        return this.isSelected;
    }

    @Override // com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase
    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final void setRepairOrderId(long j) {
        this.repairOrderId = j;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final void setRepairOrderNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repairOrderNumber = str;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final void setVehicleDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleDescription = str;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final void setVehicleVin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleVin = str;
    }

    public final String getCurrentRepairPhaseName() {
        return this.currentRepairPhaseName;
    }

    public final void setCurrentRepairPhaseName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentRepairPhaseName = str;
    }

    public final Double getCompositePayRateAmount() {
        return this.compositePayRateAmount;
    }

    public final void setCompositePayRateAmount(Double d) {
        this.compositePayRateAmount = d;
    }

    public final double getAssignedHours() {
        return this.assignedHours;
    }

    public final void setAssignedHours(double d) {
        this.assignedHours = d;
    }

    public final double getAssignedAmount() {
        return this.assignedAmount;
    }

    public final void setAssignedAmount(double d) {
        this.assignedAmount = d;
    }

    public final double getUnpaidHours() {
        return this.unpaidHours;
    }

    public final void setUnpaidHours(double d) {
        this.unpaidHours = d;
    }

    public final double getUnpaidAmount() {
        return this.unpaidAmount;
    }

    public final void setUnpaidAmount(double d) {
        this.unpaidAmount = d;
    }

    public final double getPayHours() {
        return this.payHours;
    }

    public final void setPayHours(double d) {
        this.payHours = d;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }

    public final double getFlaggedPercent() {
        return this.flaggedPercent;
    }

    public final void setFlaggedPercent(double d) {
        this.flaggedPercent = d;
    }

    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final void setRepairFacilityId(Integer num) {
        this.repairFacilityId = num;
    }

    public final String getRepairFacilityNumber() {
        return this.repairFacilityNumber;
    }

    public final void setRepairFacilityNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repairFacilityNumber = str;
    }

    public final String getPayerType() {
        return this.payerType;
    }

    public final void setPayerType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payerType = str;
    }

    public final LaborAccount getLaborAccount() {
        return this.laborAccount;
    }

    public final void setLaborAccount(LaborAccount laborAccount) {
        Intrinsics.checkNotNullParameter(laborAccount, "<set-?>");
        this.laborAccount = laborAccount;
    }
}
