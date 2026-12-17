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
public class WorkfileCardPhotosDisclaimerTextBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardPhotosDisclaimerTextBindingModelBuilder {
    private OnModelBoundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosDisclaimerTextBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosDisclaimerTextBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosDisclaimerTextBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardPhotosDisclaimerTextBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public WorkfileCardPhotosDisclaimerTextBindingModel_ onBind(OnModelBoundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public WorkfileCardPhotosDisclaimerTextBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public WorkfileCardPhotosDisclaimerTextBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    public WorkfileCardPhotosDisclaimerTextBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardPhotosDisclaimerTextBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10449id(long j) {
        super.mo10465id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10454id(Number... numberArr) {
        super.mo10470id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10450id(long j, long j2) {
        super.mo10466id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10451id(CharSequence charSequence) {
        super.mo10467id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10453id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10469id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10452id(CharSequence charSequence, long j) {
        super.mo10468id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10455layout(int i) {
        super.mo10471layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardPhotosDisclaimerTextBindingModel_ mo10456spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10472spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosDisclaimerTextBindingModel_ show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosDisclaimerTextBindingModel_ show(boolean z) {
        super.show(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosDisclaimerTextBindingModel_ hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_photos_disclaimer_text;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardPhotosDisclaimerTextBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public WorkfileCardPhotosDisclaimerTextBindingModel_ reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardPhotosDisclaimerTextBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardPhotosDisclaimerTextBindingModel_ workfileCardPhotosDisclaimerTextBindingModel_ = (WorkfileCardPhotosDisclaimerTextBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardPhotosDisclaimerTextBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardPhotosDisclaimerTextBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardPhotosDisclaimerTextBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (workfileCardPhotosDisclaimerTextBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardPhotosDisclaimerTextBindingModel_{}" + super.toString();
    }
}
