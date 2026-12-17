package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels;

import androidx.compose.foundation.lazy.LazyListState;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: LaborHoursViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0011J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0011J\u0006\u0010)\u001a\u00020%J\u0006\u0010*\u001a\u00020%J\u001d\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020\u00112\u0006\u00100\u001a\u000201R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010\u0017¨\u00063"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "", "<init>", "()V", "hoursRange", "Lkotlin/ranges/IntRange;", "getHoursRange", "()Lkotlin/ranges/IntRange;", "minuteRange", "getMinuteRange", "currentPartUkVMId", "", "getCurrentPartUkVMId", "()Ljava/lang/String;", "setCurrentPartUkVMId", "(Ljava/lang/String;)V", "selectedHour", "", "_selectedHourFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedHourFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedHourFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "selectedMinute", "_selectedMinuteFlow", "selectedMinuteFlow", "getSelectedMinuteFlow", "_selectedLaborTimeFlow", "", "selectedLaborTimeFlow", "getSelectedLaborTimeFlow", "_cancelSelectionFlow", "", "cancelSelectionFlow", "getCancelSelectionFlow", "selectHour", "", "newHour", "selectMinute", "newMinute", "selectTime", "resetTime", "initialize", "id", "value", "(Ljava/lang/String;Ljava/lang/Double;)V", "calculateHourFromLazyList", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/compose/foundation/lazy/LazyListState;", "calculateMinuteFromLazyList", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaborHoursViewModel {
    public static final int $stable = 8;
    private String currentPartUkVMId;
    private final IntRange hoursRange = new IntRange(0, 99);
    private final IntRange minuteRange = new IntRange(0, 9);
    private int selectedHour;
    private MutableStateFlow<Integer> _selectedHourFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(this.selectedHour));
    private int selectedMinute;
    private MutableStateFlow<Integer> _selectedMinuteFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(this.selectedMinute));
    private MutableStateFlow<Double> _selectedLaborTimeFlow = StateFlowKt.MutableStateFlow(null);
    private MutableStateFlow<Boolean> _cancelSelectionFlow = StateFlowKt.MutableStateFlow(false);

    public final IntRange getHoursRange() {
        return this.hoursRange;
    }

    public final IntRange getMinuteRange() {
        return this.minuteRange;
    }

    public final String getCurrentPartUkVMId() {
        return this.currentPartUkVMId;
    }

    public final void setCurrentPartUkVMId(String str) {
        this.currentPartUkVMId = str;
    }

    public final StateFlow<Integer> getSelectedHourFlow() {
        return this._selectedHourFlow;
    }

    public final StateFlow<Integer> getSelectedMinuteFlow() {
        return this._selectedMinuteFlow;
    }

    public final StateFlow<Double> getSelectedLaborTimeFlow() {
        return this._selectedLaborTimeFlow;
    }

    public final StateFlow<Boolean> getCancelSelectionFlow() {
        return this._cancelSelectionFlow;
    }

    public final void selectHour(int newHour) {
        this.selectedHour = newHour;
        this._selectedHourFlow.setValue(Integer.valueOf(newHour));
    }

    public final void selectMinute(int newMinute) {
        this.selectedMinute = newMinute;
        this._selectedMinuteFlow.setValue(Integer.valueOf(newMinute));
    }

    public final void selectTime() {
        this._selectedLaborTimeFlow.setValue(Double.valueOf(((double) this.selectedHour) + (((double) this.selectedMinute) * 0.1d)));
    }

    public final void resetTime() {
        selectHour(0);
        selectMinute(0);
        this._cancelSelectionFlow.setValue(true);
        this._selectedLaborTimeFlow.setValue(null);
    }

    public final void initialize(String id, Double value) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!Intrinsics.areEqual(this.currentPartUkVMId, id)) {
            this.currentPartUkVMId = id;
            if (value == null) {
                selectHour(0);
                selectMinute(0);
            }
        }
        this._selectedLaborTimeFlow.setValue(value);
        Double value2 = this._selectedLaborTimeFlow.getValue();
        if (value2 != null) {
            double dDoubleValue = value2.doubleValue();
            int iRoundToInt = MathKt.roundToInt((dDoubleValue % 1.0d) * 10.0d);
            selectHour((int) dDoubleValue);
            selectMinute(iRoundToInt);
            this._cancelSelectionFlow.setValue(false);
        }
    }

    public final int calculateHourFromLazyList(LazyListState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List list = CollectionsKt.toList(this.hoursRange);
        return ((Number) list.get(state.getFirstVisibleItemIndex() % list.size())).intValue();
    }

    public final int calculateMinuteFromLazyList(LazyListState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        List list = CollectionsKt.toList(this.minuteRange);
        return ((Number) list.get(state.getFirstVisibleItemIndex() % list.size())).intValue();
    }
}
