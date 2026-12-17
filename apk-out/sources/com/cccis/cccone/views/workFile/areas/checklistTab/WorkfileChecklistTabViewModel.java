package com.cccis.cccone.views.workFile.areas.checklistTab;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopPhase;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.filter.ChecklistFilterType;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistSopPhaseItemsViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistTaskItemsViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.TasksListUpdated;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.ui.ViewModel;
import com.cccis.framework.ui.GroupNode;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: WorkfileChecklistTabViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0019J\b\u00100\u001a\u00020\u001dH\u0002J\u0016\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!0 H\u0002J\b\u00102\u001a\u00020\u001dH\u0002J\b\u00103\u001a\u00020\u001dH\u0016J\u0006\u00104\u001a\u00020\u001dJ\b\u00105\u001a\u00020\u001dH\u0002J\u0006\u00106\u001a\u00020\u001dJ\u0010\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:J\u0006\u0010;\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR:\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!0 2\u0014\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!0 @BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R&\u0010%\u001a\u001a\u0012\u0016\u0012\u0014\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!\u0012\u0002\b\u00030'0&X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010(\u001a \u0012\u001c\u0012\u001a\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030!\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010'0&8F¢\u0006\u0006\u001a\u0004\b)\u0010$R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/AlternateLanguageHandler;", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "eventBus", "Lcom/squareup/otto/Bus;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "alternateLanguageEnabled", "", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/squareup/otto/Bus;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;Z)V", "filterViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterModel;", "getFilterViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterModel;", "setFilterViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterModel;)V", "currentFilter", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "getCurrentFilter", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/filter/ChecklistFilterType;", "applyFilter", "", "filterType", "value", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "sopPhases", "getSopPhases", "()Ljava/util/List;", "_phasesData", "", "Lcom/cccis/framework/ui/GroupNode;", "phasesData", "getPhasesData", "tasksItemModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistTaskItemsViewModel;", "workfileId", "", "getWorkfileId", "()J", "initializePhaseData", "loadSopPhaseDataFromWorkfile", "refreshPhasesData", "enableNewLanguage", "refreshTasksList", "postTaskListUpdate", "reinitializePhaseDataFromWorkfile", "getSopItem", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "sopItemId", "", "getWorkFileVM", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileChecklistTabViewModel extends ViewModel<WorkFile> implements AlternateLanguageHandler {
    public static final int $stable = 8;
    private final List<GroupNode<ChecklistItemsViewModelBase<?, ?>, ?>> _phasesData;
    private final boolean alternateLanguageEnabled;
    private final AuthorizationService authorizationService;
    private final Bus eventBus;
    private ChecklistFilterModel filterViewModel;
    private List<? extends ChecklistItemsViewModelBase<?, ?>> sopPhases;
    private final ChecklistTaskItemsViewModel tasksItemModel;
    private final ITimeFormatProvider timeFormatProvider;
    private final ImmutableVehicle vehicle;
    private final WorkfileViewModel viewModel;
    private final long workfileId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistTabViewModel(WorkfileViewModel viewModel, ImmutableVehicle vehicle, AuthorizationService authorizationService, Bus eventBus, ITimeFormatProvider timeFormatProvider, boolean z) {
        super(viewModel.getWorkfile());
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        this.viewModel = viewModel;
        this.vehicle = vehicle;
        this.authorizationService = authorizationService;
        this.eventBus = eventBus;
        this.timeFormatProvider = timeFormatProvider;
        this.alternateLanguageEnabled = z;
        this.filterViewModel = new ChecklistFilterModel();
        this.sopPhases = CollectionsKt.emptyList();
        this._phasesData = new ArrayList();
        ChecklistTaskItemsViewModel checklistTaskItemsViewModel = new ChecklistTaskItemsViewModel(viewModel, eventBus, timeFormatProvider);
        this.tasksItemModel = checklistTaskItemsViewModel;
        this.workfileId = viewModel.getId();
        initializePhaseData();
        addDisposable(checklistTaskItemsViewModel);
    }

    public final ChecklistFilterModel getFilterViewModel() {
        return this.filterViewModel;
    }

    public final void setFilterViewModel(ChecklistFilterModel checklistFilterModel) {
        Intrinsics.checkNotNullParameter(checklistFilterModel, "<set-?>");
        this.filterViewModel = checklistFilterModel;
    }

    public final ChecklistFilterType getCurrentFilter() {
        return this.filterViewModel.get_selectedFilterViewModel().getFilterType();
    }

    public final void applyFilter(ChecklistFilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        this.filterViewModel.setSelectedFilter(filterType);
        refreshPhasesData();
    }

    public final List<ChecklistItemsViewModelBase<?, ?>> getSopPhases() {
        return this.sopPhases;
    }

    public final List<GroupNode<ChecklistItemsViewModelBase<?, ?>, ViewModel<?>>> getPhasesData() {
        List<GroupNode<ChecklistItemsViewModelBase<?, ?>, ?>> list = this._phasesData;
        refreshPhasesData();
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.cccis.framework.ui.GroupNode<com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase<*, *>, com.cccis.framework.core.common.ui.ViewModel<*>>>");
        return TypeIntrinsics.asMutableList(list);
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    private final void initializePhaseData() {
        List<ChecklistItemsViewModelBase<?, ?>> listLoadSopPhaseDataFromWorkfile = loadSopPhaseDataFromWorkfile();
        this.sopPhases = listLoadSopPhaseDataFromWorkfile;
        Iterator<T> it = listLoadSopPhaseDataFromWorkfile.iterator();
        while (it.hasNext()) {
            ((ChecklistItemsViewModelBase) it.next()).applyFilter(this.filterViewModel.get_selectedFilterViewModel().getFilterType());
        }
        refreshPhasesData();
    }

    private final List<ChecklistItemsViewModelBase<?, ?>> loadSopPhaseDataFromWorkfile() {
        List<WorkFileSopPhase> sopPhases = this.viewModel.getWorkfile().sopPhases;
        Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
        List<WorkFileSopPhase> list = sopPhases;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WorkFileSopPhase workFileSopPhase : list) {
            Intrinsics.checkNotNull(workFileSopPhase);
            arrayList.add(new ChecklistSopPhaseItemsViewModel(workFileSopPhase, this.vehicle, this.authorizationService, this.timeFormatProvider, this.alternateLanguageEnabled));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((ChecklistSopPhaseItemsViewModel) obj).getItems().isEmpty()) {
                arrayList2.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewModel$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return Intrinsics.compare(((ChecklistSopPhaseItemsViewModel) obj2).getSequence(), ((ChecklistSopPhaseItemsViewModel) obj3).getSequence());
            }
        });
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(this.tasksItemModel);
        arrayList3.addAll(listSortedWith);
        return arrayList3;
    }

    private final void refreshPhasesData() {
        this._phasesData.clear();
        for (ChecklistItemsViewModelBase<?, ?> checklistItemsViewModelBase : this.sopPhases) {
            if (!checklistItemsViewModelBase.isViewEmpty()) {
                this._phasesData.add(new GroupNode<>(checklistItemsViewModelBase, checklistItemsViewModelBase.getFilteredItems()));
            }
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.AlternateLanguageHandler
    public void enableNewLanguage() {
        Iterator<T> it = this.sopPhases.iterator();
        while (it.hasNext()) {
            ChecklistItemsViewModelBase checklistItemsViewModelBase = (ChecklistItemsViewModelBase) it.next();
            if (checklistItemsViewModelBase instanceof ChecklistSopPhaseItemsViewModel) {
                ((ChecklistSopPhaseItemsViewModel) checklistItemsViewModelBase).enableNewLanguage();
            }
        }
    }

    public final void refreshTasksList() {
        this.tasksItemModel.refreshTasksList();
        postTaskListUpdate();
    }

    private final void postTaskListUpdate() {
        this.tasksItemModel.applyFilter(this.filterViewModel.get_selectedFilterViewModel().getFilterType());
        refreshPhasesData();
        this.eventBus.post(new TasksListUpdated());
    }

    public final void reinitializePhaseDataFromWorkfile() {
        initializePhaseData();
    }

    public final ChecklistSopItemModel getSopItem(int sopItemId) {
        ChecklistSopItemModel checklistSopItemModel;
        List<? extends ChecklistItemsViewModelBase<?, ?>> list = this.sopPhases;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ChecklistSopPhaseItemsViewModel) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            checklistSopItemModel = null;
            Object obj2 = null;
            if (!it.hasNext()) {
                break;
            }
            for (Object obj3 : ((ChecklistSopPhaseItemsViewModel) it.next()).getItems()) {
                if (((ChecklistSopItemModel) obj3).getSopItem().sopItemID == sopItemId) {
                    obj2 = obj3;
                    break;
                }
            }
            checklistSopItemModel = (ChecklistSopItemModel) obj2;
        } while (checklistSopItemModel == null);
        return checklistSopItemModel;
    }

    /* JADX INFO: renamed from: getWorkFileVM, reason: from getter */
    public final WorkfileViewModel getViewModel() {
        return this.viewModel;
    }
}
