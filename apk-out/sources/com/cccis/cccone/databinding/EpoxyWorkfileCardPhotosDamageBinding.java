package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.DamagePhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosDamageBinding extends ViewDataBinding {
    public final ThumbnailViewBinding damagePhotosCenter;
    public final ThumbnailViewBinding damagePhotosLeft;
    public final ThumbnailViewBinding damagePhotosRight;

    @Bindable
    protected PhotosCardDelegate mDelegate;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected DamagePhotosViewModel mViewModel;

    public abstract void setDelegate(PhotosCardDelegate photosCardDelegate);

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setViewModel(DamagePhotosViewModel damagePhotosViewModel);

    protected EpoxyWorkfileCardPhotosDamageBinding(Object obj, View view, int i, ThumbnailViewBinding thumbnailViewBinding, ThumbnailViewBinding thumbnailViewBinding2, ThumbnailViewBinding thumbnailViewBinding3) {
        super(obj, view, i);
        this.damagePhotosCenter = thumbnailViewBinding;
        this.damagePhotosLeft = thumbnailViewBinding2;
        this.damagePhotosRight = thumbnailViewBinding3;
    }

    public DamagePhotosViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public PhotosCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public static EpoxyWorkfileCardPhotosDamageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosDamageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosDamageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_damage, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosDamageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosDamageBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosDamageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_damage, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosDamageBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosDamageBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosDamageBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_damage);
    }
}
