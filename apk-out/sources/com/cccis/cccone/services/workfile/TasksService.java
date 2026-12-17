package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.WorkerHeader;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskType;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TasksService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014¨\u0006*"}, d2 = {"Lcom/cccis/cccone/services/workfile/TasksService;", "Lcom/cccis/cccone/services/workfile/ITasksService;", "workfileId", "", "tasksRestApi", "Lcom/cccis/cccone/services/workfile/TasksRestApi;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "repairFacilityId", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(JLcom/cccis/cccone/services/workfile/TasksRestApi;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;ILcom/cccis/cccone/app/AppViewModel;)V", "getWorkfileId", "()J", "workerHeaders", "", "Lcom/cccis/cccone/domainobjects/WorkerHeader;", "getWorkerHeaders", "()Ljava/util/List;", "taskTypes", "Lcom/cccis/cccone/domainobjects/WorkerTaskType;", "getTaskTypes", "createTaskAsync", "Lcom/cccis/cccone/services/workfile/TasksResult;", "task", "Lcom/cccis/cccone/domainobjects/WorkerTask;", "(Lcom/cccis/cccone/domainobjects/WorkerTask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTaskAsync", "getOpenTasksAsync", "Lcom/cccis/cccone/services/workfile/OpenTasksResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskAsync", "taskId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canEditTask", "", "interpretException", "Lcom/cccis/cccone/services/workfile/TasksError;", "throwable", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class TasksService implements ITasksService {
    private final AppViewModel appViewModel;
    private final ReferenceDataService referenceDataService;
    private final int repairFacilityId;
    private final TasksRestApi tasksRestApi;
    private final long workfileId;

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.TasksService$createTaskAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: TasksService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.TasksService", f = "TasksService.kt", i = {0}, l = {64}, m = "createTaskAsync", n = {"task"}, nl = {76}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TasksService.this.createTaskAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.TasksService$getOpenTasksAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TasksService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.TasksService", f = "TasksService.kt", i = {}, l = {131}, m = "getOpenTasksAsync", n = {}, nl = {132}, s = {}, v = 2)
    static final class C10351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10351(Continuation<? super C10351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TasksService.this.getOpenTasksAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.TasksService$getTaskAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TasksService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.TasksService", f = "TasksService.kt", i = {0}, l = {152}, m = "getTaskAsync", n = {"taskId"}, nl = {153}, s = {"J$0"}, v = 2)
    static final class C10361 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C10361(Continuation<? super C10361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TasksService.this.getTaskAsync(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.TasksService$updateTaskAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TasksService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.TasksService", f = "TasksService.kt", i = {0, 0, 0, 1, 1, 1}, l = {106, 108}, m = "updateTaskAsync", n = {"task", "updateTaskRequest", "workfileExists", "task", "updateTaskRequest", "workfileExists"}, nl = {108, 105}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 2)
    static final class C10371 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10371(Continuation<? super C10371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TasksService.this.updateTaskAsync(null, this);
        }
    }

    public TasksService(long j, TasksRestApi tasksRestApi, ReferenceDataService referenceDataService, int i, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(tasksRestApi, "tasksRestApi");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.workfileId = j;
        this.tasksRestApi = tasksRestApi;
        this.referenceDataService = referenceDataService;
        this.repairFacilityId = i;
        this.appViewModel = appViewModel;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    @Override // com.cccis.cccone.services.workfile.ITasksService
    public List<WorkerHeader> getWorkerHeaders() {
        return this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_TASK_ASSIGNABLE_EMPLOYEES, false);
    }

    @Override // com.cccis.cccone.services.workfile.ITasksService
    public List<WorkerTaskType> getTaskTypes() {
        return this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_WORKER_TASK_TYPES, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.ITasksService
    public Object createTaskAsync(WorkerTask workerTask, Continuation<? super TasksResult> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objCreateTaskAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCreateTaskAsync);
                TasksRestApi tasksRestApi = this.tasksRestApi;
                Long id = workerTask.getType().getId();
                Intrinsics.checkNotNull(id);
                int iLongValue = (int) id.longValue();
                Integer assignedToWorkerID = workerTask.getAssignedToWorkerID();
                int enumVal = workerTask.getStatus().getEnumVal();
                Date finalDueDateTime = workerTask.getFinalDueDateTime();
                Date dateWithoutSeconds = finalDueDateTime != null ? DateExtensionsKt.withoutSeconds(finalDueDateTime) : null;
                String comments = workerTask.getComments();
                if (comments == null) {
                    comments = "";
                }
                String strNewGuid = Guid.newGuid();
                Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                CreateTaskRequest createTaskRequest = new CreateTaskRequest(iLongValue, assignedToWorkerID, enumVal, dateWithoutSeconds, comments, strNewGuid, this.repairFacilityId);
                long j = this.workfileId;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(workerTask);
                anonymousClass1.label = 1;
                objCreateTaskAsync = tasksRestApi.createTaskAsync(createTaskRequest, j, anonymousClass1);
                if (objCreateTaskAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCreateTaskAsync);
            }
            ApiResult apiResult = (ApiResult) objCreateTaskAsync;
            WorkerTask workerTask2 = (WorkerTask) apiResult.response;
            if (!apiResult.hasError() && workerTask2 != null) {
                return new TasksResult(workerTask2, null, 2, null);
            }
            return new TasksResult(null, new TasksError(TasksErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "tasks-create-API fails to provide a domain object of type WorkerTask. Object type is " + workerTask2), 1, null);
        } catch (Throwable th) {
            return new TasksResult(null, interpretException(th), 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r15 == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.ITasksService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateTaskAsync(com.cccis.cccone.p002domainobjects.WorkerTask r14, kotlin.coroutines.Continuation<? super com.cccis.cccone.services.workfile.TasksResult> r15) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.TasksService.updateTaskAsync(com.cccis.cccone.domainobjects.WorkerTask, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.cccis.cccone.services.workfile.ITasksService
    public Object getOpenTasksAsync(Continuation<? super OpenTasksResult> continuation) {
        C10351 c10351;
        if (continuation instanceof C10351) {
            c10351 = (C10351) continuation;
            if ((c10351.label & Integer.MIN_VALUE) != 0) {
                c10351.label -= Integer.MIN_VALUE;
            } else {
                c10351 = new C10351(continuation);
            }
        } else {
            c10351 = new C10351(continuation);
        }
        Object openTasksAsync = c10351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10351.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(openTasksAsync);
                TasksRestApi tasksRestApi = this.tasksRestApi;
                c10351.label = 1;
                openTasksAsync = tasksRestApi.getOpenTasksAsync(c10351);
                if (openTasksAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(openTasksAsync);
            }
            ApiResult apiResult = (ApiResult) openTasksAsync;
            List list = (List) apiResult.response;
            if (!apiResult.hasError() && list != null) {
                return new OpenTasksResult(list, null, 2, null);
            }
            return new OpenTasksResult(null, new TasksError(TasksErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "tasks-edit-API fails to provide a domain object of type WorkerTask. Object type is " + list), 1, null);
        } catch (Throwable th) {
            return new OpenTasksResult(null, interpretException(th), 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.ITasksService
    public Object getTaskAsync(long j, Continuation<? super WorkerTask> continuation) throws CCCException {
        C10361 c10361;
        if (continuation instanceof C10361) {
            c10361 = (C10361) continuation;
            if ((c10361.label & Integer.MIN_VALUE) != 0) {
                c10361.label -= Integer.MIN_VALUE;
            } else {
                c10361 = new C10361(continuation);
            }
        } else {
            c10361 = new C10361(continuation);
        }
        Object taskAsync = c10361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10361.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(taskAsync);
                TasksRestApi tasksRestApi = this.tasksRestApi;
                c10361.J$0 = j;
                c10361.label = 1;
                taskAsync = tasksRestApi.getTaskAsync(j, c10361);
                if (taskAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = c10361.J$0;
                ResultKt.throwOnFailure(taskAsync);
            }
            ApiResult apiResult = (ApiResult) taskAsync;
            WorkerTask workerTask = (WorkerTask) apiResult.response;
            if (apiResult.hasError()) {
                throw new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode());
            }
            if (workerTask != null) {
                return workerTask;
            }
            throw new CCCException("Could not deserialize WorkerTask from ApiResult", null, 2, null);
        } catch (Exception e) {
            throw new CCCException("An error occurred while getting task by id: " + j, e);
        }
    }

    @Override // com.cccis.cccone.services.workfile.ITasksService
    public boolean canEditTask(WorkerTask task) {
        Integer createdByUserID;
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.appViewModel.getUser().hasPermission(PermissionCodes.canManageAllTasks)) {
            return true;
        }
        int workerId = this.appViewModel.getWorkerId();
        Integer assignedToWorkerID = task.getAssignedToWorkerID();
        return (assignedToWorkerID != null && workerId == assignedToWorkerID.intValue()) || ((createdByUserID = task.getCreatedByUserID()) != null && this.appViewModel.getUserId() == ((long) createdByUserID.intValue()));
    }

    public final TasksError interpretException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(throwable)) {
            return new TasksError(GlobalErrors.NetworkError, throwable, null, 4, null);
        }
        return ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(throwable) ? new TasksError(GlobalErrors.Unauthed, throwable, null, 4, null) : new TasksError(TasksErrorType.Generic, throwable, null, 4, null);
    }
}
