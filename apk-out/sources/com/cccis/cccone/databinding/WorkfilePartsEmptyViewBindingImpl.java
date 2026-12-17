package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePartsEmptyViewBindingImpl extends WorkfilePartsEmptyViewBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final TextView mboundView1;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public WorkfilePartsEmptyViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, sIncludes, sViewsWithIds));
    }

    private WorkfilePartsEmptyViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.emptyPartsRoot.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.mboundView1 = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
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
        if (38 != i) {
            return false;
        }
        setViewModel((IPartsViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePartsEmptyViewBinding
    public void setViewModel(IPartsViewModel iPartsViewModel) {
        this.mViewModel = iPartsViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String errorText;
        boolean zIsNoPartsViewVisible;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IPartsViewModel iPartsViewModel = this.mViewModel;
        long j2 = j & 3;
        if (j2 == 0 || iPartsViewModel == null) {
            errorText = null;
            zIsNoPartsViewVisible = false;
        } else {
            errorText = iPartsViewModel.getErrorText();
            zIsNoPartsViewVisible = iPartsViewModel.isNoPartsViewVisible();
        }
        if (j2 != 0) {
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.emptyPartsRoot, Boolean.valueOf(zIsNoPartsViewVisible));
            TextViewBindingAdapter.setText(this.mboundView1, errorText);
        }
    }
}
