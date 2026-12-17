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
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class OverviewContactCardBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, OverviewContactCardBindingModelBuilder {
    private ContactCardDelegate delegate;
    private OnModelBoundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private ContactCardViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewContactCardBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewContactCardBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewContactCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewContactCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public OverviewContactCardBindingModel_ onBind(OnModelBoundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public OverviewContactCardBindingModel_ onUnbind(OnModelUnboundListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public OverviewContactCardBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public OverviewContactCardBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<OverviewContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public OverviewContactCardBindingModel_ delegate(ContactCardDelegate contactCardDelegate) {
        onMutation();
        this.delegate = contactCardDelegate;
        return this;
    }

    public ContactCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    public OverviewContactCardBindingModel_ viewModel(ContactCardViewModel contactCardViewModel) {
        onMutation();
        this.viewModel = contactCardViewModel;
        return this;
    }

    public ContactCardViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10329id(long j) {
        super.mo10329id(j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10334id(Number... numberArr) {
        super.mo10334id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10330id(long j, long j2) {
        super.mo10330id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10331id(CharSequence charSequence) {
        super.mo10331id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10333id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10333id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10332id(CharSequence charSequence, long j) {
        super.mo10332id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10335layout(int i) {
        super.mo10335layout(i);
        return this;
    }

    @Override // com.cccis.cccone.OverviewContactCardBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public OverviewContactCardBindingModel_ mo10336spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10336spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewContactCardBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewContactCardBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public OverviewContactCardBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_overview_contact_card;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(11, this.delegate);
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof OverviewContactCardBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        OverviewContactCardBindingModel_ overviewContactCardBindingModel_ = (OverviewContactCardBindingModel_) epoxyModel;
        ContactCardDelegate contactCardDelegate = this.delegate;
        if ((contactCardDelegate == null) != (overviewContactCardBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, contactCardDelegate);
        }
        ContactCardViewModel contactCardViewModel = this.viewModel;
        if ((contactCardViewModel == null) != (overviewContactCardBindingModel_.viewModel == null)) {
            viewDataBinding.setVariable(38, contactCardViewModel);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public OverviewContactCardBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.delegate = null;
        this.viewModel = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OverviewContactCardBindingModel_) || !super.equals(obj)) {
            return false;
        }
        OverviewContactCardBindingModel_ overviewContactCardBindingModel_ = (OverviewContactCardBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (overviewContactCardBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (overviewContactCardBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (overviewContactCardBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (overviewContactCardBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.delegate == null) != (overviewContactCardBindingModel_.delegate == null)) {
            return false;
        }
        return (this.viewModel == null) == (overviewContactCardBindingModel_.viewModel == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.delegate != null ? 1 : 0)) * 31) + (this.viewModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "OverviewContactCardBindingModel_{delegate=" + this.delegate + ", viewModel=" + this.viewModel + "}" + super.toString();
    }
}
