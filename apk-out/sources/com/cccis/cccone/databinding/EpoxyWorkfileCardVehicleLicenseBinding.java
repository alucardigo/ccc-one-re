package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.MaterialTextEdit;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardVehicleLicenseBinding extends ViewDataBinding {
    public final Button dateButton;
    public final TextInputLayout dateContainer;
    public final MaterialTextEdit dateText;
    public final TextInputLayout licenseContainer;
    public final MaterialTextEdit licenseText;

    @Bindable
    protected VehicleLicenseCardDelegate mDelegate;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected ThumbnailDelegate mThumbnailDelegate;

    @Bindable
    protected VehicleLicenseViewModel mViewModel;
    public final TextInputLayout stateContainer;
    public final MaterialTextEdit stateText;
    public final WorkfileCardThumbnailBinding thumbnail;

    public abstract void setDelegate(VehicleLicenseCardDelegate vehicleLicenseCardDelegate);

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setThumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    public abstract void setViewModel(VehicleLicenseViewModel vehicleLicenseViewModel);

    protected EpoxyWorkfileCardVehicleLicenseBinding(Object obj, View view, int i, Button button, TextInputLayout textInputLayout, MaterialTextEdit materialTextEdit, TextInputLayout textInputLayout2, MaterialTextEdit materialTextEdit2, TextInputLayout textInputLayout3, MaterialTextEdit materialTextEdit3, WorkfileCardThumbnailBinding workfileCardThumbnailBinding) {
        super(obj, view, i);
        this.dateButton = button;
        this.dateContainer = textInputLayout;
        this.dateText = materialTextEdit;
        this.licenseContainer = textInputLayout2;
        this.licenseText = materialTextEdit2;
        this.stateContainer = textInputLayout3;
        this.stateText = materialTextEdit3;
        this.thumbnail = workfileCardThumbnailBinding;
    }

    public VehicleLicenseViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public VehicleLicenseCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public ThumbnailDelegate getThumbnailDelegate() {
        return this.mThumbnailDelegate;
    }

    public static EpoxyWorkfileCardVehicleLicenseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleLicenseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardVehicleLicenseBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_license, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardVehicleLicenseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleLicenseBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardVehicleLicenseBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_license, null, false, obj);
    }

    public static EpoxyWorkfileCardVehicleLicenseBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleLicenseBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardVehicleLicenseBinding) bind(obj, view, R.layout.epoxy_workfile_card_vehicle_license);
    }
}
