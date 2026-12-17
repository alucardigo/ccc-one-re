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
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardVehicleInteriorBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardVehicleInteriorBindingModelBuilder {
    private VehicleInteriorListener delegate;
    private ImageLoader loader;
    private OnModelBoundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private AttachmentResourceResolver resolver;
    private ThumbnailDelegate thumbnailDelegate;
    private ThumbnailViewModel thumbnailViewModel;
    private VehicleInteriorViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleInteriorBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleInteriorBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleInteriorBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleInteriorBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ onBind(OnModelBoundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleInteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ thumbnailViewModel(ThumbnailViewModel thumbnailViewModel) {
        onMutation();
        this.thumbnailViewModel = thumbnailViewModel;
        return this;
    }

    public ThumbnailViewModel thumbnailViewModel() {
        return this.thumbnailViewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ viewModel(VehicleInteriorViewModel vehicleInteriorViewModel) {
        onMutation();
        this.viewModel = vehicleInteriorViewModel;
        return this;
    }

    public VehicleInteriorViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ loader(ImageLoader imageLoader) {
        onMutation();
        this.loader = imageLoader;
        return this;
    }

    public ImageLoader loader() {
        return this.loader;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ resolver(AttachmentResourceResolver attachmentResourceResolver) {
        onMutation();
        this.resolver = attachmentResourceResolver;
        return this;
    }

    public AttachmentResourceResolver resolver() {
        return this.resolver;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ delegate(VehicleInteriorListener vehicleInteriorListener) {
        onMutation();
        this.delegate = vehicleInteriorListener;
        return this;
    }

    public VehicleInteriorListener delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    public WorkfileCardVehicleInteriorBindingModel_ thumbnailDelegate(ThumbnailDelegate thumbnailDelegate) {
        onMutation();
        this.thumbnailDelegate = thumbnailDelegate;
        return this;
    }

    public ThumbnailDelegate thumbnailDelegate() {
        return this.thumbnailDelegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10521id(long j) {
        super.mo10521id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10526id(Number... numberArr) {
        super.mo10526id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10522id(long j, long j2) {
        super.mo10522id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10523id(CharSequence charSequence) {
        super.mo10523id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10525id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10525id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10524id(CharSequence charSequence, long j) {
        super.mo10524id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10527layout(int i) {
        super.mo10527layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleInteriorBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleInteriorBindingModel_ mo10528spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10528spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleInteriorBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleInteriorBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardVehicleInteriorBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_vehicle_interior;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(36, this.thumbnailViewModel);
        viewDataBinding.setVariable(38, this.viewModel);
        viewDataBinding.setVariable(23, this.loader);
        viewDataBinding.setVariable(33, this.resolver);
        viewDataBinding.setVariable(11, this.delegate);
        viewDataBinding.setVariable(35, this.thumbnailDelegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardVehicleInteriorBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardVehicleInteriorBindingModel_ workfileCardVehicleInteriorBindingModel_ = (WorkfileCardVehicleInteriorBindingModel_) epoxyModel;
        ThumbnailViewModel thumbnailViewModel = this.thumbnailViewModel;
        if (thumbnailViewModel == null ? workfileCardVehicleInteriorBindingModel_.thumbnailViewModel != null : !thumbnailViewModel.equals(workfileCardVehicleInteriorBindingModel_.thumbnailViewModel)) {
            viewDataBinding.setVariable(36, this.thumbnailViewModel);
        }
        VehicleInteriorViewModel vehicleInteriorViewModel = this.viewModel;
        if (vehicleInteriorViewModel == null ? workfileCardVehicleInteriorBindingModel_.viewModel != null : !vehicleInteriorViewModel.equals(workfileCardVehicleInteriorBindingModel_.viewModel)) {
            viewDataBinding.setVariable(38, this.viewModel);
        }
        ImageLoader imageLoader = this.loader;
        if ((imageLoader == null) != (workfileCardVehicleInteriorBindingModel_.loader == null)) {
            viewDataBinding.setVariable(23, imageLoader);
        }
        AttachmentResourceResolver attachmentResourceResolver = this.resolver;
        if ((attachmentResourceResolver == null) != (workfileCardVehicleInteriorBindingModel_.resolver == null)) {
            viewDataBinding.setVariable(33, attachmentResourceResolver);
        }
        VehicleInteriorListener vehicleInteriorListener = this.delegate;
        if ((vehicleInteriorListener == null) != (workfileCardVehicleInteriorBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, vehicleInteriorListener);
        }
        ThumbnailDelegate thumbnailDelegate = this.thumbnailDelegate;
        if ((thumbnailDelegate == null) != (workfileCardVehicleInteriorBindingModel_.thumbnailDelegate == null)) {
            viewDataBinding.setVariable(35, thumbnailDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardVehicleInteriorBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.thumbnailViewModel = null;
        this.viewModel = null;
        this.loader = null;
        this.resolver = null;
        this.delegate = null;
        this.thumbnailDelegate = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardVehicleInteriorBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardVehicleInteriorBindingModel_ workfileCardVehicleInteriorBindingModel_ = (WorkfileCardVehicleInteriorBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardVehicleInteriorBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardVehicleInteriorBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleInteriorBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleInteriorBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        ThumbnailViewModel thumbnailViewModel = this.thumbnailViewModel;
        if (thumbnailViewModel == null ? workfileCardVehicleInteriorBindingModel_.thumbnailViewModel != null : !thumbnailViewModel.equals(workfileCardVehicleInteriorBindingModel_.thumbnailViewModel)) {
            return false;
        }
        VehicleInteriorViewModel vehicleInteriorViewModel = this.viewModel;
        if (vehicleInteriorViewModel == null ? workfileCardVehicleInteriorBindingModel_.viewModel != null : !vehicleInteriorViewModel.equals(workfileCardVehicleInteriorBindingModel_.viewModel)) {
            return false;
        }
        if ((this.loader == null) != (workfileCardVehicleInteriorBindingModel_.loader == null)) {
            return false;
        }
        if ((this.resolver == null) != (workfileCardVehicleInteriorBindingModel_.resolver == null)) {
            return false;
        }
        if ((this.delegate == null) != (workfileCardVehicleInteriorBindingModel_.delegate == null)) {
            return false;
        }
        return (this.thumbnailDelegate == null) == (workfileCardVehicleInteriorBindingModel_.thumbnailDelegate == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        ThumbnailViewModel thumbnailViewModel = this.thumbnailViewModel;
        int iHashCode2 = (iHashCode + (thumbnailViewModel != null ? thumbnailViewModel.hashCode() : 0)) * 31;
        VehicleInteriorViewModel vehicleInteriorViewModel = this.viewModel;
        return ((((((((iHashCode2 + (vehicleInteriorViewModel != null ? vehicleInteriorViewModel.hashCode() : 0)) * 31) + (this.loader != null ? 1 : 0)) * 31) + (this.resolver != null ? 1 : 0)) * 31) + (this.delegate != null ? 1 : 0)) * 31) + (this.thumbnailDelegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardVehicleInteriorBindingModel_{thumbnailViewModel=" + this.thumbnailViewModel + ", viewModel=" + this.viewModel + ", loader=" + this.loader + ", resolver=" + this.resolver + ", delegate=" + this.delegate + ", thumbnailDelegate=" + this.thumbnailDelegate + "}" + super.toString();
    }
}
