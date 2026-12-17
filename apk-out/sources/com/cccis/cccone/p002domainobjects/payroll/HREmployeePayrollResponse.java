package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HREmployeePayrollResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayrollResponse;", "", "upcoming", "Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "recent", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;)V", "getUpcoming", "()Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "setUpcoming", "(Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;)V", "getRecent", "setRecent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HREmployeePayrollResponse {
    private HREmployeePayroll recent;
    private HREmployeePayroll upcoming;

    public static /* synthetic */ HREmployeePayrollResponse copy$default(HREmployeePayrollResponse hREmployeePayrollResponse, HREmployeePayroll hREmployeePayroll, HREmployeePayroll hREmployeePayroll2, int i, Object obj) {
        if ((i & 1) != 0) {
            hREmployeePayroll = hREmployeePayrollResponse.upcoming;
        }
        if ((i & 2) != 0) {
            hREmployeePayroll2 = hREmployeePayrollResponse.recent;
        }
        return hREmployeePayrollResponse.copy(hREmployeePayroll, hREmployeePayroll2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HREmployeePayroll getUpcoming() {
        return this.upcoming;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HREmployeePayroll getRecent() {
        return this.recent;
    }

    public final HREmployeePayrollResponse copy(HREmployeePayroll upcoming, HREmployeePayroll recent) {
        return new HREmployeePayrollResponse(upcoming, recent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HREmployeePayrollResponse)) {
            return false;
        }
        HREmployeePayrollResponse hREmployeePayrollResponse = (HREmployeePayrollResponse) other;
        return Intrinsics.areEqual(this.upcoming, hREmployeePayrollResponse.upcoming) && Intrinsics.areEqual(this.recent, hREmployeePayrollResponse.recent);
    }

    public int hashCode() {
        HREmployeePayroll hREmployeePayroll = this.upcoming;
        int iHashCode = (hREmployeePayroll == null ? 0 : hREmployeePayroll.hashCode()) * 31;
        HREmployeePayroll hREmployeePayroll2 = this.recent;
        return iHashCode + (hREmployeePayroll2 != null ? hREmployeePayroll2.hashCode() : 0);
    }

    public String toString() {
        return "HREmployeePayrollResponse(upcoming=" + this.upcoming + ", recent=" + this.recent + ")";
    }

    public HREmployeePayrollResponse(HREmployeePayroll hREmployeePayroll, HREmployeePayroll hREmployeePayroll2) {
        this.upcoming = hREmployeePayroll;
        this.recent = hREmployeePayroll2;
    }

    public final HREmployeePayroll getRecent() {
        return this.recent;
    }

    public final HREmployeePayroll getUpcoming() {
        return this.upcoming;
    }

    public final void setRecent(HREmployeePayroll hREmployeePayroll) {
        this.recent = hREmployeePayroll;
    }

    public final void setUpcoming(HREmployeePayroll hREmployeePayroll) {
        this.upcoming = hREmployeePayroll;
    }
}
