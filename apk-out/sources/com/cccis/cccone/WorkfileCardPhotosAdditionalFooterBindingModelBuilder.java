package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardPhotosAdditionalFooterBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10401id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10402id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10403id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10404id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10405id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10406id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10407layout(int i);

    WorkfileCardPhotosAdditionalFooterBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosAdditionalFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosAdditionalFooterBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosAdditionalFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosAdditionalFooterBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosAdditionalFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosAdditionalFooterBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosAdditionalFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosAdditionalFooterBindingModelBuilder mo10408spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
