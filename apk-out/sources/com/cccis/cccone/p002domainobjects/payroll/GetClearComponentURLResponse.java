package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetClearComponentURLResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/GetClearComponentURLResponse;", "", "componentUrl", "", "<init>", "(Ljava/lang/String;)V", "getComponentUrl", "()Ljava/lang/String;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetClearComponentURLResponse {
    private final String componentUrl;

    public GetClearComponentURLResponse(String componentUrl) {
        Intrinsics.checkNotNullParameter(componentUrl, "componentUrl");
        this.componentUrl = componentUrl;
    }

    public final String getComponentUrl() {
        return this.componentUrl;
    }
}
