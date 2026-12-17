package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreEmployeePayroll.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001e\u0010\f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR\u001e\u0010\r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/CoreEmployeePayroll;", "Lcom/cccis/cccone/domainobjects/payroll/EmployeePayrollBase;", "payPeriodId", "", "paysheetId", "payPeriodStatus", "", "payPeriodStart", "payPeriodEnd", "regularPay", "", "teamPay", "otherPay", "paysheetTotal", "isApproved", "", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Z)V", "getPayPeriodStart", "()Ljava/lang/String;", "setPayPeriodStart", "(Ljava/lang/String;)V", "getPayPeriodEnd", "setPayPeriodEnd", "getRegularPay", "()Ljava/lang/Double;", "setRegularPay", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTeamPay", "setTeamPay", "getOtherPay", "setOtherPay", "getPaysheetTotal", "setPaysheetTotal", "()Z", "setApproved", "(Z)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CoreEmployeePayroll extends EmployeePayrollBase {
    private boolean isApproved;
    private Double otherPay;
    private String payPeriodEnd;
    private String payPeriodStart;
    private Double paysheetTotal;
    private Double regularPay;
    private Double teamPay;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreEmployeePayroll(int i, int i2, String str, String payPeriodStart, String payPeriodEnd, Double d, Double d2, Double d3, Double d4, boolean z) {
        super(i, i2, str);
        Intrinsics.checkNotNullParameter(payPeriodStart, "payPeriodStart");
        Intrinsics.checkNotNullParameter(payPeriodEnd, "payPeriodEnd");
        this.payPeriodStart = payPeriodStart;
        this.payPeriodEnd = payPeriodEnd;
        this.regularPay = d;
        this.teamPay = d2;
        this.otherPay = d3;
        this.paysheetTotal = d4;
        this.isApproved = z;
    }

    public /* synthetic */ CoreEmployeePayroll(int i, int i2, String str, String str2, String str3, Double d, Double d2, Double d3, Double d4, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : str, str2, str3, d, d2, d3, d4, z);
    }

    public final String getPayPeriodStart() {
        return this.payPeriodStart;
    }

    public final void setPayPeriodStart(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payPeriodStart = str;
    }

    public final String getPayPeriodEnd() {
        return this.payPeriodEnd;
    }

    public final void setPayPeriodEnd(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payPeriodEnd = str;
    }

    public final Double getRegularPay() {
        return this.regularPay;
    }

    public final void setRegularPay(Double d) {
        this.regularPay = d;
    }

    public final Double getTeamPay() {
        return this.teamPay;
    }

    public final void setTeamPay(Double d) {
        this.teamPay = d;
    }

    public final Double getOtherPay() {
        return this.otherPay;
    }

    public final void setOtherPay(Double d) {
        this.otherPay = d;
    }

    public final Double getPaysheetTotal() {
        return this.paysheetTotal;
    }

    public final void setPaysheetTotal(Double d) {
        this.paysheetTotal = d;
    }

    /* JADX INFO: renamed from: isApproved, reason: from getter */
    public final boolean getIsApproved() {
        return this.isApproved;
    }

    public final void setApproved(boolean z) {
        this.isApproved = z;
    }
}
