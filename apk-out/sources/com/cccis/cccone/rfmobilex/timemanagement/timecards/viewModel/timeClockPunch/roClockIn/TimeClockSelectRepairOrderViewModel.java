package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchEngine;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u001bJ\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ\u0006\u0010%\u001a\u00020\u001bJ\u0006\u0010&\u001a\u00020\u001bJ\f\u0010'\u001a\u00020\u0003*\u00020\u0003H\u0002J\f\u0010(\u001a\u00020\u0003*\u00020\u0003H\u0002J\f\u0010)\u001a\u00020\u0003*\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016¨\u0006*"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderModel;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderModel;Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;)V", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "repairOrderViewModelList", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderViewModel;", "getRepairOrderViewModelList", "()Ljava/util/List;", "selectedRepairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "getSelectedRepairOrders", "updatedROSelected", "", "item", "isSelected", "", "updateSearchTerm", "value", "", "onFilterAssignedToMe", "onFilterResumeLastROs", "onRemoveFilter", "updateSelectedRepairOrdersFromPunch", "updatePunch", "reapplyActiveConstraints", "withSelectionSummary", "withAvailableFilters", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectRepairOrderViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockSelectRepairOrderModel> _model;
    private final IAttachmentService attachmentService;
    private final StateFlow<TimeClockSelectRepairOrderModel> model;
    private final TimeClockPunch punch;
    private final List<TimeClockRepairOrderViewModel> repairOrderViewModelList;

    public TimeClockSelectRepairOrderViewModel(TimeClockSelectRepairOrderModel initialState, IAttachmentService attachmentService, TimeClockPunch punch) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(punch, "punch");
        this.attachmentService = attachmentService;
        this.punch = punch;
        MutableStateFlow<TimeClockSelectRepairOrderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        List<TimeClockRepairOrderModel> repairOrders = initialState.getRepairOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders, 10));
        Iterator<T> it = repairOrders.iterator();
        while (it.hasNext()) {
            arrayList.add(new TimeClockRepairOrderViewModel((TimeClockRepairOrderModel) it.next(), this.attachmentService));
        }
        this.repairOrderViewModelList = arrayList;
    }

    public final IAttachmentService getAttachmentService() {
        return this.attachmentService;
    }

    public final StateFlow<TimeClockSelectRepairOrderModel> getModel() {
        return this.model;
    }

    public final List<TimeClockRepairOrderViewModel> getRepairOrderViewModelList() {
        return this.repairOrderViewModelList;
    }

    public final List<TimeClockRepairOrderModel> getSelectedRepairOrders() {
        List<TimeClockRepairOrderModel> repairOrders = this._model.getValue().getRepairOrders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : repairOrders) {
            if (((TimeClockRepairOrderModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void updatedROSelected(TimeClockRepairOrderModel item, boolean isSelected) throws MaxSelectedRepairOrdersReachedException {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<T> it = this._model.getValue().getRepairOrders().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((TimeClockRepairOrderModel) next).getId() != item.getId());
        TimeClockRepairOrderModel timeClockRepairOrderModel = (TimeClockRepairOrderModel) next;
        if (timeClockRepairOrderModel == null) {
            return;
        }
        List<TimeClockRepairOrderModel> repairOrders = this._model.getValue().getRepairOrders();
        int i = 0;
        if (!(repairOrders instanceof Collection) || !repairOrders.isEmpty()) {
            Iterator<T> it2 = repairOrders.iterator();
            while (it2.hasNext()) {
                if (((TimeClockRepairOrderModel) it2.next()).isSelected() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = this.model.getValue().getMultipleRoAndTeamClockingEnabled() ? 15 : 1;
        if (!timeClockRepairOrderModel.isSelected() && isSelected && i >= i2) {
            throw new MaxSelectedRepairOrdersReachedException(i2);
        }
        List<TimeClockRepairOrderModel> repairOrders2 = this._model.getValue().getRepairOrders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders2, 10));
        for (TimeClockRepairOrderModel timeClockRepairOrderModelCopy$default : repairOrders2) {
            if (timeClockRepairOrderModelCopy$default.getId() == item.getId()) {
                timeClockRepairOrderModelCopy$default = TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModelCopy$default, null, isSelected, null, null, false, null, null, null, 253, null);
            }
            arrayList.add(timeClockRepairOrderModelCopy$default);
        }
        MutableStateFlow<TimeClockSelectRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(withAvailableFilters(withSelectionSummary(TimeClockSelectRepairOrderModel.copy$default(mutableStateFlow.getValue(), arrayList, null, false, false, null, null, false, null, null, null, null, 2046, null))));
    }

    public final void updateSearchTerm(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutableStateFlow<TimeClockSelectRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(withAvailableFilters(reapplyActiveConstraints(TimeClockSelectRepairOrderModel.copy$default(mutableStateFlow.getValue(), null, null, false, false, value, null, false, null, null, null, null, 2031, null))));
    }

    public final void onFilterAssignedToMe() {
        TimeClockSelectRepairOrderModel value = this._model.getValue();
        this._model.setValue(withAvailableFilters(reapplyActiveConstraints(TimeClockSelectRepairOrderModel.copy$default(value, null, null, false, false, null, null, false, null, value.getActiveFilter() instanceof AssignedToMeFilterModel ? null : new AssignedToMeFilterModel(), null, null, 1791, null))));
    }

    public final void onFilterResumeLastROs() {
        Object next;
        TimeClockSelectRepairOrderModel value = this._model.getValue();
        TimeClockSelectRepairOrderModel timeClockSelectRepairOrderModelWithAvailableFilters = withAvailableFilters(reapplyActiveConstraints(TimeClockSelectRepairOrderModel.copy$default(value, null, null, false, false, null, null, false, null, value.getActiveFilter() instanceof ResumeLastROsFilterModel ? null : new ResumeLastROsFilterModel(), null, null, 1791, null)));
        this._model.setValue(timeClockSelectRepairOrderModelWithAvailableFilters);
        for (TimeClockRepairOrderViewModel timeClockRepairOrderViewModel : this.repairOrderViewModelList) {
            Iterator<T> it = timeClockSelectRepairOrderModelWithAvailableFilters.getRepairOrders().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((TimeClockRepairOrderModel) next).getId() != timeClockRepairOrderViewModel.getId());
            TimeClockRepairOrderModel timeClockRepairOrderModel = (TimeClockRepairOrderModel) next;
            if (timeClockRepairOrderModel != null) {
                timeClockRepairOrderViewModel.update(timeClockRepairOrderModel);
            }
        }
    }

    public final void onRemoveFilter() {
        MutableStateFlow<TimeClockSelectRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(withAvailableFilters(reapplyActiveConstraints(TimeClockSelectRepairOrderModel.copy$default(mutableStateFlow.getValue(), null, null, false, false, null, null, false, null, null, null, null, 1791, null))));
    }

    public final void updateSelectedRepairOrdersFromPunch() {
        Object next;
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
        Iterator<T> it2 = repairOrders.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(((TimeClockRepairOrderModel) it2.next()).getId()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (set.contains(Long.valueOf(((Number) obj).longValue()))) {
                arrayList3.add(obj);
            }
        }
        Set set2 = CollectionsKt.toSet(CollectionsKt.take(arrayList3, 15));
        List<TimeClockRepairOrderModel> repairOrders2 = this._model.getValue().getRepairOrders();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders2, 10));
        for (TimeClockRepairOrderModel timeClockRepairOrderModel : repairOrders2) {
            if (set2.contains(Long.valueOf(timeClockRepairOrderModel.getId()))) {
                timeClockRepairOrderModelCopy$default = TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModel, null, true, null, null, false, null, null, null, 253, null);
            } else {
                timeClockRepairOrderModelCopy$default = TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModel, null, false, null, null, false, null, null, null, 253, null);
            }
            arrayList4.add(timeClockRepairOrderModelCopy$default);
        }
        ArrayList arrayList5 = arrayList4;
        MutableStateFlow<TimeClockSelectRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(withSelectionSummary(TimeClockSelectRepairOrderModel.copy$default(mutableStateFlow.getValue(), arrayList5, null, false, false, null, null, false, null, null, null, null, 2046, null)));
        for (TimeClockRepairOrderViewModel timeClockRepairOrderViewModel : this.repairOrderViewModelList) {
            Iterator it3 = arrayList5.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (((TimeClockRepairOrderModel) next).getId() != timeClockRepairOrderViewModel.getId());
            TimeClockRepairOrderModel timeClockRepairOrderModel2 = (TimeClockRepairOrderModel) next;
            if (timeClockRepairOrderModel2 != null) {
                timeClockRepairOrderViewModel.update(timeClockRepairOrderModel2);
            }
        }
    }

    public final void updatePunch() {
        List<TimeClockRepairOrderModel> repairOrders = this._model.getValue().getRepairOrders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : repairOrders) {
            if (((TimeClockRepairOrderModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        this.punch.updatePunchType(PunchTypeItem.copy$default(this.punch.getModel().getValue(), null, null, null, null, null, null, null, CollectionsKt.take(arrayList, 15), null, false, false, false, false, null, null, null, null, null, 262015, null));
    }

    private final TimeClockSelectRepairOrderModel reapplyActiveConstraints(TimeClockSelectRepairOrderModel timeClockSelectRepairOrderModel) throws IOException {
        ArrayList repairOrders = timeClockSelectRepairOrderModel.getRepairOrders();
        if (!StringsKt.isBlank(timeClockSelectRepairOrderModel.getSearchTerm())) {
            List<TimeClockRepairOrderModel> list = repairOrders;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TimeClockRepairOrderModel) it.next()).getSearchItem());
            }
            List<WorkfileSearchItemModel> listSearch = WorkfileSearchEngine.INSTANCE.search(arrayList, timeClockSelectRepairOrderModel.getSearchTerm());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSearch, 10));
            Iterator<T> it2 = listSearch.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((WorkfileSearchItemModel) it2.next()).getId()));
            }
            Set set = CollectionsKt.toSet(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (set.contains(Long.valueOf(((TimeClockRepairOrderModel) obj).getId()))) {
                    arrayList3.add(obj);
                }
            }
            repairOrders = arrayList3;
        }
        RepairOrderFilterModel activeFilter = timeClockSelectRepairOrderModel.getActiveFilter();
        ArrayList arrayList4 = null;
        if (activeFilter instanceof ResumeLastROsFilterModel) {
            Set set2 = CollectionsKt.toSet(timeClockSelectRepairOrderModel.getLastPunchRepairOrderIds());
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : repairOrders) {
                if (set2.contains(Long.valueOf(((TimeClockRepairOrderModel) obj2).getId()))) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                arrayList7.add(Long.valueOf(((TimeClockRepairOrderModel) it3.next()).getId()));
            }
            Set set3 = CollectionsKt.toSet(CollectionsKt.take(arrayList7, 15));
            List<TimeClockRepairOrderModel> repairOrders2 = timeClockSelectRepairOrderModel.getRepairOrders();
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(repairOrders2, 10));
            for (TimeClockRepairOrderModel timeClockRepairOrderModel : repairOrders2) {
                arrayList8.add(TimeClockRepairOrderModel.copy$default(timeClockRepairOrderModel, null, set3.contains(Long.valueOf(timeClockRepairOrderModel.getId())), null, null, false, null, null, null, 253, null));
            }
            ArrayList arrayList9 = arrayList8;
            if (!arrayList9.isEmpty()) {
                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                Iterator it4 = arrayList6.iterator();
                while (it4.hasNext()) {
                    arrayList10.add(Long.valueOf(((TimeClockRepairOrderModel) it4.next()).getId()));
                }
                arrayList4 = arrayList10;
            }
            return withSelectionSummary(TimeClockSelectRepairOrderModel.copy$default(timeClockSelectRepairOrderModel, arrayList9, null, false, false, null, null, false, arrayList4, null, null, null, 1918, null));
        }
        if (!(activeFilter instanceof AssignedToMeFilterModel)) {
            if (activeFilter instanceof LaborTypeFilterModel) {
                TimecardLaborType laborType = ((LaborTypeFilterModel) timeClockSelectRepairOrderModel.getActiveFilter()).getLaborType();
                ArrayList arrayList11 = new ArrayList();
                for (Object obj3 : repairOrders) {
                    List<TimecardLaborAccount> laborAccounts = ((TimeClockRepairOrderModel) obj3).getLaborAccounts();
                    if (!(laborAccounts instanceof Collection) || !laborAccounts.isEmpty()) {
                        Iterator<T> it5 = laborAccounts.iterator();
                        while (it5.hasNext()) {
                            if (((TimecardLaborAccount) it5.next()).getLaborType() == laborType) {
                                arrayList11.add(obj3);
                                break;
                            }
                        }
                    }
                }
                repairOrders = arrayList11;
            }
        } else {
            ArrayList arrayList12 = new ArrayList();
            for (Object obj4 : repairOrders) {
                if (((TimeClockRepairOrderModel) obj4).isAssignedToCurrentUser()) {
                    arrayList12.add(obj4);
                }
            }
            repairOrders = arrayList12;
        }
        if (!StringsKt.isBlank(timeClockSelectRepairOrderModel.getSearchTerm()) || timeClockSelectRepairOrderModel.getActiveFilter() != null) {
            List<TimeClockRepairOrderModel> list2 = repairOrders;
            ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it6 = list2.iterator();
            while (it6.hasNext()) {
                arrayList13.add(Long.valueOf(((TimeClockRepairOrderModel) it6.next()).getId()));
            }
            arrayList4 = arrayList13;
        }
        return TimeClockSelectRepairOrderModel.copy$default(timeClockSelectRepairOrderModel, null, null, false, false, null, null, false, arrayList4, null, null, null, 1919, null);
    }

    private final TimeClockSelectRepairOrderModel withSelectionSummary(TimeClockSelectRepairOrderModel timeClockSelectRepairOrderModel) {
        int i;
        String str;
        List<TimeClockRepairOrderModel> repairOrders = timeClockSelectRepairOrderModel.getRepairOrders();
        if ((repairOrders instanceof Collection) && repairOrders.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = repairOrders.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((TimeClockRepairOrderModel) it.next()).isSelected() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i > 1) {
            str = "CLOCK INTO " + i + " ROS";
        } else {
            str = "CLOCK INTO RO";
        }
        return TimeClockSelectRepairOrderModel.copy$default(timeClockSelectRepairOrderModel, null, null, false, false, null, str, i > 0, null, null, null, null, 1951, null);
    }

    private final TimeClockSelectRepairOrderModel withAvailableFilters(TimeClockSelectRepairOrderModel timeClockSelectRepairOrderModel) {
        List listMutableListOf = CollectionsKt.mutableListOf(new AssignedToMeFilterModel());
        if (!timeClockSelectRepairOrderModel.getLastPunchRepairOrderIds().isEmpty()) {
            listMutableListOf.add(new ResumeLastROsFilterModel());
        }
        return TimeClockSelectRepairOrderModel.copy$default(timeClockSelectRepairOrderModel, null, null, false, false, null, null, false, null, null, null, listMutableListOf, 1023, null);
    }
}
