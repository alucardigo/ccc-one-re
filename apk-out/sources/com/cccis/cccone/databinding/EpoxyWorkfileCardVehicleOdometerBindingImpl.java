package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.OdometerCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleOdometerViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.NumericTextInputEditText;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardVehicleOdometerBindingImpl extends EpoxyWorkfileCardVehicleOdometerBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final ConstraintLayout mboundView1;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"workfile_card_thumbnail"}, new int[]{4}, new int[]{R.layout.workfile_card_thumbnail});
        sViewsWithIds = null;
    }

    public EpoxyWorkfileCardVehicleOdometerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardVehicleOdometerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (NumericTextInputEditText) objArr[3], (TextInputLayout) objArr[2], (WorkfileCardThumbnailBinding) objArr[4]);
        this.mDirtyFlags = -1L;
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        this.odometerEditText.setTag(null);
        this.odometerTextInputLayout.setTag(null);
        setContainedBinding(this.thumbnail);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 128L;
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
        if (35 == i) {
            setThumbnailDelegate((ThumbnailDelegate) obj);
            return true;
        }
        if (23 == i) {
            setLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (36 == i) {
            setThumbnailViewModel((ThumbnailViewModel) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((VehicleOdometerViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((OdometerCardDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleOdometerBinding
    public void setThumbnailDelegate(ThumbnailDelegate thumbnailDelegate) {
        this.mThumbnailDelegate = thumbnailDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleOdometerBinding
    public void setLoader(ImageLoader imageLoader) {
        this.mLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleOdometerBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleOdometerBinding
    public void setThumbnailViewModel(ThumbnailViewModel thumbnailViewModel) {
        updateRegistration(0, thumbnailViewModel);
        this.mThumbnailViewModel = thumbnailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(36);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleOdometerBinding
    public void setViewModel(VehicleOdometerViewModel vehicleOdometerViewModel) {
        updateRegistration(1, vehicleOdometerViewModel);
        this.mViewModel = vehicleOdometerViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleOdometerBinding
    public void setDelegate(OdometerCardDelegate odometerCardDelegate) {
        this.mDelegate = odometerCardDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 64;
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
            return onChangeThumbnailViewModel((ThumbnailViewModel) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModel((VehicleOdometerViewModel) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeThumbnail((WorkfileCardThumbnailBinding) obj, i2);
    }

    private boolean onChangeThumbnailViewModel(ThumbnailViewModel thumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModel(VehicleOdometerViewModel vehicleOdometerViewModel, int i) {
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
        boolean zIsEditable;
        String strMileageDisplay;
        int digitsLength;
        ClearableEditTextController odometerTextController;
        View.OnFocusChangeListener odometerTextFocusListener;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ThumbnailDelegate thumbnailDelegate = this.mThumbnailDelegate;
        ImageLoader imageLoader = this.mLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        ThumbnailViewModel thumbnailViewModel = this.mThumbnailViewModel;
        VehicleOdometerViewModel vehicleOdometerViewModel = this.mViewModel;
        OdometerCardDelegate odometerCardDelegate = this.mDelegate;
        long j2 = 136 & j;
        long j3 = 144 & j;
        long j4 = 160 & j;
        long j5 = 129 & j;
        long j6 = 130 & j;
        if (j6 == 0 || vehicleOdometerViewModel == null) {
            zIsEditable = false;
            strMileageDisplay = null;
            digitsLength = 0;
        } else {
            zIsEditable = vehicleOdometerViewModel.isEditable();
            digitsLength = vehicleOdometerViewModel.getDigitsLength();
            strMileageDisplay = vehicleOdometerViewModel.mileageDisplay();
        }
        long j7 = j & 192;
        if (j7 == 0 || odometerCardDelegate == null) {
            odometerTextController = null;
            odometerTextFocusListener = null;
        } else {
            odometerTextController = odometerCardDelegate.getOdometerTextController();
            odometerTextFocusListener = odometerCardDelegate.getOdometerTextFocusListener();
        }
        if (j6 != 0) {
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, vehicleOdometerViewModel, null);
            TextViewBindingAdapter.setText(this.odometerEditText, strMileageDisplay);
            this.odometerEditText.setMaxDigitsLength(digitsLength);
            JavaBindingAdapters.setEnabledWhen(this.odometerEditText, Boolean.valueOf(zIsEditable));
            JavaBindingAdapters.setEnabledWhen(this.odometerTextInputLayout, Boolean.valueOf(zIsEditable));
        }
        if (j7 != 0) {
            TextViewsBindingAdaptersKt.setupClearControllerAndFocusListener(this.odometerEditText, odometerTextController, odometerTextFocusListener);
        }
        if (j3 != 0) {
            this.thumbnail.setLoader(imageLoader);
        }
        if (j4 != 0) {
            this.thumbnail.setResolver(attachmentResourceResolver);
        }
        if (j5 != 0) {
            this.thumbnail.setViewModel(thumbnailViewModel);
        }
        if (j2 != 0) {
            this.thumbnail.setDelegate(thumbnailDelegate);
        }
        executeBindingsOn(this.thumbnail);
    }
}
