package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.ImageViewBindingAdaptersKt;
import com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;

/* JADX INFO: loaded from: classes6.dex */
public class PartLineItemLayoutBindingImpl extends PartLineItemLayoutBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.lineNumberContainer, 10);
        sparseIntArray.put(R.id.partStatusContainer, 11);
        sparseIntArray.put(R.id.topRowDivider, 12);
    }

    public PartLineItemLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private PartLineItemLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[9], (ConstraintLayout) objArr[0], (TextView) objArr[1], (FrameLayout) objArr[10], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[4], (FrameLayout) objArr[11], (ImageView) objArr[5], (TextView) objArr[8], (TextView) objArr[6], (View) objArr[12]);
        this.mDirtyFlags = -1L;
        this.dueDate.setTag(null);
        this.layoutRoot.setTag(null);
        this.lineNumber.setTag(null);
        this.ordQuantity.setTag(null);
        this.partDescription.setTag(null);
        this.partNumber.setTag(null);
        this.partStatus.setTag(null);
        this.partStatusIndicator.setTag(null);
        this.recQuantity.setTag(null);
        this.roQuantity.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (20 == i) {
            setImageLoader((ImageLoader) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((IPartLineItemViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.PartLineItemLayoutBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.PartLineItemLayoutBinding
    public void setViewModel(IPartLineItemViewModel iPartLineItemViewModel) {
        this.mViewModel = iPartLineItemViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        String str;
        Resource resourceStatusIndicatorResource;
        String str2;
        Options options;
        String str3;
        String strOrderedQuantityText;
        String strPartDescriptionText;
        String str4;
        int i;
        String strPartNumberText;
        String strRoQuantityText;
        String strDueDateText;
        String strLineNumberText;
        String strReceivedQuantityText;
        String strStatusText;
        int iDueDateTextColor;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ImageLoader imageLoader = this.mImageLoader;
        IPartLineItemViewModel iPartLineItemViewModel = this.mViewModel;
        long j4 = 7 & j;
        String str5 = null;
        if (j4 != 0) {
            if ((j & 6) == 0 || iPartLineItemViewModel == null) {
                strRoQuantityText = null;
                strOrderedQuantityText = null;
                strPartDescriptionText = null;
                strDueDateText = null;
                strLineNumberText = null;
                strReceivedQuantityText = null;
                strStatusText = null;
                iDueDateTextColor = 0;
                strPartNumberText = null;
            } else {
                strPartNumberText = iPartLineItemViewModel.partNumberText();
                strRoQuantityText = iPartLineItemViewModel.roQuantityText();
                strOrderedQuantityText = iPartLineItemViewModel.orderedQuantityText();
                strPartDescriptionText = iPartLineItemViewModel.partDescriptionText();
                strDueDateText = iPartLineItemViewModel.dueDateText();
                iDueDateTextColor = iPartLineItemViewModel.dueDateTextColor();
                strLineNumberText = iPartLineItemViewModel.lineNumberText();
                strReceivedQuantityText = iPartLineItemViewModel.receivedQuantityText();
                strStatusText = iPartLineItemViewModel.statusText();
            }
            if (iPartLineItemViewModel != null) {
                Options optionsImageOptions = iPartLineItemViewModel.imageOptions();
                resourceStatusIndicatorResource = iPartLineItemViewModel.statusIndicatorResource();
                str = strRoQuantityText;
                str2 = strLineNumberText;
                str3 = strStatusText;
                options = optionsImageOptions;
                str5 = strDueDateText;
                i = iDueDateTextColor;
                str4 = strReceivedQuantityText;
                j2 = 0;
                j3 = 6;
            } else {
                str2 = strLineNumberText;
                resourceStatusIndicatorResource = null;
                str = strRoQuantityText;
                str5 = strDueDateText;
                str4 = strReceivedQuantityText;
                str3 = strStatusText;
                j3 = 6;
                options = null;
                i = iDueDateTextColor;
                j2 = 0;
            }
        } else {
            j2 = 0;
            j3 = 6;
            str = null;
            resourceStatusIndicatorResource = null;
            str2 = null;
            options = null;
            str3 = null;
            strOrderedQuantityText = null;
            strPartDescriptionText = null;
            str4 = null;
            i = 0;
            strPartNumberText = null;
        }
        if ((j & j3) != j2) {
            TextViewBindingAdapter.setText(this.dueDate, str5);
            this.dueDate.setTextColor(i);
            TextViewBindingAdapter.setText(this.lineNumber, str2);
            TextViewBindingAdapter.setText(this.ordQuantity, strOrderedQuantityText);
            TextViewBindingAdapter.setText(this.partDescription, strPartDescriptionText);
            TextViewBindingAdapter.setText(this.partNumber, strPartNumberText);
            TextViewBindingAdapter.setText(this.partStatus, str3);
            TextViewBindingAdapter.setText(this.recQuantity, str4);
            TextViewBindingAdapter.setText(this.roQuantity, str);
        }
        if (j4 != 0) {
            ImageViewBindingAdaptersKt.loadImage(this.partStatusIndicator, imageLoader, resourceStatusIndicatorResource, options);
        }
    }
}
