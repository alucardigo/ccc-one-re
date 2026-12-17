package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.OtherBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardVehicleDriveStatusBindingImpl extends EpoxyWorkfileCardVehicleDriveStatusBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback31;
    private final View.OnClickListener mCallback32;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;

    public EpoxyWorkfileCardVehicleDriveStatusBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardVehicleDriveStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[1], (Button) objArr[2]);
        this.mDirtyFlags = -1L;
        this.isDrivableButton.setTag(null);
        this.isNotDrivableButton.setTag(null);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        setRootTag(view);
        this.mCallback32 = new OnClickListener(this, 2);
        this.mCallback31 = new OnClickListener(this, 1);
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
        if (38 != i) {
            return false;
        }
        setViewModel((VehicleDriveStatusViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleDriveStatusBinding
    public void setViewModel(VehicleDriveStatusViewModel vehicleDriveStatusViewModel) {
        updateRegistration(0, vehicleDriveStatusViewModel);
        this.mViewModel = vehicleDriveStatusViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((VehicleDriveStatusViewModel) obj, i2);
    }

    private boolean onChangeViewModel(VehicleDriveStatusViewModel vehicleDriveStatusViewModel, int i) {
        if (i == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i == 12) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i != 26) {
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
        float dimension;
        boolean z;
        boolean zIsNotDrivable;
        synchronized (this) {
            j = this.mDirtyFlags;
            j2 = 0;
            this.mDirtyFlags = 0L;
        }
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel = this.mViewModel;
        float dimension2 = 0.0f;
        boolean zIsDrivable = false;
        if ((15 & j) != 0) {
            boolean zIsEditable = ((j & 9) == 0 || vehicleDriveStatusViewModel == null) ? false : vehicleDriveStatusViewModel.isEditable();
            long j3 = j & 13;
            if (j3 != 0) {
                zIsNotDrivable = vehicleDriveStatusViewModel != null ? vehicleDriveStatusViewModel.isNotDrivable() : false;
                if (j3 != 0) {
                    j |= zIsNotDrivable ? 128L : 64L;
                }
                dimension = zIsNotDrivable ? this.isNotDrivableButton.getResources().getDimension(R.dimen.defaultShadowElevation) : this.isNotDrivableButton.getResources().getDimension(R.dimen.noShadowElevation);
            } else {
                dimension = 0.0f;
                zIsNotDrivable = false;
            }
            long j4 = j & 11;
            if (j4 != j2) {
                zIsDrivable = vehicleDriveStatusViewModel != null ? vehicleDriveStatusViewModel.isDrivable() : false;
                if (j4 != j2) {
                    j |= zIsDrivable ? 32L : 16L;
                }
                dimension2 = this.isDrivableButton.getResources().getDimension(zIsDrivable ? R.dimen.defaultShadowElevation : R.dimen.noShadowElevation);
            }
            z = zIsDrivable;
            zIsDrivable = zIsEditable;
        } else {
            j2 = 0;
            dimension = 0.0f;
            z = false;
            zIsNotDrivable = false;
        }
        if ((j & 8) != j2) {
            this.isDrivableButton.setOnClickListener(this.mCallback31);
            this.isNotDrivableButton.setOnClickListener(this.mCallback32);
        }
        if ((9 & j) != j2) {
            JavaBindingAdapters.setEnabledWhen(this.isDrivableButton, Boolean.valueOf(zIsDrivable));
            JavaBindingAdapters.setEnabledWhen(this.isNotDrivableButton, Boolean.valueOf(zIsDrivable));
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, vehicleDriveStatusViewModel, null);
        }
        if ((j & 11) != j2) {
            OtherBindingAdaptersKt.setSelectedWhen(this.isDrivableButton, Boolean.valueOf(z));
            if (getBuildSdkInt() >= 21) {
                this.isDrivableButton.setElevation(dimension2);
            }
        }
        if ((j & 13) != j2) {
            OtherBindingAdaptersKt.setSelectedWhen(this.isNotDrivableButton, Boolean.valueOf(zIsNotDrivable));
            if (getBuildSdkInt() >= 21) {
                this.isNotDrivableButton.setElevation(dimension);
            }
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel;
        if (i != 1) {
            if (i == 2 && (vehicleDriveStatusViewModel = this.mViewModel) != null) {
                vehicleDriveStatusViewModel.setNotDrivable();
                return;
            }
            return;
        }
        VehicleDriveStatusViewModel vehicleDriveStatusViewModel2 = this.mViewModel;
        if (vehicleDriveStatusViewModel2 != null) {
            vehicleDriveStatusViewModel2.setDrivable();
        }
    }
}
