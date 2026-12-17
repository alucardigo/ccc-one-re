package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileVehicleCardViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardVehicleBindingImpl extends EpoxyWorkfileCardVehicleBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final ConstraintLayout mboundView1;
    private final TextView mboundView5;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"workfile_card_thumbnail"}, new int[]{6}, new int[]{R.layout.workfile_card_thumbnail});
        sViewsWithIds = null;
    }

    public EpoxyWorkfileCardVehicleBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardVehicleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[3], (TextView) objArr[2], (WorkfileCardThumbnailBinding) objArr[6], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.bodyStyleText.setTag(null);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        this.modelText.setTag(null);
        setContainedBinding(this.thumbnail);
        this.vinText.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 64L;
        }
        this.thumbnail.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.thumbnail.hasPendingBindings();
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
            setViewModel((WorkfileVehicleCardViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((ThumbnailDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleBinding
    public void setLoader(ImageLoader imageLoader) {
        this.mLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleBinding
    public void setViewModel(WorkfileVehicleCardViewModel workfileVehicleCardViewModel) {
        updateRegistration(0, workfileVehicleCardViewModel);
        this.mViewModel = workfileVehicleCardViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleBinding
    public void setDelegate(ThumbnailDelegate thumbnailDelegate) {
        this.mDelegate = thumbnailDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.thumbnail.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeViewModel((WorkfileVehicleCardViewModel) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelThumbnail((ThumbnailViewModel) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeThumbnail((WorkfileCardThumbnailBinding) obj, i2);
    }

    private boolean onChangeViewModel(WorkfileVehicleCardViewModel workfileVehicleCardViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelThumbnail(ThumbnailViewModel thumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeThumbnail(WorkfileCardThumbnailBinding workfileCardThumbnailBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        ThumbnailViewModel thumbnail;
        String str;
        String str2;
        String str3;
        String vehicleBodyStyle;
        String vin;
        boolean isVehicleInfoAvailable;
        String vehicleModel;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ImageLoader imageLoader = this.mLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        WorkfileVehicleCardViewModel workfileVehicleCardViewModel = this.mViewModel;
        ThumbnailDelegate thumbnailDelegate = this.mDelegate;
        long j4 = 72 & j;
        long j5 = 80 & j;
        long j6 = 67 & j;
        boolean z = false;
        if (j6 != 0) {
            if ((j & 65) == 0 || workfileVehicleCardViewModel == null) {
                vehicleBodyStyle = null;
                vin = null;
                isVehicleInfoAvailable = false;
                vehicleModel = null;
            } else {
                vehicleModel = workfileVehicleCardViewModel.getVehicleModel();
                vehicleBodyStyle = workfileVehicleCardViewModel.getVehicleBodyStyle();
                vin = workfileVehicleCardViewModel.getVin();
                isVehicleInfoAvailable = workfileVehicleCardViewModel.getIsVehicleInfoAvailable();
            }
            if (workfileVehicleCardViewModel != null) {
                thumbnail = workfileVehicleCardViewModel.getThumbnail();
                j2 = 0;
            } else {
                j2 = 0;
                thumbnail = null;
            }
            updateRegistration(1, thumbnail);
            str = vehicleModel;
            z = isVehicleInfoAvailable;
            str2 = vehicleBodyStyle;
            str3 = vin;
            j3 = 65;
        } else {
            j2 = 0;
            j3 = 65;
            thumbnail = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j7 = j & 96;
        if ((j & j3) != j2) {
            TextViewBindingAdapter.setText(this.bodyStyleText, str2);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.bodyStyleText, Boolean.valueOf(z));
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, workfileVehicleCardViewModel, null);
            JavaBindingAdapters.setVisibilityGoneWhen(this.mboundView5, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.modelText, str);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.modelText, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.vinText, str3);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.vinText, Boolean.valueOf(z));
        }
        if (j4 != 0) {
            this.thumbnail.setLoader(imageLoader);
        }
        if (j6 != 0) {
            this.thumbnail.setViewModel(thumbnail);
        }
        if (j5 != 0) {
            this.thumbnail.setResolver(attachmentResourceResolver);
        }
        if (j7 != j2) {
            this.thumbnail.setDelegate(thumbnailDelegate);
        }
        executeBindingsOn(this.thumbnail);
    }
}
