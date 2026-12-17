package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileOverviewViewModel;
import com.cccis.cccone.views.workFile.areas.photos.PhotosTabDelegate;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileTabOverviewBindingImpl extends WorkfileTabOverviewBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback1;
    private long mDirtyFlags;
    private final WorkfileTabContentBinding mboundView0;
    private final WorkfileTabFabBinding mboundView01;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(3);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"workfile_tab_fab"}, new int[]{2}, new int[]{R.layout.workfile_tab_fab});
        sViewsWithIds = null;
    }

    public WorkfileTabOverviewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    private WorkfileTabOverviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ConstraintLayout) objArr[0]);
        this.mDirtyFlags = -1L;
        Object obj = objArr[1];
        this.mboundView0 = obj != null ? WorkfileTabContentBinding.bind((View) obj) : null;
        WorkfileTabFabBinding workfileTabFabBinding = (WorkfileTabFabBinding) objArr[2];
        this.mboundView01 = workfileTabFabBinding;
        setContainedBinding(workfileTabFabBinding);
        this.photosTabRoot.setTag(null);
        setRootTag(view);
        this.mCallback1 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        this.mboundView01.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.mboundView01.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (38 == i) {
            setViewModel((WorkfileOverviewViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((PhotosTabDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabOverviewBinding
    public void setViewModel(WorkfileOverviewViewModel workfileOverviewViewModel) {
        updateRegistration(0, workfileOverviewViewModel);
        this.mViewModel = workfileOverviewViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileTabOverviewBinding
    public void setDelegate(PhotosTabDelegate photosTabDelegate) {
        this.mDelegate = photosTabDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.mboundView01.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((WorkfileOverviewViewModel) obj, i2);
    }

    private boolean onChangeViewModel(WorkfileOverviewViewModel workfileOverviewViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        WorkfileOverviewViewModel workfileOverviewViewModel = this.mViewModel;
        PhotosTabDelegate photosTabDelegate = this.mDelegate;
        long j2 = 5 & j;
        String addPhotosText = (j2 == 0 || workfileOverviewViewModel == null) ? null : workfileOverviewViewModel.getAddPhotosText();
        if (j2 != 0) {
            this.mboundView01.setButtonText(addPhotosText);
        }
        if ((j & 4) != 0) {
            this.mboundView01.setButtonHandler(this.mCallback1);
            this.mboundView01.setIsVisibleCondition(true);
        }
        executeBindingsOn(this.mboundView01);
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        PhotosTabDelegate photosTabDelegate = this.mDelegate;
        if (photosTabDelegate != null) {
            photosTabDelegate.onAddPhotoClicked();
        }
    }
}
