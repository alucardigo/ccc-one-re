package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCJsonDeserializationException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "jsonPayload", "", "type", "Ljava/lang/Class;", "innerException", "", "<init>", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Throwable;)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCJsonDeserializationException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCJsonDeserializationException(String jsonPayload, Class<?> type, Throwable innerException) {
        super("Failed to deserialize json for type " + type + "\nJsonPayload: '" + jsonPayload + "'", innerException);
        Intrinsics.checkNotNullParameter(jsonPayload, "jsonPayload");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(innerException, "innerException");
    }
}
