package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotosVehicleBindingModelBuilder {
    WorkfileCardPhotosVehicleBindingModelBuilder delegate(PhotosCardDelegate photosCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10473id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10474id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10475id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10476id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10477id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10478id(Number... numberArr);

    WorkfileCardPhotosVehicleBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10479layout(int i);

    WorkfileCardPhotosVehicleBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosVehicleBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosVehicleBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosVehicleBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardPhotosVehicleBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosVehicleBindingModelBuilder mo10480spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardPhotosVehicleBindingModelBuilder viewModel(VehiclePhotosViewModel vehiclePhotosViewModel);
}
