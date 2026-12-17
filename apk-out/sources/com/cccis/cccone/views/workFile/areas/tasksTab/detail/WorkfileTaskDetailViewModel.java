package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.p002domainobjects.IWorkerHeader;
import com.cccis.cccone.p002domainobjects.NullableWorkerHeader;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.cccone.p002domainobjects.WorkerTaskType;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.TasksResult;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u00107\u001a\u00020(*\u0004\u0018\u000108H\u0002J\u000e\u00109\u001a\u00020(*\u0004\u0018\u000108H\u0002J\u001a\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010J\u001a\u0004\u0018\u00010KJ\b\u0010L\u001a\u0004\u0018\u00010KJ\u0006\u0010M\u001a\u00020KJ\u000e\u0010N\u001a\u00020G2\u0006\u0010O\u001a\u00020PJ\u0006\u0010Q\u001a\u00020KJ\u0006\u0010R\u001a\u00020KJ\n\u0010S\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010T\u001a\u00020\u0005H\u0002J\n\u0010U\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010V\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0005J\u000e\u0010W\u001a\u00020G2\u0006\u0010I\u001a\u00020\u0005J\u000e\u0010X\u001a\u00020G2\u0006\u0010H\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0 ¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0 ¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020(0 ¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u001b\u00102\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00104R\u0019\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080 ¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\b=\u0010*R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\b?\u0010*R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080 ¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\"R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\bC\u0010*R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\bE\u0010*¨\u0006Y"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "taskService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "savedTask", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "taskEditMode", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "isUserTech", "", "serviceWriterId", "", "<init>", "(Lcom/cccis/cccone/services/workfile/ITasksService;Lcom/cccis/cccone/domainobjects/WorkerTask;Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;ZI)V", "getSavedTask", "()Lcom/cccis/cccone/domainobjects/WorkerTask;", "setSavedTask", "(Lcom/cccis/cccone/domainobjects/WorkerTask;)V", "getTaskEditMode", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;", "setTaskEditMode", "(Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskEditMode;)V", "()Z", "getServiceWriterId", "()I", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "getTimeFormatter", "()Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "setTimeFormatter", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "taskEditModeObservable", "Landroidx/lifecycle/MutableLiveData;", "getTaskEditModeObservable", "()Landroidx/lifecycle/MutableLiveData;", "taskTypeObservable", "Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "getTaskTypeObservable", "taskTypeDisplayObservable", "Landroidx/lifecycle/MediatorLiveData;", "", "getTaskTypeDisplayObservable", "()Landroidx/lifecycle/MediatorLiveData;", "assignedToObservable", "Lcom/cccis/cccone/domainobjects/IWorkerHeader;", "getAssignedToObservable", "assignedToDisplayObservable", "getAssignedToDisplayObservable", "commentsObservable", "getCommentsObservable", "timeFormat", "getTimeFormat", "()Ljava/lang/String;", "timeFormat$delegate", "Lkotlin/Lazy;", "toDateString", "Ljava/util/Date;", "toTimeString", "dueDateTimeObservable", "getDueDateTimeObservable", "dueDateDisplayObservable", "getDueDateDisplayObservable", "dueDateTimeDisplayObservable", "getDueDateTimeDisplayObservable", "closedDateTimeObservable", "getClosedDateTimeObservable", "closedDateDisplayObservable", "getClosedDateDisplayObservable", "closedDateTimeDisplayObservable", "getClosedDateTimeDisplayObservable", "bindTask", "", "mode", "task", "createEditTaskParameters", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveParameters;", "createNewTaskParameters", "reOpenTask", "onTaskReopened", "saveResult", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveResult;", "cancelTask", "completeTask", "diffEditedTask", "createEditedTask", "diffNewTask", "setViewModelFieldsOnTask", "restoreFieldsFromNewTask", "restoreTaskEditMode", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTaskDetailViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MediatorLiveData<String> assignedToDisplayObservable;
    private final MutableLiveData<IWorkerHeader> assignedToObservable;
    private final MediatorLiveData<String> closedDateDisplayObservable;
    private final MediatorLiveData<String> closedDateTimeDisplayObservable;
    private final MutableLiveData<Date> closedDateTimeObservable;
    private final MutableLiveData<String> commentsObservable;
    private final MediatorLiveData<String> dueDateDisplayObservable;
    private final MediatorLiveData<String> dueDateTimeDisplayObservable;
    private final MutableLiveData<Date> dueDateTimeObservable;
    private final boolean isUserTech;
    private WorkerTask savedTask;
    private final int serviceWriterId;
    private TaskEditMode taskEditMode;
    private final MutableLiveData<TaskEditMode> taskEditModeObservable;
    private final ITasksService taskService;
    private final MediatorLiveData<String> taskTypeDisplayObservable;
    private final MutableLiveData<WorkerTaskType> taskTypeObservable;

    /* JADX INFO: renamed from: timeFormat$delegate, reason: from kotlin metadata */
    private final Lazy timeFormat;

    @Inject
    public ITimeFormatProvider timeFormatter;

    public WorkfileTaskDetailViewModel(ITasksService taskService, WorkerTask workerTask, TaskEditMode taskEditMode, boolean z, int i) {
        Intrinsics.checkNotNullParameter(taskService, "taskService");
        Intrinsics.checkNotNullParameter(taskEditMode, "taskEditMode");
        this.taskService = taskService;
        this.savedTask = workerTask;
        this.taskEditMode = taskEditMode;
        this.isUserTech = z;
        this.serviceWriterId = i;
        this.taskEditModeObservable = new MutableLiveData<>();
        MutableLiveData<WorkerTaskType> mutableLiveData = new MutableLiveData<>();
        this.taskTypeObservable = mutableLiveData;
        final MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.addSource(mutableLiveData, new WorkfileTaskDetailViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailViewModel.taskTypeDisplayObservable$lambda$0$0(mediatorLiveData, (WorkerTaskType) obj);
            }
        }));
        this.taskTypeDisplayObservable = mediatorLiveData;
        MutableLiveData<IWorkerHeader> mutableLiveData2 = new MutableLiveData<>();
        this.assignedToObservable = mutableLiveData2;
        final MediatorLiveData<String> mediatorLiveData2 = new MediatorLiveData<>();
        mediatorLiveData2.addSource(mutableLiveData2, new WorkfileTaskDetailViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailViewModel.assignedToDisplayObservable$lambda$0$0(mediatorLiveData2, (IWorkerHeader) obj);
            }
        }));
        this.assignedToDisplayObservable = mediatorLiveData2;
        this.commentsObservable = new MutableLiveData<>();
        this.timeFormat = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getTimeFormatter().getFormatString();
            }
        });
        MutableLiveData<Date> mutableLiveData3 = new MutableLiveData<>();
        this.dueDateTimeObservable = mutableLiveData3;
        final MediatorLiveData<String> mediatorLiveData3 = new MediatorLiveData<>();
        mediatorLiveData3.addSource(mutableLiveData3, new WorkfileTaskDetailViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailViewModel.dueDateDisplayObservable$lambda$0$0(mediatorLiveData3, this, (Date) obj);
            }
        }));
        this.dueDateDisplayObservable = mediatorLiveData3;
        final MediatorLiveData<String> mediatorLiveData4 = new MediatorLiveData<>();
        mediatorLiveData4.addSource(mutableLiveData3, new WorkfileTaskDetailViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailViewModel.dueDateTimeDisplayObservable$lambda$0$0(mediatorLiveData4, this, (Date) obj);
            }
        }));
        this.dueDateTimeDisplayObservable = mediatorLiveData4;
        MutableLiveData<Date> mutableLiveData4 = new MutableLiveData<>();
        this.closedDateTimeObservable = mutableLiveData4;
        final MediatorLiveData<String> mediatorLiveData5 = new MediatorLiveData<>();
        mediatorLiveData5.addSource(mutableLiveData4, new WorkfileTaskDetailViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailViewModel.closedDateDisplayObservable$lambda$0$0(mediatorLiveData5, this, (Date) obj);
            }
        }));
        this.closedDateDisplayObservable = mediatorLiveData5;
        final MediatorLiveData<String> mediatorLiveData6 = new MediatorLiveData<>();
        mediatorLiveData6.addSource(mutableLiveData4, new WorkfileTaskDetailViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailViewModel.closedDateTimeDisplayObservable$lambda$0$0(mediatorLiveData6, this, (Date) obj);
            }
        }));
        this.closedDateTimeDisplayObservable = mediatorLiveData6;
        bindTask(this.taskEditMode, this.savedTask);
    }

    public final WorkerTask getSavedTask() {
        return this.savedTask;
    }

    public final void setSavedTask(WorkerTask workerTask) {
        this.savedTask = workerTask;
    }

    public final TaskEditMode getTaskEditMode() {
        return this.taskEditMode;
    }

    public final void setTaskEditMode(TaskEditMode taskEditMode) {
        Intrinsics.checkNotNullParameter(taskEditMode, "<set-?>");
        this.taskEditMode = taskEditMode;
    }

    /* JADX INFO: renamed from: isUserTech, reason: from getter */
    public final boolean getIsUserTech() {
        return this.isUserTech;
    }

    public final int getServiceWriterId() {
        return this.serviceWriterId;
    }

    public final ITimeFormatProvider getTimeFormatter() {
        ITimeFormatProvider iTimeFormatProvider = this.timeFormatter;
        if (iTimeFormatProvider != null) {
            return iTimeFormatProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeFormatter");
        return null;
    }

    public final void setTimeFormatter(ITimeFormatProvider iTimeFormatProvider) {
        Intrinsics.checkNotNullParameter(iTimeFormatProvider, "<set-?>");
        this.timeFormatter = iTimeFormatProvider;
    }

    public final MutableLiveData<TaskEditMode> getTaskEditModeObservable() {
        return this.taskEditModeObservable;
    }

    public final MutableLiveData<WorkerTaskType> getTaskTypeObservable() {
        return this.taskTypeObservable;
    }

    public final MediatorLiveData<String> getTaskTypeDisplayObservable() {
        return this.taskTypeDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit taskTypeDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, WorkerTaskType workerTaskType) {
        String name;
        if (workerTaskType == null || (name = workerTaskType.getName()) == null) {
            name = "";
        }
        mediatorLiveData.setValue(name);
        return Unit.INSTANCE;
    }

    public final MutableLiveData<IWorkerHeader> getAssignedToObservable() {
        return this.assignedToObservable;
    }

    public final MediatorLiveData<String> getAssignedToDisplayObservable() {
        return this.assignedToDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignedToDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, IWorkerHeader iWorkerHeader) {
        String displayName;
        if (iWorkerHeader == null || (displayName = iWorkerHeader.getDisplayName()) == null) {
            displayName = "";
        }
        mediatorLiveData.setValue(displayName);
        return Unit.INSTANCE;
    }

    public final MutableLiveData<String> getCommentsObservable() {
        return this.commentsObservable;
    }

    private final String getTimeFormat() {
        return (String) this.timeFormat.getValue();
    }

    private final String toDateString(Date date) {
        String strConvertToString = DateTimeUtil.convertToString(date, "MM/dd/yyyy");
        return strConvertToString == null ? "" : strConvertToString;
    }

    private final String toTimeString(Date date) {
        String strConvertToString = DateTimeUtil.convertToString(date, getTimeFormat());
        return strConvertToString == null ? "" : strConvertToString;
    }

    public final MutableLiveData<Date> getDueDateTimeObservable() {
        return this.dueDateTimeObservable;
    }

    public final MediatorLiveData<String> getDueDateDisplayObservable() {
        return this.dueDateDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dueDateDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, WorkfileTaskDetailViewModel workfileTaskDetailViewModel, Date date) {
        mediatorLiveData.setValue(workfileTaskDetailViewModel.toDateString(date));
        return Unit.INSTANCE;
    }

    public final MediatorLiveData<String> getDueDateTimeDisplayObservable() {
        return this.dueDateTimeDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dueDateTimeDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, WorkfileTaskDetailViewModel workfileTaskDetailViewModel, Date date) {
        mediatorLiveData.setValue(workfileTaskDetailViewModel.toTimeString(date));
        return Unit.INSTANCE;
    }

    public final MutableLiveData<Date> getClosedDateTimeObservable() {
        return this.closedDateTimeObservable;
    }

    public final MediatorLiveData<String> getClosedDateDisplayObservable() {
        return this.closedDateDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closedDateDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, WorkfileTaskDetailViewModel workfileTaskDetailViewModel, Date date) {
        mediatorLiveData.setValue(workfileTaskDetailViewModel.toDateString(date));
        return Unit.INSTANCE;
    }

    public final MediatorLiveData<String> getClosedDateTimeDisplayObservable() {
        return this.closedDateTimeDisplayObservable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closedDateTimeDisplayObservable$lambda$0$0(MediatorLiveData mediatorLiveData, WorkfileTaskDetailViewModel workfileTaskDetailViewModel, Date date) {
        mediatorLiveData.setValue(workfileTaskDetailViewModel.toTimeString(date));
        return Unit.INSTANCE;
    }

    private final void bindTask(TaskEditMode mode, WorkerTask task) {
        this.taskEditMode = mode;
        this.taskEditModeObservable.setValue(mode);
        if (mode != TaskEditMode.New) {
            MutableLiveData<WorkerTaskType> mutableLiveData = this.taskTypeObservable;
            Intrinsics.checkNotNull(task);
            mutableLiveData.setValue(task.getType());
            this.assignedToObservable.setValue(new NullableWorkerHeader(task.getAssignedToWorkerID(), task.getAssignedToWorkerName()));
            MutableLiveData<String> mutableLiveData2 = this.commentsObservable;
            String comments = task.getComments();
            if (comments == null) {
                comments = "";
            }
            mutableLiveData2.setValue(comments);
            this.dueDateTimeObservable.setValue(task.getFinalDueDateTime());
            this.closedDateTimeObservable.setValue((mode == TaskEditMode.Completed || mode == TaskEditMode.Cancelled) ? task.getClosedDateTime() : null);
        }
    }

    public final TaskSaveParameters createEditTaskParameters() {
        WorkerTask workerTaskDiffEditedTask = diffEditedTask();
        if (workerTaskDiffEditedTask != null) {
            return new TaskSaveParameters(WorkfileTaskDetailViewModelKt.TASK_SAVING_MESSAGE, this.taskEditMode, new C11851(workerTaskDiffEditedTask, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$createEditTaskParameters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/TasksResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$createEditTaskParameters$1", f = "WorkfileTaskDetailViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C11851 extends SuspendLambda implements Function1<Continuation<? super TasksResult>, Object> {
        final /* synthetic */ WorkerTask $editedTask;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11851(WorkerTask workerTask, Continuation<? super C11851> continuation) {
            super(1, continuation);
            this.$editedTask = workerTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WorkfileTaskDetailViewModel.this.new C11851(this.$editedTask, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TasksResult> continuation) {
            return ((C11851) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objUpdateTaskAsync = WorkfileTaskDetailViewModel.this.taskService.updateTaskAsync(this.$editedTask, this);
            return objUpdateTaskAsync == coroutine_suspended ? coroutine_suspended : objUpdateTaskAsync;
        }
    }

    public final TaskSaveParameters createNewTaskParameters() {
        WorkerTask workerTaskDiffNewTask = diffNewTask();
        if (workerTaskDiffNewTask != null) {
            return new TaskSaveParameters(WorkfileTaskDetailViewModelKt.TASK_CREATING_MESSAGE, this.taskEditMode, new C11861(workerTaskDiffNewTask, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$createNewTaskParameters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/TasksResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$createNewTaskParameters$1", f = "WorkfileTaskDetailViewModel.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C11861 extends SuspendLambda implements Function1<Continuation<? super TasksResult>, Object> {
        final /* synthetic */ WorkerTask $newTask;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11861(WorkerTask workerTask, Continuation<? super C11861> continuation) {
            super(1, continuation);
            this.$newTask = workerTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WorkfileTaskDetailViewModel.this.new C11861(this.$newTask, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TasksResult> continuation) {
            return ((C11861) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objCreateTaskAsync = WorkfileTaskDetailViewModel.this.taskService.createTaskAsync(this.$newTask, this);
            return objCreateTaskAsync == coroutine_suspended ? coroutine_suspended : objCreateTaskAsync;
        }
    }

    public final TaskSaveParameters reOpenTask() {
        return new TaskSaveParameters(WorkfileTaskDetailViewModelKt.TASK_REOPENING_MESSAGE, this.taskEditMode, new C11871(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$reOpenTask$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/TasksResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$reOpenTask$1", f = "WorkfileTaskDetailViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, nl = {117}, s = {}, v = 2)
    static final class C11871 extends SuspendLambda implements Function1<Continuation<? super TasksResult>, Object> {
        int label;

        C11871(Continuation<? super C11871> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WorkfileTaskDetailViewModel.this.new C11871(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TasksResult> continuation) {
            return ((C11871) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ITasksService iTasksService = WorkfileTaskDetailViewModel.this.taskService;
            WorkerTask savedTask = WorkfileTaskDetailViewModel.this.getSavedTask();
            Intrinsics.checkNotNull(savedTask);
            WorkerTask workerTaskCopy$default = WorkerTask.copy$default(savedTask, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
            workerTaskCopy$default.setStatus(WorkerTaskStatus.Scheduled);
            this.label = 1;
            Object objUpdateTaskAsync = iTasksService.updateTaskAsync(workerTaskCopy$default, this);
            return objUpdateTaskAsync == coroutine_suspended ? coroutine_suspended : objUpdateTaskAsync;
        }
    }

    public final void onTaskReopened(TaskSaveResult saveResult) {
        Intrinsics.checkNotNullParameter(saveResult, "saveResult");
        WorkerTask task = saveResult.getTask();
        this.savedTask = task;
        bindTask(TaskEditMode.Edit, task);
    }

    public final TaskSaveParameters cancelTask() {
        return new TaskSaveParameters(WorkfileTaskDetailViewModelKt.TASK_CANCELLING_MESSAGE, this.taskEditMode, new AnonymousClass1(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$cancelTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/TasksResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$cancelTask$1", f = "WorkfileTaskDetailViewModel.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, nl = {131}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super TasksResult>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WorkfileTaskDetailViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TasksResult> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ITasksService iTasksService = WorkfileTaskDetailViewModel.this.taskService;
            WorkerTask workerTaskCreateEditedTask = WorkfileTaskDetailViewModel.this.createEditedTask();
            workerTaskCreateEditedTask.setStatus(WorkerTaskStatus.Cancelled);
            this.label = 1;
            Object objUpdateTaskAsync = iTasksService.updateTaskAsync(workerTaskCreateEditedTask, this);
            return objUpdateTaskAsync == coroutine_suspended ? coroutine_suspended : objUpdateTaskAsync;
        }
    }

    public final TaskSaveParameters completeTask() {
        return new TaskSaveParameters("Completing Task", this.taskEditMode, new C11841(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$completeTask$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileTaskDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/TasksResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailViewModel$completeTask$1", f = "WorkfileTaskDetailViewModel.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, nl = {139}, s = {}, v = 2)
    static final class C11841 extends SuspendLambda implements Function1<Continuation<? super TasksResult>, Object> {
        int label;

        C11841(Continuation<? super C11841> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WorkfileTaskDetailViewModel.this.new C11841(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TasksResult> continuation) {
            return ((C11841) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ITasksService iTasksService = WorkfileTaskDetailViewModel.this.taskService;
            WorkerTask workerTaskCreateEditedTask = WorkfileTaskDetailViewModel.this.createEditedTask();
            workerTaskCreateEditedTask.setStatus(WorkerTaskStatus.Complete);
            this.label = 1;
            Object objUpdateTaskAsync = iTasksService.updateTaskAsync(workerTaskCreateEditedTask, this);
            return objUpdateTaskAsync == coroutine_suspended ? coroutine_suspended : objUpdateTaskAsync;
        }
    }

    private final WorkerTask diffEditedTask() {
        WorkerTask workerTask = this.savedTask;
        Intrinsics.checkNotNull(workerTask);
        WorkerTask viewModelFieldsOnTask = setViewModelFieldsOnTask(WorkerTask.copy$default(workerTask, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null));
        if (WorkerTaskDtoKt.tasksDiffer(viewModelFieldsOnTask, workerTask)) {
            return viewModelFieldsOnTask;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WorkerTask createEditedTask() {
        WorkerTask workerTask = this.savedTask;
        Intrinsics.checkNotNull(workerTask);
        return setViewModelFieldsOnTask(WorkerTask.copy$default(workerTask, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null));
    }

    private final WorkerTask diffNewTask() {
        WorkerTask viewModelFieldsOnTask = setViewModelFieldsOnTask(new WorkerTask(null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null));
        if (WorkerTaskDtoKt.tasksDiffer(viewModelFieldsOnTask, new WorkerTask(null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null))) {
            return viewModelFieldsOnTask;
        }
        return null;
    }

    public final WorkerTask setViewModelFieldsOnTask(WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        WorkerTaskType value = this.taskTypeObservable.getValue();
        if (value != null) {
            task.setType(value);
        }
        IWorkerHeader value2 = this.assignedToObservable.getValue();
        if (value2 != null) {
            task.setAssignedToWorkerID(value2.getWorkerID());
            task.setAssignedToWorkerName(value2.getDisplayName());
        }
        String value3 = this.commentsObservable.getValue();
        if (value3 != null) {
            task.setComments(value3);
        }
        Date value4 = this.dueDateTimeObservable.getValue();
        if (value4 != null) {
            task.setFinalDueDateTime(value4);
        }
        Date value5 = this.closedDateTimeObservable.getValue();
        if (value5 != null) {
            task.setClosedDateTime(value5);
        }
        return task;
    }

    public final void restoreFieldsFromNewTask(WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskTypeObservable.setValue(task.getType());
        this.assignedToObservable.setValue(new NullableWorkerHeader(task.getAssignedToWorkerID(), task.getAssignedToWorkerName()));
        MutableLiveData<String> mutableLiveData = this.commentsObservable;
        String comments = task.getComments();
        if (comments == null) {
            comments = "";
        }
        mutableLiveData.setValue(comments);
        this.dueDateTimeObservable.setValue(task.getFinalDueDateTime());
        this.closedDateTimeObservable.setValue(task.getClosedDateTime());
    }

    public final void restoreTaskEditMode(TaskEditMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.taskEditMode = mode;
        this.taskEditModeObservable.setValue(mode);
    }
}
