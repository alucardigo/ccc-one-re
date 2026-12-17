package com.cccis.cccone.services.estimating;

import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isEaaSSessionOpenConflictError", "", "", "(Ljava/lang/Throwable;)Z", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EaaSErrorFactoryKt {
    public static final boolean isEaaSSessionOpenConflictError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(th, Reflection.getOrCreateKotlinClass(EaaSSessionOpenConflictError.class)) instanceof EaaSSessionOpenConflictError;
    }
}
