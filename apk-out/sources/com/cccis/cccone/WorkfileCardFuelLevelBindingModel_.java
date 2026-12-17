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
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.OnFuelBarChangeListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleFuelLevelViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardFuelLevelBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardFuelLevelBindingModelBuilder {
    private OnFuelBarChangeListener delegate;
    private OnModelBoundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private VehicleFuelLevelViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardFuelLevelBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardFuelLevelBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardFuelLevelBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardFuelLevelBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public WorkfileCardFuelLevelBindingModel_ onBind(OnModelBoundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public WorkfileCardFuelLevelBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public WorkfileCardFuelLevelBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public WorkfileCardFuelLevelBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardFuelLevelBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public WorkfileCardFuelLevelBindingModel_ viewModel(VehicleFuelLevelViewModel vehicleFuelLevelViewModel) {
        onMutation();
        this.viewModel = vehicleFuelLevelViewModel;
        return this;
    }

    public VehicleFuelLevelViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    public WorkfileCardFuelLevelBindingModel_ delegate(OnFuelBarChangeListener onFuelBarChangeListener) {
        onMutation();
        this.delegate = onFuelBarChangeListener;
        return this;
    }

    public OnFuelBarChangeListener delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10369id(long j) {
        super.mo10369id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10374id(Number... numberArr) {
        super.mo10374id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10370id(long j, long j2) {
        super.mo10370id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10371id(CharSequence charSequence) {
        super.mo10371id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10373id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10373id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10372id(CharSequence charSequence, long j) {
        super.mo10372id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10375layout(int i) {
        super.mo10375layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardFuelLevelBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardFuelLevelBindingModel_ mo10376spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10376spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardFuelLevelBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardFuelLevelBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardFuelLevelBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_fuel_level;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(38, this.viewModel);
        viewDataBinding.setVariable(11, this.delegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardFuelLevelBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardFuelLevelBindingModel_ workfileCardFuelLevelBindingModel_ = (WorkfileCardFuelLevelBindingModel_) epoxyModel;
        VehicleFuelLevelViewModel vehicleFuelLevelViewModel = this.viewModel;
        if (vehicleFuelLevelViewModel == null ? workfileCardFuelLevelBindingModel_.viewModel != null : !vehicleFuelLevelViewModel.equals(workfileCardFuelLevelBindingModel_.viewModel)) {
            viewDataBinding.setVariable(38, this.viewModel);
        }
        OnFuelBarChangeListener onFuelBarChangeListener = this.delegate;
        if ((onFuelBarChangeListener == null) != (workfileCardFuelLevelBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, onFuelBarChangeListener);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardFuelLevelBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.viewModel = null;
        this.delegate = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardFuelLevelBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardFuelLevelBindingModel_ workfileCardFuelLevelBindingModel_ = (WorkfileCardFuelLevelBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardFuelLevelBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardFuelLevelBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardFuelLevelBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardFuelLevelBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        VehicleFuelLevelViewModel vehicleFuelLevelViewModel = this.viewModel;
        if (vehicleFuelLevelViewModel == null ? workfileCardFuelLevelBindingModel_.viewModel == null : vehicleFuelLevelViewModel.equals(workfileCardFuelLevelBindingModel_.viewModel)) {
            return (this.delegate == null) == (workfileCardFuelLevelBindingModel_.delegate == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        VehicleFuelLevelViewModel vehicleFuelLevelViewModel = this.viewModel;
        return ((iHashCode + (vehicleFuelLevelViewModel != null ? vehicleFuelLevelViewModel.hashCode() : 0)) * 31) + (this.delegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardFuelLevelBindingModel_{viewModel=" + this.viewModel + ", delegate=" + this.delegate + "}" + super.toString();
    }
}
