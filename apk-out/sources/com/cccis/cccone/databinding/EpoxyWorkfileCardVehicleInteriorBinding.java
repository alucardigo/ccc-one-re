package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.MaterialTextEdit;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardVehicleInteriorBinding extends ViewDataBinding {
    public final FrameLayout interiorColorClickLayout;
    public final TextInputEditText interiorColorEditText;
    public final TextInputLayout interiorColorTextInputLayout;

    @Bindable
    protected VehicleInteriorListener mDelegate;

    @Bindable
    protected ImageLoader mLoader;

    @Bindable
    protected AttachmentResourceResolver mResolver;

    @Bindable
    protected ThumbnailDelegate mThumbnailDelegate;

    @Bindable
    protected ThumbnailViewModel mThumbnailViewModel;

    @Bindable
    protected VehicleInteriorViewModel mViewModel;
    public final FrameLayout productionDateClickLayout;
    public final MaterialTextEdit productionDateEditText;
    public final TextInputLayout productionDateTextInputLayout;
    public final WorkfileCardThumbnailBinding thumbnail;

    public abstract void setDelegate(VehicleInteriorListener vehicleInteriorListener);

    public abstract void setLoader(ImageLoader imageLoader);

    public abstract void setResolver(AttachmentResourceResolver attachmentResourceResolver);

    public abstract void setThumbnailDelegate(ThumbnailDelegate thumbnailDelegate);

    public abstract void setThumbnailViewModel(ThumbnailViewModel thumbnailViewModel);

    public abstract void setViewModel(VehicleInteriorViewModel vehicleInteriorViewModel);

    protected EpoxyWorkfileCardVehicleInteriorBinding(Object obj, View view, int i, FrameLayout frameLayout, TextInputEditText textInputEditText, TextInputLayout textInputLayout, FrameLayout frameLayout2, MaterialTextEdit materialTextEdit, TextInputLayout textInputLayout2, WorkfileCardThumbnailBinding workfileCardThumbnailBinding) {
        super(obj, view, i);
        this.interiorColorClickLayout = frameLayout;
        this.interiorColorEditText = textInputEditText;
        this.interiorColorTextInputLayout = textInputLayout;
        this.productionDateClickLayout = frameLayout2;
        this.productionDateEditText = materialTextEdit;
        this.productionDateTextInputLayout = textInputLayout2;
        this.thumbnail = workfileCardThumbnailBinding;
    }

    public ThumbnailViewModel getThumbnailViewModel() {
        return this.mThumbnailViewModel;
    }

    public VehicleInteriorViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getLoader() {
        return this.mLoader;
    }

    public AttachmentResourceResolver getResolver() {
        return this.mResolver;
    }

    public VehicleInteriorListener getDelegate() {
        return this.mDelegate;
    }

    public ThumbnailDelegate getThumbnailDelegate() {
        return this.mThumbnailDelegate;
    }

    public static EpoxyWorkfileCardVehicleInteriorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleInteriorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardVehicleInteriorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_interior, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardVehicleInteriorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleInteriorBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardVehicleInteriorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_vehicle_interior, null, false, obj);
    }

    public static EpoxyWorkfileCardVehicleInteriorBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardVehicleInteriorBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardVehicleInteriorBinding) bind(obj, view, R.layout.epoxy_workfile_card_vehicle_interior);
    }
}
