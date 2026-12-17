package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoViewModel;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardPhotos360BindingImpl extends EpoxyWorkfileCardPhotos360Binding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback17;
    private long mDirtyFlags;
    private final CardView mboundView0;
    private final Button mboundView1;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public EpoxyWorkfileCardPhotos360BindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardPhotos360BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.mDirtyFlags = -1L;
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        Button button = (Button) objArr[1];
        this.mboundView1 = button;
        button.setTag(null);
        setRootTag(view);
        this.mCallback17 = new OnClickListener(this, 1);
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
        if (38 == i) {
            setViewModel((FastPhotoViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((FastPhotoDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotos360Binding
    public void setViewModel(FastPhotoViewModel fastPhotoViewModel) {
        this.mViewModel = fastPhotoViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardPhotos360Binding
    public void setDelegate(FastPhotoDelegate fastPhotoDelegate) {
        this.mDelegate = fastPhotoDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        FastPhotoViewModel fastPhotoViewModel = this.mViewModel;
        FastPhotoDelegate fastPhotoDelegate = this.mDelegate;
        long j2 = 5 & j;
        boolean isEnabled = (j2 == 0 || fastPhotoViewModel == null) ? false : fastPhotoViewModel.getIsEnabled();
        if (j2 != 0) {
            this.mboundView1.setEnabled(isEnabled);
        }
        if ((j & 4) != 0) {
            this.mboundView1.setOnClickListener(this.mCallback17);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        FastPhotoDelegate fastPhotoDelegate = this.mDelegate;
        if (fastPhotoDelegate != null) {
            fastPhotoDelegate.goToFastPhoto();
        }
    }
}
