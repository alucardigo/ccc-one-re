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
public interface WorkfileTabBottomSpaceBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileTabBottomSpaceBindingModelBuilder mo10553id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileTabBottomSpaceBindingModelBuilder mo10554id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileTabBottomSpaceBindingModelBuilder mo10555id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileTabBottomSpaceBindingModelBuilder mo10556id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileTabBottomSpaceBindingModelBuilder mo10557id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileTabBottomSpaceBindingModelBuilder mo10558id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileTabBottomSpaceBindingModelBuilder mo10559layout(int i);

    WorkfileTabBottomSpaceBindingModelBuilder onBind(OnModelBoundListener<WorkfileTabBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileTabBottomSpaceBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileTabBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileTabBottomSpaceBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileTabBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileTabBottomSpaceBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileTabBottomSpaceBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileTabBottomSpaceBindingModelBuilder mo10560spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
