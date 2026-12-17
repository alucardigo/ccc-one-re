package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehiclePointOfImpactBindingModelBuilder {
    WorkfileCardVehiclePointOfImpactBindingModelBuilder delegate(VehiclePointOfImpactListener vehiclePointOfImpactListener);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10545id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10546id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10547id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10548id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10549id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10550id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10551layout(int i);

    WorkfileCardVehiclePointOfImpactBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehiclePointOfImpactBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehiclePointOfImpactBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehiclePointOfImpactBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehiclePointOfImpactBindingModelBuilder mo10552spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehiclePointOfImpactBindingModelBuilder viewModel(VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel);
}
