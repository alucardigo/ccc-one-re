package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.ConditionRatingBar;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.OnConditionRatingBarListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleConditionViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardVehicleConditionBinding extends ViewDataBinding {
    public final ConditionRatingBar content;

    @Bindable
    protected OnConditionRatingBarListener mDelegate;

    @Bindable
    protected VehicleConditionViewModel mViewModel;

    public abstract void setDelegate(OnConditionRatingBarListener onConditionRatingBarListener);

    public abstract void setViewModel(VehicleConditionViewModel vehicleConditionViewModel);

    protected EpoxyWorkfileCardVehicleConditionBinding(Object obj, View view, int i, ConditionRatingBar conditionRatingBar) {
        super(obj, view, i);
        this.content = conditionRatingBar;
    }

    public VehicleConditionViewModel getViewModel() {
        return this.mViewModel;
    }

    public OnConditionRatingBarListener getDelegate() {
        return this.mDelegate;
    }

    public static EpoxyWorkfileCardVehicleConditionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleConditionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardVehicleConditionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_condition, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardVehicleConditionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleConditionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardVehicleConditionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_condition, null, false, obj);
    }

    public static EpoxyWorkfileCardVehicleConditionBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleConditionBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardVehicleConditionBinding) bind(obj, view, R.layout.epoxy_workfile_card_vehicle_condition);
    }
}
