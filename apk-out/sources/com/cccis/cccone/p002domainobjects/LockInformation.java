package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileWithLockResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainobjects/LockInformation;", "", "<init>", "()V", "lockedByUser", "Lcom/cccis/cccone/domainobjects/UserLockInformation;", "getLockedByUser", "()Lcom/cccis/cccone/domainobjects/UserLockInformation;", "setLockedByUser", "(Lcom/cccis/cccone/domainobjects/UserLockInformation;)V", "lockedByMachine", "", "getLockedByMachine", "()Ljava/lang/String;", "setLockedByMachine", "(Ljava/lang/String;)V", "lockedDateTime", "getLockedDateTime", "setLockedDateTime", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LockInformation {
    private UserLockInformation lockedByUser;
    private String lockedByMachine = "";
    private String lockedDateTime = "";

    public final UserLockInformation getLockedByUser() {
        return this.lockedByUser;
    }

    public final void setLockedByUser(UserLockInformation userLockInformation) {
        this.lockedByUser = userLockInformation;
    }

    public final String getLockedByMachine() {
        return this.lockedByMachine;
    }

    public final void setLockedByMachine(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lockedByMachine = str;
    }

    public final String getLockedDateTime() {
        return this.lockedDateTime;
    }

    public final void setLockedDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lockedDateTime = str;
    }
}
