package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileEstimateTotalsViewBindingImpl extends WorkfileEstimateTotalsViewBinding {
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
        sparseIntArray.put(R.id.partsLabel, 7);
        sparseIntArray.put(R.id.laborLabel, 8);
        sparseIntArray.put(R.id.materialsLabel, 9);
        sparseIntArray.put(R.id.otherLabel, 10);
        sparseIntArray.put(R.id.divider, 11);
        sparseIntArray.put(R.id.customerPayLabel, 12);
        sparseIntArray.put(R.id.insurancePayLabel, 13);
    }

    public WorkfileEstimateTotalsViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 14, sIncludes, sViewsWithIds));
    }

    private WorkfileEstimateTotalsViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[12], (TextView) objArr[5], (View) objArr[11], (TextView) objArr[13], (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[9], (TextView) objArr[3], (TextView) objArr[10], (TextView) objArr[4], (TextView) objArr[7], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.customerPayTotal.setTag(null);
        this.insurancePayTotal.setTag(null);
        this.laborTotal.setTag(null);
        this.layoutRoot.setTag(null);
        this.materialsTotal.setTag(null);
        this.otherTotal.setTag(null);
        this.partsTotal.setTag(null);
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

    @Override // com.cccis.cccone.databinding.WorkfileEstimateTotalsViewBinding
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
        String totalInsurancePaysAmount;
        String totalMaterialAmount;
        String totalOtherAmount;
        String totalPartsAmount;
        String totalLaborAmount;
        String totalCustomerPayAmount;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IEstimateViewModel iEstimateViewModel = this.mViewModel;
        long j2 = j & 3;
        if (j2 == 0 || iEstimateViewModel == null) {
            totalInsurancePaysAmount = null;
            totalMaterialAmount = null;
            totalOtherAmount = null;
            totalPartsAmount = null;
            totalLaborAmount = null;
            totalCustomerPayAmount = null;
        } else {
            totalInsurancePaysAmount = iEstimateViewModel.getTotalInsurancePaysAmount();
            totalMaterialAmount = iEstimateViewModel.getTotalMaterialAmount();
            totalOtherAmount = iEstimateViewModel.getTotalOtherAmount();
            totalLaborAmount = iEstimateViewModel.getTotalLaborAmount();
            totalCustomerPayAmount = iEstimateViewModel.getTotalCustomerPayAmount();
            totalPartsAmount = iEstimateViewModel.getTotalPartsAmount();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.customerPayTotal, totalCustomerPayAmount);
            TextViewBindingAdapter.setText(this.insurancePayTotal, totalInsurancePaysAmount);
            TextViewBindingAdapter.setText(this.laborTotal, totalLaborAmount);
            TextViewBindingAdapter.setText(this.materialsTotal, totalMaterialAmount);
            TextViewBindingAdapter.setText(this.otherTotal, totalOtherAmount);
            TextViewBindingAdapter.setText(this.partsTotal, totalPartsAmount);
        }
    }
}
