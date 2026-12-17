package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardPhotosExteriorBindingImpl extends EpoxyWorkfileCardPhotosExteriorBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(15);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view"}, new int[]{3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view});
        sViewsWithIds = null;
    }

    public EpoxyWorkfileCardPhotosExteriorBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 15, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardPhotosExteriorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 24, (ConstraintLayout) objArr[1], (ThumbnailViewBinding) objArr[4], (ThumbnailViewBinding) objArr[6], (ThumbnailViewBinding) objArr[3], (ThumbnailViewBinding) objArr[10], (ThumbnailViewBinding) objArr[12], (ThumbnailViewBinding) objArr[8], (ThumbnailViewBinding) objArr[13], (ThumbnailViewBinding) objArr[7], (ThumbnailViewBinding) objArr[5], (ThumbnailViewBinding) objArr[11], (ThumbnailViewBinding) objArr[14], (ThumbnailViewBinding) objArr[9], (ImageView) objArr[2]);
        this.mDirtyFlags = -1L;
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        this.photosDamageContent.setTag(null);
        setContainedBinding(this.poiFront);
        setContainedBinding(this.poiLeftFender);
        setContainedBinding(this.poiLeftFront);
        setContainedBinding(this.poiLeftQuarterPanel);
        setContainedBinding(this.poiLeftRear);
        setContainedBinding(this.poiLeftSide);
        setContainedBinding(this.poiRear);
        setContainedBinding(this.poiRightFender);
        setContainedBinding(this.poiRightFront);
        setContainedBinding(this.poiRightQuarterPanel);
        setContainedBinding(this.poiRightRear);
        setContainedBinding(this.poiRightSide);
        this.vehicleImage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 268435456L;
        }
        this.poiLeftFront.invalidateAll();
        this.poiFront.invalidateAll();
        this.poiRightFront.invalidateAll();
        this.poiLeftFender.invalidateAll();
        this.poiRightFender.invalidateAll();
        this.poiLeftSide.invalidateAll();
        this.poiRightSide.invalidateAll();
        this.poiLeftQuarterPanel.invalidateAll();
        this.poiRightQuarterPanel.invalidateAll();
        this.poiLeftRear.invalidateAll();
        this.poiRear.invalidateAll();
        this.poiRightRear.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.poiLeftFront.hasPendingBindings() || this.poiFront.hasPendingBindings() || this.poiRightFront.hasPendingBindings() || this.poiLeftFender.hasPendingBindings() || this.poiRightFender.hasPendingBindings() || this.poiLeftSide.hasPendingBindings() || this.poiRightSide.hasPendingBindings() || this.poiLeftQuarterPanel.hasPendingBindings() || this.poiRightQuarterPanel.hasPendingBindings() || this.poiLeftRear.hasPendingBindings() || this.poiRear.hasPendingBindings() || this.poiRightRear.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (20 == i) {
            setImageLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((ExteriorPhotosViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((PhotosCardDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosExteriorBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 16777216;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosExteriorBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 33554432;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosExteriorBinding
    public void setViewModel(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        this.mViewModel = exteriorPhotosViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 67108864;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosExteriorBinding
    public void setDelegate(PhotosCardDelegate photosCardDelegate) {
        this.mDelegate = photosCardDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 134217728;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.poiLeftFront.setLifecycleOwner(lifecycleOwner);
        this.poiFront.setLifecycleOwner(lifecycleOwner);
        this.poiRightFront.setLifecycleOwner(lifecycleOwner);
        this.poiLeftFender.setLifecycleOwner(lifecycleOwner);
        this.poiRightFender.setLifecycleOwner(lifecycleOwner);
        this.poiLeftSide.setLifecycleOwner(lifecycleOwner);
        this.poiRightSide.setLifecycleOwner(lifecycleOwner);
        this.poiLeftQuarterPanel.setLifecycleOwner(lifecycleOwner);
        this.poiRightQuarterPanel.setLifecycleOwner(lifecycleOwner);
        this.poiLeftRear.setLifecycleOwner(lifecycleOwner);
        this.poiRear.setLifecycleOwner(lifecycleOwner);
        this.poiRightRear.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return onChangeViewModelFront((PhotoThumbnailViewModel) obj, i2);
            case 1:
                return onChangePoiLeftRear((ThumbnailViewBinding) obj, i2);
            case 2:
                return onChangePoiRear((ThumbnailViewBinding) obj, i2);
            case 3:
                return onChangeViewModelLeftFender((PhotoThumbnailViewModel) obj, i2);
            case 4:
                return onChangeViewModelRightRear((PhotoThumbnailViewModel) obj, i2);
            case 5:
                return onChangePoiRightQuarterPanel((ThumbnailViewBinding) obj, i2);
            case 6:
                return onChangeViewModelRightFront((PhotoThumbnailViewModel) obj, i2);
            case 7:
                return onChangeViewModelRightSide((PhotoThumbnailViewModel) obj, i2);
            case 8:
                return onChangePoiFront((ThumbnailViewBinding) obj, i2);
            case 9:
                return onChangePoiRightFender((ThumbnailViewBinding) obj, i2);
            case 10:
                return onChangeViewModelRightQuarterPanel((PhotoThumbnailViewModel) obj, i2);
            case 11:
                return onChangePoiLeftFender((ThumbnailViewBinding) obj, i2);
            case 12:
                return onChangePoiRightRear((ThumbnailViewBinding) obj, i2);
            case 13:
                return onChangePoiRightSide((ThumbnailViewBinding) obj, i2);
            case 14:
                return onChangeViewModelLeftRear((PhotoThumbnailViewModel) obj, i2);
            case 15:
                return onChangeViewModelRear((PhotoThumbnailViewModel) obj, i2);
            case 16:
                return onChangePoiRightFront((ThumbnailViewBinding) obj, i2);
            case 17:
                return onChangePoiLeftSide((ThumbnailViewBinding) obj, i2);
            case 18:
                return onChangeViewModelLeftFront((PhotoThumbnailViewModel) obj, i2);
            case 19:
                return onChangePoiLeftQuarterPanel((ThumbnailViewBinding) obj, i2);
            case 20:
                return onChangeViewModelRightFender((PhotoThumbnailViewModel) obj, i2);
            case 21:
                return onChangeViewModelLeftQuarterPanel((PhotoThumbnailViewModel) obj, i2);
            case 22:
                return onChangePoiLeftFront((ThumbnailViewBinding) obj, i2);
            case 23:
                return onChangeViewModelLeftSide((PhotoThumbnailViewModel) obj, i2);
            default:
                return false;
        }
    }

    private boolean onChangeViewModelFront(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangePoiLeftRear(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangePoiRear(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelLeftFender(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewModelRightRear(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        return true;
    }

    private boolean onChangePoiRightQuarterPanel(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        return true;
    }

    private boolean onChangeViewModelRightFront(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangeViewModelRightSide(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangePoiFront(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangePoiRightFender(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    private boolean onChangeViewModelRightQuarterPanel(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }
        return true;
    }

    private boolean onChangePoiLeftFender(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangePoiRightRear(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        return true;
    }

    private boolean onChangePoiRightSide(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        return true;
    }

    private boolean onChangeViewModelLeftRear(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= Http2Stream.EMIT_BUFFER_SIZE;
        }
        return true;
    }

    private boolean onChangeViewModelRear(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32768;
        }
        return true;
    }

    private boolean onChangePoiRightFront(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 65536;
        }
        return true;
    }

    private boolean onChangePoiLeftSide(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 131072;
        }
        return true;
    }

    private boolean onChangeViewModelLeftFront(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 262144;
        }
        return true;
    }

    private boolean onChangePoiLeftQuarterPanel(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 524288;
        }
        return true;
    }

    private boolean onChangeViewModelRightFender(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1048576;
        }
        return true;
    }

    private boolean onChangeViewModelLeftQuarterPanel(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2097152;
        }
        return true;
    }

    private boolean onChangePoiLeftFront(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4194304;
        }
        return true;
    }

    private boolean onChangeViewModelLeftSide(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8388608;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleDelegate] */
    /* JADX WARN: Type inference failed for: r53v0, types: [com.cccis.cccone.databinding.EpoxyWorkfileCardPhotosExteriorBindingImpl] */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        PhotoThumbnailViewModel photoThumbnailViewModel;
        Drawable drawable;
        PhotoThumbnailViewModel photoThumbnailViewModel2;
        PhotoThumbnailViewModel rear;
        PhotoThumbnailViewModel photoThumbnailViewModel3;
        PhotoThumbnailViewModel rightQuarterPanel;
        PhotoThumbnailViewModel photoThumbnailViewModel4;
        PhotoThumbnailViewModel leftFront;
        PhotoThumbnailViewModel photoThumbnailViewModel5;
        PhotoThumbnailViewModel leftRear;
        PhotoThumbnailViewModel photoThumbnailViewModel6;
        PhotoThumbnailViewModel leftFender;
        PhotoThumbnailViewModel photoThumbnailViewModel7;
        PhotoThumbnailViewModel rightSide;
        PhotoThumbnailViewModel front;
        PhotoThumbnailViewModel rightRear;
        PhotoThumbnailViewModel rightFront;
        PhotoThumbnailViewModel rightFender;
        PhotoThumbnailViewModel leftQuarterPanel;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ImageLoader imageLoader = this.mImageLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        ExteriorPhotosViewModel exteriorPhotosViewModel = this.mViewModel;
        PhotosCardDelegate photosCardDelegate = this.mDelegate;
        int i = ((285212672 & j) > 0L ? 1 : ((285212672 & j) == 0L ? 0 : -1));
        int i2 = ((301989888 & j) > 0L ? 1 : ((301989888 & j) == 0L ? 0 : -1));
        if ((347391193 & j) != 0) {
            if ((j & 335544321) != 0) {
                front = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getFront() : null;
                updateRegistration(0, front);
            } else {
                front = null;
            }
            if ((j & 335544328) != 0) {
                leftFender = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getLeftFender() : null;
                j2 = 343932928;
                updateRegistration(3, leftFender);
            } else {
                j2 = 343932928;
                leftFender = null;
            }
            if ((j & 335544336) != 0) {
                rightRear = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getRightRear() : null;
                updateRegistration(4, rightRear);
            } else {
                rightRear = null;
            }
            if ((j & 335544384) != 0) {
                rightFront = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getRightFront() : null;
                j3 = 336592896;
                updateRegistration(6, rightFront);
            } else {
                j3 = 336592896;
                rightFront = null;
            }
            if ((j & 335544448) != 0) {
                rightSide = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getRightSide() : null;
                updateRegistration(7, rightSide);
            } else {
                rightSide = null;
            }
            if ((j & 335545344) != 0) {
                rightQuarterPanel = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getRightQuarterPanel() : null;
                photoThumbnailViewModel = null;
                updateRegistration(10, rightQuarterPanel);
            } else {
                photoThumbnailViewModel = null;
                rightQuarterPanel = null;
            }
            if ((j & 335560704) != 0) {
                leftRear = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getLeftRear() : photoThumbnailViewModel;
                updateRegistration(14, leftRear);
            } else {
                leftRear = photoThumbnailViewModel;
            }
            if ((j & 335577088) != 0) {
                rear = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getRear() : photoThumbnailViewModel;
                updateRegistration(15, rear);
            } else {
                rear = photoThumbnailViewModel;
            }
            if ((j & 335806464) != 0) {
                leftFront = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getLeftFront() : photoThumbnailViewModel;
                updateRegistration(18, leftFront);
            } else {
                leftFront = photoThumbnailViewModel;
            }
            if ((j & j3) != 0) {
                rightFender = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getRightFender() : photoThumbnailViewModel;
                updateRegistration(20, rightFender);
            } else {
                rightFender = photoThumbnailViewModel;
            }
            if ((j & 337641472) != 0) {
                leftQuarterPanel = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getLeftQuarterPanel() : photoThumbnailViewModel;
                updateRegistration(21, leftQuarterPanel);
            } else {
                leftQuarterPanel = photoThumbnailViewModel;
            }
            Drawable vehicleImageDrawable = ((j & 335544320) == 0 || exteriorPhotosViewModel == null) ? photoThumbnailViewModel : exteriorPhotosViewModel.getVehicleImageDrawable();
            if ((j & j2) != 0) {
                PhotoThumbnailViewModel leftSide = exteriorPhotosViewModel != null ? exteriorPhotosViewModel.getLeftSide() : photoThumbnailViewModel;
                updateRegistration(23, leftSide);
                photoThumbnailViewModel4 = rightFront;
                photoThumbnailViewModel2 = leftSide;
            } else {
                vehicleImageDrawable = vehicleImageDrawable;
                photoThumbnailViewModel4 = rightFront;
                photoThumbnailViewModel2 = photoThumbnailViewModel;
            }
            drawable = vehicleImageDrawable;
            photoThumbnailViewModel6 = front;
            photoThumbnailViewModel3 = rightFender;
            photoThumbnailViewModel7 = rightRear;
            photoThumbnailViewModel5 = leftQuarterPanel;
        } else {
            j = j;
            j2 = 343932928;
            j3 = 336592896;
            photoThumbnailViewModel = null;
            i = i;
            i2 = i2;
            drawable = null;
            photoThumbnailViewModel2 = null;
            rear = null;
            photoThumbnailViewModel3 = null;
            rightQuarterPanel = null;
            photoThumbnailViewModel4 = null;
            leftFront = null;
            photoThumbnailViewModel5 = null;
            leftRear = null;
            photoThumbnailViewModel6 = null;
            leftFender = null;
            photoThumbnailViewModel7 = null;
            rightSide = null;
        }
        long j4 = j & 402653184;
        if ((j & 335544320) != 0) {
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, exteriorPhotosViewModel, photoThumbnailViewModel);
            ImageViewBindingAdapter.setImageDrawable(this.vehicleImage, drawable);
        }
        if (j4 != 0) {
            this.poiFront.setDelegate(photosCardDelegate);
            this.poiLeftFender.setDelegate(photosCardDelegate);
            this.poiLeftFront.setDelegate(photosCardDelegate);
            this.poiLeftQuarterPanel.setDelegate(photosCardDelegate);
            this.poiLeftRear.setDelegate(photosCardDelegate);
            this.poiLeftSide.setDelegate(photosCardDelegate);
            this.poiRear.setDelegate(photosCardDelegate);
            this.poiRightFender.setDelegate(photosCardDelegate);
            this.poiRightFront.setDelegate(photosCardDelegate);
            this.poiRightQuarterPanel.setDelegate(photosCardDelegate);
            this.poiRightRear.setDelegate(photosCardDelegate);
            this.poiRightSide.setDelegate(photosCardDelegate);
        }
        if (i != 0) {
            this.poiFront.setLoader(imageLoader);
            this.poiLeftFender.setLoader(imageLoader);
            this.poiLeftFront.setLoader(imageLoader);
            this.poiLeftQuarterPanel.setLoader(imageLoader);
            this.poiLeftRear.setLoader(imageLoader);
            this.poiLeftSide.setLoader(imageLoader);
            this.poiRear.setLoader(imageLoader);
            this.poiRightFender.setLoader(imageLoader);
            this.poiRightFront.setLoader(imageLoader);
            this.poiRightQuarterPanel.setLoader(imageLoader);
            this.poiRightRear.setLoader(imageLoader);
            this.poiRightSide.setLoader(imageLoader);
        }
        if (i2 != 0) {
            this.poiFront.setResolver(attachmentResourceResolver);
            this.poiLeftFender.setResolver(attachmentResourceResolver);
            this.poiLeftFront.setResolver(attachmentResourceResolver);
            this.poiLeftQuarterPanel.setResolver(attachmentResourceResolver);
            this.poiLeftRear.setResolver(attachmentResourceResolver);
            this.poiLeftSide.setResolver(attachmentResourceResolver);
            this.poiRear.setResolver(attachmentResourceResolver);
            this.poiRightFender.setResolver(attachmentResourceResolver);
            this.poiRightFront.setResolver(attachmentResourceResolver);
            this.poiRightQuarterPanel.setResolver(attachmentResourceResolver);
            this.poiRightRear.setResolver(attachmentResourceResolver);
            this.poiRightSide.setResolver(attachmentResourceResolver);
        }
        if ((j & 335544321) != 0) {
            this.poiFront.setViewModel(photoThumbnailViewModel6);
        }
        if ((j & 335544328) != 0) {
            this.poiLeftFender.setViewModel(leftFender);
        }
        if ((j & 335806464) != 0) {
            this.poiLeftFront.setViewModel(leftFront);
        }
        if ((j & 337641472) != 0) {
            this.poiLeftQuarterPanel.setViewModel(photoThumbnailViewModel5);
        }
        if ((j & 335560704) != 0) {
            this.poiLeftRear.setViewModel(leftRear);
        }
        if ((j & j2) != 0) {
            this.poiLeftSide.setViewModel(photoThumbnailViewModel2);
        }
        if ((j & 335577088) != 0) {
            this.poiRear.setViewModel(rear);
        }
        if ((j & j3) != 0) {
            this.poiRightFender.setViewModel(photoThumbnailViewModel3);
        }
        if ((j & 335544384) != 0) {
            this.poiRightFront.setViewModel(photoThumbnailViewModel4);
        }
        if ((j & 335545344) != 0) {
            this.poiRightQuarterPanel.setViewModel(rightQuarterPanel);
        }
        if ((j & 335544336) != 0) {
            this.poiRightRear.setViewModel(photoThumbnailViewModel7);
        }
        if ((j & 335544448) != 0) {
            this.poiRightSide.setViewModel(rightSide);
        }
        executeBindingsOn(this.poiLeftFront);
        executeBindingsOn(this.poiFront);
        executeBindingsOn(this.poiRightFront);
        executeBindingsOn(this.poiLeftFender);
        executeBindingsOn(this.poiRightFender);
        executeBindingsOn(this.poiLeftSide);
        executeBindingsOn(this.poiRightSide);
        executeBindingsOn(this.poiLeftQuarterPanel);
        executeBindingsOn(this.poiRightQuarterPanel);
        executeBindingsOn(this.poiLeftRear);
        executeBindingsOn(this.poiRear);
        executeBindingsOn(this.poiRightRear);
    }
}
