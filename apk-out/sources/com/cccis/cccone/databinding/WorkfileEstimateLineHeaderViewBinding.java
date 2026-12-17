package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileEstimateLineHeaderViewBinding extends ViewDataBinding {
    public final TextView extPrice;
    public final TextView itemDescription;
    public final TextView labor;
    public final ConstraintLayout layoutRoot;
    public final TextView lineNumber;
    public final TextView paint;
    public final TextView qty;
    public final Guideline screenRightEdgeGuideLine;

    protected WorkfileEstimateLineHeaderViewBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout, TextView textView4, TextView textView5, TextView textView6, Guideline guideline) {
        super(obj, view, i);
        this.extPrice = textView;
        this.itemDescription = textView2;
        this.labor = textView3;
        this.layoutRoot = constraintLayout;
        this.lineNumber = textView4;
        this.paint = textView5;
        this.qty = textView6;
        this.screenRightEdgeGuideLine = guideline;
    }

    public static WorkfileEstimateLineHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateLineHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileEstimateLineHeaderViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_line_header_view, viewGroup, z, obj);
    }

    public static WorkfileEstimateLineHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateLineHeaderViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileEstimateLineHeaderViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_line_header_view, null, false, obj);
    }

    public static WorkfileEstimateLineHeaderViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateLineHeaderViewBinding bind(View view, Object obj) {
        return (WorkfileEstimateLineHeaderViewBinding) bind(obj, view, R.layout.workfile_estimate_line_header_view);
    }
}
