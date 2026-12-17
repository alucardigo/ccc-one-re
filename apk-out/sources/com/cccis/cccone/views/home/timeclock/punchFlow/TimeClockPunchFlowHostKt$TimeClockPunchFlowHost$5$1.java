package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.Koin;

/* JADX INFO: compiled from: TimeClockPunchFlowHost.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1", f = "TimeClockPunchFlowHost.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, nl = {183}, s = {}, v = 2)
final class TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Koin $koin;
    final /* synthetic */ MutableState<UnassignedWorkAccess> $unassignedWorkAccess$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1(Koin koin, MutableState<UnassignedWorkAccess> mutableState, Continuation<? super TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1> continuation) {
        super(2, continuation);
        this.$koin = koin;
        this.$unassignedWorkAccess$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1(this.$koin, this.$unassignedWorkAccess$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<UnassignedWorkAccess> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<UnassignedWorkAccess> mutableState2 = this.$unassignedWorkAccess$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objLoadUnassignedWorkAccess = UnassignedWorkGateKt.loadUnassignedWorkAccess(this.$koin, this);
            if (objLoadUnassignedWorkAccess == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objLoadUnassignedWorkAccess;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((UnassignedWorkAccess) obj);
        return Unit.INSTANCE;
    }
}
