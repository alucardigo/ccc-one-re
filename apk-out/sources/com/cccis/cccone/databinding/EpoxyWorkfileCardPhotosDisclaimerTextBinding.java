package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosDisclaimerTextBinding extends ViewDataBinding {
    protected EpoxyWorkfileCardPhotosDisclaimerTextBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static EpoxyWorkfileCardPhotosDisclaimerTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosDisclaimerTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosDisclaimerTextBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_disclaimer_text, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosDisclaimerTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosDisclaimerTextBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosDisclaimerTextBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_disclaimer_text, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosDisclaimerTextBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosDisclaimerTextBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosDisclaimerTextBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_disclaimer_text);
    }
}
