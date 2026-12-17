package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.VehiclePoiLayout;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModel;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardVehiclePointOfImpactBinding extends ViewDataBinding {

    @Bindable
    protected VehiclePointOfImpactListener mDelegate;

    @Bindable
    protected VehiclePointOfImpactViewModel mViewModel;
    public final VehiclePoiLayout poiLayout;
    public final TextInputLayout primaryPoi;
    public final TextInputLayout secondaryPoi;
    public final Space spacer0;
    public final Space spacer1;

    public abstract void setDelegate(VehiclePointOfImpactListener vehiclePointOfImpactListener);

    public abstract void setViewModel(VehiclePointOfImpactViewModel vehiclePointOfImpactViewModel);

    protected EpoxyWorkfileCardVehiclePointOfImpactBinding(Object obj, View view, int i, VehiclePoiLayout vehiclePoiLayout, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, Space space, Space space2) {
        super(obj, view, i);
        this.poiLayout = vehiclePoiLayout;
        this.primaryPoi = textInputLayout;
        this.secondaryPoi = textInputLayout2;
        this.spacer0 = space;
        this.spacer1 = space2;
    }

    public VehiclePointOfImpactViewModel getViewModel() {
        return this.mViewModel;
    }

    public VehiclePointOfImpactListener getDelegate() {
        return this.mDelegate;
    }

    public static EpoxyWorkfileCardVehiclePointOfImpactBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehiclePointOfImpactBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardVehiclePointOfImpactBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_point_of_impact, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardVehiclePointOfImpactBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehiclePointOfImpactBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardVehiclePointOfImpactBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_point_of_impact, null, false, obj);
    }

    public static EpoxyWorkfileCardVehiclePointOfImpactBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehiclePointOfImpactBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardVehiclePointOfImpactBinding) bind(obj, view, R.layout.epoxy_workfile_card_vehicle_point_of_impact);
    }
}
