package com.cccis.cccone.p002domainobjects;

import androidx.core.app.NotificationCompat;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkerTask.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\fR\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018R\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0018R\u0014\u0010!\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\fR\u0014\u0010#\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0010R\u0012\u0010%\u001a\u00020&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u0004\u0018\u00010*X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0005R\u0014\u0010/\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0010R\u0014\u00101\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0010R\u0014\u00103\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\fR\u0014\u00105\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0010R\u0014\u00107\u001a\u0004\u0018\u00010\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0010¨\u00069À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/domainobjects/IWorkerTask;", "", "id", "", "getId", "()Ljava/lang/Long;", "repairFacilityID", "", "getRepairFacilityID", "()I", "assignedToWorkerID", "getAssignedToWorkerID", "()Ljava/lang/Integer;", "assignedToWorkerName", "", "getAssignedToWorkerName", "()Ljava/lang/String;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "createdDateTime", "Ljava/util/Date;", "getCreatedDateTime", "()Ljava/util/Date;", "createdByUserID", "getCreatedByUserID", "closedDateTime", "getClosedDateTime", "originalDueDateTime", "getOriginalDueDateTime", "finalDueDateTime", "getFinalDueDateTime", "durationMinutes", "getDurationMinutes", "comments", "getComments", "type", "Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "getType", "()Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "source", "Lcom/cccis/cccone/domainobjects/WorkerTaskSource;", "getSource", "()Lcom/cccis/cccone/domainobjects/WorkerTaskSource;", "repairOrderID", "getRepairOrderID", "repairOrderNumber", "getRepairOrderNumber", "jobNumber", "getJobNumber", "vehicleYear", "getVehicleYear", "vehicleMake", "getVehicleMake", "vehicleModel", "getVehicleModel", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkerTask {
    Integer getAssignedToWorkerID();

    String getAssignedToWorkerName();

    Date getClosedDateTime();

    String getComments();

    Integer getCreatedByUserID();

    Date getCreatedDateTime();

    Integer getDurationMinutes();

    Date getFinalDueDateTime();

    Long getId();

    String getJobNumber();

    Date getOriginalDueDateTime();

    int getRepairFacilityID();

    Long getRepairOrderID();

    String getRepairOrderNumber();

    WorkerTaskSource getSource();

    WorkerTaskStatus getStatus();

    WorkerTaskType getType();

    String getVehicleMake();

    String getVehicleModel();

    Integer getVehicleYear();
}
