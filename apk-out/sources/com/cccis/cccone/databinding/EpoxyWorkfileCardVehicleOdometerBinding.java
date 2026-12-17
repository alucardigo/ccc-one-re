package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.OdometerCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleOdometerViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.NumericTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardVehicleOdometerBinding extends ViewDataBinding {

    @Bindable
    protected OdometerCardDelegate mDelegate;

    @Bindable
    protected ImageLoader mLoader;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected ThumbnailDelegate mThumbnailDelegate;

    @Bindable
    protected ThumbnailViewModel mThumbnailViewModel;

    @Bindable
    protected VehicleOdometerViewModel mViewModel;
    public final NumericTextInputEditText odometerEditText;
    public final TextInputLayout odometerTextInputLayout;
    public final WorkfileCardThumbnailBinding thumbnail;

    public abstract void setDelegate(OdometerCardDelegate odometerCardDelegate);

    public abstract void setLoader(ImageLoader imageLoader);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setThumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    public abstract void setThumbnailViewModel(ThumbnailViewModel thumbnailViewModel);

    public abstract void setViewModel(VehicleOdometerViewModel vehicleOdometerViewModel);

    protected EpoxyWorkfileCardVehicleOdometerBinding(Object obj, View view, int i, NumericTextInputEditText numericTextInputEditText, TextInputLayout textInputLayout, WorkfileCardThumbnailBinding workfileCardThumbnailBinding) {
        super(obj, view, i);
        this.odometerEditText = numericTextInputEditText;
        this.odometerTextInputLayout = textInputLayout;
        this.thumbnail = workfileCardThumbnailBinding;
    }

    public ThumbnailViewModel getThumbnailViewModel() {
        return this.mThumbnailViewModel;
    }

    public VehicleOdometerViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getLoader() {
        return this.mLoader;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public OdometerCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public ThumbnailDelegate getThumbnailDelegate() {
        return this.mThumbnailDelegate;
    }

    public static EpoxyWorkfileCardVehicleOdometerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleOdometerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardVehicleOdometerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_odometer, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardVehicleOdometerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleOdometerBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardVehicleOdometerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_odometer, null, false, obj);
    }

    public static EpoxyWorkfileCardVehicleOdometerBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleOdometerBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardVehicleOdometerBinding) bind(obj, view, R.layout.epoxy_workfile_card_vehicle_odometer);
    }
}
