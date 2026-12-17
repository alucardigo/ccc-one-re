package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/CCCUnauthorizedException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "message", "", "errorCode", "", "<init>", "(Ljava/lang/String;I)V", "getErrorCodeString", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCUnauthorizedException extends CCCException {
    private final int errorCode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CCCUnauthorizedException(String message) {
        this(message, 0, 2, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCUnauthorizedException(String message, int i) {
        super(message, null, 2, null);
        Intrinsics.checkNotNullParameter(message, "message");
        this.errorCode = i;
    }

    public /* synthetic */ CCCUnauthorizedException(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? -1 : i);
    }

    public final String getErrorCodeString() {
        int i = this.errorCode;
        return i == -1 ? "" : String.valueOf(i);
    }
}
