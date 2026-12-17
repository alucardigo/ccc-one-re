package com.cccis.cccone.app.net;

import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCHttpException.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"getInnerCCCHttpException", "Lcom/cccis/cccone/app/net/CCCHttpException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCHttpExceptionKt {
    public static final CCCHttpException getInnerCCCHttpException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Throwable thUnwrapExceptionToTypes = ExceptionUtilKt.unwrapExceptionToTypes(exc, (Class<?>) CCCHttpException.class);
        if (thUnwrapExceptionToTypes instanceof CCCHttpException) {
            return (CCCHttpException) thUnwrapExceptionToTypes;
        }
        return null;
    }
}
