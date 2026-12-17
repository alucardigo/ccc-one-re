package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyHeaderPlaceholderBinding extends ViewDataBinding {
    public final View epoxyHeaderPlaceholder;

    protected EpoxyHeaderPlaceholderBinding(Object obj, View view, int i, View view2) {
        super(obj, view, i);
        this.epoxyHeaderPlaceholder = view2;
    }

    public static EpoxyHeaderPlaceholderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyHeaderPlaceholderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyHeaderPlaceholderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_header_placeholder, viewGroup, z, obj);
    }

    public static EpoxyHeaderPlaceholderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyHeaderPlaceholderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyHeaderPlaceholderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_header_placeholder, null, false, obj);
    }

    public static EpoxyHeaderPlaceholderBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyHeaderPlaceholderBinding bind(View view, Object obj) {
        return (EpoxyHeaderPlaceholderBinding) bind(obj, view, R.layout.epoxy_header_placeholder);
    }
}
