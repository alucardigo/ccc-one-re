package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCAttachmentUpsertException;", "Lcom/cccis/framework/core/common/exceptions/CCCAttachmentUploadException;", "detailMessage", "", "attachmentId", "workfileID", "", "attachmentByteSize", "attachmentType", "", "innerException", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJILjava/lang/Throwable;)V", "getLocalizedMessage", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCAttachmentUpsertException extends CCCAttachmentUploadException {
    private final int attachmentType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCAttachmentUpsertException(String detailMessage, String attachmentId, long j, long j2, int i, Throwable innerException) {
        super(detailMessage, attachmentId, j, j2, innerException);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        Intrinsics.checkNotNullParameter(innerException, "innerException");
        this.attachmentType = i;
    }

    @Override // com.cccis.framework.core.common.exceptions.CCCAttachmentUploadException, java.lang.Throwable
    public String getLocalizedMessage() {
        return super.getLocalizedMessage() + ", attachmentType: " + this.attachmentType;
    }
}
