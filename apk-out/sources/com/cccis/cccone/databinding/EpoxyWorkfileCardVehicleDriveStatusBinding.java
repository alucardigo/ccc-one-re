package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardVehicleDriveStatusBinding extends ViewDataBinding {
    public final Button isDrivableButton;
    public final Button isNotDrivableButton;

    @Bindable
    protected VehicleDriveStatusViewModel mViewModel;

    public abstract void setViewModel(VehicleDriveStatusViewModel vehicleDriveStatusViewModel);

    protected EpoxyWorkfileCardVehicleDriveStatusBinding(Object obj, View view, int i, Button button, Button button2) {
        super(obj, view, i);
        this.isDrivableButton = button;
        this.isNotDrivableButton = button2;
    }

    public VehicleDriveStatusViewModel getViewModel() {
        return this.mViewModel;
    }

    public static EpoxyWorkfileCardVehicleDriveStatusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleDriveStatusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardVehicleDriveStatusBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_drive_status, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardVehicleDriveStatusBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleDriveStatusBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardVehicleDriveStatusBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_drive_status, null, false, obj);
    }

    public static EpoxyWorkfileCardVehicleDriveStatusBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleDriveStatusBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardVehicleDriveStatusBinding) bind(obj, view, R.layout.epoxy_workfile_card_vehicle_drive_status);
    }
}
