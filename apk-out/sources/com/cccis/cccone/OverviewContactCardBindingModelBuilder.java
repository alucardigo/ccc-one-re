package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface OverviewContactCardBindingModelBuilder {
    OverviewContactCardBindingModelBuilder delegate(ContactCardDelegate contactCardDelegate);

    /* JADX INFO: renamed from: id */
    OverviewContactCardBindingModelBuilder mo10329id(long j);

    /* JADX INFO: renamed from: id */
    OverviewContactCardBindingModelBuilder mo10330id(long j, long j2);

    /* JADX INFO: renamed from: id */
    OverviewContactCardBindingModelBuilder mo10331id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    OverviewContactCardBindingModelBuilder mo10332id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    OverviewContactCardBindingModelBuilder mo10333id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    OverviewContactCardBindingModelBuilder mo10334id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    OverviewContactCardBindingModelBuilder mo10335layout(int i);

    OverviewContactCardBindingModelBuilder onBind(OnModelBoundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    OverviewContactCardBindingModelBuilder onUnbind(OnModelUnboundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    OverviewContactCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    OverviewContactCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    OverviewContactCardBindingModelBuilder mo10336spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    OverviewContactCardBindingModelBuilder viewModel(ContactCardViewModel contactCardViewModel);
}
