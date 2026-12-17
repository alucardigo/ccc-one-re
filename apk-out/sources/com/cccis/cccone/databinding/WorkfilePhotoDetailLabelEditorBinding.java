package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewState;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.EllipsizeEditTextController;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfilePhotoDetailLabelEditorBinding extends ViewDataBinding {

    @Bindable
    protected ClearableEditTextController mClearTextController;

    @Bindable
    protected EllipsizeEditTextController mEllipsizeController;

    @Bindable
    protected WorkfileLabelPhotoDetailViewModel mViewModel;

    @Bindable
    protected WorkfileLabelPhotoDetailViewState mViewState;
    public final TextInputEditText photoNameEdit;
    public final TextView photoNameLabel;

    public abstract void setClearTextController(ClearableEditTextController clearableEditTextController);

    public abstract void setEllipsizeController(EllipsizeEditTextController ellipsizeEditTextController);

    public abstract void setViewModel(WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel);

    public abstract void setViewState(WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState);

    protected WorkfilePhotoDetailLabelEditorBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextView textView) {
        super(obj, view, i);
        this.photoNameEdit = textInputEditText;
        this.photoNameLabel = textView;
    }

    public ClearableEditTextController getClearTextController() {
        return this.mClearTextController;
    }

    public EllipsizeEditTextController getEllipsizeController() {
        return this.mEllipsizeController;
    }

    public WorkfileLabelPhotoDetailViewModel getViewModel() {
        return this.mViewModel;
    }

    public WorkfileLabelPhotoDetailViewState getViewState() {
        return this.mViewState;
    }

    public static WorkfilePhotoDetailLabelEditorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailLabelEditorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfilePhotoDetailLabelEditorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_photo_detail_label_editor, viewGroup, z, obj);
    }

    public static WorkfilePhotoDetailLabelEditorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailLabelEditorBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfilePhotoDetailLabelEditorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_photo_detail_label_editor, null, false, obj);
    }

    public static WorkfilePhotoDetailLabelEditorBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfilePhotoDetailLabelEditorBinding bind(View view, Object obj) {
        return (WorkfilePhotoDetailLabelEditorBinding) bind(obj, view, R.layout.workfile_photo_detail_label_editor);
    }
}
