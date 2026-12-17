package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailResultData;", "", "type", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailResultType;", "task", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkerTaskDto;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailResultType;Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkerTaskDto;)V", "getType", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailResultType;", "getTask", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkerTaskDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskDetailResultData {
    public static final int $stable = 8;
    private final WorkerTaskDto task;
    private final TaskDetailResultType type;

    public static /* synthetic */ TaskDetailResultData copy$default(TaskDetailResultData taskDetailResultData, TaskDetailResultType taskDetailResultType, WorkerTaskDto workerTaskDto, int i, Object obj) {
        if ((i & 1) != 0) {
            taskDetailResultType = taskDetailResultData.type;
        }
        if ((i & 2) != 0) {
            workerTaskDto = taskDetailResultData.task;
        }
        return taskDetailResultData.copy(taskDetailResultType, workerTaskDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TaskDetailResultType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkerTaskDto getTask() {
        return this.task;
    }

    public final TaskDetailResultData copy(TaskDetailResultType type, WorkerTaskDto task) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TaskDetailResultData(type, task);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskDetailResultData)) {
            return false;
        }
        TaskDetailResultData taskDetailResultData = (TaskDetailResultData) other;
        return this.type == taskDetailResultData.type && Intrinsics.areEqual(this.task, taskDetailResultData.task);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        WorkerTaskDto workerTaskDto = this.task;
        return iHashCode + (workerTaskDto == null ? 0 : workerTaskDto.hashCode());
    }

    public String toString() {
        return "TaskDetailResultData(type=" + this.type + ", task=" + this.task + ")";
    }

    public TaskDetailResultData(TaskDetailResultType type, WorkerTaskDto workerTaskDto) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.task = workerTaskDto;
    }

    public final WorkerTaskDto getTask() {
        return this.task;
    }

    public final TaskDetailResultType getType() {
        return this.type;
    }
}
