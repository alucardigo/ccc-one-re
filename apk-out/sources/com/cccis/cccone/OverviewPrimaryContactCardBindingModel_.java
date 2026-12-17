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
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewPrimaryContactViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class OverviewPrimaryContactCardBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, OverviewPrimaryContactCardBindingModelBuilder {
    private ContactCardDelegate delegate;
    private OnModelBoundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private OverviewPrimaryContactViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewPrimaryContactCardBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewPrimaryContactCardBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewPrimaryContactCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewPrimaryContactCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public OverviewPrimaryContactCardBindingModel_ onBind(OnModelBoundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public OverviewPrimaryContactCardBindingModel_ onUnbind(OnModelUnboundListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public OverviewPrimaryContactCardBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public OverviewPrimaryContactCardBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<OverviewPrimaryContactCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public OverviewPrimaryContactCardBindingModel_ delegate(ContactCardDelegate contactCardDelegate) {
        onMutation();
        this.delegate = contactCardDelegate;
        return this;
    }

    public ContactCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    public OverviewPrimaryContactCardBindingModel_ viewModel(OverviewPrimaryContactViewModel overviewPrimaryContactViewModel) {
        onMutation();
        this.viewModel = overviewPrimaryContactViewModel;
        return this;
    }

    public OverviewPrimaryContactViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10345id(long j) {
        super.mo10345id(j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10350id(Number... numberArr) {
        super.mo10350id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10346id(long j, long j2) {
        super.mo10346id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10347id(CharSequence charSequence) {
        super.mo10347id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10349id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10349id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10348id(CharSequence charSequence, long j) {
        super.mo10348id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10351layout(int i) {
        super.mo10351layout(i);
        return this;
    }

    @Override // com.cccis.cccone.OverviewPrimaryContactCardBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public OverviewPrimaryContactCardBindingModel_ mo10352spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10352spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewPrimaryContactCardBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewPrimaryContactCardBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public OverviewPrimaryContactCardBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_overview_primary_contact_card;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(11, this.delegate);
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof OverviewPrimaryContactCardBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        OverviewPrimaryContactCardBindingModel_ overviewPrimaryContactCardBindingModel_ = (OverviewPrimaryContactCardBindingModel_) epoxyModel;
        ContactCardDelegate contactCardDelegate = this.delegate;
        if ((contactCardDelegate == null) != (overviewPrimaryContactCardBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, contactCardDelegate);
        }
        OverviewPrimaryContactViewModel overviewPrimaryContactViewModel = this.viewModel;
        if ((overviewPrimaryContactViewModel == null) != (overviewPrimaryContactCardBindingModel_.viewModel == null)) {
            viewDataBinding.setVariable(38, overviewPrimaryContactViewModel);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public OverviewPrimaryContactCardBindingModel_ reset2() {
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
        if (!(obj instanceof OverviewPrimaryContactCardBindingModel_) || !super.equals(obj)) {
            return false;
        }
        OverviewPrimaryContactCardBindingModel_ overviewPrimaryContactCardBindingModel_ = (OverviewPrimaryContactCardBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (overviewPrimaryContactCardBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (overviewPrimaryContactCardBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (overviewPrimaryContactCardBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (overviewPrimaryContactCardBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.delegate == null) != (overviewPrimaryContactCardBindingModel_.delegate == null)) {
            return false;
        }
        return (this.viewModel == null) == (overviewPrimaryContactCardBindingModel_.viewModel == null);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.delegate != null ? 1 : 0)) * 31) + (this.viewModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "OverviewPrimaryContactCardBindingModel_{delegate=" + this.delegate + ", viewModel=" + this.viewModel + "}" + super.toString();
    }
}
