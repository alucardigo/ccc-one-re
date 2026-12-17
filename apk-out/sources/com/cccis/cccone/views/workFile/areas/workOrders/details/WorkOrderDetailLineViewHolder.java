package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileWorkorderDetailLineItemBinding;
import com.cccis.framework.core.android.imaging.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailLineViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailLineViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItemViewModel;", "itemView", "Landroid/view/ViewGroup;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/IWorkOrderDeailsCommandHandler;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Landroid/view/ViewGroup;Lcom/cccis/cccone/views/workFile/areas/workOrders/details/IWorkOrderDeailsCommandHandler;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "rootLayout", "binding", "Lcom/cccis/cccone/databinding/WorkfileWorkorderDetailLineItemBinding;", "bindViewModel", "", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailLineViewHolder extends WorkOrderDetailViewHolder<WorkOrderDetailItemViewModel> {
    public static final int $stable = 8;
    private WorkfileWorkorderDetailLineItemBinding binding;
    private final IWorkOrderDeailsCommandHandler commandHandler;
    private final ImageLoader imageLoader;
    private final ViewGroup rootLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrderDetailLineViewHolder(ViewGroup itemView, IWorkOrderDeailsCommandHandler commandHandler, ImageLoader imageLoader) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.commandHandler = commandHandler;
        this.imageLoader = imageLoader;
        this.rootLayout = (ViewGroup) itemView.findViewById(R.id.layout_root);
    }

    public final ImageLoader getImageLoader() {
        return this.imageLoader;
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(WorkOrderDetailItemViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewGroup viewGroup = this.rootLayout;
        if (viewGroup != null) {
            WorkfileWorkorderDetailLineItemBinding workfileWorkorderDetailLineItemBinding = (WorkfileWorkorderDetailLineItemBinding) DataBindingUtil.bind(viewGroup);
            if (workfileWorkorderDetailLineItemBinding != null) {
                workfileWorkorderDetailLineItemBinding.setViewModel(viewModel);
                String note = viewModel.getNote();
                workfileWorkorderDetailLineItemBinding.setNoteHeight((note == null || note.length() == 0) ? 0 : -2);
                workfileWorkorderDetailLineItemBinding.setCommandHandler(this.commandHandler);
                workfileWorkorderDetailLineItemBinding.setImageLoader(this.imageLoader);
            } else {
                workfileWorkorderDetailLineItemBinding = null;
            }
            this.binding = workfileWorkorderDetailLineItemBinding;
        }
    }
}
