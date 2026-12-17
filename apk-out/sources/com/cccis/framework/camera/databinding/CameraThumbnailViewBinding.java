package com.cccis.framework.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.camera.R;
import com.cccis.framework.camera.ui.thumbnails.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CameraThumbnailViewBinding extends ViewDataBinding {
    public final ImageView imageView;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected ThumbnailViewModel mViewModel;

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setViewModel(ThumbnailViewModel thumbnailViewModel);

    protected CameraThumbnailViewBinding(Object obj, View view, int i, ImageView imageView) {
        super(obj, view, i);
        this.imageView = imageView;
    }

    public ThumbnailViewModel getViewModel() {
        return this.mViewModel;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public static CameraThumbnailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static CameraThumbnailViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (CameraThumbnailViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.camera_thumbnail_view, viewGroup, z, obj);
    }

    public static CameraThumbnailViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static CameraThumbnailViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CameraThumbnailViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.camera_thumbnail_view, null, false, obj);
    }

    public static CameraThumbnailViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static CameraThumbnailViewBinding bind(View view, Object obj) {
        return (CameraThumbnailViewBinding) bind(obj, view, R.layout.camera_thumbnail_view);
    }
}
