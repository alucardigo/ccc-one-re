package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.app.ui.dataBinding.OtherBindingAdaptersKt;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersCommandHandler;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrderViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileWorkordersLineItemBindingImpl extends EpoxyWorkfileWorkordersLineItemBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback12;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private final ConstraintLayout mboundView1;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public EpoxyWorkfileWorkordersLineItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileWorkordersLineItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[4], (View) objArr[6], (ProgressBar) objArr[5], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.assignedHours.setTag(null);
        this.divider.setTag(null);
        this.hoursProgressBar.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        this.workTypes.setTag(null);
        this.workerName.setTag(null);
        setRootTag(view);
        this.mCallback12 = new OnClickListener(this, 1);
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
            setCommandHandler((IWorkOrdersCommandHandler) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((WorkOrderViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileWorkordersLineItemBinding
    public void setCommandHandler(IWorkOrdersCommandHandler iWorkOrdersCommandHandler) {
        this.mCommandHandler = iWorkOrdersCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileWorkordersLineItemBinding
    public void setViewModel(WorkOrderViewModel workOrderViewModel) {
        this.mViewModel = workOrderViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String typesDisplayString;
        int progress;
        int progressTintRes;
        boolean progressVisible;
        boolean isLastInList;
        int hoursTextColor;
        String workerName;
        String hoursDisplayString;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IWorkOrdersCommandHandler iWorkOrdersCommandHandler = this.mCommandHandler;
        WorkOrderViewModel workOrderViewModel = this.mViewModel;
        long j2 = 6 & j;
        if (j2 == 0 || workOrderViewModel == null) {
            typesDisplayString = null;
            progress = 0;
            progressTintRes = 0;
            progressVisible = false;
            isLastInList = false;
            hoursTextColor = 0;
            workerName = null;
            hoursDisplayString = null;
        } else {
            progress = workOrderViewModel.getProgress();
            progressVisible = workOrderViewModel.getProgressVisible();
            isLastInList = workOrderViewModel.getIsLastInList();
            hoursTextColor = workOrderViewModel.getHoursTextColor();
            typesDisplayString = workOrderViewModel.getTypesDisplayString();
            workerName = workOrderViewModel.getWorkerName();
            hoursDisplayString = workOrderViewModel.getHoursDisplayString();
            progressTintRes = workOrderViewModel.getProgressTintRes();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.assignedHours, hoursDisplayString);
            TextViewsBindingAdaptersKt.setTextColorRes(this.assignedHours, Integer.valueOf(hoursTextColor));
            JavaBindingAdapters.setVisibilityGoneWhen(this.divider, Boolean.valueOf(isLastInList));
            this.hoursProgressBar.setProgress(progress);
            OtherBindingAdaptersKt.setProgressTintRes(this.hoursProgressBar, Integer.valueOf(progressTintRes));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.hoursProgressBar, Boolean.valueOf(progressVisible));
            TextViewBindingAdapter.setText(this.workTypes, typesDisplayString);
            TextViewBindingAdapter.setText(this.workerName, workerName);
        }
        if ((j & 4) != 0) {
            this.mboundView1.setOnClickListener(this.mCallback12);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        IWorkOrdersCommandHandler iWorkOrdersCommandHandler = this.mCommandHandler;
        WorkOrderViewModel workOrderViewModel = this.mViewModel;
        if (workOrderViewModel != null) {
            workOrderViewModel.loadWorkOrderDetails(iWorkOrdersCommandHandler);
        }
    }
}
