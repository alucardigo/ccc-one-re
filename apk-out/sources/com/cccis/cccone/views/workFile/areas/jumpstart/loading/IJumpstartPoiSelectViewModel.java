package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: JumpstartPoiSelectViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H&J\b\u0010\u001b\u001a\u00020\u0018H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;", "", "isCompleteButOffline", "", "()Z", "setCompleteButOffline", "(Z)V", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "getVehicle", "()Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "selectedPoi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getSelectedPoi", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "selectionSource", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/PoiSelectionSource;", "getSelectionSource", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/PoiSelectionSource;", "selectedPoiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedPoiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "onPoiSelected", "", "newPoi", "source", "reset", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IJumpstartPoiSelectViewModel {
    PointOfImpact getSelectedPoi();

    StateFlow<PointOfImpact> getSelectedPoiStateFlow();

    PoiSelectionSource getSelectionSource();

    ImmutableVehicle getVehicle();

    boolean isCompleteButOffline();

    void onPoiSelected(PointOfImpact newPoi, PoiSelectionSource source);

    void reset();

    void setCompleteButOffline(boolean z);
}
