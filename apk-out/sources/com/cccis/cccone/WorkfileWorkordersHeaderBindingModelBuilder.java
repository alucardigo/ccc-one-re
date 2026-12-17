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
public interface WorkfileWorkordersHeaderBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileWorkordersHeaderBindingModelBuilder mo10569id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersHeaderBindingModelBuilder mo10570id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersHeaderBindingModelBuilder mo10571id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersHeaderBindingModelBuilder mo10572id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersHeaderBindingModelBuilder mo10573id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersHeaderBindingModelBuilder mo10574id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileWorkordersHeaderBindingModelBuilder mo10575layout(int i);

    WorkfileWorkordersHeaderBindingModelBuilder onBind(OnModelBoundListener<WorkfileWorkordersHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileWorkordersHeaderBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileWorkordersHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileWorkordersHeaderBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileWorkordersHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileWorkordersHeaderBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileWorkordersHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileWorkordersHeaderBindingModelBuilder mo10576spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
