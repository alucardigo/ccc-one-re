package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail;

import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ROPunchHistoryDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\r¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "id", "", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ROPunchHistoryDetailViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<ROPunchHistoryDetailModel> _model;
    private final String id;
    private final StateFlow<ROPunchHistoryDetailModel> model;

    public static /* synthetic */ void getId$annotations() {
    }

    public ROPunchHistoryDetailViewModel(ROPunchHistoryDetailModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<ROPunchHistoryDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.id = Uuid.INSTANCE.random().toString();
    }

    public final StateFlow<ROPunchHistoryDetailModel> getModel() {
        return this.model;
    }

    public final String getId() {
        return this.id;
    }
}
