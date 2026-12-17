package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TimeClockSelectLaborTypeViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001e\u001a\u00020\u0018J\f\u0010\u001f\u001a\u00020\u0003*\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeModel;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeModel;Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;)V", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "laborTypeItemViewModels", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeItemViewModel;", "getLaborTypeItemViewModels", "()Ljava/util/List;", "updateLaborAccountSelection", "", "repairOrderModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "updatedROSelected", "item", "updateSelectedRepairOrdersFromPunch", "updatePunch", "withSelectionSummary", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectLaborTypeViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockSelectLaborTypeModel> _model;
    private final IAttachmentService attachmentService;
    private final List<TimeClockSelectLaborTypeItemViewModel> laborTypeItemViewModels;
    private final StateFlow<TimeClockSelectLaborTypeModel> model;
    private final TimeClockPunch punch;

    public TimeClockSelectLaborTypeViewModel(TimeClockSelectLaborTypeModel initialState, IAttachmentService attachmentService, TimeClockPunch punch) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(punch, "punch");
        this.attachmentService = attachmentService;
        this.punch = punch;
        MutableStateFlow<TimeClockSelectLaborTypeModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        List<TimeClockRepairOrderModel> repairOrders = initialState.getRepairOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders, 10));
        Iterator<T> it = repairOrders.iterator();
        while (it.hasNext()) {
            arrayList.add(new TimeClockSelectLaborTypeItemViewModel((TimeClockRepairOrderModel) it.next(), this.attachmentService));
        }
        this.laborTypeItemViewModels = arrayList;
    }

    public final IAttachmentService getAttachmentService() {
        return this.attachmentService;
    }

    public final StateFlow<TimeClockSelectLaborTypeModel> getModel() {
        return this.model;
    }

    public final List<TimeClockSelectLaborTypeItemViewModel> getLaborTypeItemViewModels() {
        return this.laborTypeItemViewModels;
    }

    public final void updateLaborAccountSelection(TimeClockRepairOrderModel repairOrderModel) {
        int i;
        Intrinsics.checkNotNullParameter(repairOrderModel, "repairOrderModel");
        PickerItem<TimecardLaborAccount> selectedItem = repairOrderModel.getLaborTypeDropDownModel().getSelectedItem();
        ArrayList arrayList = new ArrayList();
        for (TimeClockSelectLaborTypeItemViewModel timeClockSelectLaborTypeItemViewModel : this.laborTypeItemViewModels) {
            if (this._model.getValue().isNew() && timeClockSelectLaborTypeItemViewModel.getId() != repairOrderModel.getId() && timeClockSelectLaborTypeItemViewModel.containsLaborAccountAsPickerItem(selectedItem)) {
                timeClockSelectLaborTypeItemViewModel.updateSelectedLaborAccount(selectedItem);
            }
            arrayList.add(timeClockSelectLaborTypeItemViewModel.getModel().getValue());
        }
        ArrayList<TimeClockRepairOrderModel> arrayList2 = arrayList;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (TimeClockRepairOrderModel timeClockRepairOrderModel : arrayList2) {
                if ((timeClockRepairOrderModel.isSelected() && timeClockRepairOrderModel.getSelectedLaborAccount() != null) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        boolean z = i > 0;
        MutableStateFlow<TimeClockSelectLaborTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TimeClockSelectLaborTypeModel.copy$default(mutableStateFlow.getValue(), arrayList, null, null, z, null, z, false, 22, null));
    }

    public final void updatedROSelected(TimeClockRepairOrderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<TimeClockRepairOrderModel> repairOrders = this._model.getValue().getRepairOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders, 10));
        for (TimeClockRepairOrderModel timeClockRepairOrderModelCopy$default : repairOrders) {
            if (timeClockRepairOrderModelCopy$default.getId() == item.getId()) {
                timeClockRepairOrderModelCopy$default = TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModelCopy$default, null, item.isSelected(), null, null, false, null, null, null, 253, null);
            }
            arrayList.add(timeClockRepairOrderModelCopy$default);
        }
        MutableStateFlow<TimeClockSelectLaborTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(withSelectionSummary(TimeClockSelectLaborTypeModel.copy$default(mutableStateFlow.getValue(), arrayList, null, null, false, null, false, false, 126, null)));
    }

    public final void updateSelectedRepairOrdersFromPunch() {
        TimeClockRepairOrderModel timeClockRepairOrderModelCopy$default;
        List<TimeClockRepairOrderModel> selectedRepairOrders = this.punch.getModel().getValue().getSelectedRepairOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedRepairOrders, 10));
        Iterator<T> it = selectedRepairOrders.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((TimeClockRepairOrderModel) it.next()).getId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<TimeClockRepairOrderModel> repairOrders = this._model.getValue().getRepairOrders();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders, 10));
        for (TimeClockRepairOrderModel timeClockRepairOrderModel : repairOrders) {
            if (set.contains(Long.valueOf(timeClockRepairOrderModel.getId()))) {
                timeClockRepairOrderModelCopy$default = TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModel, null, true, null, null, false, null, null, null, 253, null);
            } else {
                timeClockRepairOrderModelCopy$default = TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModel, null, false, null, null, false, null, null, null, 253, null);
            }
            arrayList2.add(timeClockRepairOrderModelCopy$default);
        }
        MutableStateFlow<TimeClockSelectLaborTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(withSelectionSummary(TimeClockSelectLaborTypeModel.copy$default(mutableStateFlow.getValue(), arrayList2, null, null, false, null, false, false, 126, null)));
    }

    public final void updatePunch() {
        List<TimeClockRepairOrderModel> repairOrders = this._model.getValue().getRepairOrders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : repairOrders) {
            if (((TimeClockRepairOrderModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        this.punch.updatePunchType(PunchTypeItem.copy$default(this.punch.getModel().getValue(), null, null, null, null, null, null, null, arrayList, null, false, false, false, false, null, null, null, null, null, 262015, null));
    }

    private final TimeClockSelectLaborTypeModel withSelectionSummary(TimeClockSelectLaborTypeModel timeClockSelectLaborTypeModel) {
        int i;
        List<TimeClockRepairOrderModel> repairOrders = timeClockSelectLaborTypeModel.getRepairOrders();
        if ((repairOrders instanceof Collection) && repairOrders.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (TimeClockRepairOrderModel timeClockRepairOrderModel : repairOrders) {
                if ((timeClockRepairOrderModel.isSelected() && timeClockRepairOrderModel.getSelectedLaborAccount() != null) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        boolean z = i > 0;
        return TimeClockSelectLaborTypeModel.copy$default(timeClockSelectLaborTypeModel, null, null, null, z, null, z, false, 87, null);
    }
}
