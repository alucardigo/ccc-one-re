package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.DamagePhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardPhotosDamageBindingImpl extends EpoxyWorkfileCardPhotosDamageBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final ConstraintLayout mboundView1;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"thumbnail_view", "thumbnail_view", "thumbnail_view"}, new int[]{2, 3, 4}, new int[]{R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view});
        sViewsWithIds = null;
    }

    public EpoxyWorkfileCardPhotosDamageBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardPhotosDamageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ThumbnailViewBinding) objArr[3], (ThumbnailViewBinding) objArr[2], (ThumbnailViewBinding) objArr[4]);
        this.mDirtyFlags = -1L;
        setContainedBinding(this.damagePhotosCenter);
        setContainedBinding(this.damagePhotosLeft);
        setContainedBinding(this.damagePhotosRight);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }
        this.damagePhotosLeft.invalidateAll();
        this.damagePhotosCenter.invalidateAll();
        this.damagePhotosRight.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.damagePhotosLeft.hasPendingBindings() || this.damagePhotosCenter.hasPendingBindings() || this.damagePhotosRight.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((DamagePhotosViewModel) obj);
            return true;
        }
        if (11 == i) {
            setDelegate((PhotosCardDelegate) obj);
            return true;
        }
        if (20 != i) {
            return false;
        }
        setImageLoader((ImageLoader) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosDamageBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosDamageBinding
    public void setViewModel(DamagePhotosViewModel damagePhotosViewModel) {
        this.mViewModel = damagePhotosViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosDamageBinding
    public void setDelegate(PhotosCardDelegate photosCardDelegate) {
        this.mDelegate = photosCardDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosDamageBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.damagePhotosLeft.setLifecycleOwner(lifecycleOwner);
        this.damagePhotosCenter.setLifecycleOwner(lifecycleOwner);
        this.damagePhotosRight.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeDamagePhotosLeft((ThumbnailViewBinding) obj, i2);
        }
        if (i == 1) {
            return onChangeDamagePhotosCenter((ThumbnailViewBinding) obj, i2);
        }
        if (i == 2) {
            return onChangeViewModelDamageRight((PhotoThumbnailViewModel) obj, i2);
        }
        if (i == 3) {
            return onChangeViewModelDamageCenter((PhotoThumbnailViewModel) obj, i2);
        }
        if (i == 4) {
            return onChangeViewModelDamageLeft((PhotoThumbnailViewModel) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return onChangeDamagePhotosRight((ThumbnailViewBinding) obj, i2);
    }

    private boolean onChangeDamagePhotosLeft(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeDamagePhotosCenter(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelDamageRight(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelDamageCenter(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewModelDamageLeft(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangeDamagePhotosRight(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        PhotoThumbnailViewModel damageRight;
        PhotoThumbnailViewModel damageCenter;
        PhotoThumbnailViewModel damageLeft;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        DamagePhotosViewModel damagePhotosViewModel = this.mViewModel;
        PhotosCardDelegate photosCardDelegate = this.mDelegate;
        ImageLoader imageLoader = this.mImageLoader;
        long j3 = 1088 & j;
        if ((1180 & j) != 0) {
            if ((j & 1156) != 0) {
                damageRight = damagePhotosViewModel != null ? damagePhotosViewModel.getDamageRight() : null;
                updateRegistration(2, damageRight);
            } else {
                damageRight = null;
            }
            if ((j & 1160) != 0) {
                damageCenter = damagePhotosViewModel != null ? damagePhotosViewModel.getDamageCenter() : null;
                j2 = 1168;
                updateRegistration(3, damageCenter);
            } else {
                j2 = 1168;
                damageCenter = null;
            }
            if ((j & j2) != 0) {
                damageLeft = damagePhotosViewModel != null ? damagePhotosViewModel.getDamageLeft() : null;
                updateRegistration(4, damageLeft);
            } else {
                damageLeft = null;
            }
        } else {
            j2 = 1168;
            damageRight = null;
            damageCenter = null;
            damageLeft = null;
        }
        long j4 = j & 1536;
        if ((j & 1280) != 0) {
            this.damagePhotosCenter.setDelegate(photosCardDelegate);
            this.damagePhotosLeft.setDelegate(photosCardDelegate);
            this.damagePhotosRight.setDelegate(photosCardDelegate);
        }
        if (j4 != 0) {
            this.damagePhotosCenter.setLoader(imageLoader);
            this.damagePhotosLeft.setLoader(imageLoader);
            this.damagePhotosRight.setLoader(imageLoader);
        }
        if (j3 != 0) {
            this.damagePhotosCenter.setResolver(attachmentResourceResolver);
            this.damagePhotosLeft.setResolver(attachmentResourceResolver);
            this.damagePhotosRight.setResolver(attachmentResourceResolver);
        }
        if ((j & 1160) != 0) {
            this.damagePhotosCenter.setViewModel(damageCenter);
        }
        if ((j & j2) != 0) {
            this.damagePhotosLeft.setViewModel(damageLeft);
        }
        if ((j & 1156) != 0) {
            this.damagePhotosRight.setViewModel(damageRight);
        }
        if ((j & 1152) != 0) {
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, damagePhotosViewModel, null);
        }
        executeBindingsOn(this.damagePhotosLeft);
        executeBindingsOn(this.damagePhotosCenter);
        executeBindingsOn(this.damagePhotosRight);
    }
}
