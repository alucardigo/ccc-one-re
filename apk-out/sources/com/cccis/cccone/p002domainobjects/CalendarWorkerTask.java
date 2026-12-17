package com.cccis.cccone.p002domainobjects;

import androidx.core.app.NotificationCompat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/cccis/cccone/domainobjects/CalendarWorkerTask;", "", "<init>", "()V", "workerTaskID", "", "getWorkerTaskID", "()J", "setWorkerTaskID", "(J)V", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "setStatus", "(Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;)V", "closedDateTime", "Ljava/util/Date;", "getClosedDateTime", "()Ljava/util/Date;", "setClosedDateTime", "(Ljava/util/Date;)V", "comments", "", "getComments", "()Ljava/lang/String;", "setComments", "(Ljava/lang/String;)V", "insuranceCompanyName", "getInsuranceCompanyName", "setInsuranceCompanyName", "taskType", "Lcom/cccis/cccone/domainobjects/CalendarWorkerTaskType;", "getTaskType", "()Lcom/cccis/cccone/domainobjects/CalendarWorkerTaskType;", "setTaskType", "(Lcom/cccis/cccone/domainobjects/CalendarWorkerTaskType;)V", "repairOrderInfo", "Lcom/cccis/cccone/domainobjects/CalendarRepairOrderInfo;", "getRepairOrderInfo", "()Lcom/cccis/cccone/domainobjects/CalendarRepairOrderInfo;", "setRepairOrderInfo", "(Lcom/cccis/cccone/domainobjects/CalendarRepairOrderInfo;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CalendarWorkerTask {
    private Date closedDateTime;
    private String comments = "";
    private String insuranceCompanyName = "";
    private CalendarRepairOrderInfo repairOrderInfo;
    private WorkerTaskStatus status;
    private CalendarWorkerTaskType taskType;
    private long workerTaskID;

    public final long getWorkerTaskID() {
        return this.workerTaskID;
    }

    public final void setWorkerTaskID(long j) {
        this.workerTaskID = j;
    }

    public final WorkerTaskStatus getStatus() {
        return this.status;
    }

    public final void setStatus(WorkerTaskStatus workerTaskStatus) {
        this.status = workerTaskStatus;
    }

    public final Date getClosedDateTime() {
        return this.closedDateTime;
    }

    public final void setClosedDateTime(Date date) {
        this.closedDateTime = date;
    }

    public final String getComments() {
        return this.comments;
    }

    public final void setComments(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.comments = str;
    }

    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    public final void setInsuranceCompanyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.insuranceCompanyName = str;
    }

    public final CalendarWorkerTaskType getTaskType() {
        return this.taskType;
    }

    public final void setTaskType(CalendarWorkerTaskType calendarWorkerTaskType) {
        this.taskType = calendarWorkerTaskType;
    }

    public final CalendarRepairOrderInfo getRepairOrderInfo() {
        return this.repairOrderInfo;
    }

    public final void setRepairOrderInfo(CalendarRepairOrderInfo calendarRepairOrderInfo) {
        this.repairOrderInfo = calendarRepairOrderInfo;
    }
}
