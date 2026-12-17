package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.DamagePhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotosDamageBindingModelBuilder {
    WorkfileCardPhotosDamageBindingModelBuilder delegate(PhotosCardDelegate photosCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosDamageBindingModelBuilder mo10441id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosDamageBindingModelBuilder mo10442id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosDamageBindingModelBuilder mo10443id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosDamageBindingModelBuilder mo10444id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosDamageBindingModelBuilder mo10445id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosDamageBindingModelBuilder mo10446id(Number... numberArr);

    WorkfileCardPhotosDamageBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosDamageBindingModelBuilder mo10447layout(int i);

    WorkfileCardPhotosDamageBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosDamageBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosDamageBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosDamageBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosDamageBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosDamageBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosDamageBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosDamageBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardPhotosDamageBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosDamageBindingModelBuilder mo10448spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardPhotosDamageBindingModelBuilder viewModel(DamagePhotosViewModel damagePhotosViewModel);
}
