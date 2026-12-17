package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents;

import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FusionAIAgentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIAgentViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<FusionAIAgentModel> _model;
    private final StateFlow<FusionAIAgentModel> model;

    public FusionAIAgentViewModel(FusionAIAgentModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<FusionAIAgentModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<FusionAIAgentModel> getModel() {
        return this.model;
    }
}
