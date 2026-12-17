package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.ImageViewBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileCardThumbnailBindingImpl extends WorkfileCardThumbnailBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback47;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.noPhotoView, 4);
    }

    public WorkfileCardThumbnailBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private WorkfileCardThumbnailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[2], (ImageView) objArr[3], (TextView) objArr[4], (ImageView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.addEditLabel.setTag(null);
        this.cameraImage.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.thumbnailImage.setTag(null);
        setRootTag(view);
        this.mCallback47 = new OnClickListener(this, 1);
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
        if (23 == i) {
            setLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((ThumbnailViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((ThumbnailDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileCardThumbnailBinding
    public void setLoader(ImageLoader imageLoader) {
        this.mLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileCardThumbnailBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileCardThumbnailBinding
    public void setViewModel(ThumbnailViewModel thumbnailViewModel) {
        updateRegistration(0, thumbnailViewModel);
        this.mViewModel = thumbnailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileCardThumbnailBinding
    public void setDelegate(ThumbnailDelegate thumbnailDelegate) {
        this.mDelegate = thumbnailDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((ThumbnailViewModel) obj, i2);
    }

    private boolean onChangeViewModel(ThumbnailViewModel thumbnailViewModel, int i) {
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
        long j2;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zIsLabelVisible;
        boolean canCaptureNewPhoto;
        Options imageOptions;
        String guid;
        String label;
        boolean zIsImageResourceDisplayed;
        boolean zIsClickable;
        boolean zIsClickable2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ImageLoader imageLoader = this.mLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        ThumbnailViewModel thumbnailViewModel = this.mViewModel;
        ThumbnailDelegate thumbnailDelegate = this.mDelegate;
        Options options = null;
        boolean z4 = false;
        if ((j & 23) != 0) {
            if (thumbnailViewModel != null) {
                imageOptions = thumbnailViewModel.getImageOptions();
                guid = thumbnailViewModel.getGuid();
            } else {
                imageOptions = null;
                guid = null;
            }
            long j3 = j & 17;
            if (j3 != 0) {
                if (thumbnailViewModel != null) {
                    zIsImageResourceDisplayed = thumbnailViewModel.isImageResourceDisplayed();
                    label = thumbnailViewModel.getLabel();
                    zIsLabelVisible = thumbnailViewModel.isLabelVisible();
                    zIsClickable = thumbnailViewModel.isClickable();
                    zIsClickable2 = thumbnailViewModel.isClickable();
                    canCaptureNewPhoto = thumbnailViewModel.getCanCaptureNewPhoto();
                } else {
                    label = null;
                    zIsImageResourceDisplayed = false;
                    zIsLabelVisible = false;
                    zIsClickable = false;
                    zIsClickable2 = false;
                    canCaptureNewPhoto = false;
                }
                if (j3 != 0) {
                    j = canCaptureNewPhoto ? j | 64 : j | 32;
                }
                boolean z5 = zIsImageResourceDisplayed;
                options = imageOptions;
                z3 = z5;
                str2 = guid;
                str = label;
                z = zIsClickable;
                z2 = zIsClickable2;
                j2 = 23;
            } else {
                j2 = 23;
                z2 = false;
                zIsLabelVisible = false;
                canCaptureNewPhoto = false;
                str2 = guid;
                str = null;
                z = false;
                options = imageOptions;
                z3 = false;
            }
        } else {
            j2 = 23;
            str = null;
            str2 = null;
            z = false;
            z2 = false;
            z3 = false;
            zIsLabelVisible = false;
            canCaptureNewPhoto = false;
        }
        boolean noPhotoAvailable = ((32 & j) == r4 || thumbnailViewModel == null) ? false : thumbnailViewModel.getNoPhotoAvailable();
        long j4 = 17 & j;
        if (j4 != r4) {
            if (canCaptureNewPhoto) {
                noPhotoAvailable = true;
            }
            z4 = noPhotoAvailable;
        }
        if (j4 != r4) {
            this.addEditLabel.setEnabled(z);
            TextViewBindingAdapter.setText(this.addEditLabel, str);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.addEditLabel, Boolean.valueOf(zIsLabelVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.cameraImage, Boolean.valueOf(z4));
            ViewBindingAdapter.setOnClick(this.mboundView0, this.mCallback47, z2);
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.thumbnailImage, Boolean.valueOf(z3));
            if (getBuildSdkInt() >= 4) {
                this.thumbnailImage.setContentDescription(str);
            }
        }
        if ((j & j2) != 0) {
            ImageViewBindingAdaptersKt.loadImage(this.thumbnailImage, str2, imageLoader, attachmentResourceResolver, true, options, null, null);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        ThumbnailViewModel thumbnailViewModel = this.mViewModel;
        ThumbnailDelegate thumbnailDelegate = this.mDelegate;
        if (thumbnailDelegate != null) {
            thumbnailDelegate.selectPhotoThumbnail(thumbnailViewModel);
        }
    }
}
