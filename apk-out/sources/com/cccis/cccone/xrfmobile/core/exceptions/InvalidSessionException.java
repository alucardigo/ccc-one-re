package com.cccis.cccone.xrfmobile.core.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvalidSessionException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/exceptions/InvalidSessionException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCHttpException;", "reason", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getReason", "()Ljava/lang/String;", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvalidSessionException extends CCCHttpException {
    public static final String REASON_GENERIC_UNAUTHORIZED = "generic_unauthorized";
    public static final String REASON_OKTA_TOKEN_EXPIRED = "okta_token_expired";
    public static final String REASON_OKTA_TOKEN_INVALID = "okta_token_invalid";
    private final String reason;

    public /* synthetic */ InvalidSessionException(String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? REASON_GENERIC_UNAUTHORIZED : str, exc);
    }

    public final String getReason() {
        return this.reason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidSessionException(String reason, Exception innerEx) {
        super("Invalid Session.", 401, innerEx);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(innerEx, "innerEx");
        this.reason = reason;
    }
}
