package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"onAttachmentRemoved", "", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "attachment", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerViewModelKt {
    public static final void onAttachmentRemoved(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel, WorkfileAttachmentViewModel attachment) {
        Object obj;
        Intrinsics.checkNotNullParameter(workfilePhotoViewerViewModel, "<this>");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value = workfilePhotoViewerViewModel.getAttachmentsLiveData().getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                WorkfilePhotoDetailViewState workfilePhotoDetailViewState = (WorkfilePhotoDetailViewState) ((WorkfilePhotoDetailViewModel) next).getState().getValue();
                if (Intrinsics.areEqual(workfilePhotoDetailViewState != null ? workfilePhotoDetailViewState.getAttachmentGuid() : null, attachment.getGuid())) {
                    obj = next;
                    break;
                }
            }
            WorkfilePhotoDetailViewModel workfilePhotoDetailViewModel = (WorkfilePhotoDetailViewModel) obj;
            if (workfilePhotoDetailViewModel != null) {
                List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> mutableList = CollectionsKt.toMutableList((Collection) value);
                mutableList.remove(workfilePhotoDetailViewModel);
                workfilePhotoViewerViewModel.getAttachmentsLiveData().setValue(mutableList);
                WorkfilePhotoViewerViewModel.AttachmentUpdateResult attachmentUpdateResultValidateAttachments = workfilePhotoViewerViewModel.validateAttachments(mutableList);
                if (attachmentUpdateResultValidateAttachments.getSelectedIndexChanged()) {
                    workfilePhotoViewerViewModel.updateSelectedPhotoIndex(attachmentUpdateResultValidateAttachments.getNewIndex());
                } else {
                    workfilePhotoViewerViewModel.updateSelectedPhotoIndex(workfilePhotoViewerViewModel.getSelectedIndex());
                }
            }
        }
    }
}
