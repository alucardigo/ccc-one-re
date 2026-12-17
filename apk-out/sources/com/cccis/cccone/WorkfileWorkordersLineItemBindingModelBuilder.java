package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersCommandHandler;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrderViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileWorkordersLineItemBindingModelBuilder {
    WorkfileWorkordersLineItemBindingModelBuilder commandHandler(IWorkOrdersCommandHandler iWorkOrdersCommandHandler);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersLineItemBindingModelBuilder mo10577id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersLineItemBindingModelBuilder mo10578id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersLineItemBindingModelBuilder mo10579id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersLineItemBindingModelBuilder mo10580id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersLineItemBindingModelBuilder mo10581id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileWorkordersLineItemBindingModelBuilder mo10582id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileWorkordersLineItemBindingModelBuilder mo10583layout(int i);

    WorkfileWorkordersLineItemBindingModelBuilder onBind(OnModelBoundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileWorkordersLineItemBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileWorkordersLineItemBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileWorkordersLineItemBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileWorkordersLineItemBindingModelBuilder mo10584spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileWorkordersLineItemBindingModelBuilder viewModel(WorkOrderViewModel workOrderViewModel);
}
