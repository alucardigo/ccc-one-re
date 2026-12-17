package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/DeleteAttachmentResult;", "", "deletedAttachment", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "promotedAttachment", "<init>", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;)V", "getDeletedAttachment", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "getPromotedAttachment", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAttachmentResult {
    private final AttachmentHeader deletedAttachment;
    private final AttachmentHeader promotedAttachment;

    public static /* synthetic */ DeleteAttachmentResult copy$default(DeleteAttachmentResult deleteAttachmentResult, AttachmentHeader attachmentHeader, AttachmentHeader attachmentHeader2, int i, Object obj) {
        if ((i & 1) != 0) {
            attachmentHeader = deleteAttachmentResult.deletedAttachment;
        }
        if ((i & 2) != 0) {
            attachmentHeader2 = deleteAttachmentResult.promotedAttachment;
        }
        return deleteAttachmentResult.copy(attachmentHeader, attachmentHeader2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AttachmentHeader getDeletedAttachment() {
        return this.deletedAttachment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AttachmentHeader getPromotedAttachment() {
        return this.promotedAttachment;
    }

    public final DeleteAttachmentResult copy(AttachmentHeader deletedAttachment, AttachmentHeader promotedAttachment) {
        Intrinsics.checkNotNullParameter(deletedAttachment, "deletedAttachment");
        return new DeleteAttachmentResult(deletedAttachment, promotedAttachment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAttachmentResult)) {
            return false;
        }
        DeleteAttachmentResult deleteAttachmentResult = (DeleteAttachmentResult) other;
        return Intrinsics.areEqual(this.deletedAttachment, deleteAttachmentResult.deletedAttachment) && Intrinsics.areEqual(this.promotedAttachment, deleteAttachmentResult.promotedAttachment);
    }

    public int hashCode() {
        int iHashCode = this.deletedAttachment.hashCode() * 31;
        AttachmentHeader attachmentHeader = this.promotedAttachment;
        return iHashCode + (attachmentHeader == null ? 0 : attachmentHeader.hashCode());
    }

    public String toString() {
        return "DeleteAttachmentResult(deletedAttachment=" + this.deletedAttachment + ", promotedAttachment=" + this.promotedAttachment + ")";
    }

    public DeleteAttachmentResult(AttachmentHeader deletedAttachment, AttachmentHeader attachmentHeader) {
        Intrinsics.checkNotNullParameter(deletedAttachment, "deletedAttachment");
        this.deletedAttachment = deletedAttachment;
        this.promotedAttachment = attachmentHeader;
    }

    public final AttachmentHeader getDeletedAttachment() {
        return this.deletedAttachment;
    }

    public final AttachmentHeader getPromotedAttachment() {
        return this.promotedAttachment;
    }
}
