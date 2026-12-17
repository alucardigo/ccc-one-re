package com.cccis.cccone.xrfmobile.services.workfile;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IWorkfileManagementService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/workfile/WorkfileManagementServiceError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileManagementServiceError extends CCCException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileManagementServiceError(String message, Exception exc) {
        super(message, exc);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
