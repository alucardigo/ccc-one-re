package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileEstimateGrandTotalViewBindingImpl extends WorkfileEstimateGrandTotalViewBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback16;
    private long mDirtyFlags;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public WorkfileEstimateGrandTotalViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    private WorkfileEstimateGrandTotalViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[1], (LinearLayout) objArr[0], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.constraintLayout.setTag(null);
        this.containerTopShadow.setTag(null);
        this.estimateVersion.setTag(null);
        this.grandTotal.setTag(null);
        setRootTag(view);
        this.mCallback16 = new OnClickListener(this, 1);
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
        if (8 == i) {
            setCommandHandler((IEstimateCommandHandler) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((IEstimateViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateGrandTotalViewBinding
    public void setCommandHandler(IEstimateCommandHandler iEstimateCommandHandler) {
        this.mCommandHandler = iEstimateCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateGrandTotalViewBinding
    public void setViewModel(IEstimateViewModel iEstimateViewModel) {
        this.mViewModel = iEstimateViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String estimateVersion;
        boolean isGrandTotalsVisible;
        String grandTotal;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IEstimateCommandHandler iEstimateCommandHandler = this.mCommandHandler;
        IEstimateViewModel iEstimateViewModel = this.mViewModel;
        long j2 = j & 6;
        if (j2 == 0 || iEstimateViewModel == null) {
            estimateVersion = null;
            isGrandTotalsVisible = false;
            grandTotal = null;
        } else {
            estimateVersion = iEstimateViewModel.getEstimateVersion();
            isGrandTotalsVisible = iEstimateViewModel.getIsGrandTotalsVisible();
            grandTotal = iEstimateViewModel.getGrandTotal();
        }
        if (j2 != 0) {
            this.constraintLayout.setFocusable(isGrandTotalsVisible);
            ViewBindingAdapter.setOnClick(this.constraintLayout, this.mCallback16, isGrandTotalsVisible);
            TextViewBindingAdapter.setText(this.estimateVersion, estimateVersion);
            TextViewBindingAdapter.setText(this.grandTotal, grandTotal);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        IEstimateCommandHandler iEstimateCommandHandler = this.mCommandHandler;
        if (iEstimateCommandHandler != null) {
            iEstimateCommandHandler.onGrandTotalClicked();
        }
    }
}
