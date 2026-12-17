package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPaletteItem;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerDelegate;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxySelectColorCellBinding extends ViewDataBinding {

    @Bindable
    protected ColorPickerDelegate mDelegate;

    @Bindable
    protected ColorPaletteItem mViewModel;

    public abstract void setDelegate(ColorPickerDelegate colorPickerDelegate);

    public abstract void setViewModel(ColorPaletteItem colorPaletteItem);

    protected EpoxySelectColorCellBinding(Object obj, View view, int i) {
        super(obj, view, i);
    }

    public ColorPickerDelegate getDelegate() {
        return this.mDelegate;
    }

    public ColorPaletteItem getViewModel() {
        return this.mViewModel;
    }

    public static EpoxySelectColorCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxySelectColorCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxySelectColorCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_select_color_cell, viewGroup, z, obj);
    }

    public static EpoxySelectColorCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxySelectColorCellBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxySelectColorCellBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_select_color_cell, null, false, obj);
    }

    public static EpoxySelectColorCellBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxySelectColorCellBinding bind(View view, Object obj) {
        return (EpoxySelectColorCellBinding) bind(obj, view, R.layout.epoxy_select_color_cell);
    }
}
