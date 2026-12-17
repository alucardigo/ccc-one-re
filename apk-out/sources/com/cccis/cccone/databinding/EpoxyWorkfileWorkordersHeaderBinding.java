package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileWorkordersHeaderBinding extends ViewDataBinding {
    public final View cardDivider;
    public final Guideline titleGuideline;
    public final TextView titleText;

    protected EpoxyWorkfileWorkordersHeaderBinding(Object obj, View view, int i, View view2, Guideline guideline, TextView textView) {
        super(obj, view, i);
        this.cardDivider = view2;
        this.titleGuideline = guideline;
        this.titleText = textView;
    }

    public static EpoxyWorkfileWorkordersHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileWorkordersHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileWorkordersHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_workorders_header, viewGroup, z, obj);
    }

    public static EpoxyWorkfileWorkordersHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileWorkordersHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileWorkordersHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_workorders_header, null, false, obj);
    }

    public static EpoxyWorkfileWorkordersHeaderBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileWorkordersHeaderBinding bind(View view, Object obj) {
        return (EpoxyWorkfileWorkordersHeaderBinding) bind(obj, view, R.layout.epoxy_workfile_workorders_header);
    }
}
