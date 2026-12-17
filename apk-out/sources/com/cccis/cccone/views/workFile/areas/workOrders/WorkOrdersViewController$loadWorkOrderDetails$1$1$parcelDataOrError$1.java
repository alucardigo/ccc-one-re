package com.cccis.cccone.views.workFile.areas.workOrders;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkOrdersViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/workFile/areas/workOrders/ParcelDataOrError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1", f = "WorkOrdersViewController.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ParcelDataOrError>, Object> {
    final /* synthetic */ long $laborAssignmentId;
    int label;
    final /* synthetic */ WorkOrdersViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1(WorkOrdersViewController workOrdersViewController, long j, Continuation<? super WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1> continuation) {
        super(2, continuation);
        this.this$0 = workOrdersViewController;
        this.$laborAssignmentId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1(this.this$0, this.$laborAssignmentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ParcelDataOrError> continuation) {
        return ((WorkOrdersViewController$loadWorkOrderDetails$1$1$parcelDataOrError$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object workOrderDetails = this.this$0.getViewModel().getWorkOrderDetails(this.$laborAssignmentId, this);
        return workOrderDetails == coroutine_suspended ? coroutine_suspended : workOrderDetails;
    }
}
