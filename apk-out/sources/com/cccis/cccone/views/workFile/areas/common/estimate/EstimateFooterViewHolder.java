package com.cccis.cccone.views.workFile.areas.common.estimate;

import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileEstimateTotalsViewBinding;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateFooterViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateLineViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateFooterViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateFooterViewModel;", "itemView", "Landroid/view/ViewGroup;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateCommandHandler;", "<init>", "(Landroid/view/ViewGroup;Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateCommandHandler;)V", "getCommandHandler", "()Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateCommandHandler;", "rootLayout", "getRootLayout", "()Landroid/view/ViewGroup;", "binding", "Lcom/cccis/cccone/databinding/WorkfileEstimateTotalsViewBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/WorkfileEstimateTotalsViewBinding;", "setBinding", "(Lcom/cccis/cccone/databinding/WorkfileEstimateTotalsViewBinding;)V", "bindViewModel", "", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateFooterViewHolder extends EstimateViewHolder<EstimateFooterViewModel> {
    public static final int $stable = 8;
    private WorkfileEstimateTotalsViewBinding binding;
    private final IEstimateCommandHandler commandHandler;
    private final ViewGroup rootLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateFooterViewHolder(ViewGroup itemView, IEstimateCommandHandler iEstimateCommandHandler) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.commandHandler = iEstimateCommandHandler;
        this.rootLayout = (ViewGroup) itemView.findViewById(R.id.layout_root);
    }

    public final IEstimateCommandHandler getCommandHandler() {
        return this.commandHandler;
    }

    public final ViewGroup getRootLayout() {
        return this.rootLayout;
    }

    public final WorkfileEstimateTotalsViewBinding getBinding() {
        return this.binding;
    }

    public final void setBinding(WorkfileEstimateTotalsViewBinding workfileEstimateTotalsViewBinding) {
        this.binding = workfileEstimateTotalsViewBinding;
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(EstimateFooterViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewGroup viewGroup = this.rootLayout;
        if (viewGroup != null) {
            WorkfileEstimateTotalsViewBinding workfileEstimateTotalsViewBinding = (WorkfileEstimateTotalsViewBinding) DataBindingUtil.bind(viewGroup);
            if (workfileEstimateTotalsViewBinding != null) {
                workfileEstimateTotalsViewBinding.setViewModel(viewModel.getEstimateViewModel());
            } else {
                workfileEstimateTotalsViewBinding = null;
            }
            this.binding = workfileEstimateTotalsViewBinding;
        }
    }
}
