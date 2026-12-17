package com.cccis.cccone.views.workFile.photoViewer.presenter;

import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u0018\u0010\f\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "", "onBackPressed", "", "completion", "Lkotlin/Function0;", "onRetakePhotoPressed", "photo", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "onDeletePhotoPressed", "onShowCameraParamsPressed", "updateCameraParamsVisibility", "onPreviousPhotoPressed", "viewer", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "onNextPhotoPressed", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfilePhotoViewerPresenter {
    void onBackPressed(Function0<Unit> completion);

    void onDeletePhotoPressed(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo);

    void onNextPhotoPressed(WorkfilePhotoViewerViewModel viewer);

    void onPreviousPhotoPressed(WorkfilePhotoViewerViewModel viewer);

    void onRetakePhotoPressed(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo);

    void onShowCameraParamsPressed(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo);

    void updateCameraParamsVisibility(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo);

    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void onBackPressed$default(IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBackPressed");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        iWorkfilePhotoViewerPresenter.onBackPressed(function0);
    }
}
