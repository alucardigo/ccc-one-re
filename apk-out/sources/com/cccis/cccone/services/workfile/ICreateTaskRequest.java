package com.cccis.cccone.services.workfile;

import kotlin.Metadata;

/* JADX INFO: compiled from: TasksRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/ICreateTaskRequest;", "Lcom/cccis/cccone/services/workfile/ITaskRequest;", "clientGuid", "", "getClientGuid", "()Ljava/lang/String;", "repairFacilityId", "", "getRepairFacilityId", "()I", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICreateTaskRequest extends ITaskRequest {
    String getClientGuid();

    int getRepairFacilityId();
}
