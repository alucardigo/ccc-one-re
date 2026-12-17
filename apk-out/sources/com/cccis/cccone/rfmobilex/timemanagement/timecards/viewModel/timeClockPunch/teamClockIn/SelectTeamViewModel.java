package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SelectTeamViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamModel;", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamModel;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "id", "", "getId", "()Ljava/lang/String;", "updateSelectedTeam", "", "team", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;", "updatePunch", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectTeamViewModel extends CCCSharedViewModelBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MutableStateFlow<SelectTeamModel> _model;
    private final String id;
    private final StateFlow<SelectTeamModel> model;
    private final TimeClockPunch punch;

    public SelectTeamViewModel(SelectTeamModel initialState, TimeClockPunch punch) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(punch, "punch");
        this.punch = punch;
        MutableStateFlow<SelectTeamModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.id = initialState.getId();
    }

    public final StateFlow<SelectTeamModel> getModel() {
        return this.model;
    }

    public final String getId() {
        return this.id;
    }

    public final void updateSelectedTeam(SelectTeamItemModel team) {
        Object next;
        Intrinsics.checkNotNullParameter(team, "team");
        List<SelectTeamItemModel> teams = this._model.getValue().getTeams();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(teams, 10));
        for (SelectTeamItemModel selectTeamItemModel : teams) {
            arrayList.add(SelectTeamItemModel.copy$default(selectTeamItemModel, 0, null, selectTeamItemModel.getId() == team.getId(), 3, null));
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SelectTeamItemModel) next).isSelected());
        SelectTeamItemModel selectTeamItemModel2 = (SelectTeamItemModel) next;
        MutableStateFlow<SelectTeamModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SelectTeamModel.copy$default(mutableStateFlow.getValue(), arrayList2, selectTeamItemModel2, null, selectTeamItemModel2 != null, false, 20, null));
    }

    public final void updatePunch() {
        SelectTeamItemModel selectedTeam = this.model.getValue().getSelectedTeam();
        if (selectedTeam != null) {
            this.punch.updatePunchType(PunchTypeItem.copy$default(this.punch.getModel().getValue(), null, null, null, null, null, null, null, null, new EligibleTeam(selectedTeam.getId(), selectedTeam.getName()), false, false, false, false, null, null, null, null, null, 261887, null));
        }
    }

    /* JADX INFO: compiled from: SelectTeamViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamViewModel$Companion;", "", "<init>", "()V", "buildButtonTitle", "", "repairOrderCount", "", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String buildButtonTitle(int repairOrderCount) {
            if (repairOrderCount > 1) {
                return "CLOCK INTO " + repairOrderCount + " ROS & TEAM";
            }
            return "CLOCK INTO RO & TEAM";
        }
    }
}
