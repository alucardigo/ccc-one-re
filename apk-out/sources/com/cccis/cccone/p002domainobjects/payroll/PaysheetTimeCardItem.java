package com.cccis.cccone.p002domainobjects.payroll;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTimeCardItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\bW\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\tHÆ\u0003J\t\u0010R\u001a\u00020\u000bHÆ\u0003J\t\u0010S\u001a\u00020\rHÆ\u0003J\t\u0010T\u001a\u00020\rHÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0007HÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010_\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJÔ\u0001\u0010a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010bJ\u0014\u0010c\u001a\u00020\u00072\b\u0010d\u001a\u0004\u0018\u00010eHÖ\u0083\u0004J\n\u0010f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010g\u001a\u00020\tHÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010&\"\u0004\b'\u0010(R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00102\"\u0004\b6\u00104R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010#\"\u0004\b8\u0010%R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010#\"\u0004\b:\u0010%R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010#\"\u0004\b>\u0010%R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010#\"\u0004\b@\u0010%R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010#\"\u0004\bB\u0010%R\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010#\"\u0004\bD\u0010%R\u001a\u0010\u0016\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010&\"\u0004\bE\u0010(R\u001a\u0010\u0017\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010*\"\u0004\bG\u0010,R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\bH\u0010\u001e\"\u0004\bI\u0010 R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010*\"\u0004\bK\u0010,R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\bL\u0010\u001e\"\u0004\bM\u0010 ¨\u0006h"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetTimeCardItem;", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;", "id", "", "payAmount", "", "isSelected", "", "clientId", "", "timecardSessionId", "", "clockInDateTime", "Ljava/util/Date;", "clockOutDateTime", "hourlyRateAmount", "hours", "totalHours", "overtime1Hours", "overtime1Rate", "overtime2Hours", "overtime2Rate", "isRevised", "laborAccountType", "repairFacilityId", "repairFacilityNumber", "paysheetId", "<init>", "(Ljava/lang/Integer;DZLjava/lang/String;JLjava/util/Date;Ljava/util/Date;DDDDDDDZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPayAmount", "()D", "setPayAmount", "(D)V", "()Z", "setSelected", "(Z)V", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "getTimecardSessionId", "()J", "setTimecardSessionId", "(J)V", "getClockInDateTime", "()Ljava/util/Date;", "setClockInDateTime", "(Ljava/util/Date;)V", "getClockOutDateTime", "setClockOutDateTime", "getHourlyRateAmount", "setHourlyRateAmount", "getHours", "setHours", "getTotalHours", "setTotalHours", "getOvertime1Hours", "setOvertime1Hours", "getOvertime1Rate", "setOvertime1Rate", "getOvertime2Hours", "setOvertime2Hours", "getOvertime2Rate", "setOvertime2Rate", "setRevised", "getLaborAccountType", "setLaborAccountType", "getRepairFacilityId", "setRepairFacilityId", "getRepairFacilityNumber", "setRepairFacilityNumber", "getPaysheetId", "setPaysheetId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/Integer;DZLjava/lang/String;JLjava/util/Date;Ljava/util/Date;DDDDDDDZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/cccis/cccone/domainobjects/payroll/PaysheetTimeCardItem;", "equals", "other", "", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetTimeCardItem extends PaysheetItemBase {
    private String clientId;
    private Date clockInDateTime;
    private Date clockOutDateTime;
    private double hourlyRateAmount;
    private double hours;
    private Integer id;
    private boolean isRevised;
    private boolean isSelected;
    private String laborAccountType;
    private double overtime1Hours;
    private double overtime1Rate;
    private double overtime2Hours;
    private double overtime2Rate;
    private double payAmount;
    private Integer paysheetId;
    private Integer repairFacilityId;
    private String repairFacilityNumber;
    private long timecardSessionId;
    private double totalHours;

    public static /* synthetic */ PaysheetTimeCardItem copy$default(PaysheetTimeCardItem paysheetTimeCardItem, Integer num, double d, boolean z, String str, long j, Date date, Date date2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z2, String str2, Integer num2, String str3, Integer num3, int i, Object obj) {
        Integer num4;
        String str4;
        Integer num5 = (i & 1) != 0 ? paysheetTimeCardItem.id : num;
        double d9 = (i & 2) != 0 ? paysheetTimeCardItem.payAmount : d;
        boolean z3 = (i & 4) != 0 ? paysheetTimeCardItem.isSelected : z;
        String str5 = (i & 8) != 0 ? paysheetTimeCardItem.clientId : str;
        long j2 = (i & 16) != 0 ? paysheetTimeCardItem.timecardSessionId : j;
        Date date3 = (i & 32) != 0 ? paysheetTimeCardItem.clockInDateTime : date;
        Date date4 = (i & 64) != 0 ? paysheetTimeCardItem.clockOutDateTime : date2;
        double d10 = (i & 128) != 0 ? paysheetTimeCardItem.hourlyRateAmount : d2;
        double d11 = (i & 256) != 0 ? paysheetTimeCardItem.hours : d3;
        Integer num6 = num5;
        double d12 = (i & 512) != 0 ? paysheetTimeCardItem.totalHours : d4;
        double d13 = (i & 1024) != 0 ? paysheetTimeCardItem.overtime1Hours : d5;
        double d14 = (i & 2048) != 0 ? paysheetTimeCardItem.overtime1Rate : d6;
        double d15 = (i & 4096) != 0 ? paysheetTimeCardItem.overtime2Hours : d7;
        double d16 = (i & 8192) != 0 ? paysheetTimeCardItem.overtime2Rate : d8;
        boolean z4 = (i & 16384) != 0 ? paysheetTimeCardItem.isRevised : z2;
        String str6 = (i & 32768) != 0 ? paysheetTimeCardItem.laborAccountType : str2;
        Integer num7 = (i & 65536) != 0 ? paysheetTimeCardItem.repairFacilityId : num2;
        String str7 = (i & 131072) != 0 ? paysheetTimeCardItem.repairFacilityNumber : str3;
        if ((i & 262144) != 0) {
            str4 = str7;
            num4 = paysheetTimeCardItem.paysheetId;
        } else {
            num4 = num3;
            str4 = str7;
        }
        return paysheetTimeCardItem.copy(num6, d9, z3, str5, j2, date3, date4, d10, d11, d12, d13, d14, d15, d16, z4, str6, num7, str4, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getTotalHours() {
        return this.totalHours;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getOvertime1Hours() {
        return this.overtime1Hours;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getOvertime1Rate() {
        return this.overtime1Rate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getOvertime2Hours() {
        return this.overtime2Hours;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getOvertime2Rate() {
        return this.overtime2Rate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsRevised() {
        return this.isRevised;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLaborAccountType() {
        return this.laborAccountType;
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
    public final Integer getPaysheetId() {
        return this.paysheetId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getPayAmount() {
        return this.payAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTimecardSessionId() {
        return this.timecardSessionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getHourlyRateAmount() {
        return this.hourlyRateAmount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getHours() {
        return this.hours;
    }

    public final PaysheetTimeCardItem copy(Integer id, double payAmount, boolean isSelected, String clientId, long timecardSessionId, Date clockInDateTime, Date clockOutDateTime, double hourlyRateAmount, double hours, double totalHours, double overtime1Hours, double overtime1Rate, double overtime2Hours, double overtime2Rate, boolean isRevised, String laborAccountType, Integer repairFacilityId, String repairFacilityNumber, Integer paysheetId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        Intrinsics.checkNotNullParameter(laborAccountType, "laborAccountType");
        return new PaysheetTimeCardItem(id, payAmount, isSelected, clientId, timecardSessionId, clockInDateTime, clockOutDateTime, hourlyRateAmount, hours, totalHours, overtime1Hours, overtime1Rate, overtime2Hours, overtime2Rate, isRevised, laborAccountType, repairFacilityId, repairFacilityNumber, paysheetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetTimeCardItem)) {
            return false;
        }
        PaysheetTimeCardItem paysheetTimeCardItem = (PaysheetTimeCardItem) other;
        return Intrinsics.areEqual(this.id, paysheetTimeCardItem.id) && Double.compare(this.payAmount, paysheetTimeCardItem.payAmount) == 0 && this.isSelected == paysheetTimeCardItem.isSelected && Intrinsics.areEqual(this.clientId, paysheetTimeCardItem.clientId) && this.timecardSessionId == paysheetTimeCardItem.timecardSessionId && Intrinsics.areEqual(this.clockInDateTime, paysheetTimeCardItem.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, paysheetTimeCardItem.clockOutDateTime) && Double.compare(this.hourlyRateAmount, paysheetTimeCardItem.hourlyRateAmount) == 0 && Double.compare(this.hours, paysheetTimeCardItem.hours) == 0 && Double.compare(this.totalHours, paysheetTimeCardItem.totalHours) == 0 && Double.compare(this.overtime1Hours, paysheetTimeCardItem.overtime1Hours) == 0 && Double.compare(this.overtime1Rate, paysheetTimeCardItem.overtime1Rate) == 0 && Double.compare(this.overtime2Hours, paysheetTimeCardItem.overtime2Hours) == 0 && Double.compare(this.overtime2Rate, paysheetTimeCardItem.overtime2Rate) == 0 && this.isRevised == paysheetTimeCardItem.isRevised && Intrinsics.areEqual(this.laborAccountType, paysheetTimeCardItem.laborAccountType) && Intrinsics.areEqual(this.repairFacilityId, paysheetTimeCardItem.repairFacilityId) && Intrinsics.areEqual(this.repairFacilityNumber, paysheetTimeCardItem.repairFacilityNumber) && Intrinsics.areEqual(this.paysheetId, paysheetTimeCardItem.paysheetId);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((((((((((((((((((((((((((((((num == null ? 0 : num.hashCode()) * 31) + Double.hashCode(this.payAmount)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.clientId.hashCode()) * 31) + Long.hashCode(this.timecardSessionId)) * 31) + this.clockInDateTime.hashCode()) * 31) + this.clockOutDateTime.hashCode()) * 31) + Double.hashCode(this.hourlyRateAmount)) * 31) + Double.hashCode(this.hours)) * 31) + Double.hashCode(this.totalHours)) * 31) + Double.hashCode(this.overtime1Hours)) * 31) + Double.hashCode(this.overtime1Rate)) * 31) + Double.hashCode(this.overtime2Hours)) * 31) + Double.hashCode(this.overtime2Rate)) * 31) + Boolean.hashCode(this.isRevised)) * 31) + this.laborAccountType.hashCode()) * 31;
        Integer num2 = this.repairFacilityId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.repairFacilityNumber;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.paysheetId;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "PaysheetTimeCardItem(id=" + this.id + ", payAmount=" + this.payAmount + ", isSelected=" + this.isSelected + ", clientId=" + this.clientId + ", timecardSessionId=" + this.timecardSessionId + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", hourlyRateAmount=" + this.hourlyRateAmount + ", hours=" + this.hours + ", totalHours=" + this.totalHours + ", overtime1Hours=" + this.overtime1Hours + ", overtime1Rate=" + this.overtime1Rate + ", overtime2Hours=" + this.overtime2Hours + ", overtime2Rate=" + this.overtime2Rate + ", isRevised=" + this.isRevised + ", laborAccountType=" + this.laborAccountType + ", repairFacilityId=" + this.repairFacilityId + ", repairFacilityNumber=" + this.repairFacilityNumber + ", paysheetId=" + this.paysheetId + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaysheetTimeCardItem(Integer num, double d, boolean z, String clientId, long j, Date clockInDateTime, Date clockOutDateTime, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z2, String laborAccountType, Integer num2, String str, Integer num3) {
        super(null);
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        Intrinsics.checkNotNullParameter(laborAccountType, "laborAccountType");
        this.id = num;
        this.payAmount = d;
        this.isSelected = z;
        this.clientId = clientId;
        this.timecardSessionId = j;
        this.clockInDateTime = clockInDateTime;
        this.clockOutDateTime = clockOutDateTime;
        this.hourlyRateAmount = d2;
        this.hours = d3;
        this.totalHours = d4;
        this.overtime1Hours = d5;
        this.overtime1Rate = d6;
        this.overtime2Hours = d7;
        this.overtime2Rate = d8;
        this.isRevised = z2;
        this.laborAccountType = laborAccountType;
        this.repairFacilityId = num2;
        this.repairFacilityNumber = str;
        this.paysheetId = num3;
    }

    public /* synthetic */ PaysheetTimeCardItem(Integer num, double d, boolean z, String str, long j, Date date, Date date2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z2, String str2, Integer num2, String str3, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? 0.0d : d, (i & 4) != 0 ? false : z, str, j, date, date2, d2, d3, d4, d5, d6, d7, d8, z2, str2, num2, str3, num3);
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

    public final String getClientId() {
        return this.clientId;
    }

    public final void setClientId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientId = str;
    }

    public final long getTimecardSessionId() {
        return this.timecardSessionId;
    }

    public final void setTimecardSessionId(long j) {
        this.timecardSessionId = j;
    }

    public final Date getClockInDateTime() {
        return this.clockInDateTime;
    }

    public final void setClockInDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.clockInDateTime = date;
    }

    public final Date getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final void setClockOutDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.clockOutDateTime = date;
    }

    public final double getHourlyRateAmount() {
        return this.hourlyRateAmount;
    }

    public final void setHourlyRateAmount(double d) {
        this.hourlyRateAmount = d;
    }

    public final double getHours() {
        return this.hours;
    }

    public final void setHours(double d) {
        this.hours = d;
    }

    public final double getTotalHours() {
        return this.totalHours;
    }

    public final void setTotalHours(double d) {
        this.totalHours = d;
    }

    public final double getOvertime1Hours() {
        return this.overtime1Hours;
    }

    public final void setOvertime1Hours(double d) {
        this.overtime1Hours = d;
    }

    public final double getOvertime1Rate() {
        return this.overtime1Rate;
    }

    public final void setOvertime1Rate(double d) {
        this.overtime1Rate = d;
    }

    public final double getOvertime2Hours() {
        return this.overtime2Hours;
    }

    public final void setOvertime2Hours(double d) {
        this.overtime2Hours = d;
    }

    public final double getOvertime2Rate() {
        return this.overtime2Rate;
    }

    public final void setOvertime2Rate(double d) {
        this.overtime2Rate = d;
    }

    public final boolean isRevised() {
        return this.isRevised;
    }

    public final void setRevised(boolean z) {
        this.isRevised = z;
    }

    public final String getLaborAccountType() {
        return this.laborAccountType;
    }

    public final void setLaborAccountType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.laborAccountType = str;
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
        this.repairFacilityNumber = str;
    }

    public final Integer getPaysheetId() {
        return this.paysheetId;
    }

    public final void setPaysheetId(Integer num) {
        this.paysheetId = num;
    }
}
