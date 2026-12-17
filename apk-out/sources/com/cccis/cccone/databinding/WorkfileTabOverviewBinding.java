package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileOverviewViewModel;
import com.cccis.cccone.views.workFile.areas.photos.PhotosTabDelegate;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileTabOverviewBinding extends ViewDataBinding {

    @Bindable
    protected PhotosTabDelegate mDelegate;

    @Bindable
    protected WorkfileOverviewViewModel mViewModel;
    public final ConstraintLayout photosTabRoot;

    public abstract void setDelegate(PhotosTabDelegate photosTabDelegate);

    public abstract void setViewModel(WorkfileOverviewViewModel workfileOverviewViewModel);

    protected WorkfileTabOverviewBinding(Object obj, View view, int i, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.photosTabRoot = constraintLayout;
    }

    public WorkfileOverviewViewModel getViewModel() {
        return this.mViewModel;
    }

    public PhotosTabDelegate getDelegate() {
        return this.mDelegate;
    }

    public static WorkfileTabOverviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabOverviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileTabOverviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_tab_overview, viewGroup, z, obj);
    }

    public static WorkfileTabOverviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabOverviewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileTabOverviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_tab_overview, null, false, obj);
    }

    public static WorkfileTabOverviewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabOverviewBinding bind(View view, Object obj) {
        return (WorkfileTabOverviewBinding) bind(obj, view, R.layout.workfile_tab_overview);
    }
}
