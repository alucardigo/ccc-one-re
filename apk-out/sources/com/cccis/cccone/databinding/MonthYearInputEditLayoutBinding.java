package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MonthYearInputEditLayoutBinding extends ViewDataBinding {
    public final TextInputEditText dateText;
    public final TextInputLayout dateTextInputLayout;
    public final Button delegateButton;

    protected MonthYearInputEditLayoutBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button) {
        super(obj, view, i);
        this.dateText = textInputEditText;
        this.dateTextInputLayout = textInputLayout;
        this.delegateButton = button;
    }

    public static MonthYearInputEditLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static MonthYearInputEditLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (MonthYearInputEditLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.month_year_input_edit_layout, viewGroup, z, obj);
    }

    public static MonthYearInputEditLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static MonthYearInputEditLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (MonthYearInputEditLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.month_year_input_edit_layout, null, false, obj);
    }

    public static MonthYearInputEditLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static MonthYearInputEditLayoutBinding bind(View view, Object obj) {
        return (MonthYearInputEditLayoutBinding) bind(obj, view, R.layout.month_year_input_edit_layout);
    }
}
