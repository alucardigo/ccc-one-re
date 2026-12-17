package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onTotalHoursUpdated", "", "totalHoursInSeconds", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockRingViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockRingModel> _model;
    private final StateFlow<TimeClockRingModel> model;

    public TimeClockRingViewModel(TimeClockRingModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<TimeClockRingModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<TimeClockRingModel> getModel() {
        return this.model;
    }

    public final void onTotalHoursUpdated(long totalHoursInSeconds) {
        long totalHoursInSeconds2 = totalHoursInSeconds - this._model.getValue().getTotalHoursInSeconds();
        boolean zIsEmpty = this._model.getValue().getOverflowSegmentPositions().isEmpty();
        MutableStateFlow<TimeClockRingModel> mutableStateFlow = this._model;
        if (!zIsEmpty) {
            TimeClockSegment timeClockSegment = (TimeClockSegment) CollectionsKt.last((List) mutableStateFlow.getValue().getOverflowSegmentPositions());
            double dCoerceAtMost = RangesKt.coerceAtMost(timeClockSegment.getLength() + ((totalHoursInSeconds2 / 43200.0d) * 1.0d), 1.0d - timeClockSegment.getStartPosition());
            TimeClockSegment timeClockSegmentCopy$default = TimeClockSegment.copy$default(timeClockSegment, null, null, 0.0d, timeClockSegment.getStartPosition() + dCoerceAtMost, dCoerceAtMost, 7, null);
            MutableStateFlow<TimeClockRingModel> mutableStateFlow2 = this._model;
            mutableStateFlow2.setValue(TimeClockRingModel.copy$default(mutableStateFlow2.getValue(), null, CollectionsKt.plus((Collection<? extends TimeClockSegment>) CollectionsKt.dropLast(this._model.getValue().getOverflowSegmentPositions(), 1), timeClockSegmentCopy$default), totalHoursInSeconds, 1, null));
            return;
        }
        TimeClockSegment timeClockSegment2 = (TimeClockSegment) CollectionsKt.last((List) mutableStateFlow.getValue().getSegmentPositions());
        if (totalHoursInSeconds <= 43200) {
            double length = timeClockSegment2.getLength() + ((totalHoursInSeconds2 / 43200.0d) * 1.0d);
            MutableStateFlow<TimeClockRingModel> mutableStateFlow3 = this._model;
            mutableStateFlow3.setValue(TimeClockRingModel.copy$default(mutableStateFlow3.getValue(), CollectionsKt.plus((Collection<? extends TimeClockSegment>) CollectionsKt.dropLast(this._model.getValue().getSegmentPositions(), 1), TimeClockSegment.copy$default(timeClockSegment2, null, null, 0.0d, timeClockSegment2.getStartPosition() + length, length, 7, null)), null, totalHoursInSeconds, 2, null));
            return;
        }
        double endPosition = 1.0d - timeClockSegment2.getEndPosition();
        double dCoerceAtMost2 = RangesKt.coerceAtMost(((totalHoursInSeconds - 43200) / 43200.0d) * 1.0d, 1.0d);
        MutableStateFlow<TimeClockRingModel> mutableStateFlow4 = this._model;
        mutableStateFlow4.setValue(mutableStateFlow4.getValue().copy(CollectionsKt.plus((Collection<? extends TimeClockSegment>) CollectionsKt.dropLast(this._model.getValue().getSegmentPositions(), 1), TimeClockSegment.copy$default(timeClockSegment2, null, null, 0.0d, 1.0d, timeClockSegment2.getLength() + endPosition, 7, null)), CollectionsKt.plus((Collection<? extends TimeClockSegment>) this._model.getValue().getOverflowSegmentPositions(), new TimeClockSegment(timeClockSegment2.getPunchCategoryType(), timeClockSegment2.getId(), 0.0d, dCoerceAtMost2, dCoerceAtMost2)), totalHoursInSeconds));
    }
}
