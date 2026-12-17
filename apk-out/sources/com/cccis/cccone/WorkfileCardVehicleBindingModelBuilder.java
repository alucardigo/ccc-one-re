package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileVehicleCardViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardVehicleBindingModelBuilder {
    WorkfileCardVehicleBindingModelBuilder delegate(ThumbnailDelegate thumbnailDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleBindingModelBuilder mo10489id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleBindingModelBuilder mo10490id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleBindingModelBuilder mo10491id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleBindingModelBuilder mo10492id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleBindingModelBuilder mo10493id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardVehicleBindingModelBuilder mo10494id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardVehicleBindingModelBuilder mo10495layout(int i);

    WorkfileCardVehicleBindingModelBuilder loader(ImageLoader imageLoader);

    WorkfileCardVehicleBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardVehicleBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardVehicleBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardVehicleBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    WorkfileCardVehicleBindingModelBuilder resolver(AttachmentResourceResolver attachmentResourceResolver);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardVehicleBindingModelBuilder mo10496spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardVehicleBindingModelBuilder viewModel(WorkfileVehicleCardViewModel workfileVehicleCardViewModel);
}
