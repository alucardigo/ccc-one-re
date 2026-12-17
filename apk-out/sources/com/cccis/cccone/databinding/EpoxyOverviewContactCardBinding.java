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
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyOverviewContactCardBinding extends ViewDataBinding {
    public final TextView displayNameLabel;
    public final TextView emailLabel;

    @Bindable
    protected ContactCardDelegate mDelegate;

    @Bindable
    protected ContactCardViewModel mViewModel;
    public final TextView phoneLabel;
    public final ImageView userIconImageView;

    public abstract void setDelegate(ContactCardDelegate contactCardDelegate);

    public abstract void setViewModel(ContactCardViewModel contactCardViewModel);

    protected EpoxyOverviewContactCardBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, ImageView imageView) {
        super(obj, view, i);
        this.displayNameLabel = textView;
        this.emailLabel = textView2;
        this.phoneLabel = textView3;
        this.userIconImageView = imageView;
    }

    public ContactCardDelegate getDelegate() {
        return this.mDelegate;
    }

    public ContactCardViewModel getViewModel() {
        return this.mViewModel;
    }

    public static EpoxyOverviewContactCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewContactCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyOverviewContactCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_contact_card, viewGroup, z, obj);
    }

    public static EpoxyOverviewContactCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewContactCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyOverviewContactCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_contact_card, null, false, obj);
    }

    public static EpoxyOverviewContactCardBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewContactCardBinding bind(View view, Object obj) {
        return (EpoxyOverviewContactCardBinding) bind(obj, view, R.layout.epoxy_overview_contact_card);
    }
}
