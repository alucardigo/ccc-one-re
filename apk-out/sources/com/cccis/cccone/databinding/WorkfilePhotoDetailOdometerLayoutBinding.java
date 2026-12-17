package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.cccone.views.workFile.photoDetail.odometer.WorkfileOdometerDetailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.TouchImageView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfilePhotoDetailOdometerLayoutBinding extends ViewDataBinding {

    @Bindable
    protected ClearableEditTextController mClearTextController;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected WorkfilePhotoDetailSharingViewState mPhotoSharingViewState;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected WorkfileOdometerDetailViewModel mViewModel;
    public final TouchImageView photoDetailImageView;
    public final WorkfilePhotoDetailSharingLayoutBinding photoDetailSharing;
    public final FrameLayout photoEditorsLayoutContainer;
    public final ProgressBar progress;
    public final ConstraintLayout workfilePhotoDetailLayoutRoot;

    public abstract void setClearTextController(ClearableEditTextController clearableEditTextController);

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setPhotoSharingViewState(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setViewModel(WorkfileOdometerDetailViewModel workfileOdometerDetailViewModel);

    protected WorkfilePhotoDetailOdometerLayoutBinding(Object obj, View view, int i, TouchImageView touchImageView, WorkfilePhotoDetailSharingLayoutBinding workfilePhotoDetailSharingLayoutBinding, FrameLayout frameLayout, ProgressBar progressBar, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.photoDetailImageView = touchImageView;
        this.photoDetailSharing = workfilePhotoDetailSharingLayoutBinding;
        this.photoEditorsLayoutContainer = frameLayout;
        this.progress = progressBar;
        this.workfilePhotoDetailLayoutRoot = constraintLayout;
    }

    public ClearableEditTextController getClearTextController() {
        return this.mClearTextController;
    }

    public WorkfileOdometerDetailViewModel getViewModel() {
        return this.mViewModel;
    }

    public WorkfilePhotoDetailSharingViewState getPhotoSharingViewState() {
        return this.mPhotoSharingViewState;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public static WorkfilePhotoDetailOdometerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailOdometerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfilePhotoDetailOdometerLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_photo_detail_odometer_layout, viewGroup, z, obj);
    }

    public static WorkfilePhotoDetailOdometerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailOdometerLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfilePhotoDetailOdometerLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_photo_detail_odometer_layout, null, false, obj);
    }

    public static WorkfilePhotoDetailOdometerLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailOdometerLayoutBinding bind(View view, Object obj) {
        return (WorkfilePhotoDetailOdometerLayoutBinding) bind(obj, view, R.layout.workfile_photo_detail_odometer_layout);
    }
}
