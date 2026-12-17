package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HREmployeePayroll.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u001a\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/HREmployeePayroll;", "Lcom/cccis/cccone/domainobjects/payroll/EmployeePayrollBase;", "payPeriodId", "", "paysheetId", "payPeriodStatus", "", "payrollStatus", "payrollStart", "payrollEnd", "payDay", "netPay", "", "grossPay", "taxWithheld", "deductions", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDD)V", "getPayrollStatus", "()Ljava/lang/String;", "setPayrollStatus", "(Ljava/lang/String;)V", "getPayrollStart", "setPayrollStart", "getPayrollEnd", "setPayrollEnd", "getPayDay", "setPayDay", "getNetPay", "()D", "setNetPay", "(D)V", "getGrossPay", "setGrossPay", "getTaxWithheld", "setTaxWithheld", "getDeductions", "setDeductions", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HREmployeePayroll extends EmployeePayrollBase {
    private double deductions;
    private double grossPay;
    private double netPay;
    private String payDay;
    private String payrollEnd;
    private String payrollStart;
    private String payrollStatus;
    private double taxWithheld;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HREmployeePayroll(int i, int i2, String str, String str2, String payrollStart, String payrollEnd, String payDay, double d, double d2, double d3, double d4) {
        super(i, i2, str);
        Intrinsics.checkNotNullParameter(payrollStart, "payrollStart");
        Intrinsics.checkNotNullParameter(payrollEnd, "payrollEnd");
        Intrinsics.checkNotNullParameter(payDay, "payDay");
        this.payrollStatus = str2;
        this.payrollStart = payrollStart;
        this.payrollEnd = payrollEnd;
        this.payDay = payDay;
        this.netPay = d;
        this.grossPay = d2;
        this.taxWithheld = d3;
        this.deductions = d4;
    }

    public /* synthetic */ HREmployeePayroll(int i, int i2, String str, String str2, String str3, String str4, String str5, double d, double d2, double d3, double d4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, str3, str4, str5, d, d2, d3, d4);
    }

    public final String getPayrollStatus() {
        return this.payrollStatus;
    }

    public final void setPayrollStatus(String str) {
        this.payrollStatus = str;
    }

    public final String getPayrollStart() {
        return this.payrollStart;
    }

    public final void setPayrollStart(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payrollStart = str;
    }

    public final String getPayrollEnd() {
        return this.payrollEnd;
    }

    public final void setPayrollEnd(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payrollEnd = str;
    }

    public final String getPayDay() {
        return this.payDay;
    }

    public final void setPayDay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payDay = str;
    }

    public final double getNetPay() {
        return this.netPay;
    }

    public final void setNetPay(double d) {
        this.netPay = d;
    }

    public final double getGrossPay() {
        return this.grossPay;
    }

    public final void setGrossPay(double d) {
        this.grossPay = d;
    }

    public final double getTaxWithheld() {
        return this.taxWithheld;
    }

    public final void setTaxWithheld(double d) {
        this.taxWithheld = d;
    }

    public final double getDeductions() {
        return this.deductions;
    }

    public final void setDeductions(double d) {
        this.deductions = d;
    }
}
