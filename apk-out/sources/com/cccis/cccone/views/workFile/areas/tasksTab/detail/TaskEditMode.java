package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.R;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhaseKt;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.cccone.services.workfile.ITasksService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00142\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "New", "Edit", RepairPhaseKt.CompletedPhaseName, "Cancelled", "ReadOnly", "titleRes", "", "getTitleRes", "()I", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TaskEditMode implements Parcelable {
    New,
    Edit,
    Completed,
    Cancelled,
    ReadOnly;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<TaskEditMode> CREATOR = new Parcelable.Creator<TaskEditMode>() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.TaskEditMode.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TaskEditMode createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return TaskEditMode.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TaskEditMode[] newArray(int i) {
            return new TaskEditMode[i];
        }
    };

    /* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskEditMode.values().length];
            try {
                iArr[TaskEditMode.New.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskEditMode.Edit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaskEditMode.Completed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TaskEditMode.Cancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TaskEditMode.ReadOnly.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<TaskEditMode> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }

    public final int getTitleRes() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return R.string.new_task;
        }
        if (i == 2) {
            return R.string.edit_task;
        }
        if (i == 3) {
            return R.string.completed_task;
        }
        if (i == 4) {
            return R.string.cancelled_task;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.task_detail;
    }

    /* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode$Companion;", "", "<init>", "()V", "findTaskEditMode", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "taskService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WorkerTaskStatus.values().length];
                try {
                    iArr[WorkerTaskStatus.Complete.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WorkerTaskStatus.Cancelled.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TaskEditMode findTaskEditMode(ITasksService taskService, WorkerTask task) {
            Intrinsics.checkNotNullParameter(taskService, "taskService");
            Intrinsics.checkNotNullParameter(task, "task");
            if (!taskService.canEditTask(task)) {
                return TaskEditMode.ReadOnly;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[task.getStatus().ordinal()];
            if (i == 1) {
                return TaskEditMode.Completed;
            }
            if (i == 2) {
                return TaskEditMode.Cancelled;
            }
            return TaskEditMode.Edit;
        }
    }
}
