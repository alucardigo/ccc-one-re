package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileWorkordersFooterBinding extends ViewDataBinding {
    protected EpoxyWorkfileWorkordersFooterBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static EpoxyWorkfileWorkordersFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileWorkordersFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileWorkordersFooterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_workorders_footer, viewGroup, z, obj);
    }

    public static EpoxyWorkfileWorkordersFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileWorkordersFooterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileWorkordersFooterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_workorders_footer, null, false, obj);
    }

    public static EpoxyWorkfileWorkordersFooterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileWorkordersFooterBinding bind(View view, Object obj) {
        return (EpoxyWorkfileWorkordersFooterBinding) bind(obj, view, R.layout.epoxy_workfile_workorders_footer);
    }
}
