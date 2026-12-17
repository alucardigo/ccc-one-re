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
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardPhotosVehicleBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardPhotosVehicleBindingModelBuilder {
    private PhotosCardDelegate delegate;
    private ImageLoader imageLoader;
    private OnModelBoundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private AttachmentResourceResolver resolver;
    private VehiclePhotosViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosVehicleBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosVehicleBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosVehicleBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosVehicleBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ onBind(OnModelBoundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosVehicleBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ viewModel(VehiclePhotosViewModel vehiclePhotosViewModel) {
        onMutation();
        this.viewModel = vehiclePhotosViewModel;
        return this;
    }

    public VehiclePhotosViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ imageLoader(ImageLoader imageLoader) {
        onMutation();
        this.imageLoader = imageLoader;
        return this;
    }

    public ImageLoader imageLoader() {
        return this.imageLoader;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ resolver(AttachmentResourceResolver attachmentResourceResolver) {
        onMutation();
        this.resolver = attachmentResourceResolver;
        return this;
    }

    public AttachmentResourceResolver resolver() {
        return this.resolver;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    public WorkfileCardPhotosVehicleBindingModel_ delegate(PhotosCardDelegate photosCardDelegate) {
        onMutation();
        this.delegate = photosCardDelegate;
        return this;
    }

    public PhotosCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10473id(long j) {
        super.mo10473id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10478id(Number... numberArr) {
        super.mo10478id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10474id(long j, long j2) {
        super.mo10474id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10475id(CharSequence charSequence) {
        super.mo10475id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10477id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10477id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10476id(CharSequence charSequence, long j) {
        super.mo10476id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10479layout(int i) {
        super.mo10479layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosVehicleBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosVehicleBindingModel_ mo10480spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10480spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardPhotosVehicleBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardPhotosVehicleBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardPhotosVehicleBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_photos_vehicle;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(38, this.viewModel);
        viewDataBinding.setVariable(20, this.imageLoader);
        viewDataBinding.setVariable(33, this.resolver);
        viewDataBinding.setVariable(11, this.delegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardPhotosVehicleBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardPhotosVehicleBindingModel_ workfileCardPhotosVehicleBindingModel_ = (WorkfileCardPhotosVehicleBindingModel_) epoxyModel;
        VehiclePhotosViewModel vehiclePhotosViewModel = this.viewModel;
        if (vehiclePhotosViewModel == null ? workfileCardPhotosVehicleBindingModel_.viewModel != null : !vehiclePhotosViewModel.equals(workfileCardPhotosVehicleBindingModel_.viewModel)) {
            viewDataBinding.setVariable(38, this.viewModel);
        }
        ImageLoader imageLoader = this.imageLoader;
        if ((imageLoader == null) != (workfileCardPhotosVehicleBindingModel_.imageLoader == null)) {
            viewDataBinding.setVariable(20, imageLoader);
        }
        AttachmentResourceResolver attachmentResourceResolver = this.resolver;
        if ((attachmentResourceResolver == null) != (workfileCardPhotosVehicleBindingModel_.resolver == null)) {
            viewDataBinding.setVariable(33, attachmentResourceResolver);
        }
        PhotosCardDelegate photosCardDelegate = this.delegate;
        if ((photosCardDelegate == null) != (workfileCardPhotosVehicleBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, photosCardDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardPhotosVehicleBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.viewModel = null;
        this.imageLoader = null;
        this.resolver = null;
        this.delegate = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardPhotosVehicleBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardPhotosVehicleBindingModel_ workfileCardPhotosVehicleBindingModel_ = (WorkfileCardPhotosVehicleBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardPhotosVehicleBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardPhotosVehicleBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosVehicleBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosVehicleBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        VehiclePhotosViewModel vehiclePhotosViewModel = this.viewModel;
        if (vehiclePhotosViewModel == null ? workfileCardPhotosVehicleBindingModel_.viewModel != null : !vehiclePhotosViewModel.equals(workfileCardPhotosVehicleBindingModel_.viewModel)) {
            return false;
        }
        if ((this.imageLoader == null) != (workfileCardPhotosVehicleBindingModel_.imageLoader == null)) {
            return false;
        }
        if ((this.resolver == null) != (workfileCardPhotosVehicleBindingModel_.resolver == null)) {
            return false;
        }
        return (this.delegate == null) == (workfileCardPhotosVehicleBindingModel_.delegate == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        VehiclePhotosViewModel vehiclePhotosViewModel = this.viewModel;
        return ((((((iHashCode + (vehiclePhotosViewModel != null ? vehiclePhotosViewModel.hashCode() : 0)) * 31) + (this.imageLoader != null ? 1 : 0)) * 31) + (this.resolver != null ? 1 : 0)) * 31) + (this.delegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardPhotosVehicleBindingModel_{viewModel=" + this.viewModel + ", imageLoader=" + this.imageLoader + ", resolver=" + this.resolver + ", delegate=" + this.delegate + "}" + super.toString();
    }
}
