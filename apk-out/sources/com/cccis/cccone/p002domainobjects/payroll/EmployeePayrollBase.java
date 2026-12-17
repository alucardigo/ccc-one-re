package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;

/* JADX INFO: compiled from: EmployeePayrollBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/EmployeePayrollBase;", "", "payPeriodId", "", "paysheetId", "payPeriodStatus", "", "<init>", "(IILjava/lang/String;)V", "getPayPeriodId", "()I", "setPayPeriodId", "(I)V", "getPaysheetId", "setPaysheetId", "getPayPeriodStatus", "()Ljava/lang/String;", "setPayPeriodStatus", "(Ljava/lang/String;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EmployeePayrollBase {
    private int payPeriodId;
    private String payPeriodStatus;
    private int paysheetId;

    public EmployeePayrollBase(int i, int i2, String str) {
        this.payPeriodId = i;
        this.paysheetId = i2;
        this.payPeriodStatus = str;
    }

    public final int getPayPeriodId() {
        return this.payPeriodId;
    }

    public final void setPayPeriodId(int i) {
        this.payPeriodId = i;
    }

    public final int getPaysheetId() {
        return this.paysheetId;
    }

    public final void setPaysheetId(int i) {
        this.paysheetId = i;
    }

    public final String getPayPeriodStatus() {
        return this.payPeriodStatus;
    }

    public final void setPayPeriodStatus(String str) {
        this.payPeriodStatus = str;
    }
}
