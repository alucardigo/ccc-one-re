package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleExteriorBindingModelBuilder {
    WorkfileCardVehicleExteriorBindingModelBuilder delegate(VehicleExteriorListener vehicleExteriorListener);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10513id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10514id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10515id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10516id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10517id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10518id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10519layout(int i);

    WorkfileCardVehicleExteriorBindingModelBuilder loader(ImageLoader imageLoader);

    WorkfileCardVehicleExteriorBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleExteriorBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleExteriorBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleExteriorBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardVehicleExteriorBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleExteriorBindingModelBuilder mo10520spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleExteriorBindingModelBuilder thumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    WorkfileCardVehicleExteriorBindingModelBuilder thumbnailViewModel(ThumbnailViewModel thumbnailViewModel);

    WorkfileCardVehicleExteriorBindingModelBuilder viewModel(VehicleExteriorViewModel vehicleExteriorViewModel);
}
