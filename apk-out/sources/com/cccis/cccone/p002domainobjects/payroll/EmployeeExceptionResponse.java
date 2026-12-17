package com.cccis.cccone.p002domainobjects.payroll;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmployeeExceptionResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/EmployeeExceptionResponse;", "", "repairerId", "", "employees", "", "Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "<init>", "(ILjava/util/List;)V", "getRepairerId", "()I", "setRepairerId", "(I)V", "getEmployees", "()Ljava/util/List;", "setEmployees", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmployeeExceptionResponse {
    private List<EmployeeOnboardStatus> employees;
    private int repairerId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmployeeExceptionResponse copy$default(EmployeeExceptionResponse employeeExceptionResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = employeeExceptionResponse.repairerId;
        }
        if ((i2 & 2) != 0) {
            list = employeeExceptionResponse.employees;
        }
        return employeeExceptionResponse.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairerId() {
        return this.repairerId;
    }

    public final List<EmployeeOnboardStatus> component2() {
        return this.employees;
    }

    public final EmployeeExceptionResponse copy(int repairerId, List<EmployeeOnboardStatus> employees) {
        Intrinsics.checkNotNullParameter(employees, "employees");
        return new EmployeeExceptionResponse(repairerId, employees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmployeeExceptionResponse)) {
            return false;
        }
        EmployeeExceptionResponse employeeExceptionResponse = (EmployeeExceptionResponse) other;
        return this.repairerId == employeeExceptionResponse.repairerId && Intrinsics.areEqual(this.employees, employeeExceptionResponse.employees);
    }

    public int hashCode() {
        return (Integer.hashCode(this.repairerId) * 31) + this.employees.hashCode();
    }

    public String toString() {
        return "EmployeeExceptionResponse(repairerId=" + this.repairerId + ", employees=" + this.employees + ")";
    }

    public EmployeeExceptionResponse(int i, List<EmployeeOnboardStatus> employees) {
        Intrinsics.checkNotNullParameter(employees, "employees");
        this.repairerId = i;
        this.employees = employees;
    }

    public final int getRepairerId() {
        return this.repairerId;
    }

    public final void setRepairerId(int i) {
        this.repairerId = i;
    }

    public final List<EmployeeOnboardStatus> getEmployees() {
        return this.employees;
    }

    public final void setEmployees(List<EmployeeOnboardStatus> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.employees = list;
    }
}
