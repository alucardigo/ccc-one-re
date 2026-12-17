package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.views.workFile.areas.vehicle.controls.OnPoiSelectedListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehiclePointOfImpactViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactListener;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/OnPoiSelectedListener;", "showPrimaryPoiBottomSheet", "", "vm", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactViewModel;", "onPrimaryPoiItemClicked", "position", "", "showSecondaryPoiBottomSheet", "onSecondaryPoiItemClicked", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehiclePointOfImpactListener extends OnPoiSelectedListener {
    void onPrimaryPoiItemClicked(int position, VehiclePointOfImpactViewModel vm);

    void onSecondaryPoiItemClicked(int position, VehiclePointOfImpactViewModel vm);

    void showPrimaryPoiBottomSheet(VehiclePointOfImpactViewModel vm);

    void showSecondaryPoiBottomSheet(VehiclePointOfImpactViewModel vm);
}
