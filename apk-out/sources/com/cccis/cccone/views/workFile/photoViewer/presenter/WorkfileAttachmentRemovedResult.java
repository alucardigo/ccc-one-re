package com.cccis.cccone.views.workFile.photoViewer.presenter;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/presenter/WorkfileAttachmentRemovedResult;", "", "workfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "removedAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "primaryAttachment", "<init>", "(Lcom/cccis/cccone/views/workFile/models/WorkFileModel;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;)V", "getWorkfile", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "getRemovedAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getPrimaryAttachment", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileAttachmentRemovedResult {
    public static final int $stable = 8;
    private final WorkFileAttachment primaryAttachment;
    private final WorkFileAttachment removedAttachment;
    private final WorkFileModel workfile;

    public WorkfileAttachmentRemovedResult(WorkFileModel workfile, WorkFileAttachment removedAttachment, WorkFileAttachment workFileAttachment) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(removedAttachment, "removedAttachment");
        this.workfile = workfile;
        this.removedAttachment = removedAttachment;
        this.primaryAttachment = workFileAttachment;
    }

    public /* synthetic */ WorkfileAttachmentRemovedResult(WorkFileModel workFileModel, WorkFileAttachment workFileAttachment, WorkFileAttachment workFileAttachment2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workFileModel, workFileAttachment, (i & 4) != 0 ? null : workFileAttachment2);
    }

    public final WorkFileAttachment getPrimaryAttachment() {
        return this.primaryAttachment;
    }

    public final WorkFileAttachment getRemovedAttachment() {
        return this.removedAttachment;
    }

    public final WorkFileModel getWorkfile() {
        return this.workfile;
    }
}
