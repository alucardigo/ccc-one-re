package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCAttachmentUploadException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "detailMessage", "", "attachmentId", "workfileID", "", "attachmentByteSize", "innerException", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Throwable;)V", "getLocalizedMessage", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCAttachmentUploadException extends CCCException {
    private final long attachmentByteSize;
    private final String attachmentId;
    private final String detailMessage;
    private final long workfileID;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCAttachmentUploadException(String detailMessage, String attachmentId, long j, long j2, Throwable th) {
        super(detailMessage, th);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        this.detailMessage = detailMessage;
        this.attachmentId = attachmentId;
        this.workfileID = j;
        this.attachmentByteSize = j2;
    }

    public /* synthetic */ CCCAttachmentUploadException(String str, String str2, long j, long j2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, (i & 16) != 0 ? null : th);
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.detailMessage + "\nDetails: attachmentId: " + this.attachmentId + ", workfileId: " + this.workfileID + ", attachmentByteSize: " + this.attachmentByteSize;
    }
}
