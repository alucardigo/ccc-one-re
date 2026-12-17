package com.cccis.cccone.services.estimating;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimatingSessionManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/services/estimating/EstimatingSessionState;", "", "workfileId", "", "sessionId", "", "isSessionOpen", "", "isDirty", "<init>", "(JLjava/lang/String;ZZ)V", "getWorkfileId", "()J", "getSessionId", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EstimatingSessionState {
    public static final int $stable = 0;
    private final boolean isDirty;
    private final boolean isSessionOpen;
    private final String sessionId;
    private final long workfileId;

    public static /* synthetic */ EstimatingSessionState copy$default(EstimatingSessionState estimatingSessionState, long j, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = estimatingSessionState.workfileId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = estimatingSessionState.sessionId;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = estimatingSessionState.isSessionOpen;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = estimatingSessionState.isDirty;
        }
        return estimatingSessionState.copy(j2, str2, z3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSessionOpen() {
        return this.isSessionOpen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsDirty() {
        return this.isDirty;
    }

    public final EstimatingSessionState copy(long workfileId, String sessionId, boolean isSessionOpen, boolean isDirty) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new EstimatingSessionState(workfileId, sessionId, isSessionOpen, isDirty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimatingSessionState)) {
            return false;
        }
        EstimatingSessionState estimatingSessionState = (EstimatingSessionState) other;
        return this.workfileId == estimatingSessionState.workfileId && Intrinsics.areEqual(this.sessionId, estimatingSessionState.sessionId) && this.isSessionOpen == estimatingSessionState.isSessionOpen && this.isDirty == estimatingSessionState.isDirty;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.workfileId) * 31) + this.sessionId.hashCode()) * 31) + Boolean.hashCode(this.isSessionOpen)) * 31) + Boolean.hashCode(this.isDirty);
    }

    public String toString() {
        return "EstimatingSessionState(workfileId=" + this.workfileId + ", sessionId=" + this.sessionId + ", isSessionOpen=" + this.isSessionOpen + ", isDirty=" + this.isDirty + ")";
    }

    public EstimatingSessionState(long j, String sessionId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.workfileId = j;
        this.sessionId = sessionId;
        this.isSessionOpen = z;
        this.isDirty = z2;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean isSessionOpen() {
        return this.isSessionOpen;
    }

    public final boolean isDirty() {
        return this.isDirty;
    }
}
