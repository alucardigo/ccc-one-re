package com.cccis.cccone.views.home.timeclock;

import android.content.DialogInterface;
import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockHomeCardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1", f = "TimeClockHomeCardView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ State<TimeClockHomeCardModel> $model$delegate;
    final /* synthetic */ TimeClockHomeCardViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1(TimeClockHomeCardViewModel timeClockHomeCardViewModel, ApplicationDialog applicationDialog, State<TimeClockHomeCardModel> state, Continuation<? super TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = timeClockHomeCardViewModel;
        this.$appDialog = applicationDialog;
        this.$model$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1(this.$viewModel, this.$appDialog, this.$model$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (TimeClockHomeCardViewKt.shouldPresentForgotToClockOutDialog(TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$1(this.$model$delegate).getHasPastTimeCardActivePunch(), this.$viewModel.getShowPastTimeCardDialog())) {
            this.$viewModel.setShowPastTimeCardDialog(false);
            this.$appDialog.displayOkAlert(TimeClockHomeCardViewKt.FORGOT_TO_CLOCK_OUT_MESSAGE, TimeClockHomeCardViewKt.FORGOT_TO_CLOCK_OUT_TITLE, (DialogInterface.OnClickListener) null);
        }
        return Unit.INSTANCE;
    }
}
