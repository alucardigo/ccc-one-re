package com.cccis.cccone.xrfmobile.core.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExceptionUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isCancellationError", "", "", "(Ljava/lang/Throwable;)Z", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExceptionUtilKt {
    public static final boolean isCancellationError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtil.INSTANCE.isCancellationError(th);
    }
}
