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
public interface HeaderPlaceholderBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    HeaderPlaceholderBindingModelBuilder mo10321id(long j);

    /* JADX INFO: renamed from: id */
    HeaderPlaceholderBindingModelBuilder mo10322id(long j, long j2);

    /* JADX INFO: renamed from: id */
    HeaderPlaceholderBindingModelBuilder mo10323id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    HeaderPlaceholderBindingModelBuilder mo10324id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    HeaderPlaceholderBindingModelBuilder mo10325id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    HeaderPlaceholderBindingModelBuilder mo10326id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    HeaderPlaceholderBindingModelBuilder mo10327layout(int i);

    HeaderPlaceholderBindingModelBuilder onBind(OnModelBoundListener<HeaderPlaceholderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    HeaderPlaceholderBindingModelBuilder onUnbind(OnModelUnboundListener<HeaderPlaceholderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    HeaderPlaceholderBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<HeaderPlaceholderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    HeaderPlaceholderBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<HeaderPlaceholderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    HeaderPlaceholderBindingModelBuilder mo10328spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
