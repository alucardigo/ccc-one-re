package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.Space;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkFileVehicleViewControllerKt;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayout;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayoutKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DropdownState;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PoiSelection;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.ui.MaterialTextEdit;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardVehiclePointOfImpactBindingImpl extends EpoxyWorkfileCardVehiclePointOfImpactBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback48;
    private final View.OnClickListener mCallback49;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final MaterialTextEdit mboundView3;
    private final Button mboundView4;
    private final MaterialTextEdit mboundView6;
    private final Button mboundView7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.spacer0, 8);
        sparseIntArray.put(R.id.spacer1, 9);
    }

    public EpoxyWorkfileCardVehiclePointOfImpactBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardVehiclePointOfImpactBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (VehiclePoiLayout) objArr[1], (TextInputLayout) objArr[2], (TextInputLayout) objArr[5], (Space) objArr[8], (Space) objArr[9]);
        this.mDirtyFlags = -1L;
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        MaterialTextEdit materialTextEdit = (MaterialTextEdit) objArr[3];
        this.mboundView3 = materialTextEdit;
        materialTextEdit.setTag(null);
        Button button = (Button) objArr[4];
        this.mboundView4 = button;
        button.setTag(null);
        MaterialTextEdit materialTextEdit2 = (MaterialTextEdit) objArr[6];
        this.mboundView6 = materialTextEdit2;
        materialTextEdit2.setTag(null);
        Button button2 = (Button) objArr[7];
        this.mboundView7 = button2;
        button2.setTag(null);
        this.poiLayout.setTag(null);
        this.primaryPoi.setTag(null);
        this.secondaryPoi.setTag(null);
        setRootTag(view);
        this.mCallback49 = new OnClickListener(this, 2);
        this.mCallback48 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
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
        if (38 == i) {
            setViewModel((VehiclePointOfImpactViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((VehiclePointOfImpactListener) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehiclePointOfImpactBinding
    public void setViewModel(VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel) {
        updateRegistration(0, vehiclePointOfImpactViewModel);
        this.mViewModel = vehiclePointOfImpactViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehiclePointOfImpactBinding
    public void setDelegate(VehiclePointOfImpactListener vehiclePointOfImpactListener) {
        this.mDelegate = vehiclePointOfImpactListener;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((VehiclePointOfImpactViewModel) obj, i2);
    }

    private boolean onChangeViewModel(VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel, int i) {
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
        boolean zIsEnabled;
        boolean zIsEditable;
        Drawable drawable;
        String name;
        String name2;
        Drawable drawable2;
        DropdownState secondaryDropdownState;
        PoiSelection primarySelection;
        PoiSelection secondarySelection;
        DropdownState primaryDropdownState;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel = this.mViewModel;
        VehiclePointOfImpactListener vehiclePointOfImpactListener = this.mDelegate;
        long j2 = j & 5;
        boolean zIsEnabled2 = false;
        if (j2 != 0) {
            if (vehiclePointOfImpactViewModel != null) {
                secondaryDropdownState = vehiclePointOfImpactViewModel.getSecondaryDropdownState();
                primarySelection = vehiclePointOfImpactViewModel.getPrimarySelection();
                secondarySelection = vehiclePointOfImpactViewModel.getSecondarySelection();
                primaryDropdownState = vehiclePointOfImpactViewModel.getPrimaryDropdownState();
                zIsEditable = vehiclePointOfImpactViewModel.isEditable();
            } else {
                zIsEditable = false;
                secondaryDropdownState = null;
                primarySelection = null;
                secondarySelection = null;
                primaryDropdownState = null;
            }
            if (j2 != 0) {
                j |= zIsEditable ? 64L : 32L;
            }
            zIsEnabled = secondaryDropdownState != null ? secondaryDropdownState.isEnabled() : false;
            if ((j & 5) != 0) {
                j |= zIsEnabled ? 16L : 8L;
            }
            name = primarySelection != null ? primarySelection.getName() : null;
            name2 = secondarySelection != null ? secondarySelection.getName() : null;
            zIsEnabled2 = primaryDropdownState != null ? primaryDropdownState.isEnabled() : false;
            drawable2 = zIsEditable ? AppCompatResources.getDrawable(this.mboundView3.getContext(), com.cccis.framework.ui.R.drawable.ic_chevron_down_small) : null;
            drawable = zIsEnabled ? AppCompatResources.getDrawable(this.mboundView6.getContext(), com.cccis.framework.ui.R.drawable.ic_chevron_down_small) : null;
        } else {
            zIsEnabled = false;
            zIsEditable = false;
            drawable = null;
            name = null;
            name2 = null;
            drawable2 = null;
        }
        long j3 = j & 6;
        if ((j & 4) != r4) {
            WorkfileCardViewKt.setTitle(this.mboundView0, "Point of Impact");
            this.mboundView4.setOnClickListener(this.mCallback48);
            this.mboundView7.setOnClickListener(this.mCallback49);
        }
        if ((j & 5) != 0) {
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, vehiclePointOfImpactViewModel, null);
            TextViewBindingAdapter.setDrawableEnd(this.mboundView3, drawable2);
            TextViewBindingAdapter.setText(this.mboundView3, name);
            JavaBindingAdapters.setEnabledWhen(this.mboundView4, Boolean.valueOf(zIsEnabled2));
            TextViewBindingAdapter.setDrawableEnd(this.mboundView6, drawable);
            TextViewBindingAdapter.setText(this.mboundView6, name2);
            JavaBindingAdapters.setEnabledWhen(this.mboundView7, Boolean.valueOf(zIsEnabled));
            JavaBindingAdapters.setEnabledWhen(this.poiLayout, Boolean.valueOf(zIsEditable));
            WorkFileVehicleViewControllerKt.setViewModel(this.poiLayout, vehiclePointOfImpactViewModel);
            JavaBindingAdapters.setEnabledWhen(this.primaryPoi, Boolean.valueOf(zIsEditable));
            JavaBindingAdapters.setEnabledWhen(this.secondaryPoi, Boolean.valueOf(zIsEnabled));
        }
        if (j3 != r4) {
            VehiclePoiLayoutKt.setListener(this.poiLayout, vehiclePointOfImpactListener);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        if (i == 1) {
            VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel = this.mViewModel;
            VehiclePointOfImpactListener vehiclePointOfImpactListener = this.mDelegate;
            if (vehiclePointOfImpactListener != null) {
                vehiclePointOfImpactListener.showPrimaryPoiBottomSheet(vehiclePointOfImpactViewModel);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel2 = this.mViewModel;
        VehiclePointOfImpactListener vehiclePointOfImpactListener2 = this.mDelegate;
        if (vehiclePointOfImpactListener2 != null) {
            vehiclePointOfImpactListener2.showSecondaryPoiBottomSheet(vehiclePointOfImpactViewModel2);
        }
    }
}
