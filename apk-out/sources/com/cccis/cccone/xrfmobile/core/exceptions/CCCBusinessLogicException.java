package com.cccis.cccone.xrfmobile.core.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCBusinessLogicException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0015\u0010\u0003\u001a\u00020\u0004X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCBusinessLogicException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/IExpectedError;", "message", "", "code", "", "innerEx", "", "<init>", "(Ljava/lang/String;ILjava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getCode", "()I", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCBusinessLogicException extends CCCException implements IExpectedError {
    private final int code;
    private final String message;

    public /* synthetic */ CCCBusinessLogicException(String str, int i, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : th);
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCBusinessLogicException(String message, int i, Throwable th) {
        super(message + ", code = " + i, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.code = i;
    }
}
