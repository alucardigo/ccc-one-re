package com.cccis.cccone.views.home.workerTasks;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.ITasksServiceFactory;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.services.workfile.OpenTasksResult;
import com.cccis.cccone.services.workfile.TasksError;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.workerTasks.item.IWorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workerTasks.item.NoWorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workerTasks.item.WorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchBaseViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkerTasksViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002:\u00013B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0019\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eH\u0086@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030 H\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\u001c\u0010\"\u001a\u00020\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@¢\u0006\u0002\u0010\u001eJ\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eH\u0002J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020*J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.J\u0016\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020.H\u0086@¢\u0006\u0002\u00102R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/cccis/cccone/views/home/workerTasks/WorkerTasksViewModel;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchBaseViewModel;", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "", "wfSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "taskServiceFactory", "Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/workfile/ITasksServiceFactory;)V", "liveWorkerTasks", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/cccis/cccone/views/home/workerTasks/item/IWorkerTaskItemViewModel;", "workerTasks", "Landroidx/lifecycle/LiveData;", "getWorkerTasks", "()Landroidx/lifecycle/LiveData;", "setWorkerTasks", "(Landroidx/lifecycle/LiveData;)V", "unfilteredTasks", "", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "loadWorkerTasks", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setTaskList", "tasks", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefreshTaskAsync", "Lkotlinx/coroutines/Deferred;", "refreshContent", "updateState", RemoteConfigConstants.ResponseFieldKey.STATE, "filterWorkerTasks", "getITaskService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "getRepairFacilityId", "", "isUserTechnician", "", "getWorkFileSearchResultItem", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "roId", "", "getTaskByIdAsync", "Lcom/cccis/cccone/views/home/workerTasks/item/WorkerTaskItemViewModel;", "taskId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@ViewScope
public final class WorkerTasksViewModel extends WorkfileSearchBaseViewModel implements IRefreshableContent<Object> {
    public static final String UpdateWorkerTaskId = "UPDATE_WORKER_TASK";
    private final MutableLiveData<List<IWorkerTaskItemViewModel>> liveWorkerTasks;
    private final ITasksServiceFactory taskServiceFactory;
    private List<WorkerTask> unfilteredTasks;
    private LiveData<List<IWorkerTaskItemViewModel>> workerTasks;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$getTaskByIdAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkerTasksViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel", f = "WorkerTasksViewModel.kt", i = {0, 1, 1, 1}, l = {161, Token.TEMPLATE_CHARS}, m = "getTaskByIdAsync", n = {"taskId", "task", "tasks", "taskId"}, nl = {Token.LETEXPR, 174}, s = {"J$0", "L$0", "L$1", "J$0"}, v = 2)
    static final class C10841 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10841(Continuation<? super C10841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkerTasksViewModel.this.getTaskByIdAsync(0L, this);
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.IWorkfileSearchBaseViewModel
    public void refreshContent() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public WorkerTasksViewModel(IWorkfileSearchService wfSearchService, AppViewModel appViewModel, ITasksServiceFactory taskServiceFactory) {
        super(wfSearchService, appViewModel);
        Intrinsics.checkNotNullParameter(wfSearchService, "wfSearchService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(taskServiceFactory, "taskServiceFactory");
        this.taskServiceFactory = taskServiceFactory;
        MutableLiveData<List<IWorkerTaskItemViewModel>> mutableLiveData = new MutableLiveData<>();
        this.liveWorkerTasks = mutableLiveData;
        this.workerTasks = mutableLiveData;
        this.unfilteredTasks = new ArrayList();
    }

    public final LiveData<List<IWorkerTaskItemViewModel>> getWorkerTasks() {
        return this.workerTasks;
    }

    public final void setWorkerTasks(LiveData<List<IWorkerTaskItemViewModel>> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.workerTasks = liveData;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$loadWorkerTasks$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkerTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$loadWorkerTasks$2", f = "WorkerTasksViewModel.kt", i = {0, 1, 1}, l = {42, 48}, m = "invokeSuspend", n = {"repairFacility", "repairFacility", "taskResult"}, nl = {43, 49}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
        
            if (r2.setTaskList(r4, r6) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws com.cccis.framework.core.common.exceptions.CCCException {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L23
                if (r1 != r3) goto L1b
                java.lang.Object r0 = r6.L$1
                com.cccis.cccone.services.workfile.OpenTasksResult r0 = (com.cccis.cccone.services.workfile.OpenTasksResult) r0
                java.lang.Object r6 = r6.L$0
                com.cccis.cccone.domainobjects.RepairFacility r6 = (com.cccis.cccone.p002domainobjects.RepairFacility) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L95
            L1b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L23:
                java.lang.Object r1 = r6.L$0
                com.cccis.cccone.domainobjects.RepairFacility r1 = (com.cccis.cccone.p002domainobjects.RepairFacility) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L58
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel r7 = com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel.this
                com.cccis.cccone.app.AppViewModel r7 = com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel.access$getAppViewModel(r7)
                com.cccis.cccone.domainobjects.RepairFacility r1 = r7.getSelectedRepairFacility()
                if (r1 == 0) goto L98
                com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel r7 = com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel.this
                com.cccis.cccone.services.workfile.ITasksServiceFactory r7 = com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel.access$getTaskServiceFactory$p(r7)
                int r4 = r1.id
                com.cccis.cccone.services.workfile.ITasksService r7 = r7.create(r4)
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$0 = r5
                r6.label = r2
                java.lang.Object r7 = r7.getOpenTasksAsync(r4)
                if (r7 != r0) goto L58
                goto L94
            L58:
                com.cccis.cccone.services.workfile.OpenTasksResult r7 = (com.cccis.cccone.services.workfile.OpenTasksResult) r7
                com.cccis.cccone.services.workfile.TasksError r2 = r7.getError()
                if (r2 == 0) goto L71
                java.lang.Throwable r6 = r2.getThrowable()
                if (r6 == 0) goto L6e
                r7 = 0
                java.lang.Object[] r7 = new java.lang.Object[r7]
                java.lang.String r0 = "Fail to get open tasks"
                com.cccis.framework.core.common.api.Tracer.traceError(r6, r0, r7)
            L6e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L71:
                com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel r2 = com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel.this
                java.util.List r4 = r7.getResult()
                if (r4 != 0) goto L7d
                java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            L7d:
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r6.L$0 = r1
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r6.L$1 = r7
                r6.label = r3
                java.lang.Object r6 = r2.setTaskList(r4, r5)
                if (r6 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L98:
                com.cccis.framework.core.common.exceptions.CCCException r6 = new com.cccis.framework.core.common.exceptions.CCCException
                java.lang.String r7 = "Cannot load worker tasks because the selected RepairFacility is null"
                r0 = 0
                r6.<init>(r7, r0, r3, r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object loadWorkerTasks(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object setTaskList(List<WorkerTask> list, Continuation<? super Unit> continuation) {
        WorkFileSearchItemViewModel workFileSearchResultItem;
        this.unfilteredTasks.clear();
        this.unfilteredTasks.addAll(list);
        List<WorkerTask> listFilterWorkerTasks = filterWorkerTasks(list);
        if (!listFilterWorkerTasks.isEmpty()) {
            List<WorkerTask> list2 = listFilterWorkerTasks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (WorkerTask workerTask : list2) {
                if (workerTask.getRepairOrderID() != null) {
                    Long repairOrderID = workerTask.getRepairOrderID();
                    Intrinsics.checkNotNull(repairOrderID);
                    workFileSearchResultItem = getWorkFileSearchResultItem(repairOrderID.longValue());
                } else {
                    workFileSearchResultItem = null;
                }
                arrayList.add(new WorkerTaskItemViewModel(workerTask, workFileSearchResultItem));
            }
            Object objUpdateState = updateState(arrayList, continuation);
            return objUpdateState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState : Unit.INSTANCE;
        }
        Object objUpdateState2 = updateState(CollectionsKt.listOf(new NoWorkerTaskItemViewModel(null, null, 3, null)), continuation);
        return objUpdateState2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateState2 : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$getRefreshTaskAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkerTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$getRefreshTaskAsync$1", f = "WorkerTasksViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2, 3, 3}, l = {74, 86, 94, 98}, m = "invokeSuspend", n = {"repairFacility", "repairFacility", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "filteredData", "repairFacility", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "filteredData", "repairFacility", Constants.ScionAnalytics.MessageType.DATA_MESSAGE}, nl = {75, 94, 98, 101}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x014b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:50:0x014c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            RepairFacility selectedRepairFacility;
            WorkFileSearchItemViewModel workFileSearchResultItem;
            Throwable throwable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                selectedRepairFacility = WorkerTasksViewModel.this.getAppViewModel().getSelectedRepairFacility();
                if (selectedRepairFacility != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
                    this.label = 1;
                    obj = WorkerTasksViewModel.this.taskServiceFactory.create(selectedRepairFacility.id).getOpenTasksAsync(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                throw new CCCException("Cannot create refreshTask because the selected RepairFacility is null", null, 2, null);
            }
            if (i != 1) {
                if (i == 2 || i == 3) {
                } else if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                selectedRepairFacility = (RepairFacility) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return null;
            OpenTasksResult openTasksResult = (OpenTasksResult) obj;
            TasksError error = openTasksResult.getError();
            if (error != null && (throwable = error.getThrowable()) != null) {
                Tracer.traceError(throwable, "Fail to get open tasks", new Object[0]);
                throw throwable;
            }
            List<WorkerTask> result = openTasksResult.getResult();
            if (result == null || result.isEmpty()) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
                this.L$1 = SpillingKt.nullOutSpilledVariable(openTasksResult);
                this.label = 4;
                if (WorkerTasksViewModel.this.updateState(CollectionsKt.listOf(new NoWorkerTaskItemViewModel(null, null, 3, null)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            List listFilterWorkerTasks = WorkerTasksViewModel.this.filterWorkerTasks(openTasksResult.getResult());
            boolean zIsEmpty = listFilterWorkerTasks.isEmpty();
            WorkerTasksViewModel workerTasksViewModel = WorkerTasksViewModel.this;
            if (zIsEmpty) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
                this.L$1 = SpillingKt.nullOutSpilledVariable(openTasksResult);
                this.L$2 = SpillingKt.nullOutSpilledVariable(listFilterWorkerTasks);
                this.label = 3;
                if (workerTasksViewModel.updateState(CollectionsKt.listOf(new NoWorkerTaskItemViewModel(null, null, 3, null)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            List<WorkerTask> list = listFilterWorkerTasks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (WorkerTask workerTask : list) {
                if (workerTask.getRepairOrderID() != null) {
                    Long repairOrderID = workerTask.getRepairOrderID();
                    Intrinsics.checkNotNull(repairOrderID);
                    workFileSearchResultItem = workerTasksViewModel.getWorkFileSearchResultItem(repairOrderID.longValue());
                } else {
                    workFileSearchResultItem = null;
                }
                arrayList.add(new WorkerTaskItemViewModel(workerTask, workFileSearchResultItem));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
            this.L$1 = SpillingKt.nullOutSpilledVariable(openTasksResult);
            this.L$2 = SpillingKt.nullOutSpilledVariable(listFilterWorkerTasks);
            this.label = 2;
            if (workerTasksViewModel.updateState(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchBaseViewModel, com.cccis.cccone.app.ui.IRefreshableContent
    public Deferred<Object> getRefreshTaskAsync() {
        return BuildersKt__Builders_commonKt.async$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$updateState$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkerTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$updateState$2", f = "WorkerTasksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C10852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<IWorkerTaskItemViewModel> $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10852(List<? extends IWorkerTaskItemViewModel> list, Continuation<? super C10852> continuation) {
            super(2, continuation);
            this.$state = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerTasksViewModel.this.new C10852(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WorkerTasksViewModel.this.liveWorkerTasks.setValue(this.$state);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateState(List<? extends IWorkerTaskItemViewModel> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C10852(list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<WorkerTask> filterWorkerTasks(List<WorkerTask> tasks) {
        List<WorkerTask> listSubList = tasks.subList(0, tasks.size());
        List<WorkerTask> mutableList = SequencesKt.toMutableList(SequencesKt.sortedWith(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(tasks), new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.filterWorkerTasks$lambda$0(this.f$0, (WorkerTask) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.filterWorkerTasks$lambda$1((WorkerTask) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.filterWorkerTasks$lambda$2((WorkerTask) obj));
            }
        }), new Comparator() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$filterWorkerTasks$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WorkerTask) t).getFinalDueDateTime(), ((WorkerTask) t2).getFinalDueDateTime());
            }
        }));
        mutableList.addAll(SequencesKt.toList(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(listSubList), new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.filterWorkerTasks$lambda$4(this.f$0, (WorkerTask) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.filterWorkerTasks$lambda$5((WorkerTask) obj));
            }
        }), new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.filterWorkerTasks$lambda$6((WorkerTask) obj));
            }
        })));
        return mutableList;
    }

    static final boolean filterWorkerTasks$lambda$0(WorkerTasksViewModel workerTasksViewModel, WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        int repairFacilityID = task.getRepairFacilityID();
        RepairFacility selectedRepairFacility = workerTasksViewModel.getAppViewModel().getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        return repairFacilityID == selectedRepairFacility.id;
    }

    static final boolean filterWorkerTasks$lambda$1(WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return !task.getStatus().isClosed();
    }

    static final boolean filterWorkerTasks$lambda$2(WorkerTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFinalDueDateTime() != null;
    }

    static final boolean filterWorkerTasks$lambda$4(WorkerTasksViewModel workerTasksViewModel, WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        int repairFacilityID = task.getRepairFacilityID();
        RepairFacility selectedRepairFacility = workerTasksViewModel.getAppViewModel().getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        return repairFacilityID == selectedRepairFacility.id;
    }

    static final boolean filterWorkerTasks$lambda$5(WorkerTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return !task.getStatus().isClosed();
    }

    static final boolean filterWorkerTasks$lambda$6(WorkerTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFinalDueDateTime() == null;
    }

    public final ITasksService getITaskService() throws CCCException {
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        if (selectedRepairFacility == null) {
            throw new CCCException("Cannot launch Edit Task from home because the selected RepairFacility is null", null, 2, null);
        }
        return this.taskServiceFactory.create(selectedRepairFacility.id);
    }

    public final int getRepairFacilityId() {
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        return selectedRepairFacility.id;
    }

    public final boolean isUserTechnician() {
        return getAppViewModel().isUserTechnician();
    }

    public final WorkFileSearchItemViewModel getWorkFileSearchResultItem(long roId) {
        WorkfileSearchResult cachedSearchResultWithId;
        RepairFacility selectedRepairFacility = getAppViewModel().getSelectedRepairFacility();
        if (selectedRepairFacility == null || (cachedSearchResultWithId = getWorkfileSearchService().getCachedSearchResultWithId(selectedRepairFacility.id, roId)) == null) {
            return null;
        }
        return new WorkFileSearchItemViewModel(cachedSearchResultWithId, getAppViewModel().getRepairer(), getAppViewModel().getWorkerId(), getAppViewModel().isUserTechnician());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getTaskByIdAsync(final long j, Continuation<? super WorkerTaskItemViewModel> continuation) {
        C10841 c10841;
        WorkerTask workerTask;
        List<IWorkerTaskItemViewModel> value;
        WorkFileSearchItemViewModel workFileSearchResultItem;
        IWorkerTaskItemViewModel iWorkerTaskItemViewModel;
        WorkerTaskItemViewModel workerTaskItemViewModel;
        Iterator<T> it;
        Object next;
        Long id;
        if (continuation instanceof C10841) {
            c10841 = (C10841) continuation;
            if ((c10841.label & Integer.MIN_VALUE) != 0) {
                c10841.label -= Integer.MIN_VALUE;
            } else {
                c10841 = new C10841(continuation);
            }
        } else {
            c10841 = new C10841(continuation);
        }
        Object taskAsync = c10841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10841.label;
        if (i == 0) {
            ResultKt.throwOnFailure(taskAsync);
            Tracer.traceDebug("Downloading Task by Id: " + j + "...", new Object[0]);
            ITasksService iTaskService = getITaskService();
            c10841.J$0 = j;
            c10841.label = 1;
            taskAsync = iTaskService.getTaskAsync(j, c10841);
            if (taskAsync != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j = c10841.J$0;
            ResultKt.throwOnFailure(taskAsync);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c10841.J$0;
            workerTask = (WorkerTask) c10841.L$0;
            ResultKt.throwOnFailure(taskAsync);
        }
        value = this.workerTasks.getValue();
        workFileSearchResultItem = null;
        if (value != null) {
            it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                id = ((IWorkerTaskItemViewModel) next).getId();
                if (id != null && id.longValue() == j) {
                    break;
                }
            }
            iWorkerTaskItemViewModel = (IWorkerTaskItemViewModel) next;
        } else {
            iWorkerTaskItemViewModel = null;
        }
        workerTaskItemViewModel = (WorkerTaskItemViewModel) iWorkerTaskItemViewModel;
        if (workerTaskItemViewModel == null) {
            return workerTaskItemViewModel;
        }
        if (workerTask.getRepairOrderID() != null) {
            Long repairOrderID = workerTask.getRepairOrderID();
            Intrinsics.checkNotNull(repairOrderID);
            workFileSearchResultItem = getWorkFileSearchResultItem(repairOrderID.longValue());
        }
        return new WorkerTaskItemViewModel(workerTask, workFileSearchResultItem);
        WorkerTask workerTask2 = (WorkerTask) taskAsync;
        Tracer.traceInfo("Task has been downloaded.", new Object[0]);
        List<WorkerTask> list = this.unfilteredTasks;
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkerTasksViewModel.getTaskByIdAsync$lambda$0(j, (WorkerTask) obj));
            }
        };
        list.removeIf(new Predicate() { // from class: com.cccis.cccone.views.home.workerTasks.WorkerTasksViewModel$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue();
            }
        });
        ArrayList arrayList = new ArrayList(this.unfilteredTasks);
        arrayList.add(workerTask2);
        ArrayList arrayList2 = arrayList;
        c10841.L$0 = workerTask2;
        c10841.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
        c10841.J$0 = j;
        c10841.label = 2;
        if (setTaskList(arrayList2, c10841) != coroutine_suspended) {
            workerTask = workerTask2;
            value = this.workerTasks.getValue();
            workFileSearchResultItem = null;
            if (value != null) {
                it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    id = ((IWorkerTaskItemViewModel) next).getId();
                    if (id != null) {
                        break;
                        break;
                    }
                }
                iWorkerTaskItemViewModel = (IWorkerTaskItemViewModel) next;
            } else {
                iWorkerTaskItemViewModel = null;
            }
            workerTaskItemViewModel = (WorkerTaskItemViewModel) iWorkerTaskItemViewModel;
            if (workerTaskItemViewModel == null) {
                return workerTaskItemViewModel;
            }
            if (workerTask.getRepairOrderID() != null) {
                Long repairOrderID2 = workerTask.getRepairOrderID();
                Intrinsics.checkNotNull(repairOrderID2);
                workFileSearchResultItem = getWorkFileSearchResultItem(repairOrderID2.longValue());
            }
            return new WorkerTaskItemViewModel(workerTask, workFileSearchResultItem);
        }
        return coroutine_suspended;
    }

    static final boolean getTaskByIdAsync$lambda$0(long j, WorkerTask it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Long id = it.getId();
        return id != null && id.longValue() == j;
    }
}
