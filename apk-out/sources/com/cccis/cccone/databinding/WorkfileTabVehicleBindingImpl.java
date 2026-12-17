package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.vehicle.VehicleTabDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileTabVehicleBindingImpl extends WorkfileTabVehicleBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback54;
    private long mDirtyFlags;
    private final WorkfileTabContentBinding mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.fabText, 3);
    }

    public WorkfileTabVehicleBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    private WorkfileTabVehicleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[1], (TextView) objArr[3], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.fabContainer.setTag(null);
        Object obj = objArr[2];
        this.mboundView0 = obj != null ? WorkfileTabContentBinding.bind((View) obj) : null;
        this.photosTabRoot.setTag(null);
        setRootTag(view);
        this.mCallback54 = new OnClickListener(this, 1);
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
            setViewModel((WorkfileVehicleTabViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((VehicleTabDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabVehicleBinding
    public void setViewModel(WorkfileVehicleTabViewModel workfileVehicleTabViewModel) {
        this.mViewModel = workfileVehicleTabViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabVehicleBinding
    public void setDelegate(VehicleTabDelegate vehicleTabDelegate) {
        this.mDelegate = vehicleTabDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkfileVehicleTabViewModel workfileVehicleTabViewModel = this.mViewModel;
        VehicleTabDelegate vehicleTabDelegate = this.mDelegate;
        long j2 = 5 & j;
        boolean zIsVinAllowedToAdd = (j2 == 0 || workfileVehicleTabViewModel == null) ? false : workfileVehicleTabViewModel.isVinAllowedToAdd();
        if ((j & 4) != 0) {
            this.fabContainer.setOnClickListener(this.mCallback54);
        }
        if (j2 != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.fabContainer, Boolean.valueOf(zIsVinAllowedToAdd));
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        VehicleTabDelegate vehicleTabDelegate = this.mDelegate;
        if (vehicleTabDelegate != null) {
            vehicleTabDelegate.onAddVinClicked();
        }
    }
}
