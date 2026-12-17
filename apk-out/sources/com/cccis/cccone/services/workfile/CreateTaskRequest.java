package com.cccis.cccone.services.workfile;

import androidx.core.app.NotificationCompat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TasksRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JX\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\tHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006)"}, d2 = {"Lcom/cccis/cccone/services/workfile/CreateTaskRequest;", "Lcom/cccis/cccone/services/workfile/ICreateTaskRequest;", "workerTaskTypeID", "", "assignedToWorkerID", NotificationCompat.CATEGORY_STATUS, "dueDateTime", "Ljava/util/Date;", "comments", "", "clientGuid", "repairFacilityId", "<init>", "(ILjava/lang/Integer;ILjava/util/Date;Ljava/lang/String;Ljava/lang/String;I)V", "getWorkerTaskTypeID", "()I", "getAssignedToWorkerID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "getDueDateTime", "()Ljava/util/Date;", "getComments", "()Ljava/lang/String;", "getClientGuid", "getRepairFacilityId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/Integer;ILjava/util/Date;Ljava/lang/String;Ljava/lang/String;I)Lcom/cccis/cccone/services/workfile/CreateTaskRequest;", "equals", "", "other", "", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateTaskRequest implements ICreateTaskRequest {
    public static final int $stable = 8;
    private final Integer assignedToWorkerID;
    private final String clientGuid;
    private final String comments;
    private final Date dueDateTime;
    private final int repairFacilityId;
    private final int status;
    private final int workerTaskTypeID;

    public static /* synthetic */ CreateTaskRequest copy$default(CreateTaskRequest createTaskRequest, int i, Integer num, int i2, Date date, String str, String str2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = createTaskRequest.workerTaskTypeID;
        }
        if ((i4 & 2) != 0) {
            num = createTaskRequest.assignedToWorkerID;
        }
        if ((i4 & 4) != 0) {
            i2 = createTaskRequest.status;
        }
        if ((i4 & 8) != 0) {
            date = createTaskRequest.dueDateTime;
        }
        if ((i4 & 16) != 0) {
            str = createTaskRequest.comments;
        }
        if ((i4 & 32) != 0) {
            str2 = createTaskRequest.clientGuid;
        }
        if ((i4 & 64) != 0) {
            i3 = createTaskRequest.repairFacilityId;
        }
        String str3 = str2;
        int i5 = i3;
        String str4 = str;
        int i6 = i2;
        return createTaskRequest.copy(i, num, i6, date, str4, str3, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWorkerTaskTypeID() {
        return this.workerTaskTypeID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAssignedToWorkerID() {
        return this.assignedToWorkerID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getDueDateTime() {
        return this.dueDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClientGuid() {
        return this.clientGuid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final CreateTaskRequest copy(int workerTaskTypeID, Integer assignedToWorkerID, int status, Date dueDateTime, String comments, String clientGuid, int repairFacilityId) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(clientGuid, "clientGuid");
        return new CreateTaskRequest(workerTaskTypeID, assignedToWorkerID, status, dueDateTime, comments, clientGuid, repairFacilityId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateTaskRequest)) {
            return false;
        }
        CreateTaskRequest createTaskRequest = (CreateTaskRequest) other;
        return this.workerTaskTypeID == createTaskRequest.workerTaskTypeID && Intrinsics.areEqual(this.assignedToWorkerID, createTaskRequest.assignedToWorkerID) && this.status == createTaskRequest.status && Intrinsics.areEqual(this.dueDateTime, createTaskRequest.dueDateTime) && Intrinsics.areEqual(this.comments, createTaskRequest.comments) && Intrinsics.areEqual(this.clientGuid, createTaskRequest.clientGuid) && this.repairFacilityId == createTaskRequest.repairFacilityId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.workerTaskTypeID) * 31;
        Integer num = this.assignedToWorkerID;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.status)) * 31;
        Date date = this.dueDateTime;
        return ((((((iHashCode2 + (date != null ? date.hashCode() : 0)) * 31) + this.comments.hashCode()) * 31) + this.clientGuid.hashCode()) * 31) + Integer.hashCode(this.repairFacilityId);
    }

    public String toString() {
        return "CreateTaskRequest(workerTaskTypeID=" + this.workerTaskTypeID + ", assignedToWorkerID=" + this.assignedToWorkerID + ", status=" + this.status + ", dueDateTime=" + this.dueDateTime + ", comments=" + this.comments + ", clientGuid=" + this.clientGuid + ", repairFacilityId=" + this.repairFacilityId + ")";
    }

    public CreateTaskRequest(int i, Integer num, int i2, Date date, String comments, String clientGuid, int i3) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(clientGuid, "clientGuid");
        this.workerTaskTypeID = i;
        this.assignedToWorkerID = num;
        this.status = i2;
        this.dueDateTime = date;
        this.comments = comments;
        this.clientGuid = clientGuid;
        this.repairFacilityId = i3;
    }

    @Override // com.cccis.cccone.services.workfile.ITaskRequest
    public int getWorkerTaskTypeID() {
        return this.workerTaskTypeID;
    }

    @Override // com.cccis.cccone.services.workfile.ITaskRequest
    public Integer getAssignedToWorkerID() {
        return this.assignedToWorkerID;
    }

    @Override // com.cccis.cccone.services.workfile.ITaskRequest
    public int getStatus() {
        return this.status;
    }

    @Override // com.cccis.cccone.services.workfile.ITaskRequest
    public Date getDueDateTime() {
        return this.dueDateTime;
    }

    @Override // com.cccis.cccone.services.workfile.ITaskRequest
    public String getComments() {
        return this.comments;
    }

    @Override // com.cccis.cccone.services.workfile.ICreateTaskRequest
    public String getClientGuid() {
        return this.clientGuid;
    }

    @Override // com.cccis.cccone.services.workfile.ICreateTaskRequest
    public int getRepairFacilityId() {
        return this.repairFacilityId;
    }
}
