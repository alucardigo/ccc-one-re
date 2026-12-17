package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ChecklistPhotosViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotosChecklistHeaderBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10433id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10434id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10435id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10436id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10437id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10438id(Number... numberArr);

    WorkfileCardPhotosChecklistHeaderBindingModelBuilder imageLoader(ImageLoader imageLoader);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10439layout(int i);

    WorkfileCardPhotosChecklistHeaderBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosChecklistHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosChecklistHeaderBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosChecklistHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosChecklistHeaderBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosChecklistHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosChecklistHeaderBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosChecklistHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosChecklistHeaderBindingModelBuilder mo10440spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardPhotosChecklistHeaderBindingModelBuilder viewModel(ChecklistPhotosViewModel checklistPhotosViewModel);
}
