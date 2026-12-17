package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleDriveStatusBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10505id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10506id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10507id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10508id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10509id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10510id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10511layout(int i);

    WorkfileCardVehicleDriveStatusBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleDriveStatusBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleDriveStatusBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleDriveStatusBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleDriveStatusBindingModelBuilder mo10512spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleDriveStatusBindingModelBuilder viewModel(VehicleDriveStatusViewModel vehicleDriveStatusViewModel);
}
