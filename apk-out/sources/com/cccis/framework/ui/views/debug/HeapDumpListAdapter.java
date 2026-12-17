package com.cccis.framework.ui.views.debug;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.framework.ui.android.ListDataSource;
import com.cccis.framework.ui.databinding.DebugToolsHeapDumpListItemBinding;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugToolsFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/ui/views/debug/HeapDumpListAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/framework/ui/views/debug/HeapDumpItem;", FirebaseAnalytics.Param.ITEMS, "", "handler", "Lcom/cccis/framework/ui/views/debug/IHeapDumpItemHandler;", "<init>", "(Ljava/util/List;Lcom/cccis/framework/ui/views/debug/IHeapDumpItemHandler;)V", "getHandler", "()Lcom/cccis/framework/ui/views/debug/IHeapDumpItemHandler;", "getView", "Landroid/view/View;", "i", "", Promotion.ACTION_VIEW, "parent", "Landroid/view/ViewGroup;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeapDumpListAdapter extends ListDataSource<HeapDumpItem> {
    private final IHeapDumpItemHandler handler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeapDumpListAdapter(List<HeapDumpItem> items, IHeapDumpItemHandler handler) {
        super(items);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handler = handler;
    }

    public final IHeapDumpItemHandler getHandler() {
        return this.handler;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup parent) {
        Intrinsics.checkNotNull(parent);
        DebugToolsHeapDumpListItemBinding debugToolsHeapDumpListItemBindingInflate = DebugToolsHeapDumpListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(debugToolsHeapDumpListItemBindingInflate, "inflate(...)");
        debugToolsHeapDumpListItemBindingInflate.setModel(getItems().get(i));
        debugToolsHeapDumpListItemBindingInflate.setHandler(this.handler);
        View root = debugToolsHeapDumpListItemBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
