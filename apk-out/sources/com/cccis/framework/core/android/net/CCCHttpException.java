package com.cccis.framework.core.android.net;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCHttpException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/framework/core/android/net/CCCHttpException;", "Lcom/cccis/framework/core/android/net/CCCNetworkException;", "message", "", "httpStatusCode", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;ILjava/lang/Exception;)V", "getHttpStatusCode", "()I", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCHttpException extends CCCNetworkException {
    private final int httpStatusCode;

    public /* synthetic */ CCCHttpException(String str, int i, Exception exc, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? null : exc);
    }

    public final int getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCHttpException(String message, int i, Exception exc) {
        super(message, exc);
        Intrinsics.checkNotNullParameter(message, "message");
        this.httpStatusCode = i;
    }
}
