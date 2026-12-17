package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface OverviewInsuranceCardBindingModelBuilder {
    OverviewInsuranceCardBindingModelBuilder delegate(ContactCardDelegate contactCardDelegate);

    /* JADX INFO: renamed from: id */
    OverviewInsuranceCardBindingModelBuilder mo10337id(long j);

    /* JADX INFO: renamed from: id */
    OverviewInsuranceCardBindingModelBuilder mo10338id(long j, long j2);

    /* JADX INFO: renamed from: id */
    OverviewInsuranceCardBindingModelBuilder mo10339id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    OverviewInsuranceCardBindingModelBuilder mo10340id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    OverviewInsuranceCardBindingModelBuilder mo10341id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    OverviewInsuranceCardBindingModelBuilder mo10342id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    OverviewInsuranceCardBindingModelBuilder mo10343layout(int i);

    OverviewInsuranceCardBindingModelBuilder onBind(OnModelBoundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    OverviewInsuranceCardBindingModelBuilder onUnbind(OnModelUnboundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    OverviewInsuranceCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    OverviewInsuranceCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    OverviewInsuranceCardBindingModelBuilder mo10344spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    OverviewInsuranceCardBindingModelBuilder viewModel(OverviewInsuranceViewModel overviewInsuranceViewModel);
}
