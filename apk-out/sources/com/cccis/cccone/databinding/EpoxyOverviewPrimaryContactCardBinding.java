package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewPrimaryContactViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyOverviewPrimaryContactCardBinding extends ViewDataBinding {
    public final TextView displayNameLabel;
    public final TextView emailLabel;

    @Bindable
    protected ContactCardDelegate mDelegate;

    @Bindable
    protected OverviewPrimaryContactViewModel mViewModel;
    public final TextView ownerTypeLabel;
    public final TextView phoneLabel;
    public final TextView preferredEmailLabel;
    public final TextView preferredPhoneLabel;
    public final ImageView userIconImageView;

    public abstract void setDelegate(ContactCardDelegate contactCardDelegate);

    public abstract void setViewModel(OverviewPrimaryContactViewModel overviewPrimaryContactViewModel);

    protected EpoxyOverviewPrimaryContactCardBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, ImageView imageView) {
        super(obj, view, i);
        this.displayNameLabel = textView;
        this.emailLabel = textView2;
        this.ownerTypeLabel = textView3;
        this.phoneLabel = textView4;
        this.preferredEmailLabel = textView5;
        this.preferredPhoneLabel = textView6;
        this.userIconImageView = imageView;
    }

    public ContactCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public OverviewPrimaryContactViewModel getViewModel() {
        return this.mViewModel;
    }

    public static EpoxyOverviewPrimaryContactCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewPrimaryContactCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyOverviewPrimaryContactCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_primary_contact_card, viewGroup, z, obj);
    }

    public static EpoxyOverviewPrimaryContactCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewPrimaryContactCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyOverviewPrimaryContactCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_primary_contact_card, null, false, obj);
    }

    public static EpoxyOverviewPrimaryContactCardBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewPrimaryContactCardBinding bind(View view, Object obj) {
        return (EpoxyOverviewPrimaryContactCardBinding) bind(obj, view, R.layout.epoxy_overview_primary_contact_card);
    }
}
