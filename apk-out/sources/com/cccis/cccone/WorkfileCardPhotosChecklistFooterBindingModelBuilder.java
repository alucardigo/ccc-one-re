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
public interface WorkfileCardPhotosChecklistFooterBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10425id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10426id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10427id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10428id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10429id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10430id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10431layout(int i);

    WorkfileCardPhotosChecklistFooterBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosChecklistFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosChecklistFooterBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosChecklistFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosChecklistFooterBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosChecklistFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosChecklistFooterBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosChecklistFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosChecklistFooterBindingModelBuilder mo10432spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
