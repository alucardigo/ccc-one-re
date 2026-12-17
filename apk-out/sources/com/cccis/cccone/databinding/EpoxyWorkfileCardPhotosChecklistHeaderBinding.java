package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ChecklistPhotosViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EpoxyWorkfileCardPhotosChecklistHeaderBinding extends ViewDataBinding {
    public final View cardDivider;

    @Bindable
    protected ImageLoader mImageLoader;

    @Bindable
    protected ChecklistPhotosViewModel mViewModel;
    public final Guideline titleGuideline;
    public final TextView titleText;

    public abstract void setImageLoader(ImageLoader imageLoader);

    public abstract void setViewModel(ChecklistPhotosViewModel checklistPhotosViewModel);

    protected EpoxyWorkfileCardPhotosChecklistHeaderBinding(Object obj, View view, int i, View view2, Guideline guideline, TextView textView) {
        super(obj, view, i);
        this.cardDivider = view2;
        this.titleGuideline = guideline;
        this.titleText = textView;
    }

    public ChecklistPhotosViewModel getViewModel() {
        return this.mViewModel;
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public static EpoxyWorkfileCardPhotosChecklistHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosChecklistHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (EpoxyWorkfileCardPhotosChecklistHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_checklist_header, viewGroup, z, obj);
    }

    public static EpoxyWorkfileCardPhotosChecklistHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosChecklistHeaderBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EpoxyWorkfileCardPhotosChecklistHeaderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.epoxy_workfile_card_photos_checklist_header, null, false, obj);
    }

    public static EpoxyWorkfileCardPhotosChecklistHeaderBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static EpoxyWorkfileCardPhotosChecklistHeaderBinding bind(View view, Object obj) {
        return (EpoxyWorkfileCardPhotosChecklistHeaderBinding) bind(obj, view, R.layout.epoxy_workfile_card_photos_checklist_header);
    }
}
