package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotosAdditionalHeaderBindingModelBuilder {
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder addFromLibraryButtonIsVisible(boolean z);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder delegate(PhotosCardDelegate photosCardDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10409id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10410id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10411id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10412id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10413id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10414id(Number... numberArr);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10415layout(int i);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder mo10416spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardPhotosAdditionalHeaderBindingModelBuilder title(String str);
}
