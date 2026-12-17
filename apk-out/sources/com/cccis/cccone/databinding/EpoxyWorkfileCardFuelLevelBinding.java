package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.OnFuelBarChangeListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleFuelLevelViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardFuelLevelBinding extends ViewDataBinding {
    public final FuelLevelBar content;

    @Bindable
    protected OnFuelBarChangeListener mDelegate;

    @Bindable
    protected VehicleFuelLevelViewModel mViewModel;

    public abstract void setDelegate(OnFuelBarChangeListener onFuelBarChangeListener);

    public abstract void setViewModel(VehicleFuelLevelViewModel vehicleFuelLevelViewModel);

    protected EpoxyWorkfileCardFuelLevelBinding(Object obj, View view, int i, FuelLevelBar fuelLevelBar) {
        super(obj, view, i);
        this.content = fuelLevelBar;
    }

    public VehicleFuelLevelViewModel getViewModel() {
        return this.mViewModel;
    }

    public OnFuelBarChangeListener getDelegate() {
        return this.mDelegate;
    }

    public static EpoxyWorkfileCardFuelLevelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardFuelLevelBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardFuelLevelBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_fuel_level, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardFuelLevelBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardFuelLevelBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardFuelLevelBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_fuel_level, null, false, obj);
    }

    public static EpoxyWorkfileCardFuelLevelBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardFuelLevelBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardFuelLevelBinding) bind(obj, view, R.layout.epoxy_workfile_card_fuel_level);
    }
}
