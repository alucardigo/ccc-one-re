package com.cccis.framework.camera.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.framework.camera.R;
import com.cccis.framework.camera.ui.thumbnails.ThumbnailsViewModel;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CameraThumbnailsViewBinding extends ViewDataBinding {

    @Bindable
    protected ThumbnailsViewModel mViewModel;
    public final TextView noPhotoView;
    public final RecyclerView recyclerView;

    public abstract void setViewModel(ThumbnailsViewModel thumbnailsViewModel);

    protected CameraThumbnailsViewBinding(Object obj, View view, int i, TextView textView, RecyclerView recyclerView) {
        super(obj, view, i);
        this.noPhotoView = textView;
        this.recyclerView = recyclerView;
    }

    public ThumbnailsViewModel getViewModel() {
        return this.mViewModel;
    }

    public static CameraThumbnailsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static CameraThumbnailsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (CameraThumbnailsViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.camera_thumbnails_view, viewGroup, z, obj);
    }

    public static CameraThumbnailsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static CameraThumbnailsViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (CameraThumbnailsViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.camera_thumbnails_view, null, false, obj);
    }

    public static CameraThumbnailsViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static CameraThumbnailsViewBinding bind(View view, Object obj) {
        return (CameraThumbnailsViewBinding) bind(obj, view, R.layout.camera_thumbnails_view);
    }
}
