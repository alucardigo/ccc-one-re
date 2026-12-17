package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleLicenseBindingModelBuilder {
    WorkfileCardVehicleLicenseBindingModelBuilder delegate(VehicleLicenseCardDelegate vehicleLicenseCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10529id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10530id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10531id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10532id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10533id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10534id(Number... numberArr);

    WorkfileCardVehicleLicenseBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10535layout(int i);

    WorkfileCardVehicleLicenseBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleLicenseBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleLicenseBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleLicenseBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardVehicleLicenseBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleLicenseBindingModelBuilder mo10536spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleLicenseBindingModelBuilder thumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    WorkfileCardVehicleLicenseBindingModelBuilder viewModel(VehicleLicenseViewModel vehicleLicenseViewModel);
}
