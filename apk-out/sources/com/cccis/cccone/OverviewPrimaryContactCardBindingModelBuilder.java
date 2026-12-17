package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewPrimaryContactViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface OverviewPrimaryContactCardBindingModelBuilder {
    OverviewPrimaryContactCardBindingModelBuilder delegate(ContactCardDelegate contactCardDelegate);

    /* JADX INFO: renamed from: id */
    OverviewPrimaryContactCardBindingModelBuilder mo10345id(long j);

    /* JADX INFO: renamed from: id */
    OverviewPrimaryContactCardBindingModelBuilder mo10346id(long j, long j2);

    /* JADX INFO: renamed from: id */
    OverviewPrimaryContactCardBindingModelBuilder mo10347id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    OverviewPrimaryContactCardBindingModelBuilder mo10348id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    OverviewPrimaryContactCardBindingModelBuilder mo10349id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    OverviewPrimaryContactCardBindingModelBuilder mo10350id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    OverviewPrimaryContactCardBindingModelBuilder mo10351layout(int i);

    OverviewPrimaryContactCardBindingModelBuilder onBind(OnModelBoundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    OverviewPrimaryContactCardBindingModelBuilder onUnbind(OnModelUnboundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    OverviewPrimaryContactCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    OverviewPrimaryContactCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    OverviewPrimaryContactCardBindingModelBuilder mo10352spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    OverviewPrimaryContactCardBindingModelBuilder viewModel(OverviewPrimaryContactViewModel overviewPrimaryContactViewModel);
}
