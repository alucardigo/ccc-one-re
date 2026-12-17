package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotosExteriorBindingModelBuilder {
    WorkfileCardPhotosExteriorBindingModelBuilder delegate(PhotosCardDelegate photosCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10457id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10458id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10459id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10460id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10461id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10462id(Number... numberArr);

    WorkfileCardPhotosExteriorBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10463layout(int i);

    WorkfileCardPhotosExteriorBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosExteriorBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosExteriorBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosExteriorBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardPhotosExteriorBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosExteriorBindingModelBuilder mo10464spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardPhotosExteriorBindingModelBuilder viewModel(ExteriorPhotosViewModel exteriorPhotosViewModel);
}
