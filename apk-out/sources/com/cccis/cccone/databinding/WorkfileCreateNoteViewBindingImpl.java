package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.generated.callback.OnTextChanged;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteActionsListener;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteViewModel;
import com.cccis.framework.ui.MaterialTextLayout;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileCreateNoteViewBindingImpl extends WorkfileCreateNoteViewBinding implements OnClickListener.Listener, OnTextChanged.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private OnFocusChangeListenerImpl mActionsListenerOnNoteTextFocusChangeAndroidViewViewOnFocusChangeListener;
    private final View.OnClickListener mCallback27;
    private final View.OnClickListener mCallback28;
    private final TextViewBindingAdapter.OnTextChanged mCallback29;
    private final View.OnClickListener mCallback30;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.contentCreateNote, 5);
        sparseIntArray.put(R.id.noteTypeLayout, 6);
        sparseIntArray.put(R.id.noteTypeIcon, 7);
        sparseIntArray.put(R.id.criticalText, 8);
        sparseIntArray.put(R.id.criticalIcon, 9);
        sparseIntArray.put(R.id.noteTextErrorMessage, 10);
    }

    public WorkfileCreateNoteViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private WorkfileCreateNoteViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ConstraintLayout) objArr[5], (Button) objArr[4], (Button) objArr[2], (ImageView) objArr[9], (TextView) objArr[8], (EditText) objArr[3], (TextView) objArr[10], (TextInputEditText) objArr[1], (ImageView) objArr[7], (MaterialTextLayout) objArr[6], (NestedScrollView) objArr[0]);
        this.mDirtyFlags = -1L;
        this.createNoteButton.setTag(null);
        this.criticalButton.setTag(null);
        this.noteText.setTag(null);
        this.noteTypeEditText.setTag(null);
        this.nsvNote.setTag(null);
        setRootTag(view);
        this.mCallback27 = new OnClickListener(this, 1);
        this.mCallback28 = new OnClickListener(this, 2);
        this.mCallback29 = new OnTextChanged(this, 3);
        this.mCallback30 = new OnClickListener(this, 4);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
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
        if (1 == i) {
            setActionsListener((CreateNoteActionsListener) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((CreateNoteViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileCreateNoteViewBinding
    public void setActionsListener(CreateNoteActionsListener createNoteActionsListener) {
        this.mActionsListener = createNoteActionsListener;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileCreateNoteViewBinding
    public void setViewModel(CreateNoteViewModel createNoteViewModel) {
        updateRegistration(0, createNoteViewModel);
        this.mViewModel = createNoteViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((CreateNoteViewModel) obj, i2);
    }

    private boolean onChangeViewModel(CreateNoteViewModel createNoteViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        OnFocusChangeListenerImpl value;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CreateNoteActionsListener createNoteActionsListener = this.mActionsListener;
        CreateNoteViewModel createNoteViewModel = this.mViewModel;
        long j2 = 6 & j;
        if (j2 == 0 || createNoteActionsListener == null) {
            value = null;
        } else {
            OnFocusChangeListenerImpl onFocusChangeListenerImpl = this.mActionsListenerOnNoteTextFocusChangeAndroidViewViewOnFocusChangeListener;
            if (onFocusChangeListenerImpl == null) {
                onFocusChangeListenerImpl = new OnFocusChangeListenerImpl();
                this.mActionsListenerOnNoteTextFocusChangeAndroidViewViewOnFocusChangeListener = onFocusChangeListenerImpl;
            }
            value = onFocusChangeListenerImpl.setValue(createNoteActionsListener);
        }
        if ((j & 4) != 0) {
            this.createNoteButton.setOnClickListener(this.mCallback30);
            this.criticalButton.setOnClickListener(this.mCallback28);
            TextViewBindingAdapter.setTextWatcher(this.noteText, null, this.mCallback29, null, null);
            this.noteTypeEditText.setOnClickListener(this.mCallback27);
        }
        if (j2 != 0) {
            this.noteText.setOnFocusChangeListener(value);
        }
    }

    public static class OnFocusChangeListenerImpl implements View.OnFocusChangeListener {
        private CreateNoteActionsListener value;

        public OnFocusChangeListenerImpl setValue(CreateNoteActionsListener createNoteActionsListener) {
            this.value = createNoteActionsListener;
            if (createNoteActionsListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            this.value.onNoteTextFocusChange(view, z);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        CreateNoteActionsListener createNoteActionsListener;
        if (i == 1) {
            CreateNoteActionsListener createNoteActionsListener2 = this.mActionsListener;
            if (createNoteActionsListener2 != null) {
                createNoteActionsListener2.onNoteTypeClick();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 4 && (createNoteActionsListener = this.mActionsListener) != null) {
                createNoteActionsListener.onCreateNoteClicked();
                return;
            }
            return;
        }
        CreateNoteViewModel createNoteViewModel = this.mViewModel;
        if (createNoteViewModel != null) {
            createNoteViewModel.toggleIsCritical();
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnTextChanged.Listener
    public final void _internalCallbackOnTextChanged(int i, CharSequence charSequence, int i2, int i3, int i4) {
        CreateNoteViewModel createNoteViewModel = this.mViewModel;
        if (createNoteViewModel == null || charSequence == null) {
            return;
        }
        charSequence.toString();
        createNoteViewModel.onNoteTextChanged(charSequence.toString());
    }
}
