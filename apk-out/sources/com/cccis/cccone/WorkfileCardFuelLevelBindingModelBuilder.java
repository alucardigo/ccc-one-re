package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.OnFuelBarChangeListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleFuelLevelViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardFuelLevelBindingModelBuilder {
    WorkfileCardFuelLevelBindingModelBuilder delegate(OnFuelBarChangeListener onFuelBarChangeListener);

    /* JADX INFO: renamed from: id */
    WorkfileCardFuelLevelBindingModelBuilder mo10369id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardFuelLevelBindingModelBuilder mo10370id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardFuelLevelBindingModelBuilder mo10371id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardFuelLevelBindingModelBuilder mo10372id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardFuelLevelBindingModelBuilder mo10373id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardFuelLevelBindingModelBuilder mo10374id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardFuelLevelBindingModelBuilder mo10375layout(int i);

    WorkfileCardFuelLevelBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardFuelLevelBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardFuelLevelBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardFuelLevelBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardFuelLevelBindingModelBuilder mo10376spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardFuelLevelBindingModelBuilder viewModel(VehicleFuelLevelViewModel vehicleFuelLevelViewModel);
}
