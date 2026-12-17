package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailHeaderViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileWorkorderDetailHeaderBindingImpl extends WorkfileWorkorderDetailHeaderBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.screenRightEdgeGuideLine, 2);
        sparseIntArray.put(R.id.line_number, 3);
        sparseIntArray.put(R.id.labor_type, 4);
        sparseIntArray.put(R.id.item_description, 5);
        sparseIntArray.put(R.id.qty, 6);
        sparseIntArray.put(R.id.part_number, 7);
    }

    public WorkfileWorkorderDetailHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    private WorkfileWorkorderDetailHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[5], (TextView) objArr[4], (ConstraintLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[7], (TextView) objArr[6], (Guideline) objArr[2]);
        this.mDirtyFlags = -1L;
        this.hours.setTag(null);
        this.layoutRoot.setTag(null);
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
        setViewModel((WorkOrderDetailHeaderViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileWorkorderDetailHeaderBinding
    public void setViewModel(WorkOrderDetailHeaderViewModel workOrderDetailHeaderViewModel) {
        this.mViewModel = workOrderDetailHeaderViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String hoursDisplayText;
        boolean shouldShowAssignedHours;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkOrderDetailHeaderViewModel workOrderDetailHeaderViewModel = this.mViewModel;
        long j2 = j & 3;
        if (j2 == 0 || workOrderDetailHeaderViewModel == null) {
            hoursDisplayText = null;
            shouldShowAssignedHours = false;
        } else {
            hoursDisplayText = workOrderDetailHeaderViewModel.getHoursDisplayText();
            shouldShowAssignedHours = workOrderDetailHeaderViewModel.getShouldShowAssignedHours();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.hours, hoursDisplayText);
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.hours, Boolean.valueOf(shouldShowAssignedHours));
        }
    }
}
