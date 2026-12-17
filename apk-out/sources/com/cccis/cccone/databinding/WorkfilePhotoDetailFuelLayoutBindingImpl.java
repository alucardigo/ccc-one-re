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
import com.cccis.cccone.generated.callback.OnFuelBarChangeListener;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBarDataBindingKt;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.cccis.framework.ui.widget.TouchImageView;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePhotoDetailFuelLayoutBindingImpl extends WorkfilePhotoDetailFuelLayoutBinding implements OnFuelBarChangeListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.OnFuelBarChangeListener mCallback21;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"workfile_photo_detail_sharing_layout"}, new int[]{3}, new int[]{R.layout.workfile_photo_detail_sharing_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.photoEditorsLayoutContainer, 4);
        sparseIntArray.put(R.id.progress, 5);
    }

    public WorkfilePhotoDetailFuelLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    private WorkfilePhotoDetailFuelLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (FuelLevelBar) objArr[1], (TouchImageView) objArr[2], (WorkfilePhotoDetailSharingLayoutBinding) objArr[3], (FrameLayout) objArr[4], (ProgressBar) objArr[5], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.content.setTag(null);
        this.photoDetailImageView.setTag(null);
        setContainedBinding(this.photoDetailSharing);
        this.workfilePhotoDetailLayoutRoot.setTag(null);
        setRootTag(view);
        this.mCallback21 = new OnFuelBarChangeListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 128L;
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
        if (39 == i) {
            setViewState((WorkfileFuelPhotoDetailViewState) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((WorkfileFuelDetailViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailFuelLayoutBinding
    public void setPhotoSharingViewState(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState) {
        this.mPhotoSharingViewState = workfilePhotoDetailSharingViewState;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(30);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailFuelLayoutBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailFuelLayoutBinding
    public void setViewState(WorkfileFuelPhotoDetailViewState workfileFuelPhotoDetailViewState) {
        this.mViewState = workfileFuelPhotoDetailViewState;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(39);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailFuelLayoutBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailFuelLayoutBinding
    public void setViewModel(WorkfileFuelDetailViewModel workfileFuelDetailViewModel) {
        this.mViewModel = workfileFuelDetailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 64;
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
        if (i != 1) {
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

    private boolean onChangeViewModelAttachmentGuid(LiveData<String> liveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String value;
        boolean zIsEnabled;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState = this.mPhotoSharingViewState;
        ImageLoader imageLoader = this.mImageLoader;
        WorkfileFuelPhotoDetailViewState workfileFuelPhotoDetailViewState = this.mViewState;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        WorkfileFuelDetailViewModel workfileFuelDetailViewModel = this.mViewModel;
        long j2 = 132 & j;
        long j3 = 234 & j;
        FuelLevelBar.FuelLevel fuelLevel = null;
        if (j3 == 0) {
            value = null;
        } else {
            LiveData<String> attachmentGuid = workfileFuelDetailViewModel != null ? workfileFuelDetailViewModel.getAttachmentGuid() : null;
            updateLiveDataRegistration(1, attachmentGuid);
            if (attachmentGuid != null) {
                value = attachmentGuid.getValue();
            } else {
                value = null;
            }
        }
        long j4 = 144 & j;
        if (j4 == 0 || workfileFuelPhotoDetailViewState == null) {
            zIsEnabled = false;
        } else {
            fuelLevel = workfileFuelPhotoDetailViewState.getFuelLevel();
            zIsEnabled = workfileFuelPhotoDetailViewState.isEnabled();
        }
        if (j4 != 0) {
            JavaBindingAdapters.setEnabledWhen(this.content, Boolean.valueOf(zIsEnabled));
            FuelLevelBarDataBindingKt.setBarFuelLevel(this.content, fuelLevel);
        }
        if ((128 & j) != 0) {
            FuelLevelBarDataBindingKt.setOnFuelChangedListener(this.content, this.mCallback21);
        }
        if (j3 != 0) {
            ImageViewBindingAdaptersKt.loadImage(this.photoDetailImageView, value, imageLoader, attachmentResourceResolver, false, Options.centerOverflowed(), null, this.progress);
        }
        if ((j & 192) != 0) {
            this.photoDetailSharing.setController(workfileFuelDetailViewModel);
        }
        if (j2 != 0) {
            this.photoDetailSharing.setViewState(workfilePhotoDetailSharingViewState);
        }
        executeBindingsOn(this.photoDetailSharing);
    }

    @Override // com.cccis.cccone.generated.callback.OnFuelBarChangeListener.Listener
    public final void _internalCallbackOnFuelLevelChanged(int i, FuelLevelBar.FuelLevel fuelLevel) {
        WorkfileFuelDetailViewModel workfileFuelDetailViewModel = this.mViewModel;
        if (workfileFuelDetailViewModel != null) {
            workfileFuelDetailViewModel.onFuelLevelChanged(fuelLevel);
        }
    }
}
