package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.framework.camera.core.SurfaceContainerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RfCameraViewBinding extends ViewDataBinding {
    public final ImageView capturedImageView;
    public final ConstraintLayout constraintLayout;
    public final SurfaceView surfaceView;
    public final SurfaceContainerView surfaceViewContainer;
    public final TextureView textureView;

    protected RfCameraViewBinding(Object obj, View view, int i, ImageView imageView, ConstraintLayout constraintLayout, SurfaceView surfaceView, SurfaceContainerView surfaceContainerView, TextureView textureView) {
        super(obj, view, i);
        this.capturedImageView = imageView;
        this.constraintLayout = constraintLayout;
        this.surfaceView = surfaceView;
        this.surfaceViewContainer = surfaceContainerView;
        this.textureView = textureView;
    }

    public static RfCameraViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static RfCameraViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (RfCameraViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.rf_camera_view, viewGroup, z, obj);
    }

    public static RfCameraViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static RfCameraViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (RfCameraViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.rf_camera_view, null, false, obj);
    }

    public static RfCameraViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static RfCameraViewBinding bind(View view, Object obj) {
        return (RfCameraViewBinding) bind(obj, view, R.layout.rf_camera_view);
    }
}
