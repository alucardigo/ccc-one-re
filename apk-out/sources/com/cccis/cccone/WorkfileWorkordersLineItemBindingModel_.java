package com.cccis.cccone;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersCommandHandler;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrderViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileWorkordersLineItemBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileWorkordersLineItemBindingModelBuilder {
    private IWorkOrdersCommandHandler commandHandler;
    private OnModelBoundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private WorkOrderViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileWorkordersLineItemBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileWorkordersLineItemBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileWorkordersLineItemBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileWorkordersLineItemBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public WorkfileWorkordersLineItemBindingModel_ onBind(OnModelBoundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public WorkfileWorkordersLineItemBindingModel_ onUnbind(OnModelUnboundListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public WorkfileWorkordersLineItemBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public WorkfileWorkordersLineItemBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileWorkordersLineItemBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public WorkfileWorkordersLineItemBindingModel_ viewModel(WorkOrderViewModel workOrderViewModel) {
        onMutation();
        this.viewModel = workOrderViewModel;
        return this;
    }

    public WorkOrderViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    public WorkfileWorkordersLineItemBindingModel_ commandHandler(IWorkOrdersCommandHandler iWorkOrdersCommandHandler) {
        onMutation();
        this.commandHandler = iWorkOrdersCommandHandler;
        return this;
    }

    public IWorkOrdersCommandHandler commandHandler() {
        return this.commandHandler;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10577id(long j) {
        super.mo10577id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10582id(Number... numberArr) {
        super.mo10582id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10578id(long j, long j2) {
        super.mo10578id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10579id(CharSequence charSequence) {
        super.mo10579id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10581id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10581id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10580id(CharSequence charSequence, long j) {
        super.mo10580id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10583layout(int i) {
        super.mo10583layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileWorkordersLineItemBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileWorkordersLineItemBindingModel_ mo10584spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10584spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileWorkordersLineItemBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileWorkordersLineItemBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileWorkordersLineItemBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_workorders_line_item;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(38, this.viewModel);
        viewDataBinding.setVariable(8, this.commandHandler);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileWorkordersLineItemBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileWorkordersLineItemBindingModel_ workfileWorkordersLineItemBindingModel_ = (WorkfileWorkordersLineItemBindingModel_) epoxyModel;
        WorkOrderViewModel workOrderViewModel = this.viewModel;
        if ((workOrderViewModel == null) != (workfileWorkordersLineItemBindingModel_.viewModel == null)) {
            viewDataBinding.setVariable(38, workOrderViewModel);
        }
        IWorkOrdersCommandHandler iWorkOrdersCommandHandler = this.commandHandler;
        if ((iWorkOrdersCommandHandler == null) != (workfileWorkordersLineItemBindingModel_.commandHandler == null)) {
            viewDataBinding.setVariable(8, iWorkOrdersCommandHandler);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileWorkordersLineItemBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.viewModel = null;
        this.commandHandler = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileWorkordersLineItemBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileWorkordersLineItemBindingModel_ workfileWorkordersLineItemBindingModel_ = (WorkfileWorkordersLineItemBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileWorkordersLineItemBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileWorkordersLineItemBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileWorkordersLineItemBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileWorkordersLineItemBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.viewModel == null) != (workfileWorkordersLineItemBindingModel_.viewModel == null)) {
            return false;
        }
        return (this.commandHandler == null) == (workfileWorkordersLineItemBindingModel_.commandHandler == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.viewModel != null ? 1 : 0)) * 31) + (this.commandHandler == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileWorkordersLineItemBindingModel_{viewModel=" + this.viewModel + ", commandHandler=" + this.commandHandler + "}" + super.toString();
    }
}
