package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyOverviewInsuranceCardBinding extends ViewDataBinding {
    public final TextView adjusterNameLabel;
    public final ImageView buildingIconImageView;
    public final Space cardTopSpace;
    public final TextView claimNumberLabel;
    public final TextView emailLabel;

    @Bindable
    protected ContactCardDelegate mDelegate;

    @Bindable
    protected OverviewInsuranceViewModel mViewModel;
    public final TextView phoneLabel;

    public abstract void setDelegate(ContactCardDelegate contactCardDelegate);

    public abstract void setViewModel(OverviewInsuranceViewModel overviewInsuranceViewModel);

    protected EpoxyOverviewInsuranceCardBinding(Object obj, View view, int i, TextView textView, ImageView imageView, Space space, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.adjusterNameLabel = textView;
        this.buildingIconImageView = imageView;
        this.cardTopSpace = space;
        this.claimNumberLabel = textView2;
        this.emailLabel = textView3;
        this.phoneLabel = textView4;
    }

    public ContactCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public OverviewInsuranceViewModel getViewModel() {
        return this.mViewModel;
    }

    public static EpoxyOverviewInsuranceCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewInsuranceCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyOverviewInsuranceCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_insurance_card, viewGroup, z, obj);
    }

    public static EpoxyOverviewInsuranceCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewInsuranceCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyOverviewInsuranceCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_insurance_card, null, false, obj);
    }

    public static EpoxyOverviewInsuranceCardBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewInsuranceCardBinding bind(View view, Object obj) {
        return (EpoxyOverviewInsuranceCardBinding) bind(obj, view, R.layout.epoxy_overview_insurance_card);
    }
}
