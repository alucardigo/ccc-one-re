package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileAttachmentViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileAttachmentViewModelKt {
    public static final WorkFileAttachment toAttachment(WorkfileAttachmentViewModel workfileAttachmentViewModel) {
        Intrinsics.checkNotNullParameter(workfileAttachmentViewModel, "<this>");
        return new WorkFileAttachment(workfileAttachmentViewModel.getCreateDateTime(), workfileAttachmentViewModel.getGuid(), workfileAttachmentViewModel.getWorkFileID(), workfileAttachmentViewModel.getLabel(), workfileAttachmentViewModel.getNotes(), workfileAttachmentViewModel.getRepairPhaseName(), workfileAttachmentViewModel.getClassification(), workfileAttachmentViewModel.getIsVisibleCustomer(), workfileAttachmentViewModel.getIsSentExternally(), workfileAttachmentViewModel.getInternalAttachmentTypeCode(), workfileAttachmentViewModel.getIsPrimary(), workfileAttachmentViewModel.getOriginalIsVisibleCustomer(), workfileAttachmentViewModel.getOriginalTagType());
    }
}
