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

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardPhotosNoAdditionalPhotosBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder {
    private String noPhotosText;
    private OnModelBoundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ onBind(OnModelBoundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosNoAdditionalPhotosBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ noPhotosText(String str) {
        onMutation();
        this.noPhotosText = str;
        return this;
    }

    public String noPhotosText() {
        return this.noPhotosText;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10465id(long j) {
        super.mo10465id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10470id(Number... numberArr) {
        super.mo10470id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10466id(long j, long j2) {
        super.mo10466id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10467id(CharSequence charSequence) {
        super.mo10467id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10469id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10469id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10468id(CharSequence charSequence, long j) {
        super.mo10468id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10471layout(int i) {
        super.mo10471layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ mo10472spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10472spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ show(boolean z) {
        super.show(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_photos_no_additional_photos;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(25, this.noPhotosText);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardPhotosNoAdditionalPhotosBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        String str = this.noPhotosText;
        String str2 = ((WorkfileCardPhotosNoAdditionalPhotosBindingModel_) epoxyModel).noPhotosText;
        if (str != null) {
            if (str.equals(str2)) {
                return;
            }
        } else if (str2 == null) {
            return;
        }
        viewDataBinding.setVariable(25, this.noPhotosText);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosNoAdditionalPhotosBindingModel_ reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.noPhotosText = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardPhotosNoAdditionalPhotosBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardPhotosNoAdditionalPhotosBindingModel_ workfileCardPhotosNoAdditionalPhotosBindingModel_ = (WorkfileCardPhotosNoAdditionalPhotosBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardPhotosNoAdditionalPhotosBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardPhotosNoAdditionalPhotosBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosNoAdditionalPhotosBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosNoAdditionalPhotosBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        String str = this.noPhotosText;
        return str == null ? workfileCardPhotosNoAdditionalPhotosBindingModel_.noPhotosText == null : str.equals(workfileCardPhotosNoAdditionalPhotosBindingModel_.noPhotosText);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        String str = this.noPhotosText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardPhotosNoAdditionalPhotosBindingModel_{noPhotosText=" + this.noPhotosText + "}" + super.toString();
    }
}
