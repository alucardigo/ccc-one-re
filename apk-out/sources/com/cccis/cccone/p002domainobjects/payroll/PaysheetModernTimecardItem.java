package com.cccis.cccone.p002domainobjects.payroll;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetModernTimecardItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J¦\u0001\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010OJ\u0014\u0010P\u001a\u00020\u00072\b\u0010Q\u001a\u0004\u0018\u00010RHÖ\u0083\u0004J\n\u0010S\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010T\u001a\u00020UHÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010!\"\u0004\b\"\u0010#R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010 R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001e\"\u0004\b3\u0010 R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010 R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u0010 R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001e\"\u0004\b9\u0010 R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u0010 R\u001a\u0010\u0014\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010!\"\u0004\b<\u0010#R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010!\"\u0004\b>\u0010#¨\u0006V"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetModernTimecardItem;", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;", "id", "", "payAmount", "", "isSelected", "", "timecardId", "", "clockInDateTime", "Ljava/util/Date;", "clockOutDateTime", "hourlyRateAmount", "hours", "totalHours", "overtime1Hours", "overtime1Rate", "overtime2Hours", "overtime2Rate", "isRevised", "hasPunchOver6Hours", "<init>", "(Ljava/lang/Integer;DZJLjava/util/Date;Ljava/util/Date;DDDDDDDZZ)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPayAmount", "()D", "setPayAmount", "(D)V", "()Z", "setSelected", "(Z)V", "getTimecardId", "()J", "setTimecardId", "(J)V", "getClockInDateTime", "()Ljava/util/Date;", "setClockInDateTime", "(Ljava/util/Date;)V", "getClockOutDateTime", "setClockOutDateTime", "getHourlyRateAmount", "setHourlyRateAmount", "getHours", "setHours", "getTotalHours", "setTotalHours", "getOvertime1Hours", "setOvertime1Hours", "getOvertime1Rate", "setOvertime1Rate", "getOvertime2Hours", "setOvertime2Hours", "getOvertime2Rate", "setOvertime2Rate", "setRevised", "getHasPunchOver6Hours", "setHasPunchOver6Hours", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/Integer;DZJLjava/util/Date;Ljava/util/Date;DDDDDDDZZ)Lcom/cccis/cccone/domainobjects/payroll/PaysheetModernTimecardItem;", "equals", "other", "", "hashCode", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetModernTimecardItem extends PaysheetItemBase {
    private Date clockInDateTime;
    private Date clockOutDateTime;
    private boolean hasPunchOver6Hours;
    private double hourlyRateAmount;
    private double hours;
    private Integer id;
    private boolean isRevised;
    private boolean isSelected;
    private double overtime1Hours;
    private double overtime1Rate;
    private double overtime2Hours;
    private double overtime2Rate;
    private double payAmount;
    private long timecardId;
    private double totalHours;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getOvertime1Hours() {
        return this.overtime1Hours;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getOvertime1Rate() {
        return this.overtime1Rate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getOvertime2Hours() {
        return this.overtime2Hours;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getOvertime2Rate() {
        return this.overtime2Rate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsRevised() {
        return this.isRevised;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getHasPunchOver6Hours() {
        return this.hasPunchOver6Hours;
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
    public final long getTimecardId() {
        return this.timecardId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getHourlyRateAmount() {
        return this.hourlyRateAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getTotalHours() {
        return this.totalHours;
    }

    public final PaysheetModernTimecardItem copy(Integer id, double payAmount, boolean isSelected, long timecardId, Date clockInDateTime, Date clockOutDateTime, double hourlyRateAmount, double hours, double totalHours, double overtime1Hours, double overtime1Rate, double overtime2Hours, double overtime2Rate, boolean isRevised, boolean hasPunchOver6Hours) {
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        return new PaysheetModernTimecardItem(id, payAmount, isSelected, timecardId, clockInDateTime, clockOutDateTime, hourlyRateAmount, hours, totalHours, overtime1Hours, overtime1Rate, overtime2Hours, overtime2Rate, isRevised, hasPunchOver6Hours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetModernTimecardItem)) {
            return false;
        }
        PaysheetModernTimecardItem paysheetModernTimecardItem = (PaysheetModernTimecardItem) other;
        return Intrinsics.areEqual(this.id, paysheetModernTimecardItem.id) && Double.compare(this.payAmount, paysheetModernTimecardItem.payAmount) == 0 && this.isSelected == paysheetModernTimecardItem.isSelected && this.timecardId == paysheetModernTimecardItem.timecardId && Intrinsics.areEqual(this.clockInDateTime, paysheetModernTimecardItem.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, paysheetModernTimecardItem.clockOutDateTime) && Double.compare(this.hourlyRateAmount, paysheetModernTimecardItem.hourlyRateAmount) == 0 && Double.compare(this.hours, paysheetModernTimecardItem.hours) == 0 && Double.compare(this.totalHours, paysheetModernTimecardItem.totalHours) == 0 && Double.compare(this.overtime1Hours, paysheetModernTimecardItem.overtime1Hours) == 0 && Double.compare(this.overtime1Rate, paysheetModernTimecardItem.overtime1Rate) == 0 && Double.compare(this.overtime2Hours, paysheetModernTimecardItem.overtime2Hours) == 0 && Double.compare(this.overtime2Rate, paysheetModernTimecardItem.overtime2Rate) == 0 && this.isRevised == paysheetModernTimecardItem.isRevised && this.hasPunchOver6Hours == paysheetModernTimecardItem.hasPunchOver6Hours;
    }

    public int hashCode() {
        Integer num = this.id;
        return ((((((((((((((((((((((((((((num == null ? 0 : num.hashCode()) * 31) + Double.hashCode(this.payAmount)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Long.hashCode(this.timecardId)) * 31) + this.clockInDateTime.hashCode()) * 31) + this.clockOutDateTime.hashCode()) * 31) + Double.hashCode(this.hourlyRateAmount)) * 31) + Double.hashCode(this.hours)) * 31) + Double.hashCode(this.totalHours)) * 31) + Double.hashCode(this.overtime1Hours)) * 31) + Double.hashCode(this.overtime1Rate)) * 31) + Double.hashCode(this.overtime2Hours)) * 31) + Double.hashCode(this.overtime2Rate)) * 31) + Boolean.hashCode(this.isRevised)) * 31) + Boolean.hashCode(this.hasPunchOver6Hours);
    }

    public String toString() {
        return "PaysheetModernTimecardItem(id=" + this.id + ", payAmount=" + this.payAmount + ", isSelected=" + this.isSelected + ", timecardId=" + this.timecardId + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", hourlyRateAmount=" + this.hourlyRateAmount + ", hours=" + this.hours + ", totalHours=" + this.totalHours + ", overtime1Hours=" + this.overtime1Hours + ", overtime1Rate=" + this.overtime1Rate + ", overtime2Hours=" + this.overtime2Hours + ", overtime2Rate=" + this.overtime2Rate + ", isRevised=" + this.isRevised + ", hasPunchOver6Hours=" + this.hasPunchOver6Hours + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaysheetModernTimecardItem(Integer num, double d, boolean z, long j, Date clockInDateTime, Date clockOutDateTime, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z2, boolean z3) {
        super(null);
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(clockOutDateTime, "clockOutDateTime");
        this.id = num;
        this.payAmount = d;
        this.isSelected = z;
        this.timecardId = j;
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
        this.hasPunchOver6Hours = z3;
    }

    public /* synthetic */ PaysheetModernTimecardItem(Integer num, double d, boolean z, long j, Date date, Date date2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? 0.0d : d, (i & 4) != 0 ? false : z, j, date, date2, d2, d3, d4, d5, d6, d7, d8, z2, z3);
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

    public final long getTimecardId() {
        return this.timecardId;
    }

    public final void setTimecardId(long j) {
        this.timecardId = j;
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

    public final boolean getHasPunchOver6Hours() {
        return this.hasPunchOver6Hours;
    }

    public final void setHasPunchOver6Hours(boolean z) {
        this.hasPunchOver6Hours = z;
    }
}
