package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.ui.componentModel.Keyable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: QuickNavEditItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bJ\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/app/ui/componentModel/Keyable;", "model", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingModel;", "<init>", "(Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingModel;)V", "getModel", "()Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingModel;", "isFavoriteState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isFavoriteStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "isFavoriteStateFlow$delegate", "Lkotlin/Lazy;", "updateIsFavoriteState", "", "newState", "key", "", "getKey", "()I", "component1", "copy", "equals", "other", "", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuickNavEditItemViewModel extends ViewModel implements Keyable {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> isFavoriteState;

    /* JADX INFO: renamed from: isFavoriteStateFlow$delegate, reason: from kotlin metadata */
    private final Lazy isFavoriteStateFlow;
    private final int key;
    private final QuickNavSettingModel model;

    public static /* synthetic */ QuickNavEditItemViewModel copy$default(QuickNavEditItemViewModel quickNavEditItemViewModel, QuickNavSettingModel quickNavSettingModel, int i, Object obj) {
        if ((i & 1) != 0) {
            quickNavSettingModel = quickNavEditItemViewModel.model;
        }
        return quickNavEditItemViewModel.copy(quickNavSettingModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuickNavSettingModel getModel() {
        return this.model;
    }

    public final QuickNavEditItemViewModel copy(QuickNavSettingModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new QuickNavEditItemViewModel(model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuickNavEditItemViewModel) && Intrinsics.areEqual(this.model, ((QuickNavEditItemViewModel) other).model);
    }

    public int hashCode() {
        return this.model.hashCode();
    }

    public String toString() {
        return "QuickNavEditItemViewModel(model=" + this.model + ")";
    }

    public QuickNavEditItemViewModel(QuickNavSettingModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.isFavoriteState = StateFlowKt.MutableStateFlow(Boolean.valueOf(model.isFavorite()));
        this.isFavoriteStateFlow = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlowKt.asStateFlow(this.f$0.isFavoriteState);
            }
        });
        this.key = model.getType().ordinal();
    }

    public final QuickNavSettingModel getModel() {
        return this.model;
    }

    public final StateFlow<Boolean> isFavoriteStateFlow() {
        return (StateFlow) this.isFavoriteStateFlow.getValue();
    }

    public final void updateIsFavoriteState(boolean newState) {
        this.isFavoriteState.setValue(Boolean.valueOf(newState));
        this.model.setFavorite(newState);
    }

    @Override // com.cccis.cccone.app.ui.componentModel.Keyable
    public int getKey() {
        return this.key;
    }
}
