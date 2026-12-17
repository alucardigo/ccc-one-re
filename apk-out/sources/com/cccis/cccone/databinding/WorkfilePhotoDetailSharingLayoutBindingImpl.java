package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.cccone.generated.callback.OnCheckedStateChangedListener;
import com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.cccone.views.workFile.photoDetail.views.ImageToggleView;
import com.cccis.cccone.views.workFile.photoDetail.views.ImageToggleViewKt;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePhotoDetailSharingLayoutBindingImpl extends WorkfilePhotoDetailSharingLayoutBinding implements OnCheckedStateChangedListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final com.cccis.cccone.views.workFile.photoDetail.views.OnCheckedStateChangedListener mCallback10;
    private final com.cccis.cccone.views.workFile.photoDetail.views.OnCheckedStateChangedListener mCallback9;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public WorkfilePhotoDetailSharingLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    private WorkfilePhotoDetailSharingLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageToggleView) objArr[1], (ImageToggleView) objArr[2]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        this.shareWithCustomerToggle.setTag(null);
        this.shareWithInsuranceToggle.setTag(null);
        setRootTag(view);
        this.mCallback10 = new OnCheckedStateChangedListener(this, 2);
        this.mCallback9 = new OnCheckedStateChangedListener(this, 1);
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
        if (9 == i) {
            setController((IPhotoDetailCommandHandler) obj);
            return true;
        }
        if (39 != i) {
            return false;
        }
        setViewState((WorkfilePhotoDetailSharingViewState) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailSharingLayoutBinding
    public void setController(IPhotoDetailCommandHandler iPhotoDetailCommandHandler) {
        this.mController = iPhotoDetailCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(9);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoDetailSharingLayoutBinding
    public void setViewState(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState) {
        this.mViewState = workfilePhotoDetailSharingViewState;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(39);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String shareWithCustomerTitle;
        boolean zIsPhotoSharingViewVisible;
        String shareWithInsuranceTitle;
        boolean zIsVisibleCustomer;
        boolean canShareWithCustomer;
        boolean canShareWithInsurance;
        boolean zIsSentExternally;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IPhotoDetailCommandHandler iPhotoDetailCommandHandler = this.mController;
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState = this.mViewState;
        long j2 = j & 6;
        if (j2 == 0 || workfilePhotoDetailSharingViewState == null) {
            shareWithCustomerTitle = null;
            zIsPhotoSharingViewVisible = false;
            shareWithInsuranceTitle = null;
            zIsVisibleCustomer = false;
            canShareWithCustomer = false;
            canShareWithInsurance = false;
            zIsSentExternally = false;
        } else {
            shareWithCustomerTitle = workfilePhotoDetailSharingViewState.getShareWithCustomerTitle();
            zIsPhotoSharingViewVisible = workfilePhotoDetailSharingViewState.isPhotoSharingViewVisible();
            zIsVisibleCustomer = workfilePhotoDetailSharingViewState.isVisibleCustomer();
            canShareWithInsurance = workfilePhotoDetailSharingViewState.getCanShareWithInsurance();
            shareWithInsuranceTitle = workfilePhotoDetailSharingViewState.getShareWithInsuranceTitle();
            zIsSentExternally = workfilePhotoDetailSharingViewState.isSentExternally();
            canShareWithCustomer = workfilePhotoDetailSharingViewState.getCanShareWithCustomer();
        }
        if (j2 != 0) {
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.mboundView0, Boolean.valueOf(zIsPhotoSharingViewVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.shareWithCustomerToggle, Boolean.valueOf(canShareWithCustomer));
            ImageToggleViewKt.toggleState(this.shareWithCustomerToggle, zIsVisibleCustomer, shareWithCustomerTitle, true, this.mCallback9);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.shareWithInsuranceToggle, Boolean.valueOf(canShareWithInsurance));
            ImageToggleViewKt.toggleState(this.shareWithInsuranceToggle, zIsSentExternally, shareWithInsuranceTitle, true, this.mCallback10);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnCheckedStateChangedListener.Listener
    public final void _internalCallbackOnCheckedChanged(int i, boolean z) {
        IPhotoDetailCommandHandler iPhotoDetailCommandHandler;
        if (i != 1) {
            if (i == 2 && (iPhotoDetailCommandHandler = this.mController) != null) {
                iPhotoDetailCommandHandler.onShareWithInsuranceChanged(z);
                return;
            }
            return;
        }
        IPhotoDetailCommandHandler iPhotoDetailCommandHandler2 = this.mController;
        if (iPhotoDetailCommandHandler2 != null) {
            iPhotoDetailCommandHandler2.onShareWithCustomerChanged(z);
        }
    }
}
