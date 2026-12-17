package com.cccis.framework.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.ui.BR;

/* JADX INFO: loaded from: classes7.dex */
public class TraceLogListItemBindingImpl extends TraceLogListItemBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextView mboundView4;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public TraceLogListItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private TraceLogListItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (TextView) objArr[3], (ImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.categoryText.setTag(null);
        this.dateText.setTag(null);
        this.errorImage.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.mboundView4 = textView;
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
        if (BR.model != i) {
            return false;
        }
        setModel((ITraceLogItem) obj);
        return true;
    }

    @Override // com.cccis.framework.ui.databinding.TraceLogListItemBinding
    public void setModel(ITraceLogItem iTraceLogItem) {
        this.mModel = iTraceLogItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.model);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String category;
        boolean zIsError;
        String message;
        String createdDateTimeDisplay;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ITraceLogItem iTraceLogItem = this.mModel;
        long j2 = j & 3;
        if (j2 == 0 || iTraceLogItem == null) {
            category = null;
            zIsError = false;
            message = null;
            createdDateTimeDisplay = null;
        } else {
            category = iTraceLogItem.getCategory();
            message = iTraceLogItem.getMessage();
            createdDateTimeDisplay = iTraceLogItem.getCreatedDateTimeDisplay();
            zIsError = iTraceLogItem.isError();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.categoryText, category);
            TextViewBindingAdapter.setText(this.dateText, createdDateTimeDisplay);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.errorImage, Boolean.valueOf(zIsError));
            TextViewBindingAdapter.setText(this.mboundView4, message);
        }
    }
}
