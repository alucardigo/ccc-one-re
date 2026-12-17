package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.VehicleTabDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileTabVehicleBinding extends ViewDataBinding {
    public final RelativeLayout fabContainer;
    public final TextView fabText;

    @Bindable
    protected VehicleTabDelegate mDelegate;

    @Bindable
    protected WorkfileVehicleTabViewModel mViewModel;
    public final ConstraintLayout photosTabRoot;

    public abstract void setDelegate(VehicleTabDelegate vehicleTabDelegate);

    public abstract void setViewModel(WorkfileVehicleTabViewModel workfileVehicleTabViewModel);

    protected WorkfileTabVehicleBinding(Object obj, View view, int i, RelativeLayout relativeLayout, TextView textView, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.fabContainer = relativeLayout;
        this.fabText = textView;
        this.photosTabRoot = constraintLayout;
    }

    public WorkfileVehicleTabViewModel getViewModel() {
        return this.mViewModel;
    }

    public VehicleTabDelegate getDelegate() {
        return this.mDelegate;
    }

    public static WorkfileTabVehicleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabVehicleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileTabVehicleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_tab_vehicle, viewGroup, z, obj);
    }

    public static WorkfileTabVehicleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabVehicleBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileTabVehicleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_tab_vehicle, null, false, obj);
    }

    public static WorkfileTabVehicleBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileTabVehicleBinding bind(View view, Object obj) {
        return (WorkfileTabVehicleBinding) bind(obj, view, R.layout.workfile_tab_vehicle);
    }
}
