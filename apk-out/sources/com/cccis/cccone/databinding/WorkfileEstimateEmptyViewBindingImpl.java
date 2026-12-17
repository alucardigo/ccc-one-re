package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileEstimateEmptyViewBindingImpl extends WorkfileEstimateEmptyViewBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final TextView mboundView1;
    private final TextView mboundView2;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public WorkfileEstimateEmptyViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    private WorkfileEstimateEmptyViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.mboundView1 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[2];
        this.mboundView2 = textView2;
        textView2.setTag(null);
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
        setViewModel((IEstimateViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateEmptyViewBinding
    public void setViewModel(IEstimateViewModel iEstimateViewModel) {
        this.mViewModel = iEstimateViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String noEstimateSubText;
        boolean zIsNoEstimateViewVisible;
        String noEstimateText;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IEstimateViewModel iEstimateViewModel = this.mViewModel;
        long j2 = j & 3;
        if (j2 == 0 || iEstimateViewModel == null) {
            noEstimateSubText = null;
            zIsNoEstimateViewVisible = false;
            noEstimateText = null;
        } else {
            noEstimateSubText = iEstimateViewModel.getNoEstimateSubText();
            noEstimateText = iEstimateViewModel.getNoEstimateText();
            zIsNoEstimateViewVisible = iEstimateViewModel.isNoEstimateViewVisible();
        }
        if (j2 != 0) {
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.mboundView0, Boolean.valueOf(zIsNoEstimateViewVisible));
            TextViewBindingAdapter.setText(this.mboundView1, noEstimateText);
            TextViewBindingAdapter.setText(this.mboundView2, noEstimateSubText);
        }
    }
}
