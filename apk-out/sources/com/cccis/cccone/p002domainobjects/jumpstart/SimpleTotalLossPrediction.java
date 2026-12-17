package com.cccis.cccone.p002domainobjects.jumpstart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: SimpleTotalLossPrediction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/SimpleTotalLossPrediction;", "", "code", "", "totalLossDescription", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getTotalLossDescription", "getErrorMessage", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimpleTotalLossPrediction {
    private final String code;
    private final String errorMessage;
    private final String totalLossDescription;

    public SimpleTotalLossPrediction(String code, String str, String str2) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.totalLossDescription = str;
        this.errorMessage = str2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getTotalLossDescription() {
        return this.totalLossDescription;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }
}
