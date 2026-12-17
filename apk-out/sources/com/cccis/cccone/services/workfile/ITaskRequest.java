package com.cccis.cccone.services.workfile;

import androidx.core.app.NotificationCompat;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: TasksRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/ITaskRequest;", "", "workerTaskTypeID", "", "getWorkerTaskTypeID", "()I", "assignedToWorkerID", "getAssignedToWorkerID", "()Ljava/lang/Integer;", NotificationCompat.CATEGORY_STATUS, "getStatus", "dueDateTime", "Ljava/util/Date;", "getDueDateTime", "()Ljava/util/Date;", "comments", "", "getComments", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITaskRequest {
    Integer getAssignedToWorkerID();

    String getComments();

    Date getDueDateTime();

    int getStatus();

    int getWorkerTaskTypeID();
}
