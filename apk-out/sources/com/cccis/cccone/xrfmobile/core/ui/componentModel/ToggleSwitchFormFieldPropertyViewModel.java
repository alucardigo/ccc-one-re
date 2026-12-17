package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ToggleSwitchFormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldPropertyViewModel;", "", "initialState", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onValueChanged", "", "isOn", "", "reset", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToggleSwitchFormFieldPropertyViewModel {
    private final MutableStateFlow<ToggleSwitchFormFieldProperty> _model;
    private final ToggleSwitchFormFieldProperty initialState;
    private final StateFlow<ToggleSwitchFormFieldProperty> model;

    public ToggleSwitchFormFieldPropertyViewModel(ToggleSwitchFormFieldProperty initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.initialState = initialState;
        MutableStateFlow<ToggleSwitchFormFieldProperty> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<ToggleSwitchFormFieldProperty> getModel() {
        return this.model;
    }

    public final void onValueChanged(boolean isOn) {
        this._model.setValue(ToggleSwitchFormFieldProperty.copy$default(this.model.getValue(), null, null, isOn, false, false, false, 59, null));
    }

    public final void reset() {
        this._model.setValue(this.initialState);
    }
}
