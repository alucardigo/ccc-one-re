package com.cccis.framework.core.common.tools;

import com.cccis.framework.core.common.objectmodel.IApiResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExceptionUtilKt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0007R\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007R\u0015\u0010\t\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0015\u0010\n\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/core/common/tools/ExceptionUtilExtensions;", "", "<init>", "()V", "isCancellationError", "", "", "(Ljava/lang/Throwable;)Z", "isNetworkError", "isUnauthorizedError", "isDeviceOfflineNetworkError", "isIdmDownError", "Lcom/cccis/framework/core/common/objectmodel/IApiResult;", "(Lcom/cccis/framework/core/common/objectmodel/IApiResult;)Z", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExceptionUtilExtensions {
    public static final ExceptionUtilExtensions INSTANCE = new ExceptionUtilExtensions();

    private ExceptionUtilExtensions() {
    }

    public final boolean isCancellationError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.isCancellationError(th);
    }

    public final boolean isNetworkError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.isNetworkError(th);
    }

    public final boolean isUnauthorizedError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.isUnauthorizedError(th);
    }

    public final boolean isDeviceOfflineNetworkError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.isDeviceOfflineNetworkError(th);
    }

    public final boolean isIdmDownError(IApiResult<?> iApiResult) {
        Intrinsics.checkNotNullParameter(iApiResult, "<this>");
        return ExceptionUtilKt.isIdmDownError(iApiResult);
    }
}
