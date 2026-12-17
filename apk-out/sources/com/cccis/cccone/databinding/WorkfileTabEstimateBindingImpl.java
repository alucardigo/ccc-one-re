package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileTabEstimateBindingImpl extends WorkfileTabEstimateBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"workfile_estimate_empty_view", "workfile_estimate_grand_total_view"}, new int[]{3, 4}, new int[]{R.layout.workfile_estimate_empty_view, R.layout.workfile_estimate_grand_total_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.view_composable, 5);
        sparseIntArray.put(R.id.foregroundView, 6);
        sparseIntArray.put(R.id.recyclerView, 7);
        sparseIntArray.put(R.id.swipeIndicatorView, 8);
    }

    public WorkfileTabEstimateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, sIncludes, sViewsWithIds));
    }

    private WorkfileTabEstimateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ConstraintLayout) objArr[1], (ElasticCoordinatorLayout) objArr[2], (WorkfileEstimateEmptyViewBinding) objArr[3], (SwipeLayoutEx) objArr[6], (WorkfileEstimateGrandTotalViewBinding) objArr[4], (RecyclerView) objArr[7], (FrameLayout) objArr[0], (Button) objArr[8], (ComposeView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.constraintLayout.setTag(null);
        this.coordinatorLayout.setTag(null);
        setContainedBinding(this.emptyEstimateView);
        setContainedBinding(this.grandTotalView);
        this.rootLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
        }
        this.emptyEstimateView.invalidateAll();
        this.grandTotalView.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.emptyEstimateView.hasPendingBindings() || this.grandTotalView.hasPendingBindings();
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

    @Override // com.cccis.cccone.databinding.WorkfileTabEstimateBinding
    public void setCommandHandler(IEstimateCommandHandler iEstimateCommandHandler) {
        this.mCommandHandler = iEstimateCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabEstimateBinding
    public void setViewModel(IEstimateViewModel iEstimateViewModel) {
        this.mViewModel = iEstimateViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.emptyEstimateView.setLifecycleOwner(lifecycleOwner);
        this.grandTotalView.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeEmptyEstimateView((WorkfileEstimateEmptyViewBinding) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeGrandTotalView((WorkfileEstimateGrandTotalViewBinding) obj, i2);
    }

    private boolean onChangeEmptyEstimateView(WorkfileEstimateEmptyViewBinding workfileEstimateEmptyViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeGrandTotalView(WorkfileEstimateGrandTotalViewBinding workfileEstimateGrandTotalViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IEstimateCommandHandler iEstimateCommandHandler = this.mCommandHandler;
        IEstimateViewModel iEstimateViewModel = this.mViewModel;
        long j2 = 20 & j;
        long j3 = 24 & j;
        if ((j & 16) != 0) {
            this.coordinatorLayout.setAdditionalContentWidth(360.0f);
            this.coordinatorLayout.setStartXOffset(98.0f);
        }
        if (j3 != 0) {
            this.emptyEstimateView.setViewModel(iEstimateViewModel);
            this.grandTotalView.setViewModel(iEstimateViewModel);
        }
        if (j2 != 0) {
            this.grandTotalView.setCommandHandler(iEstimateCommandHandler);
        }
        executeBindingsOn(this.emptyEstimateView);
        executeBindingsOn(this.grandTotalView);
    }
}
