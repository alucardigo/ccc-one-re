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
public interface WorkfileWorkordersFooterBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileWorkordersFooterBindingModelBuilder mo10561id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersFooterBindingModelBuilder mo10562id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersFooterBindingModelBuilder mo10563id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersFooterBindingModelBuilder mo10564id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersFooterBindingModelBuilder mo10565id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersFooterBindingModelBuilder mo10566id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileWorkordersFooterBindingModelBuilder mo10567layout(int i);

    WorkfileWorkordersFooterBindingModelBuilder onBind(OnModelBoundListener<WorkfileWorkordersFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileWorkordersFooterBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileWorkordersFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileWorkordersFooterBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileWorkordersFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileWorkordersFooterBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileWorkordersFooterBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileWorkordersFooterBindingModelBuilder mo10568spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
