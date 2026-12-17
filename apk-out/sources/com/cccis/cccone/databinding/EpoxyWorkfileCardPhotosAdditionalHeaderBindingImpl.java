package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.cccone.views.workFile.widget.AdditionalPhotosHeader;
import com.cccis.cccone.views.workFile.widget.AdditionalPhotosHeaderKt;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardPhotosAdditionalHeaderBindingImpl extends EpoxyWorkfileCardPhotosAdditionalHeaderBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final FrameLayout mboundView0;
    private final AdditionalPhotosHeader mboundView1;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public EpoxyWorkfileCardPhotosAdditionalHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardPhotosAdditionalHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.mDirtyFlags = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.mboundView0 = frameLayout;
        frameLayout.setTag(null);
        AdditionalPhotosHeader additionalPhotosHeader = (AdditionalPhotosHeader) objArr[1];
        this.mboundView1 = additionalPhotosHeader;
        additionalPhotosHeader.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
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
        if (2 == i) {
            setAddFromLibraryButtonIsVisible(((Boolean) obj).booleanValue());
            return true;
        }
        if (37 == i) {
            setTitle((String) obj);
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

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosAdditionalHeaderBinding
    public void setAddFromLibraryButtonIsVisible(boolean z) {
        this.mAddFromLibraryButtonIsVisible = z;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosAdditionalHeaderBinding
    public void setTitle(String str) {
        this.mTitle = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(37);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosAdditionalHeaderBinding
    public void setDelegate(PhotosCardDelegate photosCardDelegate) {
        this.mDelegate = photosCardDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosAdditionalHeaderBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        boolean z = this.mAddFromLibraryButtonIsVisible;
        String str = this.mTitle;
        PhotosCardDelegate photosCardDelegate = this.mDelegate;
        if ((j & 23) != 0) {
            AdditionalPhotosHeaderKt.setHeaderTitleAttributes(this.mboundView1, str, Boolean.valueOf(z), photosCardDelegate);
        }
    }
}
