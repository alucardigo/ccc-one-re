package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler;
import com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileTabPartsBindingImpl extends WorkfileTabPartsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"workfile_parts_empty_view"}, new int[]{2}, new int[]{R.layout.workfile_parts_empty_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.foregroundView, 3);
        sparseIntArray.put(R.id.recyclerView, 4);
        sparseIntArray.put(R.id.swipeIndicatorView, 5);
    }

    public WorkfileTabPartsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    private WorkfileTabPartsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ElasticCoordinatorLayout) objArr[1], (WorkfilePartsEmptyViewBinding) objArr[2], (SwipeLayoutEx) objArr[3], (RecyclerView) objArr[4], (Button) objArr[5]);
        this.mDirtyFlags = -1L;
        this.coordinatorLayout.setTag(null);
        setContainedBinding(this.emptyPartsView);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        this.emptyPartsView.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.emptyPartsView.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (8 == i) {
            setCommandHandler((IPartsCommandHandler) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((IPartsViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabPartsBinding
    public void setCommandHandler(IPartsCommandHandler iPartsCommandHandler) {
        this.mCommandHandler = iPartsCommandHandler;
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabPartsBinding
    public void setViewModel(IPartsViewModel iPartsViewModel) {
        this.mViewModel = iPartsViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.emptyPartsView.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeEmptyPartsView((WorkfilePartsEmptyViewBinding) obj, i2);
    }

    private boolean onChangeEmptyPartsView(WorkfilePartsEmptyViewBinding workfilePartsEmptyViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        int iAdditionalContentWidth;
        int iContentStartXOffset;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IPartsViewModel iPartsViewModel = this.mViewModel;
        long j2 = j & 12;
        if (j2 == 0 || iPartsViewModel == null) {
            iAdditionalContentWidth = 0;
            iContentStartXOffset = 0;
        } else {
            iAdditionalContentWidth = iPartsViewModel.additionalContentWidth();
            iContentStartXOffset = iPartsViewModel.contentStartXOffset();
        }
        if (j2 != 0) {
            this.coordinatorLayout.setStartXOffset(iContentStartXOffset);
            this.coordinatorLayout.setAdditionalContentWidth(iAdditionalContentWidth);
            this.emptyPartsView.setViewModel(iPartsViewModel);
        }
        executeBindingsOn(this.emptyPartsView);
    }
}
