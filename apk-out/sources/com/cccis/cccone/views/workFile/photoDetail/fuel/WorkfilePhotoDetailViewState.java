package com.cccis.cccone.views.workFile.photoDetail.fuel;

import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.cccone.views.workFile.photoDetail.views.ViewState;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileFuelDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/views/ViewState;", "attachmentGuid", "", "getAttachmentGuid", "()Ljava/lang/String;", "isPrimaryPhoto", "", "()Ljava/lang/Boolean;", "photoSharingState", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "getPhotoSharingState", "()Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkfilePhotoDetailViewState extends ViewState {
    String getAttachmentGuid();

    WorkfilePhotoDetailSharingViewState getPhotoSharingState();

    Boolean isPrimaryPhoto();
}
