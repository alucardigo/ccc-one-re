package com.cccis.cccone.services.worker;

import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkerService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/services/worker/WorkerService;", "Lcom/cccis/cccone/services/worker/IWorkerService;", "workerRestApi", "Lcom/cccis/cccone/services/worker/WorkerRestAPI;", "<init>", "(Lcom/cccis/cccone/services/worker/WorkerRestAPI;)V", "getEmployeeInfo", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEmployeeInfo", "", "worker", "(Lcom/cccis/cccone/domainobjects/worker/Worker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkerService implements IWorkerService {
    public static final int $stable = 8;
    private final WorkerRestAPI workerRestApi;

    @Inject
    public WorkerService(WorkerRestAPI workerRestApi) {
        Intrinsics.checkNotNullParameter(workerRestApi, "workerRestApi");
        this.workerRestApi = workerRestApi;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.worker.WorkerService$getEmployeeInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkerService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.worker.WorkerService$getEmployeeInfo$2", f = "WorkerService.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, nl = {32}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Worker>, Object> {
        final /* synthetic */ int $repairFacilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repairFacilityId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerService.this.new AnonymousClass2(this.$repairFacilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Worker> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws WorkerServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = WorkerService.this.workerRestApi.getWorkerInfo(this.$repairFacilityId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Worker worker = (Worker) ((ApiResult) obj).response;
                if (worker != null) {
                    return worker;
                }
                throw new WorkerServiceError("no employee info returned for repairer-id " + this.$repairFacilityId);
            } catch (Throwable th) {
                throw new WorkerServiceError(th);
            }
        }
    }

    @Override // com.cccis.cccone.services.worker.IWorkerService
    public Object getEmployeeInfo(int i, Continuation<? super Worker> continuation) throws WorkerServiceError {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.worker.WorkerService$updateEmployeeInfo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkerService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.worker.WorkerService$updateEmployeeInfo$2", f = "WorkerService.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, nl = {47}, s = {}, v = 2)
    static final class C10282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Worker $worker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10282(Worker worker, Continuation<? super C10282> continuation) {
            super(2, continuation);
            this.$worker = worker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkerService.this.new C10282(this.$worker, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws WorkerServiceError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = WorkerService.this.workerRestApi.updateWorkerInfo(this.$worker, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((ApiResult) obj).hasError()) {
                    throw new WorkerServiceError("Failed to update employee info", true);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                throw new WorkerServiceError("Failed to update employee info", th);
            }
        }
    }

    @Override // com.cccis.cccone.services.worker.IWorkerService
    public Object updateEmployeeInfo(Worker worker, Continuation<? super Unit> continuation) throws WorkerServiceError {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C10282(worker, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
