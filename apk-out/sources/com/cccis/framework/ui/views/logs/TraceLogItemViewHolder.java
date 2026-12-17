package com.cccis.framework.ui.views.logs;

import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.ui.databinding.TraceLogListItemBinding;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraceLogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/ui/views/logs/TraceLogItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Promotion.ACTION_VIEW, "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "binding", "Lcom/cccis/framework/ui/databinding/TraceLogListItemBinding;", "root", "getRoot", "()Landroid/view/View;", "bind", "", "viewModel", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/ui/views/logs/OnItemClickListener;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TraceLogItemViewHolder extends RecyclerView.ViewHolder {
    private final TraceLogListItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceLogItemViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        ViewDataBinding viewDataBindingBind = DataBindingUtil.bind(view);
        Intrinsics.checkNotNull(viewDataBindingBind);
        this.binding = (TraceLogListItemBinding) viewDataBindingBind;
    }

    public final View getRoot() {
        View root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void bind(final ITraceLogItem viewModel, final OnItemClickListener<ITraceLogItem> listener) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.binding.setModel(viewModel);
        getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.views.logs.TraceLogItemViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TraceLogItemViewHolder.bind$lambda$0(listener, viewModel, view);
            }
        });
    }

    static final void bind$lambda$0(OnItemClickListener onItemClickListener, ITraceLogItem iTraceLogItem, View view) {
        if (onItemClickListener != null) {
            onItemClickListener.onItemClicked(iTraceLogItem);
        }
    }
}
