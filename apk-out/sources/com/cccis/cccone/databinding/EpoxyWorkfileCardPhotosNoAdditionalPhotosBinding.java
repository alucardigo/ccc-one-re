package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding extends ViewDataBinding {

    @Bindable
    protected String mNoPhotosText;

    public abstract void setNoPhotosText(String str);

    protected EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public String getNoPhotosText() {
        return this.mNoPhotosText;
    }

    public static EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_no_additional_photos, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_no_additional_photos, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosNoAdditionalPhotosBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_no_additional_photos);
    }
}
