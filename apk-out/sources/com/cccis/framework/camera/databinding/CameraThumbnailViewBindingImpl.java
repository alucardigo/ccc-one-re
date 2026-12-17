package com.cccis.framework.camera.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.camera.BR;
import com.cccis.framework.camera.ui.thumbnails.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes7.dex */
public class CameraThumbnailViewBindingImpl extends CameraThumbnailViewBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public CameraThumbnailViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, sIncludes, sViewsWithIds));
    }

    private CameraThumbnailViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.imageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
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
        if (BR.resolver == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (BR.viewModel == i) {
            setViewModel((ThumbnailViewModel) obj);
            return true;
        }
        if (BR.imageLoader != i) {
            return false;
        }
        setImageLoader((ImageLoader) obj);
        return true;
    }

    @Override // com.cccis.framework.camera.databinding.CameraThumbnailViewBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.resolver);
        super.requestRebind();
    }

    @Override // com.cccis.framework.camera.databinding.CameraThumbnailViewBinding
    public void setViewModel(ThumbnailViewModel thumbnailViewModel) {
        this.mViewModel = thumbnailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // com.cccis.framework.camera.databinding.CameraThumbnailViewBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.imageLoader);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        ThumbnailViewModel thumbnailViewModel = this.mViewModel;
        ImageLoader imageLoader = this.mImageLoader;
        long j2 = j & 15;
        String attachmentGuid = (j2 == 0 || thumbnailViewModel == null) ? null : thumbnailViewModel.getAttachmentGuid();
        if (j2 != 0) {
            JavaBindingAdapters.loadImage(this.imageView, attachmentGuid, imageLoader, attachmentResourceResolver, true);
        }
    }
}
