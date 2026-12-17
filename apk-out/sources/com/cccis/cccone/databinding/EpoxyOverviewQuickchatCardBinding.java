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
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewQuickChatViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.QuickChatDelegate;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyOverviewQuickchatCardBinding extends ViewDataBinding {
    public final TextView chat;
    public final ImageView iconQuickChat;

    @Bindable
    protected QuickChatDelegate mDelegate;

    @Bindable
    protected OverviewQuickChatViewModel mViewModel;
    public final TextView titleQuickChat;

    public abstract void setDelegate(QuickChatDelegate quickChatDelegate);

    public abstract void setViewModel(OverviewQuickChatViewModel overviewQuickChatViewModel);

    protected EpoxyOverviewQuickchatCardBinding(Object obj, View view, int i, TextView textView, ImageView imageView, TextView textView2) {
        super(obj, view, i);
        this.chat = textView;
        this.iconQuickChat = imageView;
        this.titleQuickChat = textView2;
    }

    public QuickChatDelegate getDelegate() {
        return this.mDelegate;
    }

    public OverviewQuickChatViewModel getViewModel() {
        return this.mViewModel;
    }

    public static EpoxyOverviewQuickchatCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewQuickchatCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyOverviewQuickchatCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_quickchat_card, viewGroup, z, obj);
    }

    public static EpoxyOverviewQuickchatCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewQuickchatCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyOverviewQuickchatCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_overview_quickchat_card, null, false, obj);
    }

    public static EpoxyOverviewQuickchatCardBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyOverviewQuickchatCardBinding bind(View view, Object obj) {
        return (EpoxyOverviewQuickchatCardBinding) bind(obj, view, R.layout.epoxy_overview_quickchat_card);
    }
}
