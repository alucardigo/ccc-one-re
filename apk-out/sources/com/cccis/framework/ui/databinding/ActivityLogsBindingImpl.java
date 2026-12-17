package com.cccis.framework.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.ui.BR;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.views.logs.ITraceLogViewModel;

/* JADX INFO: loaded from: classes7.dex */
public class ActivityLogsBindingImpl extends ActivityLogsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.statusTextView, 4);
    }

    public ActivityLogsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private ActivityLogsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[2], (Button) objArr[1], (TextView) objArr[4], (Toolbar) objArr[3]);
        this.mDirtyFlags = -1L;
        this.clearButton.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.saveButton.setTag(null);
        setRootTag(view);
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
        if (BR.model != i) {
            return false;
        }
        setModel((ITraceLogViewModel) obj);
        return true;
    }

    @Override // com.cccis.framework.ui.databinding.ActivityLogsBinding
    public void setModel(ITraceLogViewModel iTraceLogViewModel) {
        this.mModel = iTraceLogViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.model);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeModelVisibleItems((ObservableArrayList) obj, i2);
    }

    private boolean onChangeModelVisibleItems(ObservableArrayList<ITraceLogItem> observableArrayList, int i) {
        if (i != BR._all) {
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
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ITraceLogViewModel iTraceLogViewModel = this.mModel;
        long j2 = j & 7;
        boolean z = false;
        if (j2 != 0) {
            ObservableArrayList<ITraceLogItem> visibleItems = iTraceLogViewModel != null ? iTraceLogViewModel.getVisibleItems() : null;
            updateRegistration(0, visibleItems);
            if ((visibleItems != null ? visibleItems.size() : 0) > 0) {
                z = true;
            }
        }
        if (j2 != 0) {
            JavaBindingAdapters.setEnabledWhen(this.clearButton, Boolean.valueOf(z));
            JavaBindingAdapters.setEnabledWhen(this.saveButton, Boolean.valueOf(z));
        }
    }
}
