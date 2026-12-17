package com.cccis.cccone.views.workFile.areas.tasksTab.viewModels;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÂ\u0003Jc\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\bHÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#¨\u00065"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;", "", "taskId", "", "taskType", "", "assignedTo", "assignedToColor", "", "dueDate", "dueDateColor", "comments", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "canEditTask", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Lcom/cccis/cccone/domainobjects/WorkerTask;Z)V", "getTaskId", "()J", "getTaskType", "()Ljava/lang/String;", "getAssignedTo", "getAssignedToColor", "()I", "getDueDate", "getDueDateColor", "getComments", "getTask", "()Lcom/cccis/cccone/domainobjects/WorkerTask;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkerTaskStatus;", "isClosed", "()Z", "isCompletable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Factory", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskViewModel {
    private final String assignedTo;
    private final int assignedToColor;
    private final boolean canEditTask;
    private final String comments;
    private final String dueDate;
    private final int dueDateColor;
    private final boolean isCompletable;
    private final WorkerTask task;
    private final long taskId;
    private final String taskType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int darkOrangeColorRes = R.color.darkOrange;
    private static final int primaryTextColorRes = R.color.primaryText;
    private static final int grey68TextColorRes = R.color.grey68;
    private static final int redTextColorRes = R.color.indicator_red;

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final boolean getCanEditTask() {
        return this.canEditTask;
    }

    public static /* synthetic */ TaskViewModel copy$default(TaskViewModel taskViewModel, long j, String str, String str2, int i, String str3, int i2, String str4, WorkerTask workerTask, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = taskViewModel.taskId;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            str = taskViewModel.taskType;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            str2 = taskViewModel.assignedTo;
        }
        return taskViewModel.copy(j2, str5, str2, (i3 & 8) != 0 ? taskViewModel.assignedToColor : i, (i3 & 16) != 0 ? taskViewModel.dueDate : str3, (i3 & 32) != 0 ? taskViewModel.dueDateColor : i2, (i3 & 64) != 0 ? taskViewModel.comments : str4, (i3 & 128) != 0 ? taskViewModel.task : workerTask, (i3 & 256) != 0 ? taskViewModel.canEditTask : z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAssignedTo() {
        return this.assignedTo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAssignedToColor() {
        return this.assignedToColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDueDate() {
        return this.dueDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDueDateColor() {
        return this.dueDateColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final WorkerTask getTask() {
        return this.task;
    }

    public final TaskViewModel copy(long taskId, String taskType, String assignedTo, int assignedToColor, String dueDate, int dueDateColor, String comments, WorkerTask task, boolean canEditTask) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(assignedTo, "assignedTo");
        Intrinsics.checkNotNullParameter(dueDate, "dueDate");
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(task, "task");
        return new TaskViewModel(taskId, taskType, assignedTo, assignedToColor, dueDate, dueDateColor, comments, task, canEditTask);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskViewModel)) {
            return false;
        }
        TaskViewModel taskViewModel = (TaskViewModel) other;
        return this.taskId == taskViewModel.taskId && Intrinsics.areEqual(this.taskType, taskViewModel.taskType) && Intrinsics.areEqual(this.assignedTo, taskViewModel.assignedTo) && this.assignedToColor == taskViewModel.assignedToColor && Intrinsics.areEqual(this.dueDate, taskViewModel.dueDate) && this.dueDateColor == taskViewModel.dueDateColor && Intrinsics.areEqual(this.comments, taskViewModel.comments) && Intrinsics.areEqual(this.task, taskViewModel.task) && this.canEditTask == taskViewModel.canEditTask;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.taskId) * 31) + this.taskType.hashCode()) * 31) + this.assignedTo.hashCode()) * 31) + Integer.hashCode(this.assignedToColor)) * 31) + this.dueDate.hashCode()) * 31) + Integer.hashCode(this.dueDateColor)) * 31) + this.comments.hashCode()) * 31) + this.task.hashCode()) * 31) + Boolean.hashCode(this.canEditTask);
    }

    public String toString() {
        return "TaskViewModel(taskId=" + this.taskId + ", taskType=" + this.taskType + ", assignedTo=" + this.assignedTo + ", assignedToColor=" + this.assignedToColor + ", dueDate=" + this.dueDate + ", dueDateColor=" + this.dueDateColor + ", comments=" + this.comments + ", task=" + this.task + ", canEditTask=" + this.canEditTask + ")";
    }

    public TaskViewModel(long j, String taskType, String assignedTo, int i, String dueDate, int i2, String comments, WorkerTask task, boolean z) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(assignedTo, "assignedTo");
        Intrinsics.checkNotNullParameter(dueDate, "dueDate");
        Intrinsics.checkNotNullParameter(comments, "comments");
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskId = j;
        this.taskType = taskType;
        this.assignedTo = assignedTo;
        this.assignedToColor = i;
        this.dueDate = dueDate;
        this.dueDateColor = i2;
        this.comments = comments;
        this.task = task;
        this.canEditTask = z;
        this.isCompletable = !isClosed() && z;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    public final String getTaskType() {
        return this.taskType;
    }

    public final String getAssignedTo() {
        return this.assignedTo;
    }

    public final int getAssignedToColor() {
        return this.assignedToColor;
    }

    public final String getDueDate() {
        return this.dueDate;
    }

    public final int getDueDateColor() {
        return this.dueDateColor;
    }

    public final String getComments() {
        return this.comments;
    }

    public final WorkerTask getTask() {
        return this.task;
    }

    public final WorkerTaskStatus getStatus() {
        return this.task.getStatus();
    }

    public final boolean isClosed() {
        return getStatus() == WorkerTaskStatus.Cancelled || getStatus() == WorkerTaskStatus.Complete;
    }

    /* JADX INFO: renamed from: isCompletable, reason: from getter */
    public final boolean getIsCompletable() {
        return this.isCompletable;
    }

    /* JADX INFO: compiled from: TaskViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel$Factory;", "", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "tasksService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "<init>", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;Lcom/cccis/cccone/services/workfile/ITasksService;)V", "timeFormat", "", "create", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final ITasksService tasksService;
        private final String timeFormat;

        public Factory(ITimeFormatProvider timeFormatter, ITasksService tasksService) {
            Intrinsics.checkNotNullParameter(timeFormatter, "timeFormatter");
            Intrinsics.checkNotNullParameter(tasksService, "tasksService");
            this.tasksService = tasksService;
            this.timeFormat = timeFormatter.getFormatString();
        }

        public final TaskViewModel create(WorkerTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return TaskViewModel.INSTANCE.create$androidApp(task, this.timeFormat, this.tasksService.canEditTask(task));
        }
    }

    /* JADX INFO: compiled from: TaskViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel$Companion;", "", "<init>", "()V", "darkOrangeColorRes", "", "getDarkOrangeColorRes", "()I", "primaryTextColorRes", "getPrimaryTextColorRes", "grey68TextColorRes", "getGrey68TextColorRes", "redTextColorRes", "getRedTextColorRes", "create", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "timeFormat", "", "canEditTask", "", "create$androidApp", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getDarkOrangeColorRes() {
            return TaskViewModel.darkOrangeColorRes;
        }

        public final int getPrimaryTextColorRes() {
            return TaskViewModel.primaryTextColorRes;
        }

        public final int getGrey68TextColorRes() {
            return TaskViewModel.grey68TextColorRes;
        }

        public final int getRedTextColorRes() {
            return TaskViewModel.redTextColorRes;
        }

        public final TaskViewModel create$androidApp(WorkerTask task, String timeFormat, boolean canEditTask) {
            String upperCase;
            int darkOrangeColorRes;
            String assignedToWorkerName;
            int darkOrangeColorRes2;
            String strConvertToFriendlyDateTimeString;
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
            String name = task.getType().getName();
            if (name != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                upperCase = name.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
            String str = upperCase == null ? "" : upperCase;
            String assignedToWorkerName2 = task.getAssignedToWorkerName();
            if (assignedToWorkerName2 == null || StringsKt.isBlank(assignedToWorkerName2)) {
                darkOrangeColorRes = getDarkOrangeColorRes();
                assignedToWorkerName = "Unassigned";
            } else {
                assignedToWorkerName = task.getAssignedToWorkerName();
                Intrinsics.checkNotNull(assignedToWorkerName);
                darkOrangeColorRes = getPrimaryTextColorRes();
            }
            String str2 = assignedToWorkerName;
            int i = darkOrangeColorRes;
            if (task.getStatus() == WorkerTaskStatus.Complete) {
                darkOrangeColorRes2 = getGrey68TextColorRes();
                strConvertToFriendlyDateTimeString = "Complete";
            } else if (task.getStatus() == WorkerTaskStatus.Cancelled) {
                darkOrangeColorRes2 = getGrey68TextColorRes();
                strConvertToFriendlyDateTimeString = "Cancelled";
            } else if (task.getFinalDueDateTime() != null) {
                Date finalDueDateTime = task.getFinalDueDateTime();
                Intrinsics.checkNotNull(finalDueDateTime);
                strConvertToFriendlyDateTimeString = DateTimeUtil.convertToFriendlyDateTimeString(finalDueDateTime, "MM/dd", timeFormat);
                Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString, "convertToFriendlyDateTimeString(...)");
                darkOrangeColorRes2 = task.isOverdue() ? getRedTextColorRes() : getGrey68TextColorRes();
            } else {
                darkOrangeColorRes2 = getDarkOrangeColorRes();
                strConvertToFriendlyDateTimeString = "No Due Date";
            }
            int i2 = darkOrangeColorRes2;
            String str3 = strConvertToFriendlyDateTimeString;
            Long id = task.getId();
            Intrinsics.checkNotNull(id);
            long jLongValue = id.longValue();
            String comments = task.getComments();
            return new TaskViewModel(jLongValue, str, str2, i, str3, i2, comments == null ? "" : comments, task, canEditTask);
        }
    }
}
