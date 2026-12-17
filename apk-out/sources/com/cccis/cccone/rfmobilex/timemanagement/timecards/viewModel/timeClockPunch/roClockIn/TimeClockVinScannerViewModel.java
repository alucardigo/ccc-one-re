package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TimeClockVinScannerViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerModel;", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerModel;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onModeChanged", "", "mode", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;", "onWorkfileScanned", "id", "", "(Ljava/lang/Long;)V", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockVinScannerViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockVinScannerModel> _model;
    private final StateFlow<TimeClockVinScannerModel> model;
    private final TimeClockPunch punch;

    public TimeClockVinScannerViewModel(TimeClockVinScannerModel initialState, TimeClockPunch punch) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(punch, "punch");
        this.punch = punch;
        MutableStateFlow<TimeClockVinScannerModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<TimeClockVinScannerModel> getModel() {
        return this.model;
    }

    public final void onModeChanged(SharedVinCaptureMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        MutableStateFlow<TimeClockVinScannerModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TimeClockVinScannerModel.copy$default(mutableStateFlow.getValue(), null, mode, null, false, 13, null));
    }

    public final void onWorkfileScanned(Long id) throws Exception {
        Object next;
        Object next2;
        if (id != null) {
            long jLongValue = id.longValue();
            int size = this._model.getValue().getRepairOrders().size();
            ITracer.traceDebug$default(TracerKt.getTracerX(), "TimeClockVinScanner: scannedId=" + jLongValue + ", candidateRoCount=" + size, null, 2, null);
            Iterator<T> it = this.punch.getModel().getValue().getSelectedRepairOrders().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((TimeClockRepairOrderModel) next).getId() != jLongValue);
            if (next != null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "TimeClockVinScanner: scannedId=" + jLongValue + " already selected", null, 2, null);
                return;
            }
            int i = this._model.getValue().getMultipleROAndTeamClockingEnabled() ? 15 : 1;
            if (this.punch.getModel().getValue().getSelectedRepairOrders().size() >= i) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "TimeClockVinScanner: selection cap reached (" + i + ")", null, 2, null);
                throw new MaxSelectedRepairOrdersReachedException(i);
            }
            Iterator<T> it2 = this._model.getValue().getRepairOrders().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((TimeClockRepairOrderModel) next2).getId() != jLongValue);
            TimeClockRepairOrderModel timeClockRepairOrderModel = (TimeClockRepairOrderModel) next2;
            if (timeClockRepairOrderModel == null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "TimeClockVinScanner: scannedId=" + jLongValue + " not found in candidates", null, 2, null);
                throw new Exception("Unable to locate this repair order at this time");
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "TimeClockVinScanner: scannedId=" + jLongValue + " mappedToRepairOrderId=" + timeClockRepairOrderModel.getId(), null, 2, null);
            ScannedROInfo roInfo = this._model.getValue().getRoInfo();
            int count = (roInfo != null ? roInfo.getCount() : 0) + 1;
            String repairOrderNumber = timeClockRepairOrderModel.getRepairOrderNumber();
            if (repairOrderNumber == null) {
                repairOrderNumber = "";
            }
            ScannedROInfo scannedROInfo = new ScannedROInfo(new RODetails("RO#: " + repairOrderNumber, timeClockRepairOrderModel.getVehicleDetails()), count);
            this.punch.updatePunchType(PunchTypeItem.copy$default(this.punch.getModel().getValue(), null, null, null, null, null, null, null, CollectionsKt.plus((Collection<? extends TimeClockRepairOrderModel>) this.punch.getModel().getValue().getSelectedRepairOrders(), TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModel, null, true, null, null, false, null, null, null, 253, null)), null, false, false, false, false, null, null, null, null, null, 262015, null));
            MutableStateFlow<TimeClockVinScannerModel> mutableStateFlow = this._model;
            mutableStateFlow.setValue(TimeClockVinScannerModel.copy$default(mutableStateFlow.getValue(), null, null, scannedROInfo, false, 11, null));
        }
    }
}
