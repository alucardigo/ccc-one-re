package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OnBreakContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u0006\u0010\u0011\u001a\u00020\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentViewModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;", "onModelUpdated", "Lkotlin/Function1;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;Lkotlin/jvm/functions/Function1;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onTick", "updateElapsedTime", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnBreakContentViewModel extends TimeClockContentViewModelBase {
    private final MutableStateFlow<OnBreakContentModel> _model;
    private final StateFlow<OnBreakContentModel> model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBreakContentViewModel(OnBreakContentModel initialState, Function1<? super ITimeClockContentBaseModel, Unit> onModelUpdated) {
        super(initialState, onModelUpdated);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(onModelUpdated, "onModelUpdated");
        MutableStateFlow<OnBreakContentModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase
    public StateFlow<OnBreakContentModel> getModel() {
        return this.model;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase
    public void onTick() {
        super.onTick();
        updateElapsedTime();
    }

    public final void updateElapsedTime() {
        String str;
        long elapsedTimeInSeconds = this._model.getValue().getElapsedTimeInSeconds() + 1;
        long remainingTimeInSeconds = this._model.getValue().getRemainingTimeInSeconds();
        long exceededTimeInSeconds = this._model.getValue().getExceededTimeInSeconds();
        long remainingTimeInSeconds2 = this._model.getValue().getRemainingTimeInSeconds();
        MutableStateFlow<OnBreakContentModel> mutableStateFlow = this._model;
        if (remainingTimeInSeconds2 > 0) {
            remainingTimeInSeconds = mutableStateFlow.getValue().getRemainingTimeInSeconds() - 1;
        } else {
            exceededTimeInSeconds = mutableStateFlow.getValue().getExceededTimeInSeconds() + 1;
        }
        double duration = this._model.getValue().getDuration() > 0 ? remainingTimeInSeconds / this._model.getValue().getDuration() : 0.0d;
        boolean z = exceededTimeInSeconds > 0;
        if (z) {
            str = TimeClockUtil.INSTANCE.formattedExceededBreakTimerText(exceededTimeInSeconds);
        } else {
            str = TimeClockUtil.INSTANCE.formattedBreakTimerText(remainingTimeInSeconds);
        }
        String str2 = str;
        MutableStateFlow<OnBreakContentModel> mutableStateFlow2 = this._model;
        mutableStateFlow2.setValue(OnBreakContentModel.copy$default(mutableStateFlow2.getValue(), null, null, 0L, null, null, str2, null, z, 0L, remainingTimeInSeconds, exceededTimeInSeconds, elapsedTimeInSeconds, duration, null, 8543, null));
        getOnModelUpdated().invoke(this._model.getValue());
    }
}
