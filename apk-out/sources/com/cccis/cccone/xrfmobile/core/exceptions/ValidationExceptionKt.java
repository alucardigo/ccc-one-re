package com.cccis.cccone.xrfmobile.core.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ValidationException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00060\u0002j\u0002`\u0003\"\u0019\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00038F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0004¨\u0006\u0007"}, d2 = {"isValidationException", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)Z", "getValidationException", "Lcom/cccis/cccone/xrfmobile/core/exceptions/ValidationException;", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ValidationExceptionKt {
    public static final boolean isValidationException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        return ExceptionUtil.INSTANCE.unwrapExceptionToTypes(exc, Reflection.getOrCreateKotlinClass(ValidationException.class)) instanceof ValidationException;
    }

    public static final ValidationException getValidationException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Throwable thUnwrapExceptionToTypes = ExceptionUtil.INSTANCE.unwrapExceptionToTypes(exc, Reflection.getOrCreateKotlinClass(ValidationException.class));
        if (thUnwrapExceptionToTypes instanceof ValidationException) {
            return (ValidationException) thUnwrapExceptionToTypes;
        }
        return null;
    }
}
