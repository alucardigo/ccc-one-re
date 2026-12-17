package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import de.hdodenhof.circleimageview.CircleImageView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VehiclePoiPickerDialogBinding extends ViewDataBinding {
    public final FrameLayout primaryClick;
    public final CircleImageView primaryImage;
    public final TextView primaryText;
    public final FrameLayout secondaryClick;
    public final CircleImageView secondaryImage;
    public final TextView secondaryText;
    public final TextView titleText;

    protected VehiclePoiPickerDialogBinding(Object obj, View view, int i, FrameLayout frameLayout, CircleImageView circleImageView, TextView textView, FrameLayout frameLayout2, CircleImageView circleImageView2, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.primaryClick = frameLayout;
        this.primaryImage = circleImageView;
        this.primaryText = textView;
        this.secondaryClick = frameLayout2;
        this.secondaryImage = circleImageView2;
        this.secondaryText = textView2;
        this.titleText = textView3;
    }

    public static VehiclePoiPickerDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static VehiclePoiPickerDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (VehiclePoiPickerDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.vehicle_poi_picker_dialog, viewGroup, z, obj);
    }

    public static VehiclePoiPickerDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static VehiclePoiPickerDialogBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (VehiclePoiPickerDialogBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.vehicle_poi_picker_dialog, null, false, obj);
    }

    public static VehiclePoiPickerDialogBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static VehiclePoiPickerDialogBinding bind(View view, Object obj) {
        return (VehiclePoiPickerDialogBinding) bind(obj, view, R.layout.vehicle_poi_picker_dialog);
    }
}
