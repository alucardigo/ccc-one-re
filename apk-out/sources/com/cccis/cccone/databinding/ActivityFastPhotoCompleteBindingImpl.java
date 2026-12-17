package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityFastPhotoCompleteBindingImpl extends ActivityFastPhotoCompleteBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(20);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view", "thumbnail_view"}, new int[]{6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17}, new int[]{R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view, R.layout.thumbnail_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.progress_5_sec, 18);
        sparseIntArray.put(R.id.btn_done, 19);
    }

    public ActivityFastPhotoCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private ActivityFastPhotoCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 24, (Button) objArr[19], (ConstraintLayout) objArr[1], (ThumbnailViewBinding) objArr[7], (ThumbnailViewBinding) objArr[9], (ThumbnailViewBinding) objArr[6], (ThumbnailViewBinding) objArr[13], (ThumbnailViewBinding) objArr[15], (ThumbnailViewBinding) objArr[11], (ThumbnailViewBinding) objArr[16], (ThumbnailViewBinding) objArr[10], (ThumbnailViewBinding) objArr[8], (ThumbnailViewBinding) objArr[14], (ThumbnailViewBinding) objArr[17], (ThumbnailViewBinding) objArr[12], (ProgressBar) objArr[18], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[3], (ImageView) objArr[2]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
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
        this.tvHeader.setTag(null);
        this.tvMetric1.setTag(null);
        this.tvMetric2.setTag(null);
        this.vehicleImage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 134217728L;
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
        if (38 != i) {
            return false;
        }
        setViewModel((FastPhotoCompleteViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.ActivityFastPhotoCompleteBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 16777216;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ActivityFastPhotoCompleteBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 33554432;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.ActivityFastPhotoCompleteBinding
    public void setViewModel(FastPhotoCompleteViewModel fastPhotoCompleteViewModel) {
        this.mViewModel = fastPhotoCompleteViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 67108864;
        }
        notifyPropertyChanged(38);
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
                return onChangeViewModelExteriorPhotosLeftRear((PhotoThumbnailViewModel) obj, i2);
            case 1:
                return onChangeViewModelExteriorPhotosFront((PhotoThumbnailViewModel) obj, i2);
            case 2:
                return onChangePoiLeftRear((ThumbnailViewBinding) obj, i2);
            case 3:
                return onChangePoiRear((ThumbnailViewBinding) obj, i2);
            case 4:
                return onChangeViewModelExteriorPhotosLeftSide((PhotoThumbnailViewModel) obj, i2);
            case 5:
                return onChangePoiRightQuarterPanel((ThumbnailViewBinding) obj, i2);
            case 6:
                return onChangePoiFront((ThumbnailViewBinding) obj, i2);
            case 7:
                return onChangePoiRightFender((ThumbnailViewBinding) obj, i2);
            case 8:
                return onChangeViewModelExteriorPhotosLeftQuarterPanel((PhotoThumbnailViewModel) obj, i2);
            case 9:
                return onChangePoiLeftFender((ThumbnailViewBinding) obj, i2);
            case 10:
                return onChangeViewModelExteriorPhotosRightFender((PhotoThumbnailViewModel) obj, i2);
            case 11:
                return onChangePoiRightRear((ThumbnailViewBinding) obj, i2);
            case 12:
                return onChangePoiRightSide((ThumbnailViewBinding) obj, i2);
            case 13:
                return onChangePoiRightFront((ThumbnailViewBinding) obj, i2);
            case 14:
                return onChangePoiLeftSide((ThumbnailViewBinding) obj, i2);
            case 15:
                return onChangeViewModelExteriorPhotosRightSide((PhotoThumbnailViewModel) obj, i2);
            case 16:
                return onChangePoiLeftQuarterPanel((ThumbnailViewBinding) obj, i2);
            case 17:
                return onChangeViewModelExteriorPhotosRightRear((PhotoThumbnailViewModel) obj, i2);
            case 18:
                return onChangeViewModelExteriorPhotosRightQuarterPanel((PhotoThumbnailViewModel) obj, i2);
            case 19:
                return onChangeViewModelExteriorPhotosLeftFender((PhotoThumbnailViewModel) obj, i2);
            case 20:
                return onChangeViewModelExteriorPhotosRightFront((PhotoThumbnailViewModel) obj, i2);
            case 21:
                return onChangePoiLeftFront((ThumbnailViewBinding) obj, i2);
            case 22:
                return onChangeViewModelExteriorPhotosLeftFront((PhotoThumbnailViewModel) obj, i2);
            case 23:
                return onChangeViewModelExteriorPhotosRear((PhotoThumbnailViewModel) obj, i2);
            default:
                return false;
        }
    }

    private boolean onChangeViewModelExteriorPhotosLeftRear(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosFront(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangePoiLeftRear(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangePoiRear(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosLeftSide(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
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

    private boolean onChangePoiFront(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        return true;
    }

    private boolean onChangePoiRightFender(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosLeftQuarterPanel(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        return true;
    }

    private boolean onChangePoiLeftFender(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosRightFender(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }
        return true;
    }

    private boolean onChangePoiRightRear(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2048;
        }
        return true;
    }

    private boolean onChangePoiRightSide(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4096;
        }
        return true;
    }

    private boolean onChangePoiRightFront(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8192;
        }
        return true;
    }

    private boolean onChangePoiLeftSide(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= Http2Stream.EMIT_BUFFER_SIZE;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosRightSide(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 32768;
        }
        return true;
    }

    private boolean onChangePoiLeftQuarterPanel(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 65536;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosRightRear(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 131072;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosRightQuarterPanel(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 262144;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosLeftFender(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 524288;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosRightFront(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1048576;
        }
        return true;
    }

    private boolean onChangePoiLeftFront(ThumbnailViewBinding thumbnailViewBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2097152;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosLeftFront(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4194304;
        }
        return true;
    }

    private boolean onChangeViewModelExteriorPhotosRear(PhotoThumbnailViewModel photoThumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8388608;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        Drawable drawable;
        String str;
        PhotoThumbnailViewModel photoThumbnailViewModel;
        String str2;
        PhotoThumbnailViewModel photoThumbnailViewModel2;
        PhotoThumbnailViewModel photoThumbnailViewModel3;
        Drawable vehicleImageDrawable;
        PhotoThumbnailViewModel photoThumbnailViewModel4;
        PhotoThumbnailViewModel photoThumbnailViewModel5;
        PhotoThumbnailViewModel photoThumbnailViewModel6;
        PhotoThumbnailViewModel photoThumbnailViewModel7;
        PhotoThumbnailViewModel photoThumbnailViewModel8;
        PhotoThumbnailViewModel photoThumbnailViewModel9;
        PhotoThumbnailViewModel photoThumbnailViewModel10;
        PhotoThumbnailViewModel photoThumbnailViewModel11;
        PhotoThumbnailViewModel photoThumbnailViewModel12;
        int headerRes;
        String metricText1;
        String metricText2;
        Drawable errorDrawable;
        PhotoThumbnailViewModel leftRear;
        PhotoThumbnailViewModel front;
        PhotoThumbnailViewModel leftSide;
        PhotoThumbnailViewModel leftQuarterPanel;
        PhotoThumbnailViewModel rightFender;
        PhotoThumbnailViewModel rightSide;
        PhotoThumbnailViewModel rightRear;
        PhotoThumbnailViewModel rightQuarterPanel;
        PhotoThumbnailViewModel leftFender;
        PhotoThumbnailViewModel rightFront;
        PhotoThumbnailViewModel leftFront;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ImageLoader imageLoader = this.mImageLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        FastPhotoCompleteViewModel fastPhotoCompleteViewModel = this.mViewModel;
        long j5 = 150994944 & j;
        long j6 = 167772160 & j;
        int i = 0;
        if ((215909651 & j) != 0) {
            long j7 = j & 201326592;
            if (j7 == 0 || fastPhotoCompleteViewModel == null) {
                headerRes = 0;
                metricText1 = null;
                metricText2 = null;
                errorDrawable = null;
            } else {
                metricText1 = fastPhotoCompleteViewModel.getMetricText1();
                metricText2 = fastPhotoCompleteViewModel.getMetricText2();
                headerRes = fastPhotoCompleteViewModel.getHeaderRes();
                errorDrawable = fastPhotoCompleteViewModel.getErrorDrawable();
            }
            ExteriorPhotosViewModel exteriorPhotos = fastPhotoCompleteViewModel != null ? fastPhotoCompleteViewModel.getExteriorPhotos() : null;
            if ((j & 201326593) != 0) {
                leftRear = exteriorPhotos != null ? exteriorPhotos.getLeftRear() : null;
                updateRegistration(0, leftRear);
            } else {
                leftRear = null;
            }
            if ((j & 201326594) != 0) {
                front = exteriorPhotos != null ? exteriorPhotos.getFront() : null;
                j2 = 202375168;
                updateRegistration(1, front);
            } else {
                j2 = 202375168;
                front = null;
            }
            if ((j & 201326608) != 0) {
                leftSide = exteriorPhotos != null ? exteriorPhotos.getLeftSide() : null;
                updateRegistration(4, leftSide);
            } else {
                leftSide = null;
            }
            vehicleImageDrawable = (j7 == 0 || exteriorPhotos == null) ? null : exteriorPhotos.getVehicleImageDrawable();
            if ((j & 201326848) != 0) {
                leftQuarterPanel = exteriorPhotos != null ? exteriorPhotos.getLeftQuarterPanel() : null;
                j3 = 201588736;
                updateRegistration(8, leftQuarterPanel);
            } else {
                j3 = 201588736;
                leftQuarterPanel = null;
            }
            if ((j & 201327616) != 0) {
                rightFender = exteriorPhotos != null ? exteriorPhotos.getRightFender() : null;
                updateRegistration(10, rightFender);
            } else {
                rightFender = null;
            }
            if ((j & 201359360) != 0) {
                rightSide = exteriorPhotos != null ? exteriorPhotos.getRightSide() : null;
                j4 = 201457664;
                updateRegistration(15, rightSide);
            } else {
                j4 = 201457664;
                rightSide = null;
            }
            if ((j & j4) != 0) {
                rightRear = exteriorPhotos != null ? exteriorPhotos.getRightRear() : null;
                updateRegistration(17, rightRear);
            } else {
                rightRear = null;
            }
            if ((j & j3) != 0) {
                rightQuarterPanel = exteriorPhotos != null ? exteriorPhotos.getRightQuarterPanel() : null;
                updateRegistration(18, rightQuarterPanel);
            } else {
                rightQuarterPanel = null;
            }
            if ((j & 201850880) != 0) {
                leftFender = exteriorPhotos != null ? exteriorPhotos.getLeftFender() : null;
                updateRegistration(19, leftFender);
            } else {
                leftFender = null;
            }
            if ((j & j2) != 0) {
                rightFront = exteriorPhotos != null ? exteriorPhotos.getRightFront() : null;
                updateRegistration(20, rightFront);
            } else {
                rightFront = null;
            }
            if ((j & 205520896) != 0) {
                leftFront = exteriorPhotos != null ? exteriorPhotos.getLeftFront() : null;
                updateRegistration(22, leftFront);
            } else {
                leftFront = null;
            }
            if ((j & 209715200) != 0) {
                PhotoThumbnailViewModel rear = exteriorPhotos != null ? exteriorPhotos.getRear() : null;
                updateRegistration(23, rear);
                PhotoThumbnailViewModel photoThumbnailViewModel13 = leftQuarterPanel;
                photoThumbnailViewModel5 = leftFront;
                str = metricText1;
                photoThumbnailViewModel3 = rightFender;
                photoThumbnailViewModel6 = photoThumbnailViewModel13;
                photoThumbnailViewModel12 = rightSide;
                photoThumbnailViewModel11 = rightRear;
                photoThumbnailViewModel10 = rightQuarterPanel;
                str2 = metricText2;
                photoThumbnailViewModel9 = rightFront;
                photoThumbnailViewModel7 = leftRear;
                photoThumbnailViewModel8 = leftSide;
                photoThumbnailViewModel4 = leftFender;
                photoThumbnailViewModel2 = rear;
                photoThumbnailViewModel = front;
                i = headerRes;
                drawable = errorDrawable;
            } else {
                PhotoThumbnailViewModel photoThumbnailViewModel14 = leftQuarterPanel;
                photoThumbnailViewModel5 = leftFront;
                str = metricText1;
                photoThumbnailViewModel3 = rightFender;
                photoThumbnailViewModel6 = photoThumbnailViewModel14;
                photoThumbnailViewModel12 = rightSide;
                photoThumbnailViewModel11 = rightRear;
                photoThumbnailViewModel10 = rightQuarterPanel;
                str2 = metricText2;
                drawable = errorDrawable;
                photoThumbnailViewModel9 = rightFront;
                photoThumbnailViewModel7 = leftRear;
                photoThumbnailViewModel8 = leftSide;
                photoThumbnailViewModel4 = leftFender;
                photoThumbnailViewModel2 = null;
                photoThumbnailViewModel = front;
                i = headerRes;
            }
        } else {
            j = j;
            j2 = 202375168;
            j3 = 201588736;
            j4 = 201457664;
            drawable = null;
            str = null;
            photoThumbnailViewModel = null;
            str2 = null;
            photoThumbnailViewModel2 = null;
            photoThumbnailViewModel3 = null;
            vehicleImageDrawable = null;
            photoThumbnailViewModel4 = null;
            photoThumbnailViewModel5 = null;
            photoThumbnailViewModel6 = null;
            photoThumbnailViewModel7 = null;
            photoThumbnailViewModel8 = null;
            photoThumbnailViewModel9 = null;
            photoThumbnailViewModel10 = null;
            photoThumbnailViewModel11 = null;
            photoThumbnailViewModel12 = null;
        }
        if (j5 != 0) {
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
        if (j6 != 0) {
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
        if ((j & 201326594) != 0) {
            this.poiFront.setViewModel(photoThumbnailViewModel);
        }
        if ((j & 201326592) != 0) {
            this.poiFront.setError(drawable);
            this.poiLeftFender.setError(drawable);
            this.poiLeftFront.setError(drawable);
            this.poiLeftQuarterPanel.setError(drawable);
            this.poiLeftRear.setError(drawable);
            this.poiLeftSide.setError(drawable);
            this.poiRear.setError(drawable);
            this.poiRightFender.setError(drawable);
            this.poiRightFront.setError(drawable);
            this.poiRightQuarterPanel.setError(drawable);
            this.poiRightRear.setError(drawable);
            this.poiRightSide.setError(drawable);
            this.tvHeader.setText(i);
            TextViewBindingAdapter.setText(this.tvMetric1, str);
            TextViewBindingAdapter.setText(this.tvMetric2, str2);
            ImageViewBindingAdapter.setImageDrawable(this.vehicleImage, vehicleImageDrawable);
        }
        if ((j & 201850880) != 0) {
            this.poiLeftFender.setViewModel(photoThumbnailViewModel4);
        }
        if ((j & 205520896) != 0) {
            this.poiLeftFront.setViewModel(photoThumbnailViewModel5);
        }
        if ((j & 201326848) != 0) {
            this.poiLeftQuarterPanel.setViewModel(photoThumbnailViewModel6);
        }
        if ((j & 201326593) != 0) {
            this.poiLeftRear.setViewModel(photoThumbnailViewModel7);
        }
        if ((j & 201326608) != 0) {
            this.poiLeftSide.setViewModel(photoThumbnailViewModel8);
        }
        if ((j & 209715200) != 0) {
            this.poiRear.setViewModel(photoThumbnailViewModel2);
        }
        if ((j & 201327616) != 0) {
            this.poiRightFender.setViewModel(photoThumbnailViewModel3);
        }
        if ((j & j2) != 0) {
            this.poiRightFront.setViewModel(photoThumbnailViewModel9);
        }
        if ((j & j3) != 0) {
            this.poiRightQuarterPanel.setViewModel(photoThumbnailViewModel10);
        }
        if ((j & j4) != 0) {
            this.poiRightRear.setViewModel(photoThumbnailViewModel11);
        }
        if ((j & 201359360) != 0) {
            this.poiRightSide.setViewModel(photoThumbnailViewModel12);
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
