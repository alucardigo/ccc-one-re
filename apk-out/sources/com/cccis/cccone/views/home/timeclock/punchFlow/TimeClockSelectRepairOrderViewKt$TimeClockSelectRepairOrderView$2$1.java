package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1", f = "TimeClockSelectRepairOrderView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<TimeClockSelectRepairOrderModel> $model$delegate;
    final /* synthetic */ UnassignedWorkAccess $unassignedWorkAccess;
    final /* synthetic */ TimeClockSelectRepairOrderViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1(UnassignedWorkAccess unassignedWorkAccess, TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, State<TimeClockSelectRepairOrderModel> state, Continuation<? super TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1> continuation) {
        super(2, continuation);
        this.$unassignedWorkAccess = unassignedWorkAccess;
        this.$viewModel = timeClockSelectRepairOrderViewModel;
        this.$model$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1(this.$unassignedWorkAccess, this.$viewModel, this.$model$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (UnassignedWorkGateKt.shouldForceAssignedToMeFilter(this.$unassignedWorkAccess, TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$1(this.$model$delegate).getActiveFilter())) {
                this.$viewModel.onFilterAssignedToMe();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
