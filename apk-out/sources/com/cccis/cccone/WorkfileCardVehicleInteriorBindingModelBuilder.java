package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleInteriorBindingModelBuilder {
    WorkfileCardVehicleInteriorBindingModelBuilder delegate(VehicleInteriorListener vehicleInteriorListener);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10521id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10522id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10523id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10524id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10525id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10526id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10527layout(int i);

    WorkfileCardVehicleInteriorBindingModelBuilder loader(ImageLoader imageLoader);

    WorkfileCardVehicleInteriorBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleInteriorBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleInteriorBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleInteriorBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardVehicleInteriorBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleInteriorBindingModelBuilder mo10528spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleInteriorBindingModelBuilder thumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    WorkfileCardVehicleInteriorBindingModelBuilder thumbnailViewModel(ThumbnailViewModel thumbnailViewModel);

    WorkfileCardVehicleInteriorBindingModelBuilder viewModel(VehicleInteriorViewModel vehicleInteriorViewModel);
}
