package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoImageInfoStep;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FastPhotoImageLayoutBinding extends ViewDataBinding {
    public final View backgroundView;
    public final ImageView errorImageView;
    public final ImageView imageView;
    public final FastPhotoImageInfoStep infoStepView;
    public final FrameLayout photoLabelContainer;
    public final TextView photoTitleLabel;
    public final ProgressBar progressBar;

    protected FastPhotoImageLayoutBinding(Object obj, View view, int i, View view2, ImageView imageView, ImageView imageView2, FastPhotoImageInfoStep fastPhotoImageInfoStep, FrameLayout frameLayout, TextView textView, ProgressBar progressBar) {
        super(obj, view, i);
        this.backgroundView = view2;
        this.errorImageView = imageView;
        this.imageView = imageView2;
        this.infoStepView = fastPhotoImageInfoStep;
        this.photoLabelContainer = frameLayout;
        this.photoTitleLabel = textView;
        this.progressBar = progressBar;
    }

    public static FastPhotoImageLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FastPhotoImageLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FastPhotoImageLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fast_photo_image_layout, viewGroup, z, obj);
    }

    public static FastPhotoImageLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FastPhotoImageLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FastPhotoImageLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fast_photo_image_layout, null, false, obj);
    }

    public static FastPhotoImageLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FastPhotoImageLayoutBinding bind(View view, Object obj) {
        return (FastPhotoImageLayoutBinding) bind(obj, view, R.layout.fast_photo_image_layout);
    }
}
