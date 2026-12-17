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
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardVehicleDriveStatusBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardVehicleDriveStatusBindingModelBuilder {
    private OnModelBoundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private VehicleDriveStatusViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleDriveStatusBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleDriveStatusBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleDriveStatusBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleDriveStatusBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public WorkfileCardVehicleDriveStatusBindingModel_ onBind(OnModelBoundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public WorkfileCardVehicleDriveStatusBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public WorkfileCardVehicleDriveStatusBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public WorkfileCardVehicleDriveStatusBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleDriveStatusBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    public WorkfileCardVehicleDriveStatusBindingModel_ viewModel(VehicleDriveStatusViewModel vehicleDriveStatusViewModel) {
        onMutation();
        this.viewModel = vehicleDriveStatusViewModel;
        return this;
    }

    public VehicleDriveStatusViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10505id(long j) {
        super.mo10505id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10510id(Number... numberArr) {
        super.mo10510id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10506id(long j, long j2) {
        super.mo10506id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10507id(CharSequence charSequence) {
        super.mo10507id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10509id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10509id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10508id(CharSequence charSequence, long j) {
        super.mo10508id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10511layout(int i) {
        super.mo10511layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleDriveStatusBindingModel_ mo10512spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10512spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleDriveStatusBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleDriveStatusBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardVehicleDriveStatusBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_vehicle_drive_status;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardVehicleDriveStatusBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel = this.viewModel;
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel2 = ((WorkfileCardVehicleDriveStatusBindingModel_) epoxyModel).viewModel;
        if (vehicleDriveStatusViewModel != null) {
            if (vehicleDriveStatusViewModel.equals(vehicleDriveStatusViewModel2)) {
                return;
            }
        } else if (vehicleDriveStatusViewModel2 == null) {
            return;
        }
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardVehicleDriveStatusBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.viewModel = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardVehicleDriveStatusBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardVehicleDriveStatusBindingModel_ workfileCardVehicleDriveStatusBindingModel_ = (WorkfileCardVehicleDriveStatusBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardVehicleDriveStatusBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardVehicleDriveStatusBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleDriveStatusBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleDriveStatusBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel = this.viewModel;
        return vehicleDriveStatusViewModel == null ? workfileCardVehicleDriveStatusBindingModel_.viewModel == null : vehicleDriveStatusViewModel.equals(workfileCardVehicleDriveStatusBindingModel_.viewModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel = this.viewModel;
        return iHashCode + (vehicleDriveStatusViewModel != null ? vehicleDriveStatusViewModel.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardVehicleDriveStatusBindingModel_{viewModel=" + this.viewModel + "}" + super.toString();
    }
}
