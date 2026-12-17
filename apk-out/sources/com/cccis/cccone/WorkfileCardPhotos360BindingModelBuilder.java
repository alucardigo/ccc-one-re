package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotos360BindingModelBuilder {
    WorkfileCardPhotos360BindingModelBuilder delegate(FastPhotoDelegate fastPhotoDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotos360BindingModelBuilder mo10393id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotos360BindingModelBuilder mo10394id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotos360BindingModelBuilder mo10395id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotos360BindingModelBuilder mo10396id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotos360BindingModelBuilder mo10397id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotos360BindingModelBuilder mo10398id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotos360BindingModelBuilder mo10399layout(int i);

    WorkfileCardPhotos360BindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotos360BindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotos360BindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotos360BindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotos360BindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotos360BindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotos360BindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotos360BindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotos360BindingModelBuilder mo10400spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardPhotos360BindingModelBuilder viewModel(FastPhotoViewModel fastPhotoViewModel);
}
