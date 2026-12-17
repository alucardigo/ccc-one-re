package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileWorkorderDetailHeaderBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailLineViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailHeaderViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailHeaderViewModel;", "itemView", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "rootLayout", "binding", "Lcom/cccis/cccone/databinding/WorkfileWorkorderDetailHeaderBinding;", "bindViewModel", "", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailHeaderViewHolder extends WorkOrderDetailViewHolder<WorkOrderDetailHeaderViewModel> {
    public static final int $stable = 8;
    private WorkfileWorkorderDetailHeaderBinding binding;
    private final ViewGroup rootLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailHeaderViewHolder(ViewGroup itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.rootLayout = (ViewGroup) itemView.findViewById(R.id.layout_root);
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(WorkOrderDetailHeaderViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewGroup viewGroup = this.rootLayout;
        if (viewGroup != null) {
            WorkfileWorkorderDetailHeaderBinding workfileWorkorderDetailHeaderBinding = (WorkfileWorkorderDetailHeaderBinding) DataBindingUtil.bind(viewGroup);
            if (workfileWorkorderDetailHeaderBinding != null) {
                workfileWorkorderDetailHeaderBinding.setViewModel(viewModel);
            } else {
                workfileWorkorderDetailHeaderBinding = null;
            }
            this.binding = workfileWorkorderDetailHeaderBinding;
        }
    }
}
