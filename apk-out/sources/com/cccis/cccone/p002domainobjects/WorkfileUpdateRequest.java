package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileUpdateRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileUpdateRequest;", "", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "overrideLock", "", "deviceName", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;ZLjava/lang/String;)V", "getWorkFile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "setWorkFile", "(Lcom/cccis/cccone/domainobjects/WorkFile;)V", "getOverrideLock", "()Z", "setOverrideLock", "(Z)V", "getDeviceName", "()Ljava/lang/String;", "setDeviceName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileUpdateRequest {
    private String deviceName;
    private boolean overrideLock;
    private WorkFile workFile;

    public static /* synthetic */ WorkfileUpdateRequest copy$default(WorkfileUpdateRequest workfileUpdateRequest, WorkFile workFile, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            workFile = workfileUpdateRequest.workFile;
        }
        if ((i & 2) != 0) {
            z = workfileUpdateRequest.overrideLock;
        }
        if ((i & 4) != 0) {
            str = workfileUpdateRequest.deviceName;
        }
        return workfileUpdateRequest.copy(workFile, z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkFile getWorkFile() {
        return this.workFile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOverrideLock() {
        return this.overrideLock;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    public final WorkfileUpdateRequest copy(WorkFile workFile, boolean overrideLock, String deviceName) {
        Intrinsics.checkNotNullParameter(workFile, "workFile");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        return new WorkfileUpdateRequest(workFile, overrideLock, deviceName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileUpdateRequest)) {
            return false;
        }
        WorkfileUpdateRequest workfileUpdateRequest = (WorkfileUpdateRequest) other;
        return Intrinsics.areEqual(this.workFile, workfileUpdateRequest.workFile) && this.overrideLock == workfileUpdateRequest.overrideLock && Intrinsics.areEqual(this.deviceName, workfileUpdateRequest.deviceName);
    }

    public int hashCode() {
        return (((this.workFile.hashCode() * 31) + Boolean.hashCode(this.overrideLock)) * 31) + this.deviceName.hashCode();
    }

    public String toString() {
        return "WorkfileUpdateRequest(workFile=" + this.workFile + ", overrideLock=" + this.overrideLock + ", deviceName=" + this.deviceName + ")";
    }

    public WorkfileUpdateRequest(WorkFile workFile, boolean z, String deviceName) {
        Intrinsics.checkNotNullParameter(workFile, "workFile");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.workFile = workFile;
        this.overrideLock = z;
        this.deviceName = deviceName;
    }

    public final WorkFile getWorkFile() {
        return this.workFile;
    }

    public final void setWorkFile(WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "<set-?>");
        this.workFile = workFile;
    }

    public final boolean getOverrideLock() {
        return this.overrideLock;
    }

    public final void setOverrideLock(boolean z) {
        this.overrideLock = z;
    }

    public /* synthetic */ WorkfileUpdateRequest(WorkFile workFile, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workFile, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str);
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final void setDeviceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceName = str;
    }
}
