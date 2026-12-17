package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PartLineItemLayoutBinding extends ViewDataBinding {
    public final TextView dueDate;
    public final ConstraintLayout layoutRoot;
    public final TextView lineNumber;
    public final FrameLayout lineNumberContainer;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected IPartLineItemViewModel mViewModel;
    public final TextView ordQuantity;
    public final TextView partDescription;
    public final TextView partNumber;
    public final TextView partStatus;
    public final FrameLayout partStatusContainer;
    public final ImageView partStatusIndicator;
    public final TextView recQuantity;
    public final TextView roQuantity;
    public final View topRowDivider;

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setViewModel(IPartLineItemViewModel iPartLineItemViewModel);

    protected PartLineItemLayoutBinding(Object obj, View view, int i, TextView textView, ConstraintLayout constraintLayout, TextView textView2, FrameLayout frameLayout, TextView textView3, TextView textView4, TextView textView5, TextView textView6, FrameLayout frameLayout2, ImageView imageView, TextView textView7, TextView textView8, View view2) {
        super(obj, view, i);
        this.dueDate = textView;
        this.layoutRoot = constraintLayout;
        this.lineNumber = textView2;
        this.lineNumberContainer = frameLayout;
        this.ordQuantity = textView3;
        this.partDescription = textView4;
        this.partNumber = textView5;
        this.partStatus = textView6;
        this.partStatusContainer = frameLayout2;
        this.partStatusIndicator = imageView;
        this.recQuantity = textView7;
        this.roQuantity = textView8;
        this.topRowDivider = view2;
    }

    public IPartLineItemViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public static PartLineItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PartLineItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (PartLineItemLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.part_line_item_layout, viewGroup, z, obj);
    }

    public static PartLineItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PartLineItemLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (PartLineItemLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.part_line_item_layout, null, false, obj);
    }

    public static PartLineItemLayoutBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PartLineItemLayoutBinding bind(View view, Object obj) {
        return (PartLineItemLayoutBinding) bind(obj, view, R.layout.part_line_item_layout);
    }
}
