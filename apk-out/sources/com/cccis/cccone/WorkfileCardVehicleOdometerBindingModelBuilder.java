package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.OdometerCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleOdometerViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleOdometerBindingModelBuilder {
    WorkfileCardVehicleOdometerBindingModelBuilder delegate(OdometerCardDelegate odometerCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10537id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10538id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10539id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10540id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10541id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10542id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10543layout(int i);

    WorkfileCardVehicleOdometerBindingModelBuilder loader(ImageLoader imageLoader);

    WorkfileCardVehicleOdometerBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleOdometerBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleOdometerBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleOdometerBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleOdometerBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleOdometerBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleOdometerBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleOdometerBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardVehicleOdometerBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleOdometerBindingModelBuilder mo10544spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleOdometerBindingModelBuilder thumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    WorkfileCardVehicleOdometerBindingModelBuilder thumbnailViewModel(ThumbnailViewModel thumbnailViewModel);

    WorkfileCardVehicleOdometerBindingModelBuilder viewModel(VehicleOdometerViewModel vehicleOdometerViewModel);
}
