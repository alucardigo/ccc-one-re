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
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.widget.TouchImageView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfilePhotoDetailFuelLayoutBinding extends ViewDataBinding {
    public final FuelLevelBar content;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected WorkfilePhotoDetailSharingViewState mPhotoSharingViewState;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected WorkfileFuelDetailViewModel mViewModel;

    @Bindable
    protected WorkfileFuelPhotoDetailViewState mViewState;
    public final TouchImageView photoDetailImageView;
    public final WorkfilePhotoDetailSharingLayoutBinding photoDetailSharing;
    public final FrameLayout photoEditorsLayoutContainer;
    public final ProgressBar progress;
    public final ConstraintLayout workfilePhotoDetailLayoutRoot;

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setPhotoSharingViewState(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setViewModel(WorkfileFuelDetailViewModel workfileFuelDetailViewModel);

    public abstract void setViewState(WorkfileFuelPhotoDetailViewState workfileFuelPhotoDetailViewState);

    protected WorkfilePhotoDetailFuelLayoutBinding(Object obj, View view, int i, FuelLevelBar fuelLevelBar, TouchImageView touchImageView, WorkfilePhotoDetailSharingLayoutBinding workfilePhotoDetailSharingLayoutBinding, FrameLayout frameLayout, ProgressBar progressBar, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.content = fuelLevelBar;
        this.photoDetailImageView = touchImageView;
        this.photoDetailSharing = workfilePhotoDetailSharingLayoutBinding;
        this.photoEditorsLayoutContainer = frameLayout;
        this.progress = progressBar;
        this.workfilePhotoDetailLayoutRoot = constraintLayout;
    }

    public WorkfileFuelDetailViewModel getViewModel() {
        return this.mViewModel;
    }

    public WorkfileFuelPhotoDetailViewState getViewState() {
        return this.mViewState;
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

    public static WorkfilePhotoDetailFuelLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailFuelLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfilePhotoDetailFuelLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_photo_detail_fuel_layout, viewGroup, z, obj);
    }

    public static WorkfilePhotoDetailFuelLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailFuelLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfilePhotoDetailFuelLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_photo_detail_fuel_layout, null, false, obj);
    }

    public static WorkfilePhotoDetailFuelLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailFuelLayoutBinding bind(View view, Object obj) {
        return (WorkfilePhotoDetailFuelLayoutBinding) bind(obj, view, R.layout.workfile_photo_detail_fuel_layout);
    }
}
