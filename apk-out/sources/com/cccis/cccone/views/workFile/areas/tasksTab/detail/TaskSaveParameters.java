package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.cccone.services.workfile.TasksResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J$\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001e\b\u0002\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR)\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveParameters;", "", "loadingMessage", "", "mode", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/cccone/services/workfile/TasksResult;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;Lkotlin/jvm/functions/Function1;)V", "getLoadingMessage", "()Ljava/lang/String;", "getMode", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "getAction", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;Lkotlin/jvm/functions/Function1;)Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveParameters;", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskSaveParameters {
    public static final int $stable = 8;
    private final Function1<Continuation<? super TasksResult>, Object> action;
    private final String loadingMessage;
    private final TaskEditMode mode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskSaveParameters copy$default(TaskSaveParameters taskSaveParameters, String str, TaskEditMode taskEditMode, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = taskSaveParameters.loadingMessage;
        }
        if ((i & 2) != 0) {
            taskEditMode = taskSaveParameters.mode;
        }
        if ((i & 4) != 0) {
            function1 = taskSaveParameters.action;
        }
        return taskSaveParameters.copy(str, taskEditMode, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TaskEditMode getMode() {
        return this.mode;
    }

    public final Function1<Continuation<? super TasksResult>, Object> component3() {
        return this.action;
    }

    public final TaskSaveParameters copy(String loadingMessage, TaskEditMode mode, Function1<? super Continuation<? super TasksResult>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(action, "action");
        return new TaskSaveParameters(loadingMessage, mode, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskSaveParameters)) {
            return false;
        }
        TaskSaveParameters taskSaveParameters = (TaskSaveParameters) other;
        return Intrinsics.areEqual(this.loadingMessage, taskSaveParameters.loadingMessage) && this.mode == taskSaveParameters.mode && Intrinsics.areEqual(this.action, taskSaveParameters.action);
    }

    public int hashCode() {
        return (((this.loadingMessage.hashCode() * 31) + this.mode.hashCode()) * 31) + this.action.hashCode();
    }

    public String toString() {
        return "TaskSaveParameters(loadingMessage=" + this.loadingMessage + ", mode=" + this.mode + ", action=" + this.action + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaskSaveParameters(String loadingMessage, TaskEditMode mode, Function1<? super Continuation<? super TasksResult>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(action, "action");
        this.loadingMessage = loadingMessage;
        this.mode = mode;
        this.action = action;
    }

    public final Function1<Continuation<? super TasksResult>, Object> getAction() {
        return this.action;
    }

    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    public final TaskEditMode getMode() {
        return this.mode;
    }
}
