package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosBottomSpaceBinding extends ViewDataBinding {
    protected EpoxyWorkfileCardPhotosBottomSpaceBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static EpoxyWorkfileCardPhotosBottomSpaceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosBottomSpaceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosBottomSpaceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_bottom_space, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosBottomSpaceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosBottomSpaceBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosBottomSpaceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_bottom_space, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosBottomSpaceBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosBottomSpaceBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosBottomSpaceBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_bottom_space);
    }
}
