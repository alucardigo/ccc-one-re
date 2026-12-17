package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TimeClockSelectLaborTypeItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001aJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005J\u0016\u0010!\u001a\u00020\"2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeItemViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;)V", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "laborTypeField", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "getLaborTypeField", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "id", "", "getId", "()J", "updateSelectedLaborAccount", "", "pickerItem", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "toggleSelection", "getRepairOrderViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderViewModel;", "attachmentServiceInstance", "containsLaborAccountAsPickerItem", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectLaborTypeItemViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockRepairOrderModel> _model;
    private final IAttachmentService attachmentService;
    private final DropDownFormFieldPropertyViewModel<TimecardLaborAccount> laborTypeField;
    private final StateFlow<TimeClockRepairOrderModel> model;

    public TimeClockSelectLaborTypeItemViewModel(TimeClockRepairOrderModel initialState, IAttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        this.attachmentService = attachmentService;
        MutableStateFlow<TimeClockRepairOrderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.laborTypeField = new DropDownFormFieldPropertyViewModel<>(initialState.getLaborTypeDropDownModel(), null, 2, null);
    }

    public final IAttachmentService getAttachmentService() {
        return this.attachmentService;
    }

    public final StateFlow<TimeClockRepairOrderModel> getModel() {
        return this.model;
    }

    public final DropDownFormFieldPropertyViewModel<TimecardLaborAccount> getLaborTypeField() {
        return this.laborTypeField;
    }

    public final long getId() {
        return this._model.getValue().getId();
    }

    public final void updateSelectedLaborAccount(PickerItem<TimecardLaborAccount> pickerItem) {
        MutableStateFlow<TimeClockRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TimeClockRepairOrderModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, false, null, pickerItem != null ? pickerItem.getValue() : null, DropDownFieldProperty.copy$default(this._model.getValue().getLaborTypeDropDownModel(), null, null, pickerItem, null, null, false, false, false, false, false, null, 2043, null), 63, null));
        this.laborTypeField.onValueChanged(pickerItem);
    }

    public final void toggleSelection() {
        MutableStateFlow<TimeClockRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TimeClockRepairOrderModel.copy$default(mutableStateFlow.getValue(), null, !this._model.getValue().isSelected(), null, null, false, null, null, null, 253, null));
    }

    public final TimeClockRepairOrderViewModel getRepairOrderViewModel(IAttachmentService attachmentServiceInstance) {
        Intrinsics.checkNotNullParameter(attachmentServiceInstance, "attachmentServiceInstance");
        return new TimeClockRepairOrderViewModel(this._model.getValue(), attachmentServiceInstance);
    }

    public final boolean containsLaborAccountAsPickerItem(PickerItem<TimecardLaborAccount> pickerItem) {
        if (pickerItem != null) {
            List<TimecardLaborAccount> laborAccounts = this._model.getValue().getLaborAccounts();
            if ((laborAccounts instanceof Collection) && laborAccounts.isEmpty()) {
                return false;
            }
            Iterator<T> it = laborAccounts.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TimecardLaborAccount) it.next()).getName(), pickerItem.getDisplay())) {
                    return true;
                }
            }
        }
        return false;
    }
}
