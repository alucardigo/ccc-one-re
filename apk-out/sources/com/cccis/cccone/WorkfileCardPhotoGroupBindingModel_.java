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
import com.cccis.cccone.views.workFile.areas.photos.controls.PhotoGroup;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardPhotoGroupBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardPhotoGroupBindingModelBuilder {
    private PhotosCardDelegate delegate;
    private ImageLoader imageLoader;
    private OnModelBoundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private PhotoGroup photosGroup;
    private AttachmentResourceResolver resolver;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotoGroupBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotoGroupBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotoGroupBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotoGroupBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ onBind(OnModelBoundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotoGroupBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ photosGroup(PhotoGroup photoGroup) {
        onMutation();
        this.photosGroup = photoGroup;
        return this;
    }

    public PhotoGroup photosGroup() {
        return this.photosGroup;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ imageLoader(ImageLoader imageLoader) {
        onMutation();
        this.imageLoader = imageLoader;
        return this;
    }

    public ImageLoader imageLoader() {
        return this.imageLoader;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ resolver(AttachmentResourceResolver attachmentResourceResolver) {
        onMutation();
        this.resolver = attachmentResourceResolver;
        return this;
    }

    public AttachmentResourceResolver resolver() {
        return this.resolver;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    public WorkfileCardPhotoGroupBindingModel_ delegate(PhotosCardDelegate photosCardDelegate) {
        onMutation();
        this.delegate = photosCardDelegate;
        return this;
    }

    public PhotosCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10385id(long j) {
        super.mo10385id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10390id(Number... numberArr) {
        super.mo10390id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10386id(long j, long j2) {
        super.mo10386id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10387id(CharSequence charSequence) {
        super.mo10387id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10389id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10389id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10388id(CharSequence charSequence, long j) {
        super.mo10388id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10391layout(int i) {
        super.mo10391layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotoGroupBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotoGroupBindingModel_ mo10392spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10392spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardPhotoGroupBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardPhotoGroupBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardPhotoGroupBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_photo_group;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(31, this.photosGroup);
        viewDataBinding.setVariable(20, this.imageLoader);
        viewDataBinding.setVariable(33, this.resolver);
        viewDataBinding.setVariable(11, this.delegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardPhotoGroupBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardPhotoGroupBindingModel_ workfileCardPhotoGroupBindingModel_ = (WorkfileCardPhotoGroupBindingModel_) epoxyModel;
        PhotoGroup photoGroup = this.photosGroup;
        if (photoGroup == null ? workfileCardPhotoGroupBindingModel_.photosGroup != null : !photoGroup.equals(workfileCardPhotoGroupBindingModel_.photosGroup)) {
            viewDataBinding.setVariable(31, this.photosGroup);
        }
        ImageLoader imageLoader = this.imageLoader;
        if ((imageLoader == null) != (workfileCardPhotoGroupBindingModel_.imageLoader == null)) {
            viewDataBinding.setVariable(20, imageLoader);
        }
        AttachmentResourceResolver attachmentResourceResolver = this.resolver;
        if ((attachmentResourceResolver == null) != (workfileCardPhotoGroupBindingModel_.resolver == null)) {
            viewDataBinding.setVariable(33, attachmentResourceResolver);
        }
        PhotosCardDelegate photosCardDelegate = this.delegate;
        if ((photosCardDelegate == null) != (workfileCardPhotoGroupBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, photosCardDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardPhotoGroupBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.photosGroup = null;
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
        if (!(obj instanceof WorkfileCardPhotoGroupBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardPhotoGroupBindingModel_ workfileCardPhotoGroupBindingModel_ = (WorkfileCardPhotoGroupBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardPhotoGroupBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardPhotoGroupBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotoGroupBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotoGroupBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        PhotoGroup photoGroup = this.photosGroup;
        if (photoGroup == null ? workfileCardPhotoGroupBindingModel_.photosGroup != null : !photoGroup.equals(workfileCardPhotoGroupBindingModel_.photosGroup)) {
            return false;
        }
        if ((this.imageLoader == null) != (workfileCardPhotoGroupBindingModel_.imageLoader == null)) {
            return false;
        }
        if ((this.resolver == null) != (workfileCardPhotoGroupBindingModel_.resolver == null)) {
            return false;
        }
        return (this.delegate == null) == (workfileCardPhotoGroupBindingModel_.delegate == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        PhotoGroup photoGroup = this.photosGroup;
        return ((((((iHashCode + (photoGroup != null ? photoGroup.hashCode() : 0)) * 31) + (this.imageLoader != null ? 1 : 0)) * 31) + (this.resolver != null ? 1 : 0)) * 31) + (this.delegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardPhotoGroupBindingModel_{photosGroup=" + this.photosGroup + ", imageLoader=" + this.imageLoader + ", resolver=" + this.resolver + ", delegate=" + this.delegate + "}" + super.toString();
    }
}
