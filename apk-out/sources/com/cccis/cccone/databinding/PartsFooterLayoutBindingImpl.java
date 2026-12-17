package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler;
import com.cccis.cccone.views.workFile.areas.parts.PartsFooterViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;

/* JADX INFO: loaded from: classes6.dex */
public class PartsFooterLayoutBindingImpl extends PartsFooterLayoutBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback33;
    private final View.OnClickListener mCallback34;
    private final View.OnClickListener mCallback35;
    private final View.OnClickListener mCallback36;
    private long mDirtyFlags;
    private final TextView mboundView11;
    private final TextView mboundView12;
    private final TextView mboundView2;
    private final TextView mboundView3;
    private final TextView mboundView5;
    private final TextView mboundView6;
    private final TextView mboundView8;
    private final TextView mboundView9;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.dashedLine1, 13);
        sparseIntArray.put(R.id.arrow1, 14);
        sparseIntArray.put(R.id.dashedLine2, 15);
        sparseIntArray.put(R.id.arrow2, 16);
    }

    public PartsFooterLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
    }

    private PartsFooterLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[14], (ImageView) objArr[16], (LinearLayout) objArr[7], (LinearLayout) objArr[1], (LinearLayout) objArr[4], (LinearLayout) objArr[10], (ImageView) objArr[13], (ImageView) objArr[15], (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        this.countAllContainer.setTag(null);
        this.countNotOrderedContainer.setTag(null);
        this.countOrderedContainer.setTag(null);
        this.countReceivedContainer.setTag(null);
        this.layoutRoot.setTag(null);
        TextView textView = (TextView) objArr[11];
        this.mboundView11 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[12];
        this.mboundView12 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[2];
        this.mboundView2 = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[3];
        this.mboundView3 = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[5];
        this.mboundView5 = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArr[6];
        this.mboundView6 = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArr[8];
        this.mboundView8 = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArr[9];
        this.mboundView9 = textView8;
        textView8.setTag(null);
        setRootTag(view);
        this.mCallback35 = new OnClickListener(this, 3);
        this.mCallback33 = new OnClickListener(this, 1);
        this.mCallback36 = new OnClickListener(this, 4);
        this.mCallback34 = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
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
        if (8 == i) {
            setCommandHandler((IPartsCommandHandler) obj);
            return true;
        }
        if (20 == i) {
            setImageLoader((ImageLoader) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((PartsFooterViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.PartsFooterLayoutBinding
    public void setCommandHandler(IPartsCommandHandler iPartsCommandHandler) {
        this.mCommandHandler = iPartsCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.PartsFooterLayoutBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
    }

    @Override // com.cccis.cccone.databinding.PartsFooterLayoutBinding
    public void setViewModel(PartsFooterViewModel partsFooterViewModel) {
        this.mViewModel = partsFooterViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String strOrderedText;
        boolean zNotOrderedFilterEnabled;
        String str;
        String strAllText;
        String strReceivedText;
        int iOrderedTextColor;
        int iReceivedTextColor;
        boolean zReceivedFilterEnabled;
        int iReceivedBackgroundColor;
        boolean zAllFilterEnabled;
        boolean zOrderedFilterEnabled;
        int iNotOrderedBackgroundColor;
        int iAllBackgroundColor;
        int iOrderedBackgroundColor;
        int iNotOrderedTextColor;
        int i;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IPartsCommandHandler iPartsCommandHandler = this.mCommandHandler;
        PartsFooterViewModel partsFooterViewModel = this.mViewModel;
        long j2 = j & 12;
        if (j2 == 0 || partsFooterViewModel == null) {
            strOrderedText = null;
            zNotOrderedFilterEnabled = false;
            str = null;
            strAllText = null;
            strReceivedText = null;
            iOrderedTextColor = 0;
            iReceivedTextColor = 0;
            zReceivedFilterEnabled = false;
            iReceivedBackgroundColor = 0;
            zAllFilterEnabled = false;
            zOrderedFilterEnabled = false;
            iNotOrderedBackgroundColor = 0;
            iAllBackgroundColor = 0;
            iOrderedBackgroundColor = 0;
            iNotOrderedTextColor = 0;
            i = 0;
        } else {
            strOrderedText = partsFooterViewModel.orderedText();
            zNotOrderedFilterEnabled = partsFooterViewModel.notOrderedFilterEnabled();
            iReceivedTextColor = partsFooterViewModel.receivedTextColor();
            zReceivedFilterEnabled = partsFooterViewModel.receivedFilterEnabled();
            iReceivedBackgroundColor = partsFooterViewModel.receivedBackgroundColor();
            zAllFilterEnabled = partsFooterViewModel.allFilterEnabled();
            strAllText = partsFooterViewModel.allText();
            strReceivedText = partsFooterViewModel.receivedText();
            zOrderedFilterEnabled = partsFooterViewModel.orderedFilterEnabled();
            iNotOrderedBackgroundColor = partsFooterViewModel.notOrderedBackgroundColor();
            iAllBackgroundColor = partsFooterViewModel.allBackgroundColor();
            iOrderedBackgroundColor = partsFooterViewModel.orderedBackgroundColor();
            iNotOrderedTextColor = partsFooterViewModel.notOrderedTextColor();
            int iAllTextColor = partsFooterViewModel.allTextColor();
            String strNotOrderedText = partsFooterViewModel.notOrderedText();
            iOrderedTextColor = partsFooterViewModel.orderedTextColor();
            str = strNotOrderedText;
            i = iAllTextColor;
        }
        if (j2 != 0) {
            this.countAllContainer.setBackgroundResource(iAllBackgroundColor);
            this.countAllContainer.setFocusable(zAllFilterEnabled);
            ViewBindingAdapter.setOnClick(this.countAllContainer, this.mCallback35, zAllFilterEnabled);
            this.countNotOrderedContainer.setBackgroundResource(iNotOrderedBackgroundColor);
            this.countNotOrderedContainer.setFocusable(zNotOrderedFilterEnabled);
            ViewBindingAdapter.setOnClick(this.countNotOrderedContainer, this.mCallback33, zNotOrderedFilterEnabled);
            this.countOrderedContainer.setBackgroundResource(iOrderedBackgroundColor);
            this.countOrderedContainer.setFocusable(zOrderedFilterEnabled);
            ViewBindingAdapter.setOnClick(this.countOrderedContainer, this.mCallback34, zOrderedFilterEnabled);
            this.countReceivedContainer.setBackgroundResource(iReceivedBackgroundColor);
            this.countReceivedContainer.setFocusable(zReceivedFilterEnabled);
            ViewBindingAdapter.setOnClick(this.countReceivedContainer, this.mCallback36, zReceivedFilterEnabled);
            TextViewBindingAdapter.setText(this.mboundView11, strReceivedText);
            this.mboundView11.setTextColor(iReceivedTextColor);
            this.mboundView12.setTextColor(iReceivedTextColor);
            TextViewBindingAdapter.setText(this.mboundView2, str);
            this.mboundView2.setTextColor(iNotOrderedTextColor);
            this.mboundView3.setTextColor(iNotOrderedTextColor);
            TextViewBindingAdapter.setText(this.mboundView5, strOrderedText);
            this.mboundView5.setTextColor(iOrderedTextColor);
            this.mboundView6.setTextColor(iOrderedTextColor);
            TextViewBindingAdapter.setText(this.mboundView8, strAllText);
            int i2 = i;
            this.mboundView8.setTextColor(i2);
            this.mboundView9.setTextColor(i2);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        IPartsCommandHandler iPartsCommandHandler;
        if (i == 1) {
            IPartsCommandHandler iPartsCommandHandler2 = this.mCommandHandler;
            if (iPartsCommandHandler2 != null) {
                iPartsCommandHandler2.applyFilterNotOrdered();
                return;
            }
            return;
        }
        if (i == 2) {
            IPartsCommandHandler iPartsCommandHandler3 = this.mCommandHandler;
            if (iPartsCommandHandler3 != null) {
                iPartsCommandHandler3.applyFilterOrdered();
                return;
            }
            return;
        }
        if (i != 3) {
            if (i == 4 && (iPartsCommandHandler = this.mCommandHandler) != null) {
                iPartsCommandHandler.applyFilterReceived();
                return;
            }
            return;
        }
        IPartsCommandHandler iPartsCommandHandler4 = this.mCommandHandler;
        if (iPartsCommandHandler4 != null) {
            iPartsCommandHandler4.applyFilterAll();
        }
    }
}
