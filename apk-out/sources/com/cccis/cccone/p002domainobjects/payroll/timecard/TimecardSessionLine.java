package com.cccis.cccone.p002domainobjects.payroll.timecard;

import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimecardSessionLine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b>\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010E\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00103J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0096\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010IJ\u0014\u0010J\u001a\u00020\u00052\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010M\u001a\u00020\tHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b7\u00103\"\u0004\b8\u00105R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b9\u0010\u001cR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'¨\u0006N"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;", "", "id", "", "isShopTime", "", "repairOrderId", "teamId", "allocatedTo", "", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "startDateTime", "Ljava/util/Date;", "endDateTime", "originalHours", "", "finalHours", "isRevised", "comments", "<init>", "(IZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "()Z", "setShopTime", "(Z)V", "getRepairOrderId", "()Ljava/lang/Integer;", "setRepairOrderId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTeamId", "setTeamId", "getAllocatedTo", "()Ljava/lang/String;", "setAllocatedTo", "(Ljava/lang/String;)V", "getLaborAccount", "()Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "setLaborAccount", "(Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;)V", "getStartDateTime", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "getEndDateTime", "setEndDateTime", "getOriginalHours", "()Ljava/lang/Double;", "setOriginalHours", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getFinalHours", "setFinalHours", "setRevised", "getComments", "setComments", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(IZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;Ljava/util/Date;Ljava/util/Date;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;", "equals", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimecardSessionLine {
    private String allocatedTo;
    private String comments;
    private Date endDateTime;
    private Double finalHours;
    private int id;
    private boolean isRevised;
    private boolean isShopTime;
    private LaborAccount laborAccount;
    private Double originalHours;
    private Integer repairOrderId;
    private Date startDateTime;
    private Integer teamId;

    public static /* synthetic */ TimecardSessionLine copy$default(TimecardSessionLine timecardSessionLine, int i, boolean z, Integer num, Integer num2, String str, LaborAccount laborAccount, Date date, Date date2, Double d, Double d2, boolean z2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = timecardSessionLine.id;
        }
        if ((i2 & 2) != 0) {
            z = timecardSessionLine.isShopTime;
        }
        if ((i2 & 4) != 0) {
            num = timecardSessionLine.repairOrderId;
        }
        if ((i2 & 8) != 0) {
            num2 = timecardSessionLine.teamId;
        }
        if ((i2 & 16) != 0) {
            str = timecardSessionLine.allocatedTo;
        }
        if ((i2 & 32) != 0) {
            laborAccount = timecardSessionLine.laborAccount;
        }
        if ((i2 & 64) != 0) {
            date = timecardSessionLine.startDateTime;
        }
        if ((i2 & 128) != 0) {
            date2 = timecardSessionLine.endDateTime;
        }
        if ((i2 & 256) != 0) {
            d = timecardSessionLine.originalHours;
        }
        if ((i2 & 512) != 0) {
            d2 = timecardSessionLine.finalHours;
        }
        if ((i2 & 1024) != 0) {
            z2 = timecardSessionLine.isRevised;
        }
        if ((i2 & 2048) != 0) {
            str2 = timecardSessionLine.comments;
        }
        boolean z3 = z2;
        String str3 = str2;
        Double d3 = d;
        Double d4 = d2;
        Date date3 = date;
        Date date4 = date2;
        String str4 = str;
        LaborAccount laborAccount2 = laborAccount;
        return timecardSessionLine.copy(i, z, num, num2, str4, laborAccount2, date3, date4, d3, d4, z3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getFinalHours() {
        return this.finalHours;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsRevised() {
        return this.isRevised;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsShopTime() {
        return this.isShopTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTeamId() {
        return this.teamId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAllocatedTo() {
        return this.allocatedTo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LaborAccount getLaborAccount() {
        return this.laborAccount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getOriginalHours() {
        return this.originalHours;
    }

    public final TimecardSessionLine copy(int id, boolean isShopTime, Integer repairOrderId, Integer teamId, String allocatedTo, LaborAccount laborAccount, Date startDateTime, Date endDateTime, Double originalHours, Double finalHours, boolean isRevised, String comments) {
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        return new TimecardSessionLine(id, isShopTime, repairOrderId, teamId, allocatedTo, laborAccount, startDateTime, endDateTime, originalHours, finalHours, isRevised, comments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardSessionLine)) {
            return false;
        }
        TimecardSessionLine timecardSessionLine = (TimecardSessionLine) other;
        return this.id == timecardSessionLine.id && this.isShopTime == timecardSessionLine.isShopTime && Intrinsics.areEqual(this.repairOrderId, timecardSessionLine.repairOrderId) && Intrinsics.areEqual(this.teamId, timecardSessionLine.teamId) && Intrinsics.areEqual(this.allocatedTo, timecardSessionLine.allocatedTo) && Intrinsics.areEqual(this.laborAccount, timecardSessionLine.laborAccount) && Intrinsics.areEqual(this.startDateTime, timecardSessionLine.startDateTime) && Intrinsics.areEqual(this.endDateTime, timecardSessionLine.endDateTime) && Intrinsics.areEqual((Object) this.originalHours, (Object) timecardSessionLine.originalHours) && Intrinsics.areEqual((Object) this.finalHours, (Object) timecardSessionLine.finalHours) && this.isRevised == timecardSessionLine.isRevised && Intrinsics.areEqual(this.comments, timecardSessionLine.comments);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.isShopTime)) * 31;
        Integer num = this.repairOrderId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.teamId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.allocatedTo;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        LaborAccount laborAccount = this.laborAccount;
        int iHashCode5 = (((iHashCode4 + (laborAccount == null ? 0 : laborAccount.hashCode())) * 31) + this.startDateTime.hashCode()) * 31;
        Date date = this.endDateTime;
        int iHashCode6 = (iHashCode5 + (date == null ? 0 : date.hashCode())) * 31;
        Double d = this.originalHours;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.finalHours;
        int iHashCode8 = (((iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31) + Boolean.hashCode(this.isRevised)) * 31;
        String str2 = this.comments;
        return iHashCode8 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TimecardSessionLine(id=" + this.id + ", isShopTime=" + this.isShopTime + ", repairOrderId=" + this.repairOrderId + ", teamId=" + this.teamId + ", allocatedTo=" + this.allocatedTo + ", laborAccount=" + this.laborAccount + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", originalHours=" + this.originalHours + ", finalHours=" + this.finalHours + ", isRevised=" + this.isRevised + ", comments=" + this.comments + ")";
    }

    public TimecardSessionLine(int i, boolean z, Integer num, Integer num2, String str, LaborAccount laborAccount, Date startDateTime, Date date, Double d, Double d2, boolean z2, String str2) {
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        this.id = i;
        this.isShopTime = z;
        this.repairOrderId = num;
        this.teamId = num2;
        this.allocatedTo = str;
        this.laborAccount = laborAccount;
        this.startDateTime = startDateTime;
        this.endDateTime = date;
        this.originalHours = d;
        this.finalHours = d2;
        this.isRevised = z2;
        this.comments = str2;
    }

    public /* synthetic */ TimecardSessionLine(int i, boolean z, Integer num, Integer num2, String str, LaborAccount laborAccount, Date date, Date date2, Double d, Double d2, boolean z2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : str, laborAccount, date, date2, (i2 & 256) != 0 ? null : d, (i2 & 512) != 0 ? null : d2, (i2 & 1024) != 0 ? false : z2, (i2 & 2048) != 0 ? null : str2);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final boolean isShopTime() {
        return this.isShopTime;
    }

    public final void setShopTime(boolean z) {
        this.isShopTime = z;
    }

    public final Integer getRepairOrderId() {
        return this.repairOrderId;
    }

    public final void setRepairOrderId(Integer num) {
        this.repairOrderId = num;
    }

    public final Integer getTeamId() {
        return this.teamId;
    }

    public final void setTeamId(Integer num) {
        this.teamId = num;
    }

    public final String getAllocatedTo() {
        return this.allocatedTo;
    }

    public final void setAllocatedTo(String str) {
        this.allocatedTo = str;
    }

    public final LaborAccount getLaborAccount() {
        return this.laborAccount;
    }

    public final void setLaborAccount(LaborAccount laborAccount) {
        this.laborAccount = laborAccount;
    }

    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    public final void setStartDateTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.startDateTime = date;
    }

    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    public final void setEndDateTime(Date date) {
        this.endDateTime = date;
    }

    public final Double getOriginalHours() {
        return this.originalHours;
    }

    public final void setOriginalHours(Double d) {
        this.originalHours = d;
    }

    public final Double getFinalHours() {
        return this.finalHours;
    }

    public final void setFinalHours(Double d) {
        this.finalHours = d;
    }

    public final boolean isRevised() {
        return this.isRevised;
    }

    public final void setRevised(boolean z) {
        this.isRevised = z;
    }

    public final String getComments() {
        return this.comments;
    }

    public final void setComments(String str) {
        this.comments = str;
    }
}
