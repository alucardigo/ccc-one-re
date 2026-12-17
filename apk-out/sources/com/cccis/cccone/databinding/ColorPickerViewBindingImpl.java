package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerViewModel;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class ColorPickerViewBindingImpl extends ColorPickerViewBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener colorTextandroidTextAttrChanged;
    private long mDirtyFlags;
    private final RelativeLayout mboundView0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"toolbar"}, new int[]{2}, new int[]{R.layout.toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.colorPickerContent, 3);
        sparseIntArray.put(R.id.currentColorTextInputLayout, 4);
        sparseIntArray.put(R.id.gridView, 5);
        sparseIntArray.put(R.id.dummyFocusTaker, 6);
    }

    public ColorPickerViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private ColorPickerViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ConstraintLayout) objArr[3], (TextInputEditText) objArr[1], (TextInputLayout) objArr[4], (LinearLayout) objArr[6], (GridView) objArr[5], (ToolbarBinding) objArr[2]);
        this.colorTextandroidTextAttrChanged = new InverseBindingListener() { // from class: com.cccis.cccone.databinding.ColorPickerViewBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(ColorPickerViewBindingImpl.this.colorText);
                ColorPickerViewModel colorPickerViewModel = ColorPickerViewBindingImpl.this.mViewModel;
                if (colorPickerViewModel != null) {
                    colorPickerViewModel.setUpdatedColor(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.colorText.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.mboundView0 = relativeLayout;
        relativeLayout.setTag(null);
        setContainedBinding(this.toolbarBinding);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
        }
        this.toolbarBinding.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.toolbarBinding.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (7 == i) {
            setClearableEditTextController((ClearableEditTextController) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((ColorPickerViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.ColorPickerViewBinding
    public void setClearableEditTextController(ClearableEditTextController clearableEditTextController) {
        this.mClearableEditTextController = clearableEditTextController;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ColorPickerViewBinding
    public void setViewModel(ColorPickerViewModel colorPickerViewModel) {
        updateRegistration(1, colorPickerViewModel);
        this.mViewModel = colorPickerViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.toolbarBinding.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeToolbarBinding((ToolbarBinding) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeViewModel((ColorPickerViewModel) obj, i2);
    }

    private boolean onChangeToolbarBinding(ToolbarBinding toolbarBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModel(ColorPickerViewModel colorPickerViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        int maxColorTextLength;
        String updatedColor;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ClearableEditTextController clearableEditTextController = this.mClearableEditTextController;
        ColorPickerViewModel colorPickerViewModel = this.mViewModel;
        long j2 = 12 & j;
        long j3 = 10 & j;
        if (j3 == 0 || colorPickerViewModel == null) {
            maxColorTextLength = 0;
            updatedColor = null;
        } else {
            updatedColor = colorPickerViewModel.getUpdatedColor();
            maxColorTextLength = colorPickerViewModel.getMaxColorTextLength();
        }
        if (j3 != 0) {
            TextViewBindingAdapter.setText(this.colorText, updatedColor);
            TextViewBindingAdapter.setMaxLength(this.colorText, maxColorTextLength);
        }
        if (j2 != 0) {
            TextViewsBindingAdaptersKt.setClearableEditTextController(this.colorText, clearableEditTextController);
        }
        if ((j & 8) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.colorText, null, null, null, this.colorTextandroidTextAttrChanged);
        }
        executeBindingsOn(this.toolbarBinding);
    }
}
