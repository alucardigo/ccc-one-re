package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.cccone.p002domainobjects.WorkerHeader;
import com.cccis.cccone.p002domainobjects.WorkerTaskType;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailActionsListener;", "", "onTaskTypeClick", "", "onAssignToClick", "dismissTaskType", "selectedTaskType", "Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "dismissAssignTo", "selectedWorker", "Lcom/cccis/cccone/domainobjects/WorkerHeader;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TaskDetailActionsListener {
    void dismissAssignTo(WorkerHeader selectedWorker);

    void dismissTaskType(WorkerTaskType selectedTaskType);

    void onAssignToClick();

    void onTaskTypeClick();
}
