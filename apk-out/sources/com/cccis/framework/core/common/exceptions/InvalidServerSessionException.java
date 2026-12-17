package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/InvalidServerSessionException;", "Lcom/cccis/framework/core/common/exceptions/CCCBusinessLogicException;", "<init>", "()V", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvalidServerSessionException extends CCCBusinessLogicException {
    public static final String ERROR_MESSAGE = "Invalid Session";

    public InvalidServerSessionException() {
        super(ERROR_MESSAGE, null, 0, 6, null);
    }
}
