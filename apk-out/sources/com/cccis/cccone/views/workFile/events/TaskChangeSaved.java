package com.cccis.cccone.views.workFile.events;

import com.cccis.cccone.p002domainobjects.WorkerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileUpdates.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/events/TaskChangeSaved;", "", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkerTask;)V", "getTask", "()Lcom/cccis/cccone/domainobjects/WorkerTask;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskChangeSaved {
    public static final int $stable = 8;
    private final WorkerTask task;

    public static /* synthetic */ TaskChangeSaved copy$default(TaskChangeSaved taskChangeSaved, WorkerTask workerTask, int i, Object obj) {
        if ((i & 1) != 0) {
            workerTask = taskChangeSaved.task;
        }
        return taskChangeSaved.copy(workerTask);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkerTask getTask() {
        return this.task;
    }

    public final TaskChangeSaved copy(WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return new TaskChangeSaved(task);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TaskChangeSaved) && Intrinsics.areEqual(this.task, ((TaskChangeSaved) other).task);
    }

    public int hashCode() {
        return this.task.hashCode();
    }

    public String toString() {
        return "TaskChangeSaved(task=" + this.task + ")";
    }

    public TaskChangeSaved(WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.task = task;
    }

    public final WorkerTask getTask() {
        return this.task;
    }
}
