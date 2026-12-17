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
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardPhotosAdditionalHeaderBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardPhotosAdditionalHeaderBindingModelBuilder {
    private boolean addFromLibraryButtonIsVisible;
    private PhotosCardDelegate delegate;
    private ImageLoader imageLoader;
    private OnModelBoundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private String title;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosAdditionalHeaderBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ onBind(OnModelBoundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosAdditionalHeaderBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ title(String str) {
        onMutation();
        this.title = str;
        return this;
    }

    public String title() {
        return this.title;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ addFromLibraryButtonIsVisible(boolean z) {
        onMutation();
        this.addFromLibraryButtonIsVisible = z;
        return this;
    }

    public boolean addFromLibraryButtonIsVisible() {
        return this.addFromLibraryButtonIsVisible;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ imageLoader(ImageLoader imageLoader) {
        onMutation();
        this.imageLoader = imageLoader;
        return this;
    }

    public ImageLoader imageLoader() {
        return this.imageLoader;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ delegate(PhotosCardDelegate photosCardDelegate) {
        onMutation();
        this.delegate = photosCardDelegate;
        return this;
    }

    public PhotosCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10409id(long j) {
        super.mo10409id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10414id(Number... numberArr) {
        super.mo10414id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10410id(long j, long j2) {
        super.mo10410id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10411id(CharSequence charSequence) {
        super.mo10411id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10413id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10413id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10412id(CharSequence charSequence, long j) {
        super.mo10412id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10415layout(int i) {
        super.mo10415layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ mo10416spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10416spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_photos_additional_header;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(37, this.title);
        viewDataBinding.setVariable(2, Boolean.valueOf(this.addFromLibraryButtonIsVisible));
        viewDataBinding.setVariable(20, this.imageLoader);
        viewDataBinding.setVariable(11, this.delegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardPhotosAdditionalHeaderBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardPhotosAdditionalHeaderBindingModel_ workfileCardPhotosAdditionalHeaderBindingModel_ = (WorkfileCardPhotosAdditionalHeaderBindingModel_) epoxyModel;
        String str = this.title;
        if (str == null ? workfileCardPhotosAdditionalHeaderBindingModel_.title != null : !str.equals(workfileCardPhotosAdditionalHeaderBindingModel_.title)) {
            viewDataBinding.setVariable(37, this.title);
        }
        boolean z = this.addFromLibraryButtonIsVisible;
        if (z != workfileCardPhotosAdditionalHeaderBindingModel_.addFromLibraryButtonIsVisible) {
            viewDataBinding.setVariable(2, Boolean.valueOf(z));
        }
        ImageLoader imageLoader = this.imageLoader;
        if ((imageLoader == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.imageLoader == null)) {
            viewDataBinding.setVariable(20, imageLoader);
        }
        PhotosCardDelegate photosCardDelegate = this.delegate;
        if ((photosCardDelegate == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, photosCardDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardPhotosAdditionalHeaderBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.title = null;
        this.addFromLibraryButtonIsVisible = false;
        this.imageLoader = null;
        this.delegate = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardPhotosAdditionalHeaderBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardPhotosAdditionalHeaderBindingModel_ workfileCardPhotosAdditionalHeaderBindingModel_ = (WorkfileCardPhotosAdditionalHeaderBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        String str = this.title;
        if (str == null ? workfileCardPhotosAdditionalHeaderBindingModel_.title != null : !str.equals(workfileCardPhotosAdditionalHeaderBindingModel_.title)) {
            return false;
        }
        if (this.addFromLibraryButtonIsVisible != workfileCardPhotosAdditionalHeaderBindingModel_.addFromLibraryButtonIsVisible) {
            return false;
        }
        if ((this.imageLoader == null) != (workfileCardPhotosAdditionalHeaderBindingModel_.imageLoader == null)) {
            return false;
        }
        return (this.delegate == null) == (workfileCardPhotosAdditionalHeaderBindingModel_.delegate == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        String str = this.title;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.addFromLibraryButtonIsVisible ? 1 : 0)) * 31) + (this.imageLoader != null ? 1 : 0)) * 31) + (this.delegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardPhotosAdditionalHeaderBindingModel_{title=" + this.title + ", addFromLibraryButtonIsVisible=" + this.addFromLibraryButtonIsVisible + ", imageLoader=" + this.imageLoader + ", delegate=" + this.delegate + "}" + super.toString();
    }
}
