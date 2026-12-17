package com.cccis.cccone.p002domainobjects.payroll;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayHistoryByROResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;", "", "payPeriodStartDate", "Ljava/util/Date;", "payPeriodEndDate", "payAmount", "", "payHours", "<init>", "(Ljava/util/Date;Ljava/util/Date;DD)V", "getPayPeriodStartDate", "()Ljava/util/Date;", "setPayPeriodStartDate", "(Ljava/util/Date;)V", "getPayPeriodEndDate", "setPayPeriodEndDate", "getPayAmount", "()D", "setPayAmount", "(D)V", "getPayHours", "setPayHours", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayHistoryByROResult {
    private double payAmount;
    private double payHours;
    private Date payPeriodEndDate;
    private Date payPeriodStartDate;

    public static /* synthetic */ PayHistoryByROResult copy$default(PayHistoryByROResult payHistoryByROResult, Date date, Date date2, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            date = payHistoryByROResult.payPeriodStartDate;
        }
        if ((i & 2) != 0) {
            date2 = payHistoryByROResult.payPeriodEndDate;
        }
        if ((i & 4) != 0) {
            d = payHistoryByROResult.payAmount;
        }
        if ((i & 8) != 0) {
            d2 = payHistoryByROResult.payHours;
        }
        double d3 = d2;
        return payHistoryByROResult.copy(date, date2, d, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getPayPeriodStartDate() {
        return this.payPeriodStartDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getPayPeriodEndDate() {
        return this.payPeriodEndDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPayAmount() {
        return this.payAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getPayHours() {
        return this.payHours;
    }

    public final PayHistoryByROResult copy(Date payPeriodStartDate, Date payPeriodEndDate, double payAmount, double payHours) {
        Intrinsics.checkNotNullParameter(payPeriodStartDate, "payPeriodStartDate");
        Intrinsics.checkNotNullParameter(payPeriodEndDate, "payPeriodEndDate");
        return new PayHistoryByROResult(payPeriodStartDate, payPeriodEndDate, payAmount, payHours);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayHistoryByROResult)) {
            return false;
        }
        PayHistoryByROResult payHistoryByROResult = (PayHistoryByROResult) other;
        return Intrinsics.areEqual(this.payPeriodStartDate, payHistoryByROResult.payPeriodStartDate) && Intrinsics.areEqual(this.payPeriodEndDate, payHistoryByROResult.payPeriodEndDate) && Double.compare(this.payAmount, payHistoryByROResult.payAmount) == 0 && Double.compare(this.payHours, payHistoryByROResult.payHours) == 0;
    }

    public int hashCode() {
        return (((((this.payPeriodStartDate.hashCode() * 31) + this.payPeriodEndDate.hashCode()) * 31) + Double.hashCode(this.payAmount)) * 31) + Double.hashCode(this.payHours);
    }

    public String toString() {
        return "PayHistoryByROResult(payPeriodStartDate=" + this.payPeriodStartDate + ", payPeriodEndDate=" + this.payPeriodEndDate + ", payAmount=" + this.payAmount + ", payHours=" + this.payHours + ")";
    }

    public PayHistoryByROResult(Date payPeriodStartDate, Date payPeriodEndDate, double d, double d2) {
        Intrinsics.checkNotNullParameter(payPeriodStartDate, "payPeriodStartDate");
        Intrinsics.checkNotNullParameter(payPeriodEndDate, "payPeriodEndDate");
        this.payPeriodStartDate = payPeriodStartDate;
        this.payPeriodEndDate = payPeriodEndDate;
        this.payAmount = d;
        this.payHours = d2;
    }

    public final Date getPayPeriodStartDate() {
        return this.payPeriodStartDate;
    }

    public final void setPayPeriodStartDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.payPeriodStartDate = date;
    }

    public final Date getPayPeriodEndDate() {
        return this.payPeriodEndDate;
    }

    public final void setPayPeriodEndDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.payPeriodEndDate = date;
    }

    public final double getPayAmount() {
        return this.payAmount;
    }

    public final void setPayAmount(double d) {
        this.payAmount = d;
    }

    public final double getPayHours() {
        return this.payHours;
    }

    public final void setPayHours(double d) {
        this.payHours = d;
    }
}
