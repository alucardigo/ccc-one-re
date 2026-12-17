package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.OnConditionRatingBarListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleConditionViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleConditionBindingModelBuilder {
    WorkfileCardVehicleConditionBindingModelBuilder delegate(OnConditionRatingBarListener onConditionRatingBarListener);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleConditionBindingModelBuilder mo10497id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleConditionBindingModelBuilder mo10498id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleConditionBindingModelBuilder mo10499id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleConditionBindingModelBuilder mo10500id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleConditionBindingModelBuilder mo10501id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleConditionBindingModelBuilder mo10502id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleConditionBindingModelBuilder mo10503layout(int i);

    WorkfileCardVehicleConditionBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleConditionBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleConditionBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleConditionBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleConditionBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleConditionBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleConditionBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleConditionBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleConditionBindingModelBuilder mo10504spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleConditionBindingModelBuilder viewModel(VehicleConditionViewModel vehicleConditionViewModel);
}
