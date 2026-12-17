package com.cccis.cccone.xrfmobile.core.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCUnhandledException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCUnhandledException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "innerException", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCUnhandledException extends CCCException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCUnhandledException(String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
