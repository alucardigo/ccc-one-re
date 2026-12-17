package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleDelegate;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.MaterialTextEdit;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardVehicleLicenseBindingImpl extends EpoxyWorkfileCardVehicleLicenseBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback45;
    private final View.OnClickListener mCallback46;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final ConstraintLayout mboundView1;
    private final Button mboundView6;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(11);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"workfile_card_thumbnail"}, new int[]{10}, new int[]{R.layout.workfile_card_thumbnail});
        sViewsWithIds = null;
    }

    public EpoxyWorkfileCardVehicleLicenseBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardVehicleLicenseBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (Button) objArr[9], (TextInputLayout) objArr[7], (MaterialTextEdit) objArr[8], (TextInputLayout) objArr[2], (MaterialTextEdit) objArr[3], (TextInputLayout) objArr[4], (MaterialTextEdit) objArr[5], (WorkfileCardThumbnailBinding) objArr[10]);
        this.mDirtyFlags = -1L;
        this.dateButton.setTag(null);
        this.dateContainer.setTag(null);
        this.dateText.setTag(null);
        this.licenseContainer.setTag(null);
        this.licenseText.setTag(null);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        Button button = (Button) objArr[6];
        this.mboundView6 = button;
        button.setTag(null);
        this.stateContainer.setTag(null);
        this.stateText.setTag(null);
        setContainedBinding(this.thumbnail);
        setRootTag(view);
        this.mCallback45 = new OnClickListener(this, 1);
        this.mCallback46 = new OnClickListener(this, 2);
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
        if (20 == i) {
            setImageLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((VehicleLicenseViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((VehicleLicenseCardDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleLicenseBinding
    public void setThumbnailDelegate(ThumbnailDelegate thumbnailDelegate) {
        this.mThumbnailDelegate = thumbnailDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleLicenseBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleLicenseBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleLicenseBinding
    public void setViewModel(VehicleLicenseViewModel vehicleLicenseViewModel) {
        updateRegistration(2, vehicleLicenseViewModel);
        this.mViewModel = vehicleLicenseViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleLicenseBinding
    public void setDelegate(VehicleLicenseCardDelegate vehicleLicenseCardDelegate) {
        this.mDelegate = vehicleLicenseCardDelegate;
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
            return onChangeViewModelThumbnail((ThumbnailViewModel) obj, i2);
        }
        if (i == 1) {
            return onChangeThumbnail((WorkfileCardThumbnailBinding) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeViewModel((VehicleLicenseViewModel) obj, i2);
    }

    private boolean onChangeViewModelThumbnail(ThumbnailViewModel thumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeThumbnail(WorkfileCardThumbnailBinding workfileCardThumbnailBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModel(VehicleLicenseViewModel vehicleLicenseViewModel, int i) {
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
        Drawable drawable;
        Drawable drawable2;
        ThumbnailViewModel thumbnail;
        String expirationDate;
        String str;
        String str2;
        ClearableEditTextController licenseNumberTextController;
        InputFilter[] inputFilterArr;
        View.OnFocusChangeListener onFocusChangeListener;
        WorkfileCardTitleDelegate workfileCardTitleDelegate;
        boolean zIsEditable;
        String licenseNumber;
        String selectedDropdownItemText;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ThumbnailDelegate thumbnailDelegate = this.mThumbnailDelegate;
        ImageLoader imageLoader = this.mImageLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        VehicleLicenseViewModel vehicleLicenseViewModel = this.mViewModel;
        VehicleLicenseCardDelegate vehicleLicenseCardDelegate = this.mDelegate;
        long j3 = 133;
        boolean z = false;
        if ((j & 133) != 0) {
            long j4 = j & 132;
            if (j4 != 0) {
                if (vehicleLicenseViewModel != null) {
                    expirationDate = vehicleLicenseViewModel.getExpirationDate();
                    licenseNumber = vehicleLicenseViewModel.getLicenseNumber();
                    selectedDropdownItemText = vehicleLicenseViewModel.getSelectedDropdownItemText();
                    zIsEditable = vehicleLicenseViewModel.isEditable();
                } else {
                    zIsEditable = false;
                    expirationDate = null;
                    licenseNumber = null;
                    selectedDropdownItemText = null;
                }
                if (j4 != 0) {
                    j |= zIsEditable ? 2560L : 1280L;
                }
                drawable = zIsEditable ? AppCompatResources.getDrawable(this.dateText.getContext(), com.cccis.framework.ui.R.drawable.ic_calendar) : null;
                drawable2 = zIsEditable ? AppCompatResources.getDrawable(this.stateText.getContext(), com.cccis.framework.ui.R.drawable.ic_chevron_down_small) : null;
            } else {
                j3 = 133;
                zIsEditable = false;
                drawable = null;
                drawable2 = null;
                expirationDate = null;
                licenseNumber = null;
                selectedDropdownItemText = null;
            }
            thumbnail = vehicleLicenseViewModel != null ? vehicleLicenseViewModel.getThumbnail() : null;
            updateRegistration(0, thumbnail);
            z = zIsEditable;
            str = licenseNumber;
            str2 = selectedDropdownItemText;
            j2 = 132;
        } else {
            j3 = 133;
            j2 = 132;
            drawable = null;
            drawable2 = null;
            thumbnail = null;
            expirationDate = null;
            str = null;
            str2 = null;
        }
        long j5 = j & 192;
        if (j5 == 0 || vehicleLicenseCardDelegate == null) {
            licenseNumberTextController = null;
            inputFilterArr = null;
            onFocusChangeListener = null;
        } else {
            InputFilter[] licenseFilters = vehicleLicenseCardDelegate.getLicenseFilters();
            View.OnFocusChangeListener licenseNumberTextFocusListener = vehicleLicenseCardDelegate.getLicenseNumberTextFocusListener();
            licenseNumberTextController = vehicleLicenseCardDelegate.getLicenseNumberTextController();
            inputFilterArr = licenseFilters;
            onFocusChangeListener = licenseNumberTextFocusListener;
        }
        if ((j & 128) != 0) {
            workfileCardTitleDelegate = null;
            this.dateButton.setOnClickListener(this.mCallback46);
            this.mboundView6.setOnClickListener(this.mCallback45);
        } else {
            workfileCardTitleDelegate = null;
        }
        if ((j & j2) != 0) {
            JavaBindingAdapters.setEnabledWhen(this.dateButton, Boolean.valueOf(z));
            JavaBindingAdapters.setEnabledWhen(this.dateContainer, Boolean.valueOf(z));
            TextViewBindingAdapter.setDrawableEnd(this.dateText, drawable);
            TextViewBindingAdapter.setText(this.dateText, expirationDate);
            JavaBindingAdapters.setEnabledWhen(this.licenseContainer, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.licenseText, str);
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, vehicleLicenseViewModel, workfileCardTitleDelegate);
            JavaBindingAdapters.setEnabledWhen(this.mboundView6, Boolean.valueOf(z));
            JavaBindingAdapters.setEnabledWhen(this.stateContainer, Boolean.valueOf(z));
            TextViewBindingAdapter.setDrawableEnd(this.stateText, drawable2);
            TextViewBindingAdapter.setText(this.stateText, str2);
        }
        if (j5 != 0) {
            TextViewsBindingAdaptersKt.addFilters(this.licenseText, inputFilterArr);
            TextViewsBindingAdaptersKt.setupClearControllerAndFocusListener(this.licenseText, licenseNumberTextController, onFocusChangeListener);
        }
        if ((j & 160) != 0) {
            this.thumbnail.setResolver(attachmentResourceResolver);
        }
        if ((j & 144) != 0) {
            this.thumbnail.setLoader(imageLoader);
        }
        if ((j & j3) != 0) {
            this.thumbnail.setViewModel(thumbnail);
        }
        if ((j & 136) != 0) {
            this.thumbnail.setDelegate(thumbnailDelegate);
        }
        executeBindingsOn(this.thumbnail);
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        VehicleLicenseCardDelegate vehicleLicenseCardDelegate;
        if (i != 1) {
            if (i == 2 && (vehicleLicenseCardDelegate = this.mDelegate) != null) {
                vehicleLicenseCardDelegate.onExpirationDateClicked();
                return;
            }
            return;
        }
        VehicleLicenseViewModel vehicleLicenseViewModel = this.mViewModel;
        VehicleLicenseCardDelegate vehicleLicenseCardDelegate2 = this.mDelegate;
        if (vehicleLicenseCardDelegate2 != null) {
            vehicleLicenseCardDelegate2.showLicenseStateBottomSheet(vehicleLicenseViewModel);
        }
    }
}
