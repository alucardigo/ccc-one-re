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
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardVehicleLicenseBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardVehicleLicenseBindingModelBuilder {
    private VehicleLicenseCardDelegate delegate;
    private ImageLoader imageLoader;
    private OnModelBoundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private AttachmentResourceResolver resolver;
    private ThumbnailDelegate thumbnailDelegate;
    private VehicleLicenseViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleLicenseBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleLicenseBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleLicenseBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardVehicleLicenseBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ onBind(OnModelBoundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardVehicleLicenseBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ viewModel(VehicleLicenseViewModel vehicleLicenseViewModel) {
        onMutation();
        this.viewModel = vehicleLicenseViewModel;
        return this;
    }

    public VehicleLicenseViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ imageLoader(ImageLoader imageLoader) {
        onMutation();
        this.imageLoader = imageLoader;
        return this;
    }

    public ImageLoader imageLoader() {
        return this.imageLoader;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ resolver(AttachmentResourceResolver attachmentResourceResolver) {
        onMutation();
        this.resolver = attachmentResourceResolver;
        return this;
    }

    public AttachmentResourceResolver resolver() {
        return this.resolver;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ delegate(VehicleLicenseCardDelegate vehicleLicenseCardDelegate) {
        onMutation();
        this.delegate = vehicleLicenseCardDelegate;
        return this;
    }

    public VehicleLicenseCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    public WorkfileCardVehicleLicenseBindingModel_ thumbnailDelegate(ThumbnailDelegate thumbnailDelegate) {
        onMutation();
        this.thumbnailDelegate = thumbnailDelegate;
        return this;
    }

    public ThumbnailDelegate thumbnailDelegate() {
        return this.thumbnailDelegate;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10529id(long j) {
        super.mo10529id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10534id(Number... numberArr) {
        super.mo10534id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10530id(long j, long j2) {
        super.mo10530id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10531id(CharSequence charSequence) {
        super.mo10531id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10533id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10533id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10532id(CharSequence charSequence, long j) {
        super.mo10532id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10535layout(int i) {
        super.mo10535layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardVehicleLicenseBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardVehicleLicenseBindingModel_ mo10536spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10536spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleLicenseBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardVehicleLicenseBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardVehicleLicenseBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_vehicle_license;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(38, this.viewModel);
        viewDataBinding.setVariable(20, this.imageLoader);
        viewDataBinding.setVariable(33, this.resolver);
        viewDataBinding.setVariable(11, this.delegate);
        viewDataBinding.setVariable(35, this.thumbnailDelegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardVehicleLicenseBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardVehicleLicenseBindingModel_ workfileCardVehicleLicenseBindingModel_ = (WorkfileCardVehicleLicenseBindingModel_) epoxyModel;
        VehicleLicenseViewModel vehicleLicenseViewModel = this.viewModel;
        if (vehicleLicenseViewModel == null ? workfileCardVehicleLicenseBindingModel_.viewModel != null : !vehicleLicenseViewModel.equals(workfileCardVehicleLicenseBindingModel_.viewModel)) {
            viewDataBinding.setVariable(38, this.viewModel);
        }
        ImageLoader imageLoader = this.imageLoader;
        if ((imageLoader == null) != (workfileCardVehicleLicenseBindingModel_.imageLoader == null)) {
            viewDataBinding.setVariable(20, imageLoader);
        }
        AttachmentResourceResolver attachmentResourceResolver = this.resolver;
        if ((attachmentResourceResolver == null) != (workfileCardVehicleLicenseBindingModel_.resolver == null)) {
            viewDataBinding.setVariable(33, attachmentResourceResolver);
        }
        VehicleLicenseCardDelegate vehicleLicenseCardDelegate = this.delegate;
        if ((vehicleLicenseCardDelegate == null) != (workfileCardVehicleLicenseBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, vehicleLicenseCardDelegate);
        }
        ThumbnailDelegate thumbnailDelegate = this.thumbnailDelegate;
        if ((thumbnailDelegate == null) != (workfileCardVehicleLicenseBindingModel_.thumbnailDelegate == null)) {
            viewDataBinding.setVariable(35, thumbnailDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardVehicleLicenseBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.viewModel = null;
        this.imageLoader = null;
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
        if (!(obj instanceof WorkfileCardVehicleLicenseBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardVehicleLicenseBindingModel_ workfileCardVehicleLicenseBindingModel_ = (WorkfileCardVehicleLicenseBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardVehicleLicenseBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardVehicleLicenseBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleLicenseBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardVehicleLicenseBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        VehicleLicenseViewModel vehicleLicenseViewModel = this.viewModel;
        if (vehicleLicenseViewModel == null ? workfileCardVehicleLicenseBindingModel_.viewModel != null : !vehicleLicenseViewModel.equals(workfileCardVehicleLicenseBindingModel_.viewModel)) {
            return false;
        }
        if ((this.imageLoader == null) != (workfileCardVehicleLicenseBindingModel_.imageLoader == null)) {
            return false;
        }
        if ((this.resolver == null) != (workfileCardVehicleLicenseBindingModel_.resolver == null)) {
            return false;
        }
        if ((this.delegate == null) != (workfileCardVehicleLicenseBindingModel_.delegate == null)) {
            return false;
        }
        return (this.thumbnailDelegate == null) == (workfileCardVehicleLicenseBindingModel_.thumbnailDelegate == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        VehicleLicenseViewModel vehicleLicenseViewModel = this.viewModel;
        return ((((((((iHashCode + (vehicleLicenseViewModel != null ? vehicleLicenseViewModel.hashCode() : 0)) * 31) + (this.imageLoader != null ? 1 : 0)) * 31) + (this.resolver != null ? 1 : 0)) * 31) + (this.delegate != null ? 1 : 0)) * 31) + (this.thumbnailDelegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardVehicleLicenseBindingModel_{viewModel=" + this.viewModel + ", imageLoader=" + this.imageLoader + ", resolver=" + this.resolver + ", delegate=" + this.delegate + ", thumbnailDelegate=" + this.thumbnailDelegate + "}" + super.toString();
    }
}
