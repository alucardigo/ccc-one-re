package com.cccis.cccone.views.workFile.areas.tasksTab.viewModels;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.services.workfile.TasksError;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskOrError;", "Lcom/cccis/cccone/app/async/ResultXor;", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/TasksError;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkerTask;Lcom/cccis/cccone/services/workfile/TasksError;)V", "getResult", "()Lcom/cccis/cccone/domainobjects/WorkerTask;", "getError", "()Lcom/cccis/cccone/services/workfile/TasksError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskOrError extends ResultXor<WorkerTask> {
    public static final int $stable = 8;
    private final TasksError error;
    private final WorkerTask result;

    /* JADX WARN: Multi-variable type inference failed */
    public TaskOrError() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TaskOrError copy$default(TaskOrError taskOrError, WorkerTask workerTask, TasksError tasksError, int i, Object obj) {
        if ((i & 1) != 0) {
            workerTask = taskOrError.result;
        }
        if ((i & 2) != 0) {
            tasksError = taskOrError.error;
        }
        return taskOrError.copy(workerTask, tasksError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkerTask getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TasksError getError() {
        return this.error;
    }

    public final TaskOrError copy(WorkerTask result, TasksError error) {
        return new TaskOrError(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskOrError)) {
            return false;
        }
        TaskOrError taskOrError = (TaskOrError) other;
        return Intrinsics.areEqual(this.result, taskOrError.result) && Intrinsics.areEqual(this.error, taskOrError.error);
    }

    public int hashCode() {
        WorkerTask workerTask = this.result;
        int iHashCode = (workerTask == null ? 0 : workerTask.hashCode()) * 31;
        TasksError tasksError = this.error;
        return iHashCode + (tasksError != null ? tasksError.hashCode() : 0);
    }

    public String toString() {
        return "TaskOrError(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ TaskOrError(WorkerTask workerTask, TasksError tasksError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : workerTask, (i & 2) != 0 ? null : tasksError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public WorkerTask getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public TasksError getError() {
        return this.error;
    }

    public TaskOrError(WorkerTask workerTask, TasksError tasksError) {
        super(workerTask, tasksError);
        this.result = workerTask;
        this.error = tasksError;
    }
}
