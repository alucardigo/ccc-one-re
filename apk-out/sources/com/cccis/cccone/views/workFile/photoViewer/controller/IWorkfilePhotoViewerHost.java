package com.cccis.cccone.views.workFile.photoViewer.controller;

import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewState;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfilePhotoViewerActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;", "", "dismissViewer", "", "showLicenseStateBottomSheet", "vm", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "vs", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfilePhotoViewerHost {
    void dismissViewer();

    void showLicenseStateBottomSheet(WorkfileLicensePlatePhotoDetailViewModel vm, WorkfileLicensePlatePhotoDetailViewState vs);
}
