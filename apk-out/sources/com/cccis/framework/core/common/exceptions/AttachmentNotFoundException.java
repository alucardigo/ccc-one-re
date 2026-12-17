package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/AttachmentNotFoundException;", "Lcom/cccis/framework/core/common/exceptions/CCCBusinessLogicException;", "message", "", "<init>", "(Ljava/lang/String;)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentNotFoundException extends CCCBusinessLogicException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachmentNotFoundException(String message) {
        super(message, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
