package com.cccis.cccone.p002domainobjects.authentication;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogoutRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainobjects/authentication/LogoutRequest;", "", "userName", "", "installationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUserName", "()Ljava/lang/String;", "getInstallationId", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LogoutRequest {
    private final String installationId;
    private final String userName;

    public LogoutRequest(String userName, String installationId) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(installationId, "installationId");
        this.userName = userName;
        this.installationId = installationId;
    }

    public final String getInstallationId() {
        return this.installationId;
    }

    public final String getUserName() {
        return this.userName;
    }
}
