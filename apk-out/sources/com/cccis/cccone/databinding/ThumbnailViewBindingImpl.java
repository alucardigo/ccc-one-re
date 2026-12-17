package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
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
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class ThumbnailViewBindingImpl extends ThumbnailViewBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback14;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    public ThumbnailViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private ThumbnailViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[4], (TextView) objArr[1], (TextView) objArr[6], (ImageView) objArr[5], (ImageView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.cameraImage.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.noPhotoView.setTag(null);
        this.photoCountBadge.setTag(null);
        this.photoSelectedIcon.setTag(null);
        this.thumbnailImage.setTag(null);
        this.thumbnailLabel.setTag(null);
        setRootTag(view);
        this.mCallback14 = new OnClickListener(this, 1);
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
        if (23 == i) {
            setLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((PhotoThumbnailViewModel) obj);
            return true;
        }
        if (11 == i) {
            setDelegate((PhotosCardDelegate) obj);
            return true;
        }
        if (14 != i) {
            return false;
        }
        setError((Drawable) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.ThumbnailViewBinding
    public void setLoader(ImageLoader imageLoader) {
        this.mLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ThumbnailViewBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ThumbnailViewBinding
    public void setViewModel(PhotoThumbnailViewModel photoThumbnailViewModel) {
        updateRegistration(0, photoThumbnailViewModel);
        this.mViewModel = photoThumbnailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ThumbnailViewBinding
    public void setDelegate(PhotosCardDelegate photosCardDelegate) {
        this.mDelegate = photosCardDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ThumbnailViewBinding
    public void setError(Drawable drawable) {
        this.mError = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(14);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((PhotoThumbnailViewModel) obj, i2);
    }

    private boolean onChangeViewModel(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:33:0x0130  */
    /* JADX WARN: Code duplicated, block: B:36:0x013b  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        String str;
        String str2;
        Options imageOptions;
        boolean z;
        boolean z2;
        boolean z3;
        boolean shouldShowPhotoCountBadge;
        boolean shouldShowNoPhoto;
        boolean sharingTypeEnabled;
        float f;
        boolean z4;
        String guid;
        String label;
        boolean z5;
        boolean shouldShowCamera;
        boolean labelEnabled;
        boolean zIsClickable;
        synchronized (this) {
            j = this.mDirtyFlags;
            j2 = 0;
            this.mDirtyFlags = 0L;
        }
        ImageLoader imageLoader = this.mLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        PhotoThumbnailViewModel photoThumbnailViewModel = this.mViewModel;
        PhotosCardDelegate photosCardDelegate = this.mDelegate;
        Drawable drawable = this.mError;
        long j3 = 55;
        long j4 = 33;
        String photoCountBadgeText = null;
        boolean z6 = false;
        if ((j & 55) != 0) {
            if (photoThumbnailViewModel != null) {
                imageOptions = photoThumbnailViewModel.getImageOptions();
                guid = photoThumbnailViewModel.getGuid();
            } else {
                imageOptions = null;
                guid = null;
            }
            long j5 = j & 33;
            if (j5 != 0) {
                if (photoThumbnailViewModel != null) {
                    boolean zIsImageResourceDisplayed = photoThumbnailViewModel.isImageResourceDisplayed();
                    photoCountBadgeText = photoThumbnailViewModel.getPhotoCountBadgeText();
                    shouldShowCamera = photoThumbnailViewModel.getShouldShowCamera();
                    label = photoThumbnailViewModel.getLabel();
                    boolean labelVisible = photoThumbnailViewModel.getLabelVisible();
                    shouldShowNoPhoto = photoThumbnailViewModel.getShouldShowNoPhoto();
                    labelEnabled = photoThumbnailViewModel.getLabelEnabled();
                    sharingTypeEnabled = photoThumbnailViewModel.getSharingTypeEnabled();
                    zIsClickable = photoThumbnailViewModel.isClickable();
                    shouldShowPhotoCountBadge = photoThumbnailViewModel.getShouldShowPhotoCountBadge();
                    z5 = zIsImageResourceDisplayed;
                    z6 = labelVisible;
                } else {
                    label = null;
                    z5 = false;
                    shouldShowCamera = false;
                    shouldShowPhotoCountBadge = false;
                    shouldShowNoPhoto = false;
                    labelEnabled = false;
                    sharingTypeEnabled = false;
                    zIsClickable = false;
                }
                if (j5 != 0) {
                    j |= z6 ? 128L : 64L;
                }
                j2 = 0;
                float dimension = this.noPhotoView.getResources().getDimension(z6 ? R.dimen.wf_thumbnail_text_size : R.dimen.fast_photo_thumbnail_text_size);
                boolean z7 = shouldShowCamera;
                z4 = z6;
                z6 = z7;
                z2 = z5;
                j3 = 55;
                str2 = guid;
                str = label;
                z3 = labelEnabled;
                j4 = 33;
                f = dimension;
                z = zIsClickable;
            } else {
                str = null;
                z = false;
                z2 = false;
                z3 = false;
                shouldShowPhotoCountBadge = false;
                shouldShowNoPhoto = false;
                sharingTypeEnabled = false;
                str2 = guid;
            }
            if ((j & j4) != j2) {
                JavaBindingAdapters.setVisibilityVisibleWhen(this.cameraImage, Boolean.valueOf(z6));
                ViewBindingAdapter.setOnClick(this.mboundView0, this.mCallback14, z);
                TextViewBindingAdapter.setTextSize(this.noPhotoView, f);
                JavaBindingAdapters.setVisibilityVisibleWhen(this.noPhotoView, Boolean.valueOf(shouldShowNoPhoto));
                TextViewBindingAdapter.setText(this.photoCountBadge, photoCountBadgeText);
                JavaBindingAdapters.setVisibilityVisibleWhen(this.photoCountBadge, Boolean.valueOf(shouldShowPhotoCountBadge));
                JavaBindingAdapters.setVisibilityVisibleWhen(this.photoSelectedIcon, Boolean.valueOf(sharingTypeEnabled));
                JavaBindingAdapters.setVisibleWhenOrInvisible(this.thumbnailImage, Boolean.valueOf(z2));
                this.thumbnailLabel.setEnabled(z3);
                TextViewBindingAdapter.setText(this.thumbnailLabel, str);
                JavaBindingAdapters.setVisibilityVisibleWhen(this.thumbnailLabel, Boolean.valueOf(z4));
                if (getBuildSdkInt() >= 4) {
                    this.thumbnailImage.setContentDescription(str);
                }
            }
            if ((j & j3) != j2) {
                ImageViewBindingAdaptersKt.loadImage(this.thumbnailImage, str2, imageLoader, attachmentResourceResolver, true, imageOptions, drawable, null);
            }
        }
        str = null;
        str2 = null;
        imageOptions = null;
        z = false;
        z2 = false;
        z3 = false;
        shouldShowPhotoCountBadge = false;
        shouldShowNoPhoto = false;
        sharingTypeEnabled = false;
        f = 0.0f;
        z4 = sharingTypeEnabled;
        if ((j & j4) != j2) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.cameraImage, Boolean.valueOf(z6));
            ViewBindingAdapter.setOnClick(this.mboundView0, this.mCallback14, z);
            TextViewBindingAdapter.setTextSize(this.noPhotoView, f);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.noPhotoView, Boolean.valueOf(shouldShowNoPhoto));
            TextViewBindingAdapter.setText(this.photoCountBadge, photoCountBadgeText);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.photoCountBadge, Boolean.valueOf(shouldShowPhotoCountBadge));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.photoSelectedIcon, Boolean.valueOf(sharingTypeEnabled));
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.thumbnailImage, Boolean.valueOf(z2));
            this.thumbnailLabel.setEnabled(z3);
            TextViewBindingAdapter.setText(this.thumbnailLabel, str);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.thumbnailLabel, Boolean.valueOf(z4));
            if (getBuildSdkInt() >= 4) {
                this.thumbnailImage.setContentDescription(str);
            }
        }
        if ((j & j3) != j2) {
            ImageViewBindingAdaptersKt.loadImage(this.thumbnailImage, str2, imageLoader, attachmentResourceResolver, true, imageOptions, drawable, null);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        PhotoThumbnailViewModel photoThumbnailViewModel = this.mViewModel;
        PhotosCardDelegate photosCardDelegate = this.mDelegate;
        if (photosCardDelegate != null) {
            photosCardDelegate.selectPhotoThumbnail(photoThumbnailViewModel);
        }
    }
}
