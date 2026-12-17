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
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardVehiclePointOfImpactBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardVehiclePointOfImpactBindingModelBuilder {
    private VehiclePointOfImpactListener delegate;
    private OnModelBoundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private VehiclePointOfImpactViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehiclePointOfImpactBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehiclePointOfImpactBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehiclePointOfImpactBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehiclePointOfImpactBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public WorkfileCardVehiclePointOfImpactBindingModel_ onBind(OnModelBoundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public WorkfileCardVehiclePointOfImpactBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public WorkfileCardVehiclePointOfImpactBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public WorkfileCardVehiclePointOfImpactBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehiclePointOfImpactBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public WorkfileCardVehiclePointOfImpactBindingModel_ viewModel(VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel) {
        onMutation();
        this.viewModel = vehiclePointOfImpactViewModel;
        return this;
    }

    public VehiclePointOfImpactViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    public WorkfileCardVehiclePointOfImpactBindingModel_ delegate(VehiclePointOfImpactListener vehiclePointOfImpactListener) {
        onMutation();
        this.delegate = vehiclePointOfImpactListener;
        return this;
    }

    public VehiclePointOfImpactListener delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10545id(long j) {
        super.mo10545id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10550id(Number... numberArr) {
        super.mo10550id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10546id(long j, long j2) {
        super.mo10546id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10547id(CharSequence charSequence) {
        super.mo10547id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10549id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10549id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10548id(CharSequence charSequence, long j) {
        super.mo10548id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10551layout(int i) {
        super.mo10551layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehiclePointOfImpactBindingModel_ mo10552spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10552spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehiclePointOfImpactBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehiclePointOfImpactBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardVehiclePointOfImpactBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_vehicle_point_of_impact;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(38, this.viewModel);
        viewDataBinding.setVariable(11, this.delegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardVehiclePointOfImpactBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardVehiclePointOfImpactBindingModel_ workfileCardVehiclePointOfImpactBindingModel_ = (WorkfileCardVehiclePointOfImpactBindingModel_) epoxyModel;
        VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel = this.viewModel;
        if (vehiclePointOfImpactViewModel == null ? workfileCardVehiclePointOfImpactBindingModel_.viewModel != null : !vehiclePointOfImpactViewModel.equals(workfileCardVehiclePointOfImpactBindingModel_.viewModel)) {
            viewDataBinding.setVariable(38, this.viewModel);
        }
        VehiclePointOfImpactListener vehiclePointOfImpactListener = this.delegate;
        if ((vehiclePointOfImpactListener == null) != (workfileCardVehiclePointOfImpactBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, vehiclePointOfImpactListener);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardVehiclePointOfImpactBindingModel_ reset2() {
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
        if (!(obj instanceof WorkfileCardVehiclePointOfImpactBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardVehiclePointOfImpactBindingModel_ workfileCardVehiclePointOfImpactBindingModel_ = (WorkfileCardVehiclePointOfImpactBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardVehiclePointOfImpactBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardVehiclePointOfImpactBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardVehiclePointOfImpactBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardVehiclePointOfImpactBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel = this.viewModel;
        if (vehiclePointOfImpactViewModel == null ? workfileCardVehiclePointOfImpactBindingModel_.viewModel == null : vehiclePointOfImpactViewModel.equals(workfileCardVehiclePointOfImpactBindingModel_.viewModel)) {
            return (this.delegate == null) == (workfileCardVehiclePointOfImpactBindingModel_.delegate == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel = this.viewModel;
        return ((iHashCode + (vehiclePointOfImpactViewModel != null ? vehiclePointOfImpactViewModel.hashCode() : 0)) * 31) + (this.delegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardVehiclePointOfImpactBindingModel_{viewModel=" + this.viewModel + ", delegate=" + this.delegate + "}" + super.toString();
    }
}
