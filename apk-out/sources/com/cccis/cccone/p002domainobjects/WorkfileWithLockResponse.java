package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileWithLockResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileWithLockResponse;", "", "<init>", "()V", "isLocked", "", "()Z", "setLocked", "(Z)V", "lockInformation", "Lcom/cccis/cccone/domainobjects/LockInformation;", "getLockInformation", "()Lcom/cccis/cccone/domainobjects/LockInformation;", "setLockInformation", "(Lcom/cccis/cccone/domainobjects/LockInformation;)V", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkFile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "setWorkFile", "(Lcom/cccis/cccone/domainobjects/WorkFile;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileWithLockResponse {
    private boolean isLocked;
    private LockInformation lockInformation;
    private WorkFile workFile;

    /* JADX INFO: renamed from: isLocked, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    public final void setLocked(boolean z) {
        this.isLocked = z;
    }

    public final LockInformation getLockInformation() {
        return this.lockInformation;
    }

    public final void setLockInformation(LockInformation lockInformation) {
        this.lockInformation = lockInformation;
    }

    public final WorkFile getWorkFile() {
        return this.workFile;
    }

    public final void setWorkFile(WorkFile workFile) {
        this.workFile = workFile;
    }
}
