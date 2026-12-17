package com.cccis.framework.ui.android;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ContractUtils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ListDataSource<TItem> extends BaseAdapter implements IDisposable {
    private static final Object syncRoot = new Object();
    private volatile boolean disposed;
    private List<TItem> items;
    private TItem selectedItem;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public abstract View getView(int i, View view, ViewGroup viewGroup);

    protected void onDispose() {
    }

    public ListDataSource(List<TItem> list) {
        this.items = list;
    }

    public Object getSyncRoot() {
        return syncRoot;
    }

    public void updateItems(List<TItem> list) {
        setItems(list);
        notifyDataSetChanged();
    }

    protected final void setItems(List<TItem> list) {
        this.items = list;
    }

    public List<TItem> getItems() {
        return this.items;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return getItems().size();
    }

    public final int getItemCount() {
        return getCount();
    }

    @Override // android.widget.Adapter
    public final TItem getItem(int i) {
        return getItems().get(i);
    }

    public final TItem requireItem(int i) {
        return (TItem) ContractUtils.requireNotNull(getItem(i));
    }

    public void setSelectedItem(TItem titem) {
        this.selectedItem = titem;
    }

    public TItem getSelectedItem() {
        return this.selectedItem;
    }

    public final int getSelectedItemIndex() {
        if (this.selectedItem == null) {
            return -1;
        }
        synchronized (syncRoot) {
            for (int i = 0; i < this.items.size(); i++) {
                if (this.items.get(i).equals(this.selectedItem)) {
                    return i;
                }
            }
            return -1;
        }
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public final void dispose() {
        if (this.disposed) {
            return;
        }
        onDispose();
        this.disposed = true;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public final boolean isDisposed() {
        return this.disposed;
    }
}
