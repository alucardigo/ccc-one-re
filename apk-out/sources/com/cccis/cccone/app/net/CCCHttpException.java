package com.cccis.cccone.app.net;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: CCCHttpException.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/net/CCCHttpException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "httpStatusCode", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "innerError", "", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getHttpStatusCode", "()I", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCHttpException extends CCCException {
    public static final int $stable = 8;
    private final int httpStatusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCHttpException(int i, String errorMessage, Throwable th) {
        super(errorMessage, th);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.httpStatusCode = i;
    }

    public /* synthetic */ CCCHttpException(int i, String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : th);
    }

    public final int getHttpStatusCode() {
        return this.httpStatusCode;
    }
}
