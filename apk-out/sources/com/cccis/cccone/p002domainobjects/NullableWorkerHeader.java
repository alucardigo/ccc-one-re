package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkerHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/NullableWorkerHeader;", "Lcom/cccis/cccone/domainobjects/IWorkerHeader;", "workerID", "", "displayName", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getWorkerID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisplayName", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/cccis/cccone/domainobjects/NullableWorkerHeader;", "equals", "", "other", "", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NullableWorkerHeader implements IWorkerHeader {
    private final String displayName;
    private final Integer workerID;

    public static /* synthetic */ NullableWorkerHeader copy$default(NullableWorkerHeader nullableWorkerHeader, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = nullableWorkerHeader.workerID;
        }
        if ((i & 2) != 0) {
            str = nullableWorkerHeader.displayName;
        }
        return nullableWorkerHeader.copy(num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getWorkerID() {
        return this.workerID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    public final NullableWorkerHeader copy(Integer workerID, String displayName) {
        return new NullableWorkerHeader(workerID, displayName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NullableWorkerHeader)) {
            return false;
        }
        NullableWorkerHeader nullableWorkerHeader = (NullableWorkerHeader) other;
        return Intrinsics.areEqual(this.workerID, nullableWorkerHeader.workerID) && Intrinsics.areEqual(this.displayName, nullableWorkerHeader.displayName);
    }

    public int hashCode() {
        Integer num = this.workerID;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.displayName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "NullableWorkerHeader(workerID=" + this.workerID + ", displayName=" + this.displayName + ")";
    }

    public NullableWorkerHeader(Integer num, String str) {
        this.workerID = num;
        this.displayName = str;
    }

    @Override // com.cccis.cccone.p002domainobjects.IWorkerHeader
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.cccis.cccone.p002domainobjects.IWorkerHeader
    public Integer getWorkerID() {
        return this.workerID;
    }
}
