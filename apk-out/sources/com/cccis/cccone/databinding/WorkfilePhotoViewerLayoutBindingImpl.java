package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.framework.ui.HorizontalOnlyRecyclerView;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.cccis.framework.ui.widget.RoundImageButton;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfilePhotoViewerLayoutBindingImpl extends WorkfilePhotoViewerLayoutBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback22;
    private final View.OnClickListener mCallback23;
    private final View.OnClickListener mCallback24;
    private final View.OnClickListener mCallback25;
    private final View.OnClickListener mCallback26;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView2;
    private final ConstraintLayout mboundView4;
    private final ConstraintLayout mboundView6;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.constraintLayout, 10);
        sparseIntArray.put(R.id.toolbar, 11);
        sparseIntArray.put(R.id.photoViewerHeaderGuideline, 12);
        sparseIntArray.put(R.id.recyclerView, 13);
        sparseIntArray.put(R.id.buttonRetakeImage, 14);
        sparseIntArray.put(R.id.buttonRetakeText, 15);
        sparseIntArray.put(R.id.buttonShowParamsImage, 16);
        sparseIntArray.put(R.id.buttonShowParamsText, 17);
        sparseIntArray.put(R.id.buttonDeleteImage, 18);
        sparseIntArray.put(R.id.buttonDeleteText, 19);
    }

    public WorkfilePhotoViewerLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private WorkfilePhotoViewerLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (RelativeLayout) objArr[1], (Button) objArr[7], (ImageView) objArr[18], (TextView) objArr[19], (Button) objArr[3], (ImageView) objArr[14], (TextView) objArr[15], (Button) objArr[5], (ImageView) objArr[16], (TextView) objArr[17], (ConstraintLayout) objArr[10], (RoundImageButton) objArr[8], (Guideline) objArr[12], (HorizontalOnlyRecyclerView) objArr[13], (RoundImageButton) objArr[9], (CoordinatorLayout) objArr[0], (Toolbar) objArr[11]);
        this.mDirtyFlags = -1L;
        this.bottomToolbar.setTag(null);
        this.buttonDelete.setTag(null);
        this.buttonRetake.setTag(null);
        this.buttonShowParams.setTag(null);
        this.leftPagerButton.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[2];
        this.mboundView2 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[4];
        this.mboundView4 = constraintLayout2;
        constraintLayout2.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArr[6];
        this.mboundView6 = constraintLayout3;
        constraintLayout3.setTag(null);
        this.rightPagerButton.setTag(null);
        this.rootLayout.setTag(null);
        setRootTag(view);
        this.mCallback25 = new OnClickListener(this, 4);
        this.mCallback23 = new OnClickListener(this, 2);
        this.mCallback26 = new OnClickListener(this, 5);
        this.mCallback24 = new OnClickListener(this, 3);
        this.mCallback22 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 64L;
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
        if (32 == i) {
            setPresenter((IWorkfilePhotoViewerPresenter) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((WorkfilePhotoViewerViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoViewerLayoutBinding
    public void setPresenter(IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter) {
        this.mPresenter = iWorkfilePhotoViewerPresenter;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfilePhotoViewerLayoutBinding
    public void setViewModel(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel) {
        this.mViewModel = workfilePhotoViewerViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeViewModelShowNextButton((MutableLiveData) obj, i2);
        }
        if (i == 1) {
            return onChangeViewModelSelectedPhotoDetail((ObservableField) obj, i2);
        }
        if (i == 2) {
            return onChangeViewModelIsShowCameraParamsVisible((MutableLiveData) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return onChangeViewModelShowPreviousButton((MutableLiveData) obj, i2);
    }

    private boolean onChangeViewModelShowNextButton(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModelSelectedPhotoDetail(ObservableField<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> observableField, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModelIsShowCameraParamsVisible(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    private boolean onChangeViewModelShowPreviousButton(MutableLiveData<Boolean> mutableLiveData, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        Boolean value;
        boolean z;
        boolean zIsRetakePhotoAllowed;
        Boolean value2;
        Boolean value3;
        boolean z2;
        boolean zIsDeletePhotoAllowed;
        boolean isBottomToolbarVisible;
        LiveData<?> showPreviousButton;
        LiveData<?> liveDataIsShowCameraParamsVisible;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter = this.mPresenter;
        WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel = this.mViewModel;
        if ((111 & j) != 0) {
            if ((j & 97) == 0) {
                value2 = null;
            } else {
                LiveData<?> showNextButton = workfilePhotoViewerViewModel != null ? workfilePhotoViewerViewModel.getShowNextButton() : null;
                updateLiveDataRegistration(0, showNextButton);
                if (showNextButton != null) {
                    value2 = showNextButton.getValue();
                } else {
                    value2 = null;
                }
            }
            if ((j & 98) == 0) {
                zIsDeletePhotoAllowed = false;
                zIsRetakePhotoAllowed = false;
            } else {
                ObservableField<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> selectedPhotoDetail = workfilePhotoViewerViewModel != null ? workfilePhotoViewerViewModel.getSelectedPhotoDetail() : null;
                updateRegistration(1, selectedPhotoDetail);
                WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel = selectedPhotoDetail != null ? selectedPhotoDetail.get() : null;
                if (workfilePhotoDetailViewModel != null) {
                    zIsRetakePhotoAllowed = workfilePhotoDetailViewModel.isRetakePhotoAllowed();
                    zIsDeletePhotoAllowed = workfilePhotoDetailViewModel.isDeletePhotoAllowed();
                } else {
                    zIsDeletePhotoAllowed = false;
                    zIsRetakePhotoAllowed = false;
                }
            }
            if ((j & 100) != 0) {
                if (workfilePhotoViewerViewModel != null) {
                    liveDataIsShowCameraParamsVisible = workfilePhotoViewerViewModel.isShowCameraParamsVisible();
                    j2 = 100;
                } else {
                    j2 = 100;
                    liveDataIsShowCameraParamsVisible = null;
                }
                updateLiveDataRegistration(2, liveDataIsShowCameraParamsVisible);
                value3 = liveDataIsShowCameraParamsVisible != null ? liveDataIsShowCameraParamsVisible.getValue() : null;
                if ((j & 96) != 0 || workfilePhotoViewerViewModel == null) {
                    isBottomToolbarVisible = false;
                } else {
                    isBottomToolbarVisible = workfilePhotoViewerViewModel.getIsBottomToolbarVisible();
                }
                if ((j & 104) == 0) {
                    boolean z3 = isBottomToolbarVisible;
                    z2 = zIsDeletePhotoAllowed;
                    z = z3;
                    value = null;
                } else {
                    if (workfilePhotoViewerViewModel != null) {
                        showPreviousButton = workfilePhotoViewerViewModel.getShowPreviousButton();
                    } else {
                        showPreviousButton = null;
                    }
                    updateLiveDataRegistration(3, showPreviousButton);
                    if (showPreviousButton != null) {
                        value = showPreviousButton.getValue();
                        boolean z4 = isBottomToolbarVisible;
                        z2 = zIsDeletePhotoAllowed;
                        z = z4;
                    } else {
                        boolean z5 = isBottomToolbarVisible;
                        z2 = zIsDeletePhotoAllowed;
                        z = z5;
                        value = null;
                    }
                }
            } else {
                j2 = 100;
            }
            if ((j & 96) != 0) {
                isBottomToolbarVisible = false;
            } else {
                isBottomToolbarVisible = false;
            }
            if ((j & 104) == 0) {
                boolean z6 = isBottomToolbarVisible;
                z2 = zIsDeletePhotoAllowed;
                z = z6;
                value = null;
            } else {
                if (workfilePhotoViewerViewModel != null) {
                    showPreviousButton = workfilePhotoViewerViewModel.getShowPreviousButton();
                } else {
                    showPreviousButton = null;
                }
                updateLiveDataRegistration(3, showPreviousButton);
                if (showPreviousButton != null) {
                    value = showPreviousButton.getValue();
                    boolean z7 = isBottomToolbarVisible;
                    z2 = zIsDeletePhotoAllowed;
                    z = z7;
                } else {
                    boolean z8 = isBottomToolbarVisible;
                    z2 = zIsDeletePhotoAllowed;
                    z = z8;
                    value = null;
                }
            }
        } else {
            j2 = 100;
            value = null;
            z = false;
            zIsRetakePhotoAllowed = false;
            value2 = null;
            value3 = null;
            z2 = false;
        }
        if ((96 & j) != 0) {
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.bottomToolbar, Boolean.valueOf(z));
        }
        if ((64 & j) != 0) {
            this.buttonDelete.setOnClickListener(this.mCallback24);
            this.buttonRetake.setOnClickListener(this.mCallback22);
            this.buttonShowParams.setOnClickListener(this.mCallback23);
            this.leftPagerButton.setOnClickListener(this.mCallback25);
            this.rightPagerButton.setOnClickListener(this.mCallback26);
        }
        if ((j & 104) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.leftPagerButton, value);
        }
        if ((j & 98) != 0) {
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.mboundView2, Boolean.valueOf(zIsRetakePhotoAllowed));
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.mboundView6, Boolean.valueOf(z2));
        }
        if ((j & j2) != 0) {
            JavaBindingAdapters.setVisibleWhenOrInvisible(this.mboundView4, value3);
        }
        if ((j & 97) != 0) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.rightPagerButton, value2);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        ObservableField<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> selectedPhotoDetail;
        ObservableField<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> selectedPhotoDetail2;
        ObservableField<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> selectedPhotoDetail3;
        if (i == 1) {
            IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter = this.mPresenter;
            WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel = this.mViewModel;
            if (iWorkfilePhotoViewerPresenter == null || workfilePhotoViewerViewModel == null || (selectedPhotoDetail = workfilePhotoViewerViewModel.getSelectedPhotoDetail()) == null) {
                return;
            }
            iWorkfilePhotoViewerPresenter.onRetakePhotoPressed(selectedPhotoDetail.get());
            return;
        }
        if (i == 2) {
            IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter2 = this.mPresenter;
            WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel2 = this.mViewModel;
            if (iWorkfilePhotoViewerPresenter2 == null || workfilePhotoViewerViewModel2 == null || (selectedPhotoDetail2 = workfilePhotoViewerViewModel2.getSelectedPhotoDetail()) == null) {
                return;
            }
            iWorkfilePhotoViewerPresenter2.onShowCameraParamsPressed(selectedPhotoDetail2.get());
            return;
        }
        if (i == 3) {
            IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter3 = this.mPresenter;
            WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel3 = this.mViewModel;
            if (iWorkfilePhotoViewerPresenter3 == null || workfilePhotoViewerViewModel3 == null || (selectedPhotoDetail3 = workfilePhotoViewerViewModel3.getSelectedPhotoDetail()) == null) {
                return;
            }
            iWorkfilePhotoViewerPresenter3.onDeletePhotoPressed(selectedPhotoDetail3.get());
            return;
        }
        if (i == 4) {
            IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter4 = this.mPresenter;
            WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel4 = this.mViewModel;
            if (iWorkfilePhotoViewerPresenter4 != null) {
                iWorkfilePhotoViewerPresenter4.onPreviousPhotoPressed(workfilePhotoViewerViewModel4);
                return;
            }
            return;
        }
        if (i != 5) {
            return;
        }
        IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter5 = this.mPresenter;
        WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel5 = this.mViewModel;
        if (iWorkfilePhotoViewerPresenter5 != null) {
            iWorkfilePhotoViewerPresenter5.onNextPhotoPressed(workfilePhotoViewerViewModel5);
        }
    }
}
