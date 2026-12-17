package com.cccis.cccone.p002domainobjects;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileAttachmentExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"copy", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileAttachmentExtensionsKt {
    public static final WorkFileAttachment copy(WorkFileAttachment workFileAttachment) {
        Intrinsics.checkNotNullParameter(workFileAttachment, "<this>");
        Date date = workFileAttachment.createDateTime;
        String str = workFileAttachment.guid;
        Long workFileID = workFileAttachment.workFileID;
        Intrinsics.checkNotNullExpressionValue(workFileID, "workFileID");
        return new WorkFileAttachment(date, str, workFileID.longValue(), workFileAttachment.label, workFileAttachment.notes, workFileAttachment.repairPhaseName, workFileAttachment.classification, workFileAttachment.isVisibleCustomer(), workFileAttachment.isVisibleInsurance(), workFileAttachment.internalAttachmentTypeCode, workFileAttachment.isPrimary, Boolean.valueOf(workFileAttachment.getOriginalIsVisibleCustomer()), workFileAttachment.getOriginalTagType());
    }
}
