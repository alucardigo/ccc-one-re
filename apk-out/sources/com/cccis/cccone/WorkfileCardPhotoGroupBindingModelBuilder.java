package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.controls.PhotoGroup;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotoGroupBindingModelBuilder {
    WorkfileCardPhotoGroupBindingModelBuilder delegate(PhotosCardDelegate photosCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotoGroupBindingModelBuilder mo10385id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotoGroupBindingModelBuilder mo10386id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotoGroupBindingModelBuilder mo10387id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotoGroupBindingModelBuilder mo10388id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotoGroupBindingModelBuilder mo10389id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotoGroupBindingModelBuilder mo10390id(Number... numberArr);

    WorkfileCardPhotoGroupBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotoGroupBindingModelBuilder mo10391layout(int i);

    WorkfileCardPhotoGroupBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotoGroupBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotoGroupBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotoGroupBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardPhotoGroupBindingModelBuilder photosGroup(PhotoGroup photoGroup);

    WorkfileCardPhotoGroupBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotoGroupBindingModelBuilder mo10392spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
