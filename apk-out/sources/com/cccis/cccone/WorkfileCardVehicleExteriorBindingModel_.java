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
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardVehicleExteriorBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardVehicleExteriorBindingModelBuilder {
    private VehicleExteriorListener delegate;
    private ImageLoader loader;
    private OnModelBoundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private AttachmentResourceResolver resolver;
    private ThumbnailDelegate thumbnailDelegate;
    private ThumbnailViewModel thumbnailViewModel;
    private VehicleExteriorViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleExteriorBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleExteriorBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleExteriorBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleExteriorBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ onBind(OnModelBoundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleExteriorBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ thumbnailViewModel(ThumbnailViewModel thumbnailViewModel) {
        onMutation();
        this.thumbnailViewModel = thumbnailViewModel;
        return this;
    }

    public ThumbnailViewModel thumbnailViewModel() {
        return this.thumbnailViewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ viewModel(VehicleExteriorViewModel vehicleExteriorViewModel) {
        onMutation();
        this.viewModel = vehicleExteriorViewModel;
        return this;
    }

    public VehicleExteriorViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ loader(ImageLoader imageLoader) {
        onMutation();
        this.loader = imageLoader;
        return this;
    }

    public ImageLoader loader() {
        return this.loader;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ resolver(AttachmentResourceResolver attachmentResourceResolver) {
        onMutation();
        this.resolver = attachmentResourceResolver;
        return this;
    }

    public AttachmentResourceResolver resolver() {
        return this.resolver;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ delegate(VehicleExteriorListener vehicleExteriorListener) {
        onMutation();
        this.delegate = vehicleExteriorListener;
        return this;
    }

    public VehicleExteriorListener delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    public WorkfileCardVehicleExteriorBindingModel_ thumbnailDelegate(ThumbnailDelegate thumbnailDelegate) {
        onMutation();
        this.thumbnailDelegate = thumbnailDelegate;
        return this;
    }

    public ThumbnailDelegate thumbnailDelegate() {
        return this.thumbnailDelegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10513id(long j) {
        super.mo10513id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10518id(Number... numberArr) {
        super.mo10518id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10514id(long j, long j2) {
        super.mo10514id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10515id(CharSequence charSequence) {
        super.mo10515id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10517id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10517id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10516id(CharSequence charSequence, long j) {
        super.mo10516id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10519layout(int i) {
        super.mo10519layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleExteriorBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleExteriorBindingModel_ mo10520spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10520spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleExteriorBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleExteriorBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardVehicleExteriorBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_vehicle_exterior;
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
        if (!(epoxyModel instanceof WorkfileCardVehicleExteriorBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardVehicleExteriorBindingModel_ workfileCardVehicleExteriorBindingModel_ = (WorkfileCardVehicleExteriorBindingModel_) epoxyModel;
        ThumbnailViewModel thumbnailViewModel = this.thumbnailViewModel;
        if (thumbnailViewModel == null ? workfileCardVehicleExteriorBindingModel_.thumbnailViewModel != null : !thumbnailViewModel.equals(workfileCardVehicleExteriorBindingModel_.thumbnailViewModel)) {
            viewDataBinding.setVariable(36, this.thumbnailViewModel);
        }
        VehicleExteriorViewModel vehicleExteriorViewModel = this.viewModel;
        if (vehicleExteriorViewModel == null ? workfileCardVehicleExteriorBindingModel_.viewModel != null : !vehicleExteriorViewModel.equals(workfileCardVehicleExteriorBindingModel_.viewModel)) {
            viewDataBinding.setVariable(38, this.viewModel);
        }
        ImageLoader imageLoader = this.loader;
        if ((imageLoader == null) != (workfileCardVehicleExteriorBindingModel_.loader == null)) {
            viewDataBinding.setVariable(23, imageLoader);
        }
        AttachmentResourceResolver attachmentResourceResolver = this.resolver;
        if ((attachmentResourceResolver == null) != (workfileCardVehicleExteriorBindingModel_.resolver == null)) {
            viewDataBinding.setVariable(33, attachmentResourceResolver);
        }
        VehicleExteriorListener vehicleExteriorListener = this.delegate;
        if ((vehicleExteriorListener == null) != (workfileCardVehicleExteriorBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, vehicleExteriorListener);
        }
        ThumbnailDelegate thumbnailDelegate = this.thumbnailDelegate;
        if ((thumbnailDelegate == null) != (workfileCardVehicleExteriorBindingModel_.thumbnailDelegate == null)) {
            viewDataBinding.setVariable(35, thumbnailDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardVehicleExteriorBindingModel_ reset2() {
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
        if (!(obj instanceof WorkfileCardVehicleExteriorBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardVehicleExteriorBindingModel_ workfileCardVehicleExteriorBindingModel_ = (WorkfileCardVehicleExteriorBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardVehicleExteriorBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardVehicleExteriorBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleExteriorBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleExteriorBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        ThumbnailViewModel thumbnailViewModel = this.thumbnailViewModel;
        if (thumbnailViewModel == null ? workfileCardVehicleExteriorBindingModel_.thumbnailViewModel != null : !thumbnailViewModel.equals(workfileCardVehicleExteriorBindingModel_.thumbnailViewModel)) {
            return false;
        }
        VehicleExteriorViewModel vehicleExteriorViewModel = this.viewModel;
        if (vehicleExteriorViewModel == null ? workfileCardVehicleExteriorBindingModel_.viewModel != null : !vehicleExteriorViewModel.equals(workfileCardVehicleExteriorBindingModel_.viewModel)) {
            return false;
        }
        if ((this.loader == null) != (workfileCardVehicleExteriorBindingModel_.loader == null)) {
            return false;
        }
        if ((this.resolver == null) != (workfileCardVehicleExteriorBindingModel_.resolver == null)) {
            return false;
        }
        if ((this.delegate == null) != (workfileCardVehicleExteriorBindingModel_.delegate == null)) {
            return false;
        }
        return (this.thumbnailDelegate == null) == (workfileCardVehicleExteriorBindingModel_.thumbnailDelegate == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        ThumbnailViewModel thumbnailViewModel = this.thumbnailViewModel;
        int iHashCode2 = (iHashCode + (thumbnailViewModel != null ? thumbnailViewModel.hashCode() : 0)) * 31;
        VehicleExteriorViewModel vehicleExteriorViewModel = this.viewModel;
        return ((((((((iHashCode2 + (vehicleExteriorViewModel != null ? vehicleExteriorViewModel.hashCode() : 0)) * 31) + (this.loader != null ? 1 : 0)) * 31) + (this.resolver != null ? 1 : 0)) * 31) + (this.delegate != null ? 1 : 0)) * 31) + (this.thumbnailDelegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardVehicleExteriorBindingModel_{thumbnailViewModel=" + this.thumbnailViewModel + ", viewModel=" + this.viewModel + ", loader=" + this.loader + ", resolver=" + this.resolver + ", delegate=" + this.delegate + ", thumbnailDelegate=" + this.thumbnailDelegate + "}" + super.toString();
    }
}
