package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: JumpstartPoiSelectViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010 \u001a\u00020\u001dH\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpstartPoiSelectViewModel;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "<init>", "(Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;)V", "getVehicle", "()Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "_selectedPoi", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "selectedPoiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedPoiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/PoiSelectionSource;", "selectionSource", "getSelectionSource", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/PoiSelectionSource;", "isCompleteButOffline", "", "()Z", "setCompleteButOffline", "(Z)V", "selectedPoi", "getSelectedPoi", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "onPoiSelected", "", "newPoi", "source", "reset", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpstartPoiSelectViewModel implements IJumpstartPoiSelectViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<PointOfImpact> _selectedPoi;
    private boolean isCompleteButOffline;
    private final StateFlow<PointOfImpact> selectedPoiStateFlow;
    private PoiSelectionSource selectionSource;
    private final ImmutableVehicle vehicle;

    /* JADX WARN: Multi-variable type inference failed */
    public JumpstartPoiSelectViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public JumpstartPoiSelectViewModel(ImmutableVehicle immutableVehicle) {
        this.vehicle = immutableVehicle;
        MutableStateFlow<PointOfImpact> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._selectedPoi = MutableStateFlow;
        this.selectedPoiStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ JumpstartPoiSelectViewModel(ImmutableVehicle immutableVehicle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : immutableVehicle);
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public StateFlow<PointOfImpact> getSelectedPoiStateFlow() {
        return this.selectedPoiStateFlow;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public PoiSelectionSource getSelectionSource() {
        return this.selectionSource;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    /* JADX INFO: renamed from: isCompleteButOffline, reason: from getter */
    public boolean getIsCompleteButOffline() {
        return this.isCompleteButOffline;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public void setCompleteButOffline(boolean z) {
        this.isCompleteButOffline = z;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public PointOfImpact getSelectedPoi() {
        return getSelectedPoiStateFlow().getValue();
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public void onPoiSelected(PointOfImpact newPoi, PoiSelectionSource source) {
        this.selectionSource = source;
        if (newPoi != getSelectedPoiStateFlow().getValue()) {
            this._selectedPoi.setValue(newPoi);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel
    public void reset() {
        setCompleteButOffline(false);
        onPoiSelected(null, null);
    }
}
