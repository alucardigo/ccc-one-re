package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileSaveError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "type", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileSaveStrategyType;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileSaveStrategyType;Ljava/lang/String;Ljava/lang/Exception;)V", "getType", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileSaveStrategyType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSaveError extends CCCException {
    public static final int $stable = 8;
    private final WorkfileSaveStrategyType type;

    public final WorkfileSaveStrategyType getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileSaveError(WorkfileSaveStrategyType type, String message, Exception innerEx) {
        super("Save workfile to " + type + " failed.\n " + message, innerEx);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(innerEx, "innerEx");
        this.type = type;
    }
}
