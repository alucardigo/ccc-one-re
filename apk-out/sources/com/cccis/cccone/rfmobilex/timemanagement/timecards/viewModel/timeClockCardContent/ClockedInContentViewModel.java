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

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0006\u0010\u0015\u001a\u00020\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentViewModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentModel;", "onModelUpdated", "Lkotlin/Function1;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentModel;Lkotlin/jvm/functions/Function1;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "ringViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingViewModel;", "getRingViewModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingViewModel;", "onTick", "updateTotalHours", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClockedInContentViewModel extends TimeClockContentViewModelBase {
    private final MutableStateFlow<ClockedInContentModel> _model;
    private final StateFlow<ClockedInContentModel> model;
    private final TimeClockRingViewModel ringViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockedInContentViewModel(ClockedInContentModel initialState, Function1<? super ITimeClockContentBaseModel, Unit> onModelUpdated) {
        super(initialState, onModelUpdated);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(onModelUpdated, "onModelUpdated");
        MutableStateFlow<ClockedInContentModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.ringViewModel = new TimeClockRingViewModel(MutableStateFlow.getValue().getRingModel());
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase
    public StateFlow<ClockedInContentModel> getModel() {
        return this.model;
    }

    public final TimeClockRingViewModel getRingViewModel() {
        return this.ringViewModel;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase
    public void onTick() {
        super.onTick();
        updateTotalHours();
    }

    public final void updateTotalHours() {
        long elapsedTimeInSeconds = this._model.getValue().getElapsedTimeInSeconds() + 1;
        long totalHoursInSeconds = this._model.getValue().getTotalHoursInSeconds() + 1;
        MutableStateFlow<ClockedInContentModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(ClockedInContentModel.copy$default(mutableStateFlow.getValue(), null, null, 0L, null, null, TimeClockUtil.INSTANCE.formattedTotalHours(Long.valueOf(elapsedTimeInSeconds)), totalHoursInSeconds, elapsedTimeInSeconds, null, null, 799, null));
        this.ringViewModel.onTotalHoursUpdated(totalHoursInSeconds);
        getOnModelUpdated().invoke(this._model.getValue());
    }
}
