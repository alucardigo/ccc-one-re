package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileTabFabBinding extends ViewDataBinding {
    public final TextView fabText;

    @Bindable
    protected View.OnClickListener mButtonHandler;

    @Bindable
    protected String mButtonText;

    @Bindable
    protected Boolean mIsVisibleCondition;

    public abstract void setButtonHandler(View.OnClickListener onClickListener);

    public abstract void setButtonText(String str);

    public abstract void setIsVisibleCondition(Boolean bool);

    protected WorkfileTabFabBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.fabText = textView;
    }

    public String getButtonText() {
        return this.mButtonText;
    }

    public View.OnClickListener getButtonHandler() {
        return this.mButtonHandler;
    }

    public Boolean getIsVisibleCondition() {
        return this.mIsVisibleCondition;
    }

    public static WorkfileTabFabBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabFabBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileTabFabBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_tab_fab, viewGroup, z, obj);
    }

    public static WorkfileTabFabBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabFabBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileTabFabBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_tab_fab, null, false, obj);
    }

    public static WorkfileTabFabBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabFabBinding bind(View view, Object obj) {
        return (WorkfileTabFabBinding) bind(obj, view, R.layout.workfile_tab_fab);
    }
}
