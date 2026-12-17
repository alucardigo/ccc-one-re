package com.cccis.framework.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.framework.ui.BR;
import com.cccis.framework.ui.generated.callback.OnClickListener;
import com.cccis.framework.ui.views.debug.HeapDumpItem;
import com.cccis.framework.ui.views.debug.IHeapDumpItemHandler;

/* JADX INFO: loaded from: classes7.dex */
public class DebugToolsHeapDumpListItemBindingImpl extends DebugToolsHeapDumpListItemBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback4;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public DebugToolsHeapDumpListItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private DebugToolsHeapDumpListItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (Button) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.count.setTag(null);
        this.locateButton.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.size.setTag(null);
        this.title.setTag(null);
        setRootTag(view);
        this.mCallback4 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (BR.model == i) {
            setModel((HeapDumpItem) obj);
            return true;
        }
        if (BR.handler != i) {
            return false;
        }
        setHandler((IHeapDumpItemHandler) obj);
        return true;
    }

    @Override // com.cccis.framework.ui.databinding.DebugToolsHeapDumpListItemBinding
    public void setModel(HeapDumpItem heapDumpItem) {
        this.mModel = heapDumpItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.model);
        super.requestRebind();
    }

    @Override // com.cccis.framework.ui.databinding.DebugToolsHeapDumpListItemBinding
    public void setHandler(IHeapDumpItemHandler iHeapDumpItemHandler) {
        this.mHandler = iHeapDumpItemHandler;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.handler);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String str;
        String str2;
        int index;
        String label;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        HeapDumpItem heapDumpItem = this.mModel;
        IHeapDumpItemHandler iHeapDumpItemHandler = this.mHandler;
        long j2 = 5 & j;
        String sizeMb = null;
        if (j2 != 0) {
            if (heapDumpItem != null) {
                sizeMb = heapDumpItem.getSizeMb();
                index = heapDumpItem.getIndex();
                label = heapDumpItem.getLabel();
            } else {
                index = 0;
                label = null;
            }
            String strValueOf = String.valueOf(index);
            str2 = label;
            str = sizeMb;
            sizeMb = strValueOf;
        } else {
            str = null;
            str2 = null;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.count, sizeMb);
            TextViewBindingAdapter.setText(this.size, str);
            TextViewBindingAdapter.setText(this.title, str2);
        }
        if ((j & 4) != 0) {
            this.locateButton.setOnClickListener(this.mCallback4);
        }
    }

    @Override // com.cccis.framework.ui.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        HeapDumpItem heapDumpItem = this.mModel;
        IHeapDumpItemHandler iHeapDumpItemHandler = this.mHandler;
        if (iHeapDumpItemHandler != null) {
            iHeapDumpItemHandler.onLocateHeapDump(heapDumpItem);
        }
    }
}
