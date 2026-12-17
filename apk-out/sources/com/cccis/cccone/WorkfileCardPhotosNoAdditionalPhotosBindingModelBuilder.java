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
public interface WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder {
    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10465id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10466id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10467id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10468id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10469id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10470id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10471layout(int i);

    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder noPhotosText(String str);

    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder mo10472spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
