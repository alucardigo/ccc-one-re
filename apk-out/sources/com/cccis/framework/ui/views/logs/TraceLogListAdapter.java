package com.cccis.framework.ui.views.logs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraceLogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/ui/views/logs/TraceLogListAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", FirebaseAnalytics.Param.ITEMS, "", "onItemClickListener", "Lcom/cccis/framework/ui/views/logs/OnItemClickListener;", "<init>", "(Ljava/util/List;Lcom/cccis/framework/ui/views/logs/OnItemClickListener;)V", "getView", "Landroid/view/View;", "i", "", Promotion.ACTION_VIEW, "parent", "Landroid/view/ViewGroup;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TraceLogListAdapter extends ListDataSource<ITraceLogItem> {
    private final OnItemClickListener<ITraceLogItem> onItemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceLogListAdapter(List<? extends ITraceLogItem> items, OnItemClickListener<ITraceLogItem> onItemClickListener) {
        super(items);
        Intrinsics.checkNotNullParameter(items, "items");
        this.onItemClickListener = onItemClickListener;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup parent) {
        if (view == null) {
            Intrinsics.checkNotNull(parent);
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.trace_log_list_item, (ViewGroup) null, false);
        }
        Intrinsics.checkNotNull(view);
        TraceLogItemViewHolder traceLogItemViewHolder = new TraceLogItemViewHolder(view);
        if (getItems().size() >= i) {
            ITraceLogItem iTraceLogItem = getItems().get(i);
            Intrinsics.checkNotNullExpressionValue(iTraceLogItem, "get(...)");
            traceLogItemViewHolder.bind(iTraceLogItem, this.onItemClickListener);
        }
        return traceLogItemViewHolder.getRoot();
    }
}
