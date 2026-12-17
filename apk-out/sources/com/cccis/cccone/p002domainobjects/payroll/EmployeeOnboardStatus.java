package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmployeeOnboardStatus.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J8\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006$"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "", "repairFacilityId", "", "workerId", "exceptionType", "", "exceptionData", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getRepairFacilityId", "()I", "setRepairFacilityId", "(I)V", "getWorkerId", "()Ljava/lang/Integer;", "setWorkerId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getExceptionType", "()Ljava/lang/String;", "setExceptionType", "(Ljava/lang/String;)V", "getExceptionData", "setExceptionData", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/EmployeeOnboardStatus;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmployeeOnboardStatus {
    private String exceptionData;
    private String exceptionType;
    private int repairFacilityId;
    private Integer workerId;

    public static /* synthetic */ EmployeeOnboardStatus copy$default(EmployeeOnboardStatus employeeOnboardStatus, int i, Integer num, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = employeeOnboardStatus.repairFacilityId;
        }
        if ((i2 & 2) != 0) {
            num = employeeOnboardStatus.workerId;
        }
        if ((i2 & 4) != 0) {
            str = employeeOnboardStatus.exceptionType;
        }
        if ((i2 & 8) != 0) {
            str2 = employeeOnboardStatus.exceptionData;
        }
        return employeeOnboardStatus.copy(i, num, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWorkerId() {
        return this.workerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExceptionType() {
        return this.exceptionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExceptionData() {
        return this.exceptionData;
    }

    public final EmployeeOnboardStatus copy(int repairFacilityId, Integer workerId, String exceptionType, String exceptionData) {
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionData, "exceptionData");
        return new EmployeeOnboardStatus(repairFacilityId, workerId, exceptionType, exceptionData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmployeeOnboardStatus)) {
            return false;
        }
        EmployeeOnboardStatus employeeOnboardStatus = (EmployeeOnboardStatus) other;
        return this.repairFacilityId == employeeOnboardStatus.repairFacilityId && Intrinsics.areEqual(this.workerId, employeeOnboardStatus.workerId) && Intrinsics.areEqual(this.exceptionType, employeeOnboardStatus.exceptionType) && Intrinsics.areEqual(this.exceptionData, employeeOnboardStatus.exceptionData);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.repairFacilityId) * 31;
        Integer num = this.workerId;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.exceptionType.hashCode()) * 31) + this.exceptionData.hashCode();
    }

    public String toString() {
        return "EmployeeOnboardStatus(repairFacilityId=" + this.repairFacilityId + ", workerId=" + this.workerId + ", exceptionType=" + this.exceptionType + ", exceptionData=" + this.exceptionData + ")";
    }

    public EmployeeOnboardStatus(int i, Integer num, String exceptionType, String exceptionData) {
        Intrinsics.checkNotNullParameter(exceptionType, "exceptionType");
        Intrinsics.checkNotNullParameter(exceptionData, "exceptionData");
        this.repairFacilityId = i;
        this.workerId = num;
        this.exceptionType = exceptionType;
        this.exceptionData = exceptionData;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final void setRepairFacilityId(int i) {
        this.repairFacilityId = i;
    }

    public final Integer getWorkerId() {
        return this.workerId;
    }

    public final void setWorkerId(Integer num) {
        this.workerId = num;
    }

    public final String getExceptionType() {
        return this.exceptionType;
    }

    public final void setExceptionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exceptionType = str;
    }

    public final String getExceptionData() {
        return this.exceptionData;
    }

    public final void setExceptionData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exceptionData = str;
    }
}
