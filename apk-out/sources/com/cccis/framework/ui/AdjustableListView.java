package com.cccis.framework.ui;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.api.Tracer;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\f\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J$\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0007R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/framework/ui/AdjustableListView;", "Landroid/widget/ListView;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dataSetObserver", "com/cccis/framework/ui/AdjustableListView$dataSetObserver$1", "Lcom/cccis/framework/ui/AdjustableListView$dataSetObserver$1;", "setAdapter", "", "adapter", "Landroid/widget/ListAdapter;", "recalculateHeight", "getHeightForItemViewAtPosition", "position", "getMultiViewTypeInfoMap", "", "Lcom/cccis/framework/ui/MultiViewTypeInfo;", "listAdapter", "itemCount", "_isDisposed", "", "isDisposed", "dispose", "onDispose", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdjustableListView extends ListView implements IDisposable {
    private boolean _isDisposed;
    private final AdjustableListView$dataSetObserver$1 dataSetObserver;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustableListView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustableListView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.cccis.framework.ui.AdjustableListView$dataSetObserver$1] */
    public AdjustableListView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.dataSetObserver = new DataSetObserver() { // from class: com.cccis.framework.ui.AdjustableListView$dataSetObserver$1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                this.this$0.recalculateHeight();
                this.this$0.invalidate();
            }
        };
    }

    public /* synthetic */ AdjustableListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        super.setAdapter(adapter);
        if (adapter != null) {
            recalculateHeight();
            invalidate();
            adapter.registerDataSetObserver(this.dataSetObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recalculateHeight() {
        ListAdapter adapter = getAdapter();
        Integer numValueOf = adapter != null ? Integer.valueOf(adapter.getCount()) : null;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return;
        }
        Map<Integer, MultiViewTypeInfo> multiViewTypeInfoMap = getMultiViewTypeInfoMap(adapter, numValueOf.intValue());
        Iterator<Integer> it = multiViewTypeInfoMap.keySet().iterator();
        int heightForItemViewAtPosition = 0;
        while (it.hasNext()) {
            MultiViewTypeInfo multiViewTypeInfo = (MultiViewTypeInfo) MapsKt.getValue(multiViewTypeInfoMap, Integer.valueOf(it.next().intValue()));
            heightForItemViewAtPosition += getHeightForItemViewAtPosition(multiViewTypeInfo.getPosition()) * multiViewTypeInfo.getCount();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = heightForItemViewAtPosition + (getDividerHeight() * (numValueOf.intValue() - 1));
        setLayoutParams(layoutParams);
    }

    private final int getHeightForItemViewAtPosition(int position) {
        View view = getAdapter().getView(position, null, this);
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    private final Map<Integer, MultiViewTypeInfo> getMultiViewTypeInfoMap(ListAdapter listAdapter, int itemCount) {
        TreeMap treeMap = new TreeMap();
        for (int i = 0; i < itemCount; i++) {
            int itemViewType = listAdapter.getItemViewType(i);
            if (treeMap.containsKey(Integer.valueOf(itemViewType))) {
                MultiViewTypeInfo multiViewTypeInfo = (MultiViewTypeInfo) MapsKt.getValue(treeMap, Integer.valueOf(itemViewType));
                multiViewTypeInfo.setCount(multiViewTypeInfo.getCount() + 1);
                multiViewTypeInfo.setPosition(i);
            } else {
                treeMap.put(Integer.valueOf(itemViewType), new MultiViewTypeInfo(i, 1));
            }
        }
        return treeMap;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean get_isDisposed() {
        return this._isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this._isDisposed) {
            return;
        }
        this._isDisposed = true;
        onDispose();
    }

    public final void onDispose() {
        ListAdapter adapter = getAdapter();
        if (adapter != null) {
            if (adapter instanceof IDisposable) {
                ((IDisposable) adapter).dispose();
            }
            if (adapter instanceof BaseAdapter) {
                ((BaseAdapter) adapter).notifyDataSetInvalidated();
            }
            try {
                adapter.unregisterDataSetObserver(this.dataSetObserver);
            } catch (Exception e) {
                Tracer.traceError(e, "failed to unregisterDataSetObserver", new Object[0]);
            }
            setAdapter((ListAdapter) null);
        }
        setOnItemClickListener(null);
    }
}
