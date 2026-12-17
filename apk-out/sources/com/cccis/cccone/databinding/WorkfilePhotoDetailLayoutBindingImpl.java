package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.ImageViewBindingAdaptersKt;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.TouchImageView;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePhotoDetailLayoutBindingImpl extends WorkfilePhotoDetailLayoutBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"workfile_photo_detail_sharing_layout"}, new int[]{4}, new int[]{R.layout.workfile_photo_detail_sharing_layout});
        includedLayouts.setIncludes(1, new String[]{"workfile_photo_detail_label_editor"}, new int[]{3}, new int[]{R.layout.workfile_photo_detail_label_editor});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.progress, 5);
    }

    public WorkfilePhotoDetailLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    private WorkfilePhotoDetailLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TouchImageView) objArr[2], (WorkfilePhotoDetailLabelEditorBinding) objArr[3], (WorkfilePhotoDetailSharingLayoutBinding) objArr[4], (FrameLayout) objArr[1], (ProgressBar) objArr[5], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.photoDetailImageView.setTag(null);
        setContainedBinding(this.photoDetailLabelEditor);
        setContainedBinding(this.photoDetailSharing);
        this.photoEditorsLayoutContainer.setTag(null);
        this.workfilePhotoDetailLayoutRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 512L;
        }
        this.photoDetailLabelEditor.invalidateAll();
        this.photoDetailSharing.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.photoDetailLabelEditor.hasPendingBindings() || this.photoDetailSharing.hasPendingBindings();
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
        setViewModel((WorkfileLabelPhotoDetailViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLayoutBinding
    public void setPhotoSharingViewState(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState) {
        this.mPhotoSharingViewState = workfilePhotoDetailSharingViewState;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(30);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLayoutBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLayoutBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLayoutBinding
    public void setClearTextController(ClearableEditTextController clearableEditTextController) {
        this.mClearTextController = clearableEditTextController;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(6);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailLayoutBinding
    public void setViewModel(WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel) {
        this.mViewModel = workfileLabelPhotoDetailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.photoDetailLabelEditor.setLifecycleOwner(lifecycleOwner);
        this.photoDetailSharing.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangePhotoDetailSharing((WorkfilePhotoDetailSharingLayoutBinding) obj, i2);
        }
        if (i == 1) {
            return onChangePhotoDetailLabelEditor((WorkfilePhotoDetailLabelEditorBinding) obj, i2);
        }
        if (i == 2) {
            return onChangeViewModelState((LiveData) obj, i2);
        }
        if (i != 3) {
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

    private boolean onChangePhotoDetailLabelEditor(WorkfilePhotoDetailLabelEditorBinding workfilePhotoDetailLabelEditorBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelState(LiveData<WorkfileLabelPhotoDetailViewState> liveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelAttachmentGuid(LiveData<String> liveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String str;
        WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState;
        Object obj;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState = this.mPhotoSharingViewState;
        ImageLoader imageLoader = this.mImageLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        ClearableEditTextController clearableEditTextController = this.mClearTextController;
        WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel = this.mViewModel;
        long j2 = 528 & j;
        long j3 = 872 & j;
        long j4 = 640 & j;
        Object obj2 = null;
        if ((876 & j) != 0) {
            if ((j & 772) == 0) {
                obj = null;
            } else {
                LiveData<WorkfileLabelPhotoDetailViewState> state = workfileLabelPhotoDetailViewModel != null ? workfileLabelPhotoDetailViewModel.getState() : null;
                updateLiveDataRegistration(2, state);
                if (state != null) {
                    obj = (WorkfileLabelPhotoDetailViewState) state.getValue();
                } else {
                    obj = null;
                }
            }
            if (j3 != 0) {
                LiveData<String> attachmentGuid = workfileLabelPhotoDetailViewModel != null ? workfileLabelPhotoDetailViewModel.getAttachmentGuid() : null;
                updateLiveDataRegistration(3, attachmentGuid);
                if (attachmentGuid != null) {
                    obj2 = (String) attachmentGuid.getValue();
                }
            }
            Object obj3 = obj2;
            obj2 = obj;
            str = obj3;
        } else {
            str = 0;
        }
        if (j3 != 0) {
            workfileLabelPhotoDetailViewState = obj2;
            ImageViewBindingAdaptersKt.loadImage(this.photoDetailImageView, str, imageLoader, attachmentResourceResolver, false, Options.centerOverflowed(), null, this.progress);
        } else {
            workfileLabelPhotoDetailViewState = obj2;
        }
        if (j4 != 0) {
            this.photoDetailLabelEditor.setClearTextController(clearableEditTextController);
        }
        if ((768 & j) != r4) {
            this.photoDetailLabelEditor.setViewModel(workfileLabelPhotoDetailViewModel);
            this.photoDetailSharing.setController(workfileLabelPhotoDetailViewModel);
        }
        if ((j & 772) != 0) {
            this.photoDetailLabelEditor.setViewState(workfileLabelPhotoDetailViewState);
        }
        if (j2 != 0) {
            this.photoDetailSharing.setViewState(workfilePhotoDetailSharingViewState);
        }
        executeBindingsOn(this.photoDetailLabelEditor);
        executeBindingsOn(this.photoDetailSharing);
    }
}
