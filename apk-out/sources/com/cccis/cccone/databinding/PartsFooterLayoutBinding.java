package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler;
import com.cccis.cccone.views.workFile.areas.parts.PartsFooterViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PartsFooterLayoutBinding extends ViewDataBinding {
    public final ImageView arrow1;
    public final ImageView arrow2;
    public final LinearLayout countAllContainer;
    public final LinearLayout countNotOrderedContainer;
    public final LinearLayout countOrderedContainer;
    public final LinearLayout countReceivedContainer;
    public final ImageView dashedLine1;
    public final ImageView dashedLine2;
    public final ConstraintLayout layoutRoot;

    @Bindable
    protected IPartsCommandHandler mCommandHandler;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected PartsFooterViewModel mViewModel;

    public abstract void setCommandHandler(IPartsCommandHandler iPartsCommandHandler);

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setViewModel(PartsFooterViewModel partsFooterViewModel);

    protected PartsFooterLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout) {
        super(obj, view, i);
        this.arrow1 = imageView;
        this.arrow2 = imageView2;
        this.countAllContainer = linearLayout;
        this.countNotOrderedContainer = linearLayout2;
        this.countOrderedContainer = linearLayout3;
        this.countReceivedContainer = linearLayout4;
        this.dashedLine1 = imageView3;
        this.dashedLine2 = imageView4;
        this.layoutRoot = constraintLayout;
    }

    public PartsFooterViewModel getViewModel() {
        return this.mViewModel;
    }

    public IPartsCommandHandler getCommandHandler() {
        return this.mCommandHandler;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public static PartsFooterLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PartsFooterLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (PartsFooterLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.parts_footer_layout, viewGroup, z, obj);
    }

    public static PartsFooterLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PartsFooterLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PartsFooterLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.parts_footer_layout, null, false, obj);
    }

    public static PartsFooterLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PartsFooterLayoutBinding bind(View view, Object obj) {
        return (PartsFooterLayoutBinding) bind(obj, view, R.layout.parts_footer_layout);
    }
}
