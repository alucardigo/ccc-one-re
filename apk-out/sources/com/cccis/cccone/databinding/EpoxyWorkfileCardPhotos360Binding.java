package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotos360Binding extends ViewDataBinding {

    @Bindable
    protected FastPhotoDelegate mDelegate;

    @Bindable
    protected FastPhotoViewModel mViewModel;

    public abstract void setDelegate(FastPhotoDelegate fastPhotoDelegate);

    public abstract void setViewModel(FastPhotoViewModel fastPhotoViewModel);

    protected EpoxyWorkfileCardPhotos360Binding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public FastPhotoViewModel getViewModel() {
        return this.mViewModel;
    }

    public FastPhotoDelegate getDelegate() {
        return this.mDelegate;
    }

    public static EpoxyWorkfileCardPhotos360Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotos360Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotos360Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_360, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotos360Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotos360Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotos360Binding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_360, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotos360Binding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotos360Binding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotos360Binding) bind(obj, view, R.layout.epoxy_workfile_card_photos_360);
    }
}
