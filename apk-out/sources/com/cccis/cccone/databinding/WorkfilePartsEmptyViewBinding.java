package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfilePartsEmptyViewBinding extends ViewDataBinding {
    public final LinearLayout emptyPartsRoot;

    @Bindable
    protected IPartsViewModel mViewModel;

    public abstract void setViewModel(IPartsViewModel iPartsViewModel);

    protected WorkfilePartsEmptyViewBinding(Object obj, View view, int i, LinearLayout linearLayout) {
        super(obj, view, i);
        this.emptyPartsRoot = linearLayout;
    }

    public IPartsViewModel getViewModel() {
        return this.mViewModel;
    }

    public static WorkfilePartsEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePartsEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfilePartsEmptyViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_parts_empty_view, viewGroup, z, obj);
    }

    public static WorkfilePartsEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePartsEmptyViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfilePartsEmptyViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_parts_empty_view, null, false, obj);
    }

    public static WorkfilePartsEmptyViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePartsEmptyViewBinding bind(View view, Object obj) {
        return (WorkfilePartsEmptyViewBinding) bind(obj, view, R.layout.workfile_parts_empty_view);
    }
}
