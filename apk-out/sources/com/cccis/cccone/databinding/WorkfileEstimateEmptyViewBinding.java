package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileEstimateEmptyViewBinding extends ViewDataBinding {

    @Bindable
    protected IEstimateViewModel mViewModel;

    public abstract void setViewModel(IEstimateViewModel iEstimateViewModel);

    protected WorkfileEstimateEmptyViewBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public IEstimateViewModel getViewModel() {
        return this.mViewModel;
    }

    public static WorkfileEstimateEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileEstimateEmptyViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_empty_view, viewGroup, z, obj);
    }

    public static WorkfileEstimateEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateEmptyViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileEstimateEmptyViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_empty_view, null, false, obj);
    }

    public static WorkfileEstimateEmptyViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateEmptyViewBinding bind(View view, Object obj) {
        return (WorkfileEstimateEmptyViewBinding) bind(obj, view, R.layout.workfile_estimate_empty_view);
    }
}
