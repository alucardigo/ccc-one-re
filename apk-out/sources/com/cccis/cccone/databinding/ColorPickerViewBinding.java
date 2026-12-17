package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerViewModel;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ColorPickerViewBinding extends ViewDataBinding {
    public final ConstraintLayout colorPickerContent;
    public final TextInputEditText colorText;
    public final TextInputLayout currentColorTextInputLayout;
    public final LinearLayout dummyFocusTaker;
    public final GridView gridView;

    @Bindable
    protected ClearableEditTextController mClearableEditTextController;

    @Bindable
    protected ColorPickerViewModel mViewModel;
    public final ToolbarBinding toolbarBinding;

    public abstract void setClearableEditTextController(ClearableEditTextController clearableEditTextController);

    public abstract void setViewModel(ColorPickerViewModel colorPickerViewModel);

    protected ColorPickerViewBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, LinearLayout linearLayout, GridView gridView, ToolbarBinding toolbarBinding) {
        super(obj, view, i);
        this.colorPickerContent = constraintLayout;
        this.colorText = textInputEditText;
        this.currentColorTextInputLayout = textInputLayout;
        this.dummyFocusTaker = linearLayout;
        this.gridView = gridView;
        this.toolbarBinding = toolbarBinding;
    }

    public ColorPickerViewModel getViewModel() {
        return this.mViewModel;
    }

    public ClearableEditTextController getClearableEditTextController() {
        return this.mClearableEditTextController;
    }

    public static ColorPickerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ColorPickerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ColorPickerViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.color_picker_view, viewGroup, z, obj);
    }

    public static ColorPickerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ColorPickerViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ColorPickerViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.color_picker_view, null, false, obj);
    }

    public static ColorPickerViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ColorPickerViewBinding bind(View view, Object obj) {
        return (ColorPickerViewBinding) bind(obj, view, R.layout.color_picker_view);
    }
}
