package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetMyPayResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/GetMyPayResponse;", "", "upcoming", "Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", "recent", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;)V", "getUpcoming", "()Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", "setUpcoming", "(Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;)V", "getRecent", "setRecent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetMyPayResponse {
    private CoreEmployeePayroll recent;
    private CoreEmployeePayroll upcoming;

    public static /* synthetic */ GetMyPayResponse copy$default(GetMyPayResponse getMyPayResponse, CoreEmployeePayroll coreEmployeePayroll, CoreEmployeePayroll coreEmployeePayroll2, int i, Object obj) {
        if ((i & 1) != 0) {
            coreEmployeePayroll = getMyPayResponse.upcoming;
        }
        if ((i & 2) != 0) {
            coreEmployeePayroll2 = getMyPayResponse.recent;
        }
        return getMyPayResponse.copy(coreEmployeePayroll, coreEmployeePayroll2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CoreEmployeePayroll getUpcoming() {
        return this.upcoming;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CoreEmployeePayroll getRecent() {
        return this.recent;
    }

    public final GetMyPayResponse copy(CoreEmployeePayroll upcoming, CoreEmployeePayroll recent) {
        return new GetMyPayResponse(upcoming, recent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMyPayResponse)) {
            return false;
        }
        GetMyPayResponse getMyPayResponse = (GetMyPayResponse) other;
        return Intrinsics.areEqual(this.upcoming, getMyPayResponse.upcoming) && Intrinsics.areEqual(this.recent, getMyPayResponse.recent);
    }

    public int hashCode() {
        CoreEmployeePayroll coreEmployeePayroll = this.upcoming;
        int iHashCode = (coreEmployeePayroll == null ? 0 : coreEmployeePayroll.hashCode()) * 31;
        CoreEmployeePayroll coreEmployeePayroll2 = this.recent;
        return iHashCode + (coreEmployeePayroll2 != null ? coreEmployeePayroll2.hashCode() : 0);
    }

    public String toString() {
        return "GetMyPayResponse(upcoming=" + this.upcoming + ", recent=" + this.recent + ")";
    }

    public GetMyPayResponse(CoreEmployeePayroll coreEmployeePayroll, CoreEmployeePayroll coreEmployeePayroll2) {
        this.upcoming = coreEmployeePayroll;
        this.recent = coreEmployeePayroll2;
    }

    public final CoreEmployeePayroll getRecent() {
        return this.recent;
    }

    public final CoreEmployeePayroll getUpcoming() {
        return this.upcoming;
    }

    public final void setRecent(CoreEmployeePayroll coreEmployeePayroll) {
        this.recent = coreEmployeePayroll;
    }

    public final void setUpcoming(CoreEmployeePayroll coreEmployeePayroll) {
        this.upcoming = coreEmployeePayroll;
    }
}
