package com.cccis.cccone.views.workFile.areas.tasksTab.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.TasksError;
import com.cccis.cccone.services.workfile.TasksResult;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterType;
import com.cccis.cccone.views.workFile.areas.tasks.viewModels.TaskFilterViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.collections.ComparatorUtilKt;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0016\u00102\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u000e\u00103\u001a\u0002002\u0006\u00104\u001a\u00020\u0015J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020%H\u0087@¢\u0006\u0002\u00108J\b\u00109\u001a\u000200H\u0002J\u0006\u0010:\u001a\u000200R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020%0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020%0+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel;", "Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "tasksService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/services/workfile/ITasksService;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;Lcom/squareup/otto/Bus;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getEventBus", "()Lcom/squareup/otto/Bus;", "factory", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel$Factory;", "getFactory", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel$Factory;", "currentFilter", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "getCurrentFilter", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "setCurrentFilter", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;)V", "filterViewModel", "Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/TaskFilterViewModel;", "getFilterViewModel", "()Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/TaskFilterViewModel;", "workfileId", "", "getWorkfileId", "()J", "_visibleTasks", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;", "visibleTasks", "Landroidx/lifecycle/LiveData;", "getVisibleTasks", "()Landroidx/lifecycle/LiveData;", "allTasks", "", "workfileTasks", "getWorkfileTasks", "()Ljava/util/List;", "updateVisibleTasks", "", "newTasks", "updateAllTasks", "applyFilter", "filterType", "completeTask", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskOrError;", "model", "(Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTaskListUpdate", "refreshTasksList", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTasksTabViewModel extends ViewModel {
    private final MutableLiveData<List<TaskViewModel>> _visibleTasks;
    private final List<TaskViewModel> allTasks;
    private ChecklistFilterType currentFilter;
    private final Bus eventBus;
    private final TaskViewModel.Factory factory;
    private final TaskFilterViewModel filterViewModel;
    private final ITasksService tasksService;
    private final WorkfileViewModel viewModel;
    private final long workfileId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Comparator<TaskViewModel> taskModelsSorter = new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return WorkfileTasksTabViewModel.tasksComparator.compare(((TaskViewModel) obj).getTask(), ((TaskViewModel) obj2).getTask());
        }
    };
    private static final Comparator<WorkerTask> tasksComparator = new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel$$ExternalSyntheticLambda1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return WorkfileTasksTabViewModel.tasksComparator$lambda$0((WorkerTask) obj, (WorkerTask) obj2);
        }
    };

    /* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChecklistFilterType.values().length];
            try {
                iArr[ChecklistFilterType.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChecklistFilterType.Incomplete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChecklistFilterType.Complete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel$completeTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel", f = "WorkfileTasksTabViewModel.kt", i = {0, 0}, l = {75}, m = "completeTask", n = {"model", "editedTask"}, nl = {79}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileTasksTabViewModel.this.completeTask(null, this);
        }
    }

    public WorkfileTasksTabViewModel(WorkfileViewModel viewModel, ITasksService tasksService, ITimeFormatProvider timeFormatter, Bus eventBus) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tasksService, "tasksService");
        Intrinsics.checkNotNullParameter(timeFormatter, "timeFormatter");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.viewModel = viewModel;
        this.tasksService = tasksService;
        this.eventBus = eventBus;
        this.factory = new TaskViewModel.Factory(timeFormatter, tasksService);
        this.currentFilter = ChecklistFilterType.All;
        this.filterViewModel = new TaskFilterViewModel();
        this.workfileId = viewModel.getId();
        this._visibleTasks = new MutableLiveData<>();
        List<TaskViewModel> workfileTasks = getWorkfileTasks();
        this.allTasks = workfileTasks;
        updateVisibleTasks(workfileTasks);
    }

    public final WorkfileViewModel getViewModel() {
        return this.viewModel;
    }

    public final Bus getEventBus() {
        return this.eventBus;
    }

    public final TaskViewModel.Factory getFactory() {
        return this.factory;
    }

    public final ChecklistFilterType getCurrentFilter() {
        return this.currentFilter;
    }

    public final void setCurrentFilter(ChecklistFilterType checklistFilterType) {
        Intrinsics.checkNotNullParameter(checklistFilterType, "<set-?>");
        this.currentFilter = checklistFilterType;
    }

    public final TaskFilterViewModel getFilterViewModel() {
        return this.filterViewModel;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final LiveData<List<TaskViewModel>> getVisibleTasks() {
        return this._visibleTasks;
    }

    private final List<TaskViewModel> getWorkfileTasks() {
        List<WorkerTask> workerTasks = this.viewModel.getWorkfile().workerTasks;
        Intrinsics.checkNotNullExpressionValue(workerTasks, "workerTasks");
        ArrayList arrayList = new ArrayList();
        for (Object obj : workerTasks) {
            if (!((WorkerTask) obj).getType().isMilestone()) {
                arrayList.add(obj);
            }
        }
        ArrayList<WorkerTask> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (WorkerTask workerTask : arrayList2) {
            TaskViewModel.Factory factory = this.factory;
            Intrinsics.checkNotNull(workerTask);
            arrayList3.add(factory.create(workerTask));
        }
        return CollectionExtensionsKt.sortedWithMutable(arrayList3, taskModelsSorter);
    }

    private final void updateVisibleTasks(List<TaskViewModel> newTasks) {
        this._visibleTasks.postValue(newTasks);
    }

    private final void updateAllTasks(List<TaskViewModel> newTasks) {
        this.allTasks.clear();
        this.allTasks.addAll(newTasks);
    }

    public final void applyFilter(ChecklistFilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.currentFilter = filterType;
        int i = WhenMappings.$EnumSwitchMapping$0[filterType.ordinal()];
        if (i == 1) {
            updateVisibleTasks(this.allTasks);
            return;
        }
        if (i == 2) {
            List<TaskViewModel> list = this.allTasks;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((TaskViewModel) obj).isClosed()) {
                    arrayList.add(obj);
                }
            }
            updateVisibleTasks(arrayList);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        List<TaskViewModel> list2 = this.allTasks;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (((TaskViewModel) obj2).isClosed()) {
                arrayList2.add(obj2);
            }
        }
        updateVisibleTasks(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object completeTask(TaskViewModel taskViewModel, Continuation<? super TaskOrError> continuation) {
        AnonymousClass1 anonymousClass1;
        TaskViewModel taskViewModel2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            WorkerTask workerTaskCopy$default = WorkerTask.copy$default(taskViewModel.getTask(), null, 0, null, null, WorkerTaskStatus.Complete, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048559, null);
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(workerTaskCopy$default, null);
            anonymousClass1.L$0 = taskViewModel;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(workerTaskCopy$default);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            taskViewModel2 = taskViewModel;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            taskViewModel2 = (TaskViewModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        TasksResult tasksResult = (TasksResult) objWithContext;
        WorkerTask result = tasksResult.getResult();
        TasksError error = tasksResult.getError();
        if (error != null) {
            return new TaskOrError(null, error, 1, null);
        }
        Intrinsics.checkNotNull(result);
        TaskViewModel taskViewModelCreate = this.factory.create(result);
        final long taskId = taskViewModel2.getTaskId();
        CollectionExtensionsKt.replaceIf(this.allTasks, taskViewModelCreate, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkfileTasksTabViewModel.completeTask$lambda$0(taskId, (TaskViewModel) obj));
            }
        });
        applyFilter(this.currentFilter);
        return new TaskOrError(result, null, 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel$completeTask$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/TasksResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel$completeTask$2", f = "WorkfileTasksTabViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TasksResult>, Object> {
        final /* synthetic */ WorkerTask $editedTask;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WorkerTask workerTask, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$editedTask = workerTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileTasksTabViewModel.this.new AnonymousClass2(this.$editedTask, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TasksResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Object objUpdateTaskAsync = WorkfileTasksTabViewModel.this.tasksService.updateTaskAsync(this.$editedTask, this);
            return objUpdateTaskAsync == coroutine_suspended ? coroutine_suspended : objUpdateTaskAsync;
        }
    }

    static final boolean completeTask$lambda$0(long j, TaskViewModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTaskId() == j;
    }

    private final void postTaskListUpdate() {
        applyFilter(this.currentFilter);
        this.eventBus.post(new TasksListUpdated());
    }

    public final void refreshTasksList() {
        List<TaskViewModel> workfileTasks = getWorkfileTasks();
        updateAllTasks(workfileTasks);
        updateVisibleTasks(workfileTasks);
        postTaskListUpdate();
    }

    /* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\f\u001a\u00020\r*\u00020\tH\u0002R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0005j\b\u0012\u0004\u0012\u00020\t`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel$Companion;", "", "<init>", "()V", "taskModelsSorter", "Ljava/util/Comparator;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/TaskViewModel;", "Lkotlin/Comparator;", "tasksComparator", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "getTasksComparator", "()Ljava/util/Comparator;", "toSortValue", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: WorkfileTasksTabViewModel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WorkerTaskStatus.values().length];
                try {
                    iArr[WorkerTaskStatus.Cancelled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WorkerTaskStatus.Complete.ordinal()] = 2;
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

        public final Comparator<WorkerTask> getTasksComparator() {
            return WorkfileTasksTabViewModel.tasksComparator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int toSortValue(WorkerTask workerTask) {
            int i = WhenMappings.$EnumSwitchMapping$0[workerTask.getStatus().ordinal()];
            if (i != 1) {
                return i != 2 ? 0 : 1;
            }
            return 2;
        }
    }

    static final int tasksComparator$lambda$0(WorkerTask workerTask, WorkerTask workerTask2) {
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(workerTask);
        int sortValue = companion.toSortValue(workerTask);
        Intrinsics.checkNotNull(workerTask2);
        int sortValue2 = companion.toSortValue(workerTask2);
        if (sortValue != sortValue2) {
            return Intrinsics.compare(sortValue, sortValue2);
        }
        Date finalDueDateTime = workerTask.getFinalDueDateTime();
        if (finalDueDateTime != null) {
            return ComparatorUtilKt.ascendingComparison(finalDueDateTime, workerTask2.getFinalDueDateTime());
        }
        return 0;
    }
}
