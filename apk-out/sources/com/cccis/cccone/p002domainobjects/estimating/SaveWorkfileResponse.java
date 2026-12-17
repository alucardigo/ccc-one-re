package com.cccis.cccone.p002domainobjects.estimating;

import kotlin.Metadata;

/* JADX INFO: compiled from: SessionRequestAndResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/SaveWorkfileResponse;", "", "workfileId", "", "<init>", "(J)V", "getWorkfileId", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SaveWorkfileResponse {
    private final long workfileId;

    public static /* synthetic */ SaveWorkfileResponse copy$default(SaveWorkfileResponse saveWorkfileResponse, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = saveWorkfileResponse.workfileId;
        }
        return saveWorkfileResponse.copy(j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final SaveWorkfileResponse copy(long workfileId) {
        return new SaveWorkfileResponse(workfileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SaveWorkfileResponse) && this.workfileId == ((SaveWorkfileResponse) other).workfileId;
    }

    public int hashCode() {
        return Long.hashCode(this.workfileId);
    }

    public String toString() {
        return "SaveWorkfileResponse(workfileId=" + this.workfileId + ")";
    }

    public SaveWorkfileResponse(long j) {
        this.workfileId = j;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }
}
