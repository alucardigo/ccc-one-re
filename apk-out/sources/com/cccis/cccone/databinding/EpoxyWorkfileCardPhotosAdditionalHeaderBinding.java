package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosAdditionalHeaderBinding extends ViewDataBinding {

    @Bindable
    protected boolean mAddFromLibraryButtonIsVisible;

    @Bindable
    protected PhotosCardDelegate mDelegate;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected String mTitle;

    public abstract void setAddFromLibraryButtonIsVisible(boolean z);

    public abstract void setDelegate(PhotosCardDelegate photosCardDelegate);

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setTitle(String str);

    protected EpoxyWorkfileCardPhotosAdditionalHeaderBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public String getTitle() {
        return this.mTitle;
    }

    public boolean getAddFromLibraryButtonIsVisible() {
        return this.mAddFromLibraryButtonIsVisible;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public PhotosCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public static EpoxyWorkfileCardPhotosAdditionalHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosAdditionalHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosAdditionalHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_additional_header, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosAdditionalHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosAdditionalHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosAdditionalHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_additional_header, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosAdditionalHeaderBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosAdditionalHeaderBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosAdditionalHeaderBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_additional_header);
    }
}
