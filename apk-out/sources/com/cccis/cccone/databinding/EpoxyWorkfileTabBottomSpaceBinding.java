package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileTabBottomSpaceBinding extends ViewDataBinding {
    protected EpoxyWorkfileTabBottomSpaceBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static EpoxyWorkfileTabBottomSpaceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileTabBottomSpaceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileTabBottomSpaceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_tab_bottom_space, viewGroup, z, obj);
    }

    public static EpoxyWorkfileTabBottomSpaceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileTabBottomSpaceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileTabBottomSpaceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_tab_bottom_space, null, false, obj);
    }

    public static EpoxyWorkfileTabBottomSpaceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileTabBottomSpaceBinding bind(View view, Object obj) {
        return (EpoxyWorkfileTabBottomSpaceBinding) bind(obj, view, R.layout.epoxy_workfile_tab_bottom_space);
    }
}
