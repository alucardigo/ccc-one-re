package com.cccis.framework.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.views.logs.ITraceLogViewModel;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ActivityLogsBinding extends ViewDataBinding {
    public final Button clearButton;

    @Bindable
    protected ITraceLogViewModel mModel;
    public final Button saveButton;
    public final TextView statusTextView;
    public final Toolbar toolbar;

    public abstract void setModel(ITraceLogViewModel iTraceLogViewModel);

    protected ActivityLogsBinding(Object obj, View view, int i, Button button, Button button2, TextView textView, Toolbar toolbar) {
        super(obj, view, i);
        this.clearButton = button;
        this.saveButton = button2;
        this.statusTextView = textView;
        this.toolbar = toolbar;
    }

    public ITraceLogViewModel getModel() {
        return this.mModel;
    }

    public static ActivityLogsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityLogsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityLogsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_logs, viewGroup, z, obj);
    }

    public static ActivityLogsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityLogsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityLogsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_logs, null, false, obj);
    }

    public static ActivityLogsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityLogsBinding bind(View view, Object obj) {
        return (ActivityLogsBinding) bind(obj, view, R.layout.activity_logs);
    }
}
