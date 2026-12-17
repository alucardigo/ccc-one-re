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
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewQuickChatViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.QuickChatDelegate;

/* JADX INFO: loaded from: classes5.dex */
public class OverviewQuickchatCardBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, OverviewQuickchatCardBindingModelBuilder {
    private QuickChatDelegate delegate;
    private OnModelBoundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private OverviewQuickChatViewModel viewModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewQuickchatCardBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewQuickchatCardBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewQuickchatCardBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public /* bridge */ /* synthetic */ OverviewQuickchatCardBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public OverviewQuickchatCardBindingModel_ onBind(OnModelBoundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public OverviewQuickchatCardBindingModel_ onUnbind(OnModelUnboundListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public OverviewQuickchatCardBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public OverviewQuickchatCardBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<OverviewQuickchatCardBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public OverviewQuickchatCardBindingModel_ delegate(QuickChatDelegate quickChatDelegate) {
        onMutation();
        this.delegate = quickChatDelegate;
        return this;
    }

    public QuickChatDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    public OverviewQuickchatCardBindingModel_ viewModel(OverviewQuickChatViewModel overviewQuickChatViewModel) {
        onMutation();
        this.viewModel = overviewQuickChatViewModel;
        return this;
    }

    public OverviewQuickChatViewModel viewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10353id(long j) {
        super.mo10353id(j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10358id(Number... numberArr) {
        super.mo10358id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10354id(long j, long j2) {
        super.mo10354id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10355id(CharSequence charSequence) {
        super.mo10355id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10357id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10357id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10356id(CharSequence charSequence, long j) {
        super.mo10356id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10359layout(int i) {
        super.mo10359layout(i);
        return this;
    }

    @Override // com.cccis.cccone.OverviewQuickchatCardBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public OverviewQuickchatCardBindingModel_ mo10360spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10360spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewQuickchatCardBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public OverviewQuickchatCardBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public OverviewQuickchatCardBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_overview_quickchat_card;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(11, this.delegate);
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof OverviewQuickchatCardBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        OverviewQuickchatCardBindingModel_ overviewQuickchatCardBindingModel_ = (OverviewQuickchatCardBindingModel_) epoxyModel;
        QuickChatDelegate quickChatDelegate = this.delegate;
        if ((quickChatDelegate == null) != (overviewQuickchatCardBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, quickChatDelegate);
        }
        OverviewQuickChatViewModel overviewQuickChatViewModel = this.viewModel;
        OverviewQuickChatViewModel overviewQuickChatViewModel2 = overviewQuickchatCardBindingModel_.viewModel;
        if (overviewQuickChatViewModel != null) {
            if (overviewQuickChatViewModel.equals(overviewQuickChatViewModel2)) {
                return;
            }
        } else if (overviewQuickChatViewModel2 == null) {
            return;
        }
        viewDataBinding.setVariable(38, this.viewModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public OverviewQuickchatCardBindingModel_ reset2() {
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
        if (!(obj instanceof OverviewQuickchatCardBindingModel_) || !super.equals(obj)) {
            return false;
        }
        OverviewQuickchatCardBindingModel_ overviewQuickchatCardBindingModel_ = (OverviewQuickchatCardBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (overviewQuickchatCardBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (overviewQuickchatCardBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (overviewQuickchatCardBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (overviewQuickchatCardBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.delegate == null) != (overviewQuickchatCardBindingModel_.delegate == null)) {
            return false;
        }
        OverviewQuickChatViewModel overviewQuickChatViewModel = this.viewModel;
        return overviewQuickChatViewModel == null ? overviewQuickchatCardBindingModel_.viewModel == null : overviewQuickChatViewModel.equals(overviewQuickchatCardBindingModel_.viewModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.delegate == null ? 0 : 1)) * 31;
        OverviewQuickChatViewModel overviewQuickChatViewModel = this.viewModel;
        return iHashCode + (overviewQuickChatViewModel != null ? overviewQuickChatViewModel.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "OverviewQuickchatCardBindingModel_{delegate=" + this.delegate + ", viewModel=" + this.viewModel + "}" + super.toString();
    }
}
