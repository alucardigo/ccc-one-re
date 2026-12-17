package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.ImageViewBindingAdaptersKt;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnTextChanged;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.cccone.views.workFile.photoDetail.odometer.OdometerViewState;
import com.cccis.cccone.views.workFile.photoDetail.odometer.WorkfileOdometerDetailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.NumericTextInputEditText;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.TouchImageView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePhotoDetailOdometerLayoutBindingImpl extends WorkfilePhotoDetailOdometerLayoutBinding implements OnTextChanged.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final TextViewBindingAdapter.OnTextChanged mCallback55;
    private long mDirtyFlags;
    private final TextInputLayout mboundView1;
    private final NumericTextInputEditText mboundView2;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"workfile_photo_detail_sharing_layout"}, new int[]{4}, new int[]{R.layout.workfile_photo_detail_sharing_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.photoEditorsLayoutContainer, 5);
        sparseIntArray.put(R.id.progress, 6);
    }

    public WorkfilePhotoDetailOdometerLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private WorkfilePhotoDetailOdometerLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TouchImageView) objArr[3], (WorkfilePhotoDetailSharingLayoutBinding) objArr[4], (FrameLayout) objArr[5], (ProgressBar) objArr[6], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        TextInputLayout textInputLayout = (TextInputLayout) objArr[1];
        this.mboundView1 = textInputLayout;
        textInputLayout.setTag(null);
        NumericTextInputEditText numericTextInputEditText = (NumericTextInputEditText) objArr[2];
        this.mboundView2 = numericTextInputEditText;
        numericTextInputEditText.setTag(null);
        this.photoDetailImageView.setTag(null);
        setContainedBinding(this.photoDetailSharing);
        this.workfilePhotoDetailLayoutRoot.setTag(null);
        setRootTag(view);
        this.mCallback55 = new OnTextChanged(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 256L;
        }
        this.photoDetailSharing.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.photoDetailSharing.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (30 == i) {
            setPhotoSharingViewState((WorkfilePhotoDetailSharingViewState) obj);
            return true;
        }
        if (20 == i) {
            setImageLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (6 == i) {
            setClearTextController((ClearableEditTextController) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((WorkfileOdometerDetailViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailOdometerLayoutBinding
    public void setPhotoSharingViewState(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState) {
        this.mPhotoSharingViewState = workfilePhotoDetailSharingViewState;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(30);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailOdometerLayoutBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailOdometerLayoutBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailOdometerLayoutBinding
    public void setClearTextController(ClearableEditTextController clearableEditTextController) {
        this.mClearTextController = clearableEditTextController;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(6);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailOdometerLayoutBinding
    public void setViewModel(WorkfileOdometerDetailViewModel workfileOdometerDetailViewModel) {
        this.mViewModel = workfileOdometerDetailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.photoDetailSharing.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangePhotoDetailSharing((WorkfilePhotoDetailSharingLayoutBinding) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelState((LiveData) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeViewModelAttachmentGuid((LiveData) obj, i2);
    }

    private boolean onChangePhotoDetailSharing(WorkfilePhotoDetailSharingLayoutBinding workfilePhotoDetailSharingLayoutBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelState(LiveData<OdometerViewState> liveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelAttachmentGuid(LiveData<String> liveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [androidx.databinding.InverseBindingListener, androidx.databinding.adapters.TextViewBindingAdapter$AfterTextChanged, androidx.databinding.adapters.TextViewBindingAdapter$BeforeTextChanged] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.view.View$OnFocusChangeListener] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        boolean zIsEnabled;
        String mileageInText;
        String value;
        TextViewBindingAdapter.BeforeTextChanged beforeTextChanged;
        ?? r11;
        ?? r12;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState = this.mPhotoSharingViewState;
        ImageLoader imageLoader = this.mImageLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        ClearableEditTextController clearableEditTextController = this.mClearTextController;
        WorkfileOdometerDetailViewModel workfileOdometerDetailViewModel = this.mViewModel;
        long j2 = 264 & j;
        long j3 = 436 & j;
        long j4 = 320 & j;
        long j5 = 386;
        if ((438 & j) != 0) {
            if ((j & 386) == 0) {
                zIsEnabled = false;
                mileageInText = null;
            } else {
                LiveData<OdometerViewState> state = workfileOdometerDetailViewModel != null ? workfileOdometerDetailViewModel.getState() : null;
                updateLiveDataRegistration(1, state);
                OdometerViewState value2 = state != null ? state.getValue() : null;
                if (value2 != null) {
                    mileageInText = value2.getMileageInText();
                    zIsEnabled = value2.isEnabled();
                } else {
                    zIsEnabled = false;
                    mileageInText = null;
                }
            }
            if (j3 != 0) {
                LiveData<String> attachmentGuid = workfileOdometerDetailViewModel != null ? workfileOdometerDetailViewModel.getAttachmentGuid() : null;
                updateLiveDataRegistration(2, attachmentGuid);
                value = attachmentGuid != null ? attachmentGuid.getValue() : null;
                if ((j & j5) != 0) {
                    beforeTextChanged = null;
                    JavaBindingAdapters.setEnabledWhen(this.mboundView1, Boolean.valueOf(zIsEnabled));
                    TextViewBindingAdapter.setText(this.mboundView2, mileageInText);
                    JavaBindingAdapters.setEnabledWhen(this.mboundView2, Boolean.valueOf(zIsEnabled));
                } else {
                    beforeTextChanged = null;
                }
                if ((256 & j) != 0) {
                    r12 = beforeTextChanged;
                    TextViewBindingAdapter.setTextWatcher(this.mboundView2, r12, this.mCallback55, r12, r12);
                } else {
                    r11 = beforeTextChanged;
                }
                if (j4 != 0) {
                    r11 = r12;
                    TextViewsBindingAdaptersKt.setupClearControllerAndFocusListener(this.mboundView2, clearableEditTextController, r11);
                }
                if (j3 != 0) {
                    ImageViewBindingAdaptersKt.loadImage(this.photoDetailImageView, value, imageLoader, attachmentResourceResolver, false, Options.centerOverflowed(), null, this.progress);
                }
                if ((j & 384) != 0) {
                    this.photoDetailSharing.setController(workfileOdometerDetailViewModel);
                }
                if (j2 != 0) {
                    this.photoDetailSharing.setViewState(workfilePhotoDetailSharingViewState);
                }
                executeBindingsOn(this.photoDetailSharing);
            }
            j5 = 386;
        } else {
            j5 = 386;
            zIsEnabled = false;
            mileageInText = null;
        }
        if ((j & j5) != 0) {
            beforeTextChanged = null;
            JavaBindingAdapters.setEnabledWhen(this.mboundView1, Boolean.valueOf(zIsEnabled));
            TextViewBindingAdapter.setText(this.mboundView2, mileageInText);
            JavaBindingAdapters.setEnabledWhen(this.mboundView2, Boolean.valueOf(zIsEnabled));
        } else {
            beforeTextChanged = null;
        }
        if ((256 & j) != 0) {
            r12 = beforeTextChanged;
            TextViewBindingAdapter.setTextWatcher(this.mboundView2, r12, this.mCallback55, r12, r12);
        } else {
            r11 = beforeTextChanged;
        }
        if (j4 != 0) {
            r11 = r12;
            TextViewsBindingAdaptersKt.setupClearControllerAndFocusListener(this.mboundView2, clearableEditTextController, r11);
        }
        if (j3 != 0) {
            ImageViewBindingAdaptersKt.loadImage(this.photoDetailImageView, value, imageLoader, attachmentResourceResolver, false, Options.centerOverflowed(), null, this.progress);
        }
        if ((j & 384) != 0) {
            this.photoDetailSharing.setController(workfileOdometerDetailViewModel);
        }
        if (j2 != 0) {
            this.photoDetailSharing.setViewState(workfilePhotoDetailSharingViewState);
        }
        executeBindingsOn(this.photoDetailSharing);
    }

    @Override // com.cccis.cccone.generated.callback.OnTextChanged.Listener
    public final void _internalCallbackOnTextChanged(int i, CharSequence charSequence, int i2, int i3, int i4) {
        WorkfileOdometerDetailViewModel workfileOdometerDetailViewModel = this.mViewModel;
        if (workfileOdometerDetailViewModel == null || charSequence == null) {
            return;
        }
        charSequence.toString();
        workfileOdometerDetailViewModel.onOdometerChanged(charSequence.toString());
    }
}
