package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnTextChanged;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoViewer.adapter.PhotoViewerBindingAdaptersKt;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.EllipsizeEditTextController;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePhotoDetailLabelEditorBindingImpl extends WorkfilePhotoDetailLabelEditorBinding implements OnTextChanged.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final TextViewBindingAdapter.OnTextChanged mCallback3;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private final TextInputLayout mboundView1;

    public WorkfilePhotoDetailLabelEditorBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    private WorkfilePhotoDetailLabelEditorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextInputEditText) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextInputLayout textInputLayout = (TextInputLayout) objArr[1];
        this.mboundView1 = textInputLayout;
        textInputLayout.setTag(null);
        this.photoNameEdit.setTag(null);
        this.photoNameLabel.setTag(null);
        setRootTag(view);
        this.mCallback3 = new OnTextChanged(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (39 == i) {
            setViewState((WorkfileLabelPhotoDetailViewState) obj);
            return true;
        }
        if (13 == i) {
            setEllipsizeController((EllipsizeEditTextController) obj);
            return true;
        }
        if (6 == i) {
            setClearTextController((ClearableEditTextController) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((WorkfileLabelPhotoDetailViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLabelEditorBinding
    public void setViewState(WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState) {
        this.mViewState = workfileLabelPhotoDetailViewState;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(39);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLabelEditorBinding
    public void setEllipsizeController(EllipsizeEditTextController ellipsizeEditTextController) {
        this.mEllipsizeController = ellipsizeEditTextController;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLabelEditorBinding
    public void setClearTextController(ClearableEditTextController clearableEditTextController) {
        this.mClearTextController = clearableEditTextController;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(6);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLabelEditorBinding
    public void setViewModel(WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel) {
        this.mViewModel = workfileLabelPhotoDetailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModelAttachment((WorkfileAttachmentViewModel) obj, i2);
    }

    private boolean onChangeViewModelAttachment(WorkfileAttachmentViewModel workfileAttachmentViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        boolean zIsEditable;
        String label;
        AttachmentClassificationType classification;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState = this.mViewState;
        ClearableEditTextController clearableEditTextController = this.mClearTextController;
        WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel = this.mViewModel;
        long j2 = 34 & j;
        if (j2 == 0 || workfileLabelPhotoDetailViewState == null) {
            zIsEditable = false;
            label = null;
        } else {
            label = workfileLabelPhotoDetailViewState.getLabel();
            zIsEditable = workfileLabelPhotoDetailViewState.isEditable();
        }
        long j3 = 40 & j;
        long j4 = 49 & j;
        if (j4 == 0) {
            classification = null;
        } else {
            WorkfileAttachmentViewModel attachment = workfileLabelPhotoDetailViewModel != null ? workfileLabelPhotoDetailViewModel.getAttachment() : null;
            updateRegistration(0, attachment);
            if (attachment != null) {
                classification = attachment.getClassification();
            } else {
                classification = null;
            }
        }
        if (j2 != 0) {
            JavaBindingAdapters.setEnabledWhen(this.mboundView1, Boolean.valueOf(zIsEditable));
            JavaBindingAdapters.setEnabledWhen(this.photoNameEdit, Boolean.valueOf(zIsEditable));
            TextViewsBindingAdaptersKt.textBinding(this.photoNameEdit, label, Boolean.valueOf(zIsEditable));
            TextViewBindingAdapter.setText(this.photoNameLabel, label);
            JavaBindingAdapters.setEnabledWhen(this.photoNameLabel, Boolean.valueOf(zIsEditable));
        }
        if (j4 != 0) {
            PhotoViewerBindingAdaptersKt.setInputTypeFromAttachmentType(this.photoNameEdit, classification);
        }
        if ((j & 32) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.photoNameEdit, null, this.mCallback3, null, null);
        }
        if (j3 != 0) {
            TextViewsBindingAdaptersKt.setupClearControllerAndFocusListener(this.photoNameEdit, clearableEditTextController, null);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnTextChanged.Listener
    public final void _internalCallbackOnTextChanged(int i, CharSequence charSequence, int i2, int i3, int i4) {
        WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel = this.mViewModel;
        if (workfileLabelPhotoDetailViewModel == null || charSequence == null) {
            return;
        }
        charSequence.toString();
        workfileLabelPhotoDetailViewModel.onPhotoLabelChanged(charSequence.toString());
    }
}
