package com.cccis.cccone.p002domainobjects.payroll;

import androidx.core.app.NotificationCompat;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayStatement.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PayStatement;", "Ljava/io/Serializable;", "contractorPaymentId", "", NotificationCompat.CATEGORY_STATUS, "paymentMethod", "amount", "", "reimbursementAmount", "netPay", "payDay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDLjava/lang/String;)V", "getContractorPaymentId", "()Ljava/lang/String;", "getStatus", "getPaymentMethod", "getAmount", "()D", "getReimbursementAmount", "getNetPay", "getPayDay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayStatement implements Serializable {
    private final double amount;
    private final String contractorPaymentId;
    private final double netPay;
    private final String payDay;
    private final String paymentMethod;
    private final double reimbursementAmount;
    private final String status;

    public static /* synthetic */ PayStatement copy$default(PayStatement payStatement, String str, String str2, String str3, double d, double d2, double d3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payStatement.contractorPaymentId;
        }
        if ((i & 2) != 0) {
            str2 = payStatement.status;
        }
        if ((i & 4) != 0) {
            str3 = payStatement.paymentMethod;
        }
        if ((i & 8) != 0) {
            d = payStatement.amount;
        }
        if ((i & 16) != 0) {
            d2 = payStatement.reimbursementAmount;
        }
        if ((i & 32) != 0) {
            d3 = payStatement.netPay;
        }
        if ((i & 64) != 0) {
            str4 = payStatement.payDay;
        }
        String str5 = str4;
        double d4 = d3;
        double d5 = d2;
        String str6 = str3;
        return payStatement.copy(str, str2, str6, d, d5, d4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContractorPaymentId() {
        return this.contractorPaymentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getReimbursementAmount() {
        return this.reimbursementAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getNetPay() {
        return this.netPay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPayDay() {
        return this.payDay;
    }

    public final PayStatement copy(String contractorPaymentId, String status, String paymentMethod, double amount, double reimbursementAmount, double netPay, String payDay) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        return new PayStatement(contractorPaymentId, status, paymentMethod, amount, reimbursementAmount, netPay, payDay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayStatement)) {
            return false;
        }
        PayStatement payStatement = (PayStatement) other;
        return Intrinsics.areEqual(this.contractorPaymentId, payStatement.contractorPaymentId) && Intrinsics.areEqual(this.status, payStatement.status) && Intrinsics.areEqual(this.paymentMethod, payStatement.paymentMethod) && Double.compare(this.amount, payStatement.amount) == 0 && Double.compare(this.reimbursementAmount, payStatement.reimbursementAmount) == 0 && Double.compare(this.netPay, payStatement.netPay) == 0 && Intrinsics.areEqual(this.payDay, payStatement.payDay);
    }

    public int hashCode() {
        String str = this.contractorPaymentId;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.status.hashCode()) * 31) + this.paymentMethod.hashCode()) * 31) + Double.hashCode(this.amount)) * 31) + Double.hashCode(this.reimbursementAmount)) * 31) + Double.hashCode(this.netPay)) * 31;
        String str2 = this.payDay;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PayStatement(contractorPaymentId=" + this.contractorPaymentId + ", status=" + this.status + ", paymentMethod=" + this.paymentMethod + ", amount=" + this.amount + ", reimbursementAmount=" + this.reimbursementAmount + ", netPay=" + this.netPay + ", payDay=" + this.payDay + ")";
    }

    public PayStatement(String str, String status, String paymentMethod, double d, double d2, double d3, String str2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        this.contractorPaymentId = str;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.amount = d;
        this.reimbursementAmount = d2;
        this.netPay = d3;
        this.payDay = str2;
    }

    public final String getContractorPaymentId() {
        return this.contractorPaymentId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final double getReimbursementAmount() {
        return this.reimbursementAmount;
    }

    public final double getNetPay() {
        return this.netPay;
    }

    public final String getPayDay() {
        return this.payDay;
    }
}
