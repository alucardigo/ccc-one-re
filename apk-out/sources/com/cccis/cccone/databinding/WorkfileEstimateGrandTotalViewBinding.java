package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileEstimateGrandTotalViewBinding extends ViewDataBinding {
    public final ConstraintLayout constraintLayout;
    public final LinearLayout containerTopShadow;
    public final TextView estimateVersion;
    public final TextView grandTotal;

    @Bindable
    protected IEstimateCommandHandler mCommandHandler;

    @Bindable
    protected IEstimateViewModel mViewModel;

    public abstract void setCommandHandler(IEstimateCommandHandler iEstimateCommandHandler);

    public abstract void setViewModel(IEstimateViewModel iEstimateViewModel);

    protected WorkfileEstimateGrandTotalViewBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.constraintLayout = constraintLayout;
        this.containerTopShadow = linearLayout;
        this.estimateVersion = textView;
        this.grandTotal = textView2;
    }

    public IEstimateViewModel getViewModel() {
        return this.mViewModel;
    }

    public IEstimateCommandHandler getCommandHandler() {
        return this.mCommandHandler;
    }

    public static WorkfileEstimateGrandTotalViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateGrandTotalViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileEstimateGrandTotalViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_grand_total_view, viewGroup, z, obj);
    }

    public static WorkfileEstimateGrandTotalViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateGrandTotalViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileEstimateGrandTotalViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_grand_total_view, null, false, obj);
    }

    public static WorkfileEstimateGrandTotalViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateGrandTotalViewBinding bind(View view, Object obj) {
        return (WorkfileEstimateGrandTotalViewBinding) bind(obj, view, R.layout.workfile_estimate_grand_total_view);
    }
}
