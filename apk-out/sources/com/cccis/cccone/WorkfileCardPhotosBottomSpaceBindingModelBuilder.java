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
public interface WorkfileCardPhotosBottomSpaceBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10417id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10418id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10419id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10420id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10421id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10422id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10423layout(int i);

    WorkfileCardPhotosBottomSpaceBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosBottomSpaceBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosBottomSpaceBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosBottomSpaceBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosBottomSpaceBindingModelBuilder mo10424spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
