package com.cccis.cccone.services.workfile;

import androidx.core.app.NotificationCompat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TasksRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JD\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\tHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/cccis/cccone/services/workfile/UpdateTaskRequest;", "Lcom/cccis/cccone/services/workfile/ITaskRequest;", "workerTaskTypeID", "", "assignedToWorkerID", NotificationCompat.CATEGORY_STATUS, "dueDateTime", "Ljava/util/Date;", "comments", "", "<init>", "(ILjava/lang/Integer;ILjava/util/Date;Ljava/lang/String;)V", "getWorkerTaskTypeID", "()I", "getAssignedToWorkerID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "getDueDateTime", "()Ljava/util/Date;", "getComments", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/Integer;ILjava/util/Date;Ljava/lang/String;)Lcom/cccis/cccone/services/workfile/UpdateTaskRequest;", "equals", "", "other", "", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateTaskRequest implements ITaskRequest {
    public static final int $stable = 8;
    private final Integer assignedToWorkerID;
    private final String comments;
    private final Date dueDateTime;
    private final int status;
    private final int workerTaskTypeID;

    public static /* synthetic */ UpdateTaskRequest copy$default(UpdateTaskRequest updateTaskRequest, int i, Integer num, int i2, Date date, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = updateTaskRequest.workerTaskTypeID;
        }
        if ((i3 & 2) != 0) {
            num = updateTaskRequest.assignedToWorkerID;
        }
        if ((i3 & 4) != 0) {
            i2 = updateTaskRequest.status;
        }
        if ((i3 & 8) != 0) {
            date = updateTaskRequest.dueDateTime;
        }
        if ((i3 & 16) != 0) {
            str = updateTaskRequest.comments;
        }
        String str2 = str;
        int i4 = i2;
        return updateTaskRequest.copy(i, num, i4, date, str2);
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

    public final UpdateTaskRequest copy(int workerTaskTypeID, Integer assignedToWorkerID, int status, Date dueDateTime, String comments) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        return new UpdateTaskRequest(workerTaskTypeID, assignedToWorkerID, status, dueDateTime, comments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateTaskRequest)) {
            return false;
        }
        UpdateTaskRequest updateTaskRequest = (UpdateTaskRequest) other;
        return this.workerTaskTypeID == updateTaskRequest.workerTaskTypeID && Intrinsics.areEqual(this.assignedToWorkerID, updateTaskRequest.assignedToWorkerID) && this.status == updateTaskRequest.status && Intrinsics.areEqual(this.dueDateTime, updateTaskRequest.dueDateTime) && Intrinsics.areEqual(this.comments, updateTaskRequest.comments);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.workerTaskTypeID) * 31;
        Integer num = this.assignedToWorkerID;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.status)) * 31;
        Date date = this.dueDateTime;
        return ((iHashCode2 + (date != null ? date.hashCode() : 0)) * 31) + this.comments.hashCode();
    }

    public String toString() {
        return "UpdateTaskRequest(workerTaskTypeID=" + this.workerTaskTypeID + ", assignedToWorkerID=" + this.assignedToWorkerID + ", status=" + this.status + ", dueDateTime=" + this.dueDateTime + ", comments=" + this.comments + ")";
    }

    public UpdateTaskRequest(int i, Integer num, int i2, Date date, String comments) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        this.workerTaskTypeID = i;
        this.assignedToWorkerID = num;
        this.status = i2;
        this.dueDateTime = date;
        this.comments = comments;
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
}
