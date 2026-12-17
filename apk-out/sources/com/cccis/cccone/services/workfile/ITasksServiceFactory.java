package com.cccis.cccone.services.workfile;

import kotlin.Metadata;

/* JADX INFO: compiled from: TasksService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "", "create", "Lcom/cccis/cccone/services/workfile/ITasksService;", "workfileId", "", "selectedRepairFacility", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITasksServiceFactory {
    ITasksService create(int selectedRepairFacility);

    ITasksService create(long workfileId, int selectedRepairFacility);
}
