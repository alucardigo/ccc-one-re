package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ActivityFastPhotoCompleteBinding extends ViewDataBinding {
    public final Button btnDone;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected FastPhotoCompleteViewModel mViewModel;
    public final ConstraintLayout photosDamageContent;
    public final ThumbnailViewBinding poiFront;
    public final ThumbnailViewBinding poiLeftFender;
    public final ThumbnailViewBinding poiLeftFront;
    public final ThumbnailViewBinding poiLeftQuarterPanel;
    public final ThumbnailViewBinding poiLeftRear;
    public final ThumbnailViewBinding poiLeftSide;
    public final ThumbnailViewBinding poiRear;
    public final ThumbnailViewBinding poiRightFender;
    public final ThumbnailViewBinding poiRightFront;
    public final ThumbnailViewBinding poiRightQuarterPanel;
    public final ThumbnailViewBinding poiRightRear;
    public final ThumbnailViewBinding poiRightSide;
    public final ProgressBar progress5Sec;
    public final TextView tvHeader;
    public final TextView tvMetric1;
    public final TextView tvMetric2;
    public final ImageView vehicleImage;

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setViewModel(FastPhotoCompleteViewModel fastPhotoCompleteViewModel);

    protected ActivityFastPhotoCompleteBinding(Object obj, View view, int i, Button button, ConstraintLayout constraintLayout, ThumbnailViewBinding thumbnailViewBinding, ThumbnailViewBinding thumbnailViewBinding2, ThumbnailViewBinding thumbnailViewBinding3, ThumbnailViewBinding thumbnailViewBinding4, ThumbnailViewBinding thumbnailViewBinding5, ThumbnailViewBinding thumbnailViewBinding6, ThumbnailViewBinding thumbnailViewBinding7, ThumbnailViewBinding thumbnailViewBinding8, ThumbnailViewBinding thumbnailViewBinding9, ThumbnailViewBinding thumbnailViewBinding10, ThumbnailViewBinding thumbnailViewBinding11, ThumbnailViewBinding thumbnailViewBinding12, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, ImageView imageView) {
        super(obj, view, i);
        this.btnDone = button;
        this.photosDamageContent = constraintLayout;
        this.poiFront = thumbnailViewBinding;
        this.poiLeftFender = thumbnailViewBinding2;
        this.poiLeftFront = thumbnailViewBinding3;
        this.poiLeftQuarterPanel = thumbnailViewBinding4;
        this.poiLeftRear = thumbnailViewBinding5;
        this.poiLeftSide = thumbnailViewBinding6;
        this.poiRear = thumbnailViewBinding7;
        this.poiRightFender = thumbnailViewBinding8;
        this.poiRightFront = thumbnailViewBinding9;
        this.poiRightQuarterPanel = thumbnailViewBinding10;
        this.poiRightRear = thumbnailViewBinding11;
        this.poiRightSide = thumbnailViewBinding12;
        this.progress5Sec = progressBar;
        this.tvHeader = textView;
        this.tvMetric1 = textView2;
        this.tvMetric2 = textView3;
        this.vehicleImage = imageView;
    }

    public FastPhotoCompleteViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public static ActivityFastPhotoCompleteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityFastPhotoCompleteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityFastPhotoCompleteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_fast_photo_complete, viewGroup, z, obj);
    }

    public static ActivityFastPhotoCompleteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityFastPhotoCompleteBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityFastPhotoCompleteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_fast_photo_complete, null, false, obj);
    }

    public static ActivityFastPhotoCompleteBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityFastPhotoCompleteBinding bind(View view, Object obj) {
        return (ActivityFastPhotoCompleteBinding) bind(obj, view, R.layout.activity_fast_photo_complete);
    }
}
