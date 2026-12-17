package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewQuickChatViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.QuickChatDelegate;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface OverviewQuickchatCardBindingModelBuilder {
    OverviewQuickchatCardBindingModelBuilder delegate(QuickChatDelegate quickChatDelegate);

    /* JADX INFO: renamed from: id */
    OverviewQuickchatCardBindingModelBuilder mo10353id(long j);

    /* JADX INFO: renamed from: id */
    OverviewQuickchatCardBindingModelBuilder mo10354id(long j, long j2);

    /* JADX INFO: renamed from: id */
    OverviewQuickchatCardBindingModelBuilder mo10355id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    OverviewQuickchatCardBindingModelBuilder mo10356id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    OverviewQuickchatCardBindingModelBuilder mo10357id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    OverviewQuickchatCardBindingModelBuilder mo10358id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    OverviewQuickchatCardBindingModelBuilder mo10359layout(int i);

    OverviewQuickchatCardBindingModelBuilder onBind(OnModelBoundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    OverviewQuickchatCardBindingModelBuilder onUnbind(OnModelUnboundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    OverviewQuickchatCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    OverviewQuickchatCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    OverviewQuickchatCardBindingModelBuilder mo10360spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    OverviewQuickchatCardBindingModelBuilder viewModel(OverviewQuickChatViewModel overviewQuickChatViewModel);
}
