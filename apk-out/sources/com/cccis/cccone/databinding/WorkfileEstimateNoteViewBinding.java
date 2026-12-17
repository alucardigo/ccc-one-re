package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.estimate.notes.EstimateLineNoteViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileEstimateNoteViewBinding extends ViewDataBinding {
    public final EditText editText;

    @Bindable
    protected EstimateLineNoteViewModel mViewModel;
    public final ToolbarBinding toolbarBinding;

    public abstract void setViewModel(EstimateLineNoteViewModel estimateLineNoteViewModel);

    protected WorkfileEstimateNoteViewBinding(Object obj, View view, int i, EditText editText, ToolbarBinding toolbarBinding) {
        super(obj, view, i);
        this.editText = editText;
        this.toolbarBinding = toolbarBinding;
    }

    public EstimateLineNoteViewModel getViewModel() {
        return this.mViewModel;
    }

    public static WorkfileEstimateNoteViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateNoteViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileEstimateNoteViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_note_view, viewGroup, z, obj);
    }

    public static WorkfileEstimateNoteViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateNoteViewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileEstimateNoteViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_estimate_note_view, null, false, obj);
    }

    public static WorkfileEstimateNoteViewBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileEstimateNoteViewBinding bind(View view, Object obj) {
        return (WorkfileEstimateNoteViewBinding) bind(obj, view, R.layout.workfile_estimate_note_view);
    }
}
