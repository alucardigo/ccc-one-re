package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosChecklistFooterBinding extends ViewDataBinding {
    protected EpoxyWorkfileCardPhotosChecklistFooterBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public static EpoxyWorkfileCardPhotosChecklistFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosChecklistFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosChecklistFooterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_checklist_footer, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosChecklistFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosChecklistFooterBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosChecklistFooterBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_checklist_footer, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosChecklistFooterBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosChecklistFooterBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosChecklistFooterBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_checklist_footer);
    }
}
