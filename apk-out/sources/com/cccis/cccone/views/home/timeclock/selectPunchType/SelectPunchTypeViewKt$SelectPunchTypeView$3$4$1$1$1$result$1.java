package com.cccis.cccone.views.home.timeclock.selectPunchType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SelectPunchTypeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1", f = "SelectPunchTypeView.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, nl = {211}, s = {}, v = 2)
final class SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ SelectPunchTypeViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1(SelectPunchTypeViewModel selectPunchTypeViewModel, Continuation<? super SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1> continuation) {
        super(1, continuation);
        this.$viewModel = selectPunchTypeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1(this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1$result$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$viewModel.loadRepairOrderSearchResults(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
