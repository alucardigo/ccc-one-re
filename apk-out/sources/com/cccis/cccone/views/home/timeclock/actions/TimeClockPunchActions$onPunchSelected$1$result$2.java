package com.cccis.cccone.views.home.timeclock.actions;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.punchConfirmation.PunchInConfirmationModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.services.location.GeoCoordinates;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TimeClockPunchActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions$onPunchSelected$1$result$2", f = "TimeClockPunchActions.kt", i = {1}, l = {152, 153}, m = "invokeSuspend", n = {"coordinates"}, nl = {153, -1}, s = {"L$0"}, v = 2)
final class TimeClockPunchActions$onPunchSelected$1$result$2 extends SuspendLambda implements Function1<Continuation<? super PunchInConfirmationModel>, Object> {
    final /* synthetic */ PunchTypeItem $item;
    final /* synthetic */ PunchProcessType $process;
    Object L$0;
    int label;
    final /* synthetic */ TimeClockPunchActions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchActions$onPunchSelected$1$result$2(TimeClockPunchActions timeClockPunchActions, PunchProcessType punchProcessType, PunchTypeItem punchTypeItem, Continuation<? super TimeClockPunchActions$onPunchSelected$1$result$2> continuation) {
        super(1, continuation);
        this.this$0 = timeClockPunchActions;
        this.$process = punchProcessType;
        this.$item = punchTypeItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TimeClockPunchActions$onPunchSelected$1$result$2(this.this$0, this.$process, this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PunchInConfirmationModel> continuation) {
        return ((TimeClockPunchActions$onPunchSelected$1$result$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.viewModel.validatePunchCommand(this.$process, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        GeoCoordinates geoCoordinates = (GeoCoordinates) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(geoCoordinates);
        this.label = 2;
        Object objOnPunchIn = this.this$0.viewModel.onPunchIn(this.$item, geoCoordinates, this);
        return objOnPunchIn == coroutine_suspended ? coroutine_suspended : objOnPunchIn;
    }
}
