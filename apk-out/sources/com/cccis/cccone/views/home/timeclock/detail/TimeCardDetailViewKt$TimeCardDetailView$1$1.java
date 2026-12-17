package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel;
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
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeCardDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$TimeCardDetailView$1$1", f = "TimeCardDetailView.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, nl = {152}, s = {}, v = 2)
final class TimeCardDetailViewKt$TimeCardDetailView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ MutableState<Job> $dateChangeJob$delegate;
    final /* synthetic */ TimeClockHomeCardViewModel $homeCardViewModel;
    final /* synthetic */ MutableState<Boolean> $isDateLoading$delegate;
    final /* synthetic */ MutableState<LocalDateTime> $pendingSnapRestoreDate$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ TimeCardDetailViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeCardDetailViewKt$TimeCardDetailView$1$1(TimeClockHomeCardViewModel timeClockHomeCardViewModel, TimeCardDetailViewModel timeCardDetailViewModel, MutableState<LocalDateTime> mutableState, CoroutineScope coroutineScope, MutableState<Job> mutableState2, ApplicationDialog applicationDialog, MutableState<Boolean> mutableState3, Continuation<? super TimeCardDetailViewKt$TimeCardDetailView$1$1> continuation) {
        super(2, continuation);
        this.$homeCardViewModel = timeClockHomeCardViewModel;
        this.$viewModel = timeCardDetailViewModel;
        this.$pendingSnapRestoreDate$delegate = mutableState;
        this.$scope = coroutineScope;
        this.$dateChangeJob$delegate = mutableState2;
        this.$appDialog = applicationDialog;
        this.$isDateLoading$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeCardDetailViewKt$TimeCardDetailView$1$1(this.$homeCardViewModel, this.$viewModel, this.$pendingSnapRestoreDate$delegate, this.$scope, this.$dateChangeJob$delegate, this.$appDialog, this.$isDateLoading$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeCardDetailViewKt$TimeCardDetailView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowDrop = FlowKt.drop(this.$homeCardViewModel.getContentViewModel(), 1);
            final TimeCardDetailViewModel timeCardDetailViewModel = this.$viewModel;
            final MutableState<LocalDateTime> mutableState = this.$pendingSnapRestoreDate$delegate;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Job> mutableState2 = this.$dateChangeJob$delegate;
            final ApplicationDialog applicationDialog = this.$appDialog;
            final MutableState<Boolean> mutableState3 = this.$isDateLoading$delegate;
            this.label = 1;
            if (flowDrop.collect(new FlowCollector() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$TimeCardDetailView$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TimeClockContentViewModelBase) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(TimeClockContentViewModelBase timeClockContentViewModelBase, Continuation<? super Unit> continuation) {
                    timeCardDetailViewModel.onTimeClockContentViewModelUpdated();
                    LocalDateTime localDateTimeTimeCardDetailView$lambda$16 = TimeCardDetailViewKt.TimeCardDetailView$lambda$16(mutableState);
                    if (localDateTimeTimeCardDetailView$lambda$16 != null) {
                        MutableState<LocalDateTime> mutableState4 = mutableState;
                        CoroutineScope coroutineScope2 = coroutineScope;
                        MutableState<Job> mutableState5 = mutableState2;
                        TimeCardDetailViewModel timeCardDetailViewModel2 = timeCardDetailViewModel;
                        ApplicationDialog applicationDialog2 = applicationDialog;
                        MutableState<Boolean> mutableState6 = mutableState3;
                        mutableState4.setValue(null);
                        TimeCardDetailViewKt.TimeCardDetailView$onDateSelected(coroutineScope2, mutableState5, timeCardDetailViewModel2, applicationDialog2, mutableState6, localDateTimeTimeCardDetailView$lambda$16);
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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
