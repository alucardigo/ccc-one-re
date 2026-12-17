package com.cccis.cccone.p002domainobjects;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentRequests.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/AttachmentRequests;", "", "workFileID", "", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "<init>", "(JLjava/util/Collection;)V", "getWorkFileID", "()J", "getAttachments", "()Ljava/util/Collection;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AttachmentRequests {
    private final Collection<WorkFileAttachment> attachments;
    private final long workFileID;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AttachmentRequests copy$default(AttachmentRequests attachmentRequests, long j, Collection collection, int i, Object obj) {
        if ((i & 1) != 0) {
            j = attachmentRequests.workFileID;
        }
        if ((i & 2) != 0) {
            collection = attachmentRequests.attachments;
        }
        return attachmentRequests.copy(j, collection);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkFileID() {
        return this.workFileID;
    }

    public final Collection<WorkFileAttachment> component2() {
        return this.attachments;
    }

    public final AttachmentRequests copy(long workFileID, Collection<? extends WorkFileAttachment> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new AttachmentRequests(workFileID, attachments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentRequests)) {
            return false;
        }
        AttachmentRequests attachmentRequests = (AttachmentRequests) other;
        return this.workFileID == attachmentRequests.workFileID && Intrinsics.areEqual(this.attachments, attachmentRequests.attachments);
    }

    public int hashCode() {
        return (Long.hashCode(this.workFileID) * 31) + this.attachments.hashCode();
    }

    public String toString() {
        return "AttachmentRequests(workFileID=" + this.workFileID + ", attachments=" + this.attachments + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttachmentRequests(long j, Collection<? extends WorkFileAttachment> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this.workFileID = j;
        this.attachments = attachments;
    }

    public final Collection<WorkFileAttachment> getAttachments() {
        return this.attachments;
    }

    public final long getWorkFileID() {
        return this.workFileID;
    }
}
