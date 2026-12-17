package com.cccis.cccone.p002domainobjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentRequests.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/domainobjects/AttachmentUploadRequest;", "", "attachmentGuid", "", "extension", "attachmentType", "Lcom/cccis/cccone/domainobjects/AttachmentType;", "parts", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/AttachmentType;Ljava/util/List;)V", "getAttachmentGuid", "()Ljava/lang/String;", "getExtension", "getAttachmentType", "()Lcom/cccis/cccone/domainobjects/AttachmentType;", "getParts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AttachmentUploadRequest {
    private final String attachmentGuid;
    private final AttachmentType attachmentType;
    private final String extension;
    private final List<String> parts;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AttachmentUploadRequest copy$default(AttachmentUploadRequest attachmentUploadRequest, String str, String str2, AttachmentType attachmentType, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attachmentUploadRequest.attachmentGuid;
        }
        if ((i & 2) != 0) {
            str2 = attachmentUploadRequest.extension;
        }
        if ((i & 4) != 0) {
            attachmentType = attachmentUploadRequest.attachmentType;
        }
        if ((i & 8) != 0) {
            list = attachmentUploadRequest.parts;
        }
        return attachmentUploadRequest.copy(str, str2, attachmentType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AttachmentType getAttachmentType() {
        return this.attachmentType;
    }

    public final List<String> component4() {
        return this.parts;
    }

    public final AttachmentUploadRequest copy(String attachmentGuid, String extension, AttachmentType attachmentType, List<String> parts) {
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
        return new AttachmentUploadRequest(attachmentGuid, extension, attachmentType, parts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentUploadRequest)) {
            return false;
        }
        AttachmentUploadRequest attachmentUploadRequest = (AttachmentUploadRequest) other;
        return Intrinsics.areEqual(this.attachmentGuid, attachmentUploadRequest.attachmentGuid) && Intrinsics.areEqual(this.extension, attachmentUploadRequest.extension) && this.attachmentType == attachmentUploadRequest.attachmentType && Intrinsics.areEqual(this.parts, attachmentUploadRequest.parts);
    }

    public int hashCode() {
        int iHashCode = ((((this.attachmentGuid.hashCode() * 31) + this.extension.hashCode()) * 31) + this.attachmentType.hashCode()) * 31;
        List<String> list = this.parts;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "AttachmentUploadRequest(attachmentGuid=" + this.attachmentGuid + ", extension=" + this.extension + ", attachmentType=" + this.attachmentType + ", parts=" + this.parts + ")";
    }

    public AttachmentUploadRequest(String attachmentGuid, String extension, AttachmentType attachmentType, List<String> list) {
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
        this.attachmentGuid = attachmentGuid;
        this.extension = extension;
        this.attachmentType = attachmentType;
        this.parts = list;
    }

    public /* synthetic */ AttachmentUploadRequest(String str, String str2, AttachmentType attachmentType, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, attachmentType, (i & 8) != 0 ? null : list);
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final AttachmentType getAttachmentType() {
        return this.attachmentType;
    }

    public final List<String> getParts() {
        return this.parts;
    }
}
