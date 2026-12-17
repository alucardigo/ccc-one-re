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
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class OverviewInsuranceCardBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, OverviewInsuranceCardBindingModelBuilder {
    private ContactCardDelegate delegate;
    private OnModelBoundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private OverviewInsuranceViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewInsuranceCardBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewInsuranceCardBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewInsuranceCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewInsuranceCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public OverviewInsuranceCardBindingModel_ onBind(OnModelBoundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public OverviewInsuranceCardBindingModel_ onUnbind(OnModelUnboundListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public OverviewInsuranceCardBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public OverviewInsuranceCardBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<OverviewInsuranceCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public OverviewInsuranceCardBindingModel_ delegate(ContactCardDelegate contactCardDelegate) {
        onMutation();
        this.delegate = contactCardDelegate;
        return this;
    }

    public ContactCardDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    public OverviewInsuranceCardBindingModel_ viewModel(OverviewInsuranceViewModel overviewInsuranceViewModel) {
        onMutation();
        this.viewModel = overviewInsuranceViewModel;
        return this;
    }

    public OverviewInsuranceViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10337id(long j) {
        super.mo10337id(j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10342id(Number... numberArr) {
        super.mo10342id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10338id(long j, long j2) {
        super.mo10338id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10339id(CharSequence charSequence) {
        super.mo10339id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10341id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10341id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10340id(CharSequence charSequence, long j) {
        super.mo10340id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10343layout(int i) {
        super.mo10343layout(i);
        return this;
    }

    @Override // com.cccis.cccone.OverviewInsuranceCardBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public OverviewInsuranceCardBindingModel_ mo10344spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10344spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewInsuranceCardBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewInsuranceCardBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public OverviewInsuranceCardBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_overview_insurance_card;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(11, this.delegate);
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof OverviewInsuranceCardBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        OverviewInsuranceCardBindingModel_ overviewInsuranceCardBindingModel_ = (OverviewInsuranceCardBindingModel_) epoxyModel;
        ContactCardDelegate contactCardDelegate = this.delegate;
        if ((contactCardDelegate == null) != (overviewInsuranceCardBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, contactCardDelegate);
        }
        OverviewInsuranceViewModel overviewInsuranceViewModel = this.viewModel;
        OverviewInsuranceViewModel overviewInsuranceViewModel2 = overviewInsuranceCardBindingModel_.viewModel;
        if (overviewInsuranceViewModel != null) {
            if (overviewInsuranceViewModel.equals(overviewInsuranceViewModel2)) {
                return;
            }
        } else if (overviewInsuranceViewModel2 == null) {
            return;
        }
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public OverviewInsuranceCardBindingModel_ reset2() {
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
        if (!(obj instanceof OverviewInsuranceCardBindingModel_) || !super.equals(obj)) {
            return false;
        }
        OverviewInsuranceCardBindingModel_ overviewInsuranceCardBindingModel_ = (OverviewInsuranceCardBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (overviewInsuranceCardBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (overviewInsuranceCardBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (overviewInsuranceCardBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (overviewInsuranceCardBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.delegate == null) != (overviewInsuranceCardBindingModel_.delegate == null)) {
            return false;
        }
        OverviewInsuranceViewModel overviewInsuranceViewModel = this.viewModel;
        return overviewInsuranceViewModel == null ? overviewInsuranceCardBindingModel_.viewModel == null : overviewInsuranceViewModel.equals(overviewInsuranceCardBindingModel_.viewModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.delegate == null ? 0 : 1)) * 31;
        OverviewInsuranceViewModel overviewInsuranceViewModel = this.viewModel;
        return iHashCode + (overviewInsuranceViewModel != null ? overviewInsuranceViewModel.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "OverviewInsuranceCardBindingModel_{delegate=" + this.delegate + ", viewModel=" + this.viewModel + "}" + super.toString();
    }
}
