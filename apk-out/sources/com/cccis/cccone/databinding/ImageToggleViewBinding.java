package com.cccis.cccone.databinding;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImageToggleViewBinding extends ViewDataBinding {

    @Bindable
    protected Context mCtx;
    public final TextView textView;
    public final ToggleButton toggleButton;

    public abstract void setCtx(Context context);

    protected ImageToggleViewBinding(Object obj, View view, int i, TextView textView, ToggleButton toggleButton) {
        super(obj, view, i);
        this.textView = textView;
        this.toggleButton = toggleButton;
    }

    public Context getCtx() {
        return this.mCtx;
    }

    public static ImageToggleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ImageToggleViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ImageToggleViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.image_toggle_view, viewGroup, z, obj);
    }

    public static ImageToggleViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ImageToggleViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ImageToggleViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.image_toggle_view, null, false, obj);
    }

    public static ImageToggleViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ImageToggleViewBinding bind(View view, Object obj) {
        return (ImageToggleViewBinding) bind(obj, view, R.layout.image_toggle_view);
    }
}
