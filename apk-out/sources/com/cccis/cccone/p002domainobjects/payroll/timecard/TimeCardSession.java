package com.cccis.cccone.p002domainobjects.payroll.timecard;

import androidx.core.app.NotificationCompat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeCardSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\bI\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u000bHÆ\u0003J\t\u0010R\u001a\u00020\rHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0013HÆ\u0003J\t\u0010X\u001a\u00020\u0015HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010CJ\u0011\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0018HÆ\u0003J¾\u0001\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010\\J\u0014\u0010]\u001a\u00020\u00132\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010_\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010`\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010 \"\u0004\b:\u0010\"R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010;\"\u0004\b<\u0010=R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010F\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006a"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;", "", "id", "", "payStatus", "", "workerId", "workerName", "repairFacilityId", "repairFacilityName", "hourlyPayAmount", "", "clockInDateTime", "Ljava/util/Date;", "clockOutDateTime", "revisedClockInDateTime", "revisedClockOutDateTime", NotificationCompat.CATEGORY_STATUS, "isReadOnly", "", "shopLine", "Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;", "totalHours", "lines", "", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;DLjava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;Ljava/lang/Double;Ljava/util/List;)V", "getId", "()I", "setId", "(I)V", "getPayStatus", "()Ljava/lang/String;", "setPayStatus", "(Ljava/lang/String;)V", "getWorkerId", "setWorkerId", "getWorkerName", "setWorkerName", "getRepairFacilityId", "setRepairFacilityId", "getRepairFacilityName", "setRepairFacilityName", "getHourlyPayAmount", "()D", "setHourlyPayAmount", "(D)V", "getClockInDateTime", "()Ljava/util/Date;", "setClockInDateTime", "(Ljava/util/Date;)V", "getClockOutDateTime", "setClockOutDateTime", "getRevisedClockInDateTime", "setRevisedClockInDateTime", "getRevisedClockOutDateTime", "setRevisedClockOutDateTime", "getStatus", "setStatus", "()Z", "setReadOnly", "(Z)V", "getShopLine", "()Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;", "setShopLine", "(Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;)V", "getTotalHours", "()Ljava/lang/Double;", "setTotalHours", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLines", "()Ljava/util/List;", "setLines", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;DLjava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;Ljava/lang/Double;Ljava/util/List;)Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;", "equals", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TimeCardSession {
    private Date clockInDateTime;
    private Date clockOutDateTime;
    private double hourlyPayAmount;
    private int id;
    private boolean isReadOnly;
    private List<TimecardSessionLine> lines;
    private String payStatus;
    private int repairFacilityId;
    private String repairFacilityName;
    private Date revisedClockInDateTime;
    private Date revisedClockOutDateTime;
    private TimecardSessionLine shopLine;
    private String status;
    private Double totalHours;
    private int workerId;
    private String workerName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeCardSession copy$default(TimeCardSession timeCardSession, int i, String str, int i2, String str2, int i3, String str3, double d, Date date, Date date2, Date date3, Date date4, String str4, boolean z, TimecardSessionLine timecardSessionLine, Double d2, List list, int i4, Object obj) {
        int i5 = (i4 & 1) != 0 ? timeCardSession.id : i;
        return timeCardSession.copy(i5, (i4 & 2) != 0 ? timeCardSession.payStatus : str, (i4 & 4) != 0 ? timeCardSession.workerId : i2, (i4 & 8) != 0 ? timeCardSession.workerName : str2, (i4 & 16) != 0 ? timeCardSession.repairFacilityId : i3, (i4 & 32) != 0 ? timeCardSession.repairFacilityName : str3, (i4 & 64) != 0 ? timeCardSession.hourlyPayAmount : d, (i4 & 128) != 0 ? timeCardSession.clockInDateTime : date, (i4 & 256) != 0 ? timeCardSession.clockOutDateTime : date2, (i4 & 512) != 0 ? timeCardSession.revisedClockInDateTime : date3, (i4 & 1024) != 0 ? timeCardSession.revisedClockOutDateTime : date4, (i4 & 2048) != 0 ? timeCardSession.status : str4, (i4 & 4096) != 0 ? timeCardSession.isReadOnly : z, (i4 & 8192) != 0 ? timeCardSession.shopLine : timecardSessionLine, (i4 & 16384) != 0 ? timeCardSession.totalHours : d2, (i4 & 32768) != 0 ? timeCardSession.lines : list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Date getRevisedClockInDateTime() {
        return this.revisedClockInDateTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Date getRevisedClockOutDateTime() {
        return this.revisedClockOutDateTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TimecardSessionLine getShopLine() {
        return this.shopLine;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getTotalHours() {
        return this.totalHours;
    }

    public final List<TimecardSessionLine> component16() {
        return this.lines;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayStatus() {
        return this.payStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWorkerId() {
        return this.workerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWorkerName() {
        return this.workerName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRepairFacilityName() {
        return this.repairFacilityName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getHourlyPayAmount() {
        return this.hourlyPayAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Date getClockInDateTime() {
        return this.clockInDateTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Date getClockOutDateTime() {
        return this.clockOutDateTime;
    }

    public final TimeCardSession copy(int id, String payStatus, int workerId, String workerName, int repairFacilityId, String repairFacilityName, double hourlyPayAmount, Date clockInDateTime, Date clockOutDateTime, Date revisedClockInDateTime, Date revisedClockOutDateTime, String status, boolean isReadOnly, TimecardSessionLine shopLine, Double totalHours, List<TimecardSessionLine> lines) {
        Intrinsics.checkNotNullParameter(payStatus, "payStatus");
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        Intrinsics.checkNotNullParameter(repairFacilityName, "repairFacilityName");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(shopLine, "shopLine");
        return new TimeCardSession(id, payStatus, workerId, workerName, repairFacilityId, repairFacilityName, hourlyPayAmount, clockInDateTime, clockOutDateTime, revisedClockInDateTime, revisedClockOutDateTime, status, isReadOnly, shopLine, totalHours, lines);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeCardSession)) {
            return false;
        }
        TimeCardSession timeCardSession = (TimeCardSession) other;
        return this.id == timeCardSession.id && Intrinsics.areEqual(this.payStatus, timeCardSession.payStatus) && this.workerId == timeCardSession.workerId && Intrinsics.areEqual(this.workerName, timeCardSession.workerName) && this.repairFacilityId == timeCardSession.repairFacilityId && Intrinsics.areEqual(this.repairFacilityName, timeCardSession.repairFacilityName) && Double.compare(this.hourlyPayAmount, timeCardSession.hourlyPayAmount) == 0 && Intrinsics.areEqual(this.clockInDateTime, timeCardSession.clockInDateTime) && Intrinsics.areEqual(this.clockOutDateTime, timeCardSession.clockOutDateTime) && Intrinsics.areEqual(this.revisedClockInDateTime, timeCardSession.revisedClockInDateTime) && Intrinsics.areEqual(this.revisedClockOutDateTime, timeCardSession.revisedClockOutDateTime) && Intrinsics.areEqual(this.status, timeCardSession.status) && this.isReadOnly == timeCardSession.isReadOnly && Intrinsics.areEqual(this.shopLine, timeCardSession.shopLine) && Intrinsics.areEqual((Object) this.totalHours, (Object) timeCardSession.totalHours) && Intrinsics.areEqual(this.lines, timeCardSession.lines);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Integer.hashCode(this.id) * 31) + this.payStatus.hashCode()) * 31) + Integer.hashCode(this.workerId)) * 31) + this.workerName.hashCode()) * 31) + Integer.hashCode(this.repairFacilityId)) * 31) + this.repairFacilityName.hashCode()) * 31) + Double.hashCode(this.hourlyPayAmount)) * 31) + this.clockInDateTime.hashCode()) * 31;
        Date date = this.clockOutDateTime;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.revisedClockInDateTime;
        int iHashCode3 = (iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.revisedClockOutDateTime;
        int iHashCode4 = (((((((iHashCode3 + (date3 == null ? 0 : date3.hashCode())) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + this.shopLine.hashCode()) * 31;
        Double d = this.totalHours;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        List<TimecardSessionLine> list = this.lines;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TimeCardSession(id=" + this.id + ", payStatus=" + this.payStatus + ", workerId=" + this.workerId + ", workerName=" + this.workerName + ", repairFacilityId=" + this.repairFacilityId + ", repairFacilityName=" + this.repairFacilityName + ", hourlyPayAmount=" + this.hourlyPayAmount + ", clockInDateTime=" + this.clockInDateTime + ", clockOutDateTime=" + this.clockOutDateTime + ", revisedClockInDateTime=" + this.revisedClockInDateTime + ", revisedClockOutDateTime=" + this.revisedClockOutDateTime + ", status=" + this.status + ", isReadOnly=" + this.isReadOnly + ", shopLine=" + this.shopLine + ", totalHours=" + this.totalHours + ", lines=" + this.lines + ")";
    }

    public TimeCardSession(int i, String payStatus, int i2, String workerName, int i3, String repairFacilityName, double d, Date clockInDateTime, Date date, Date date2, Date date3, String status, boolean z, TimecardSessionLine shopLine, Double d2, List<TimecardSessionLine> list) {
        Intrinsics.checkNotNullParameter(payStatus, "payStatus");
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        Intrinsics.checkNotNullParameter(repairFacilityName, "repairFacilityName");
        Intrinsics.checkNotNullParameter(clockInDateTime, "clockInDateTime");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(shopLine, "shopLine");
        this.id = i;
        this.payStatus = payStatus;
        this.workerId = i2;
        this.workerName = workerName;
        this.repairFacilityId = i3;
        this.repairFacilityName = repairFacilityName;
        this.hourlyPayAmount = d;
        this.clockInDateTime = clockInDateTime;
        this.clockOutDateTime = date;
        this.revisedClockInDateTime = date2;
        this.revisedClockOutDateTime = date3;
        this.status = status;
        this.isReadOnly = z;
        this.shopLine = shopLine;
        this.totalHours = d2;
        this.lines = list;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getPayStatus() {
        return this.payStatus;
    }

    public final void setPayStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payStatus = str;
    }

    public final int getWorkerId() {
        return this.workerId;
    }

    public final void setWorkerId(int i) {
        this.workerId = i;
    }

    public final String getWorkerName() {
        return this.workerName;
    }

    public final void setWorkerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workerName = str;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final void setRepairFacilityId(int i) {
        this.repairFacilityId = i;
    }

    public final String getRepairFacilityName() {
        return this.repairFacilityName;
    }

    public final void setRepairFacilityName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repairFacilityName = str;
    }

    public final double getHourlyPayAmount() {
        return this.hourlyPayAmount;
    }

    public final void setHourlyPayAmount(double d) {
        this.hourlyPayAmount = d;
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
        this.clockOutDateTime = date;
    }

    public final Date getRevisedClockInDateTime() {
        return this.revisedClockInDateTime;
    }

    public final void setRevisedClockInDateTime(Date date) {
        this.revisedClockInDateTime = date;
    }

    public final Date getRevisedClockOutDateTime() {
        return this.revisedClockOutDateTime;
    }

    public final void setRevisedClockOutDateTime(Date date) {
        this.revisedClockOutDateTime = date;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final void setReadOnly(boolean z) {
        this.isReadOnly = z;
    }

    public final TimecardSessionLine getShopLine() {
        return this.shopLine;
    }

    public final void setShopLine(TimecardSessionLine timecardSessionLine) {
        Intrinsics.checkNotNullParameter(timecardSessionLine, "<set-?>");
        this.shopLine = timecardSessionLine;
    }

    public final Double getTotalHours() {
        return this.totalHours;
    }

    public final void setTotalHours(Double d) {
        this.totalHours = d;
    }

    public final List<TimecardSessionLine> getLines() {
        return this.lines;
    }

    public final void setLines(List<TimecardSessionLine> list) {
        this.lines = list;
    }
}
