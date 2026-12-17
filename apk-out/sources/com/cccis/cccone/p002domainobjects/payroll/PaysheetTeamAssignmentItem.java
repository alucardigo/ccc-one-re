package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTeamAssignmentItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006#"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetTeamAssignmentItem;", "", "id", "", "laborAccountName", "", "hours", "", "amount", "<init>", "(ILjava/lang/String;DD)V", "getId", "()I", "setId", "(I)V", "getLaborAccountName", "()Ljava/lang/String;", "setLaborAccountName", "(Ljava/lang/String;)V", "getHours", "()D", "setHours", "(D)V", "getAmount", "setAmount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetTeamAssignmentItem {
    private double amount;
    private double hours;
    private int id;
    private String laborAccountName;

    public static /* synthetic */ PaysheetTeamAssignmentItem copy$default(PaysheetTeamAssignmentItem paysheetTeamAssignmentItem, int i, String str, double d, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paysheetTeamAssignmentItem.id;
        }
        if ((i2 & 2) != 0) {
            str = paysheetTeamAssignmentItem.laborAccountName;
        }
        if ((i2 & 4) != 0) {
            d = paysheetTeamAssignmentItem.hours;
        }
        if ((i2 & 8) != 0) {
            d2 = paysheetTeamAssignmentItem.amount;
        }
        double d3 = d2;
        return paysheetTeamAssignmentItem.copy(i, str, d, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    public final PaysheetTeamAssignmentItem copy(int id, String laborAccountName, double hours, double amount) {
        Intrinsics.checkNotNullParameter(laborAccountName, "laborAccountName");
        return new PaysheetTeamAssignmentItem(id, laborAccountName, hours, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetTeamAssignmentItem)) {
            return false;
        }
        PaysheetTeamAssignmentItem paysheetTeamAssignmentItem = (PaysheetTeamAssignmentItem) other;
        return this.id == paysheetTeamAssignmentItem.id && Intrinsics.areEqual(this.laborAccountName, paysheetTeamAssignmentItem.laborAccountName) && Double.compare(this.hours, paysheetTeamAssignmentItem.hours) == 0 && Double.compare(this.amount, paysheetTeamAssignmentItem.amount) == 0;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.laborAccountName.hashCode()) * 31) + Double.hashCode(this.hours)) * 31) + Double.hashCode(this.amount);
    }

    public String toString() {
        return "PaysheetTeamAssignmentItem(id=" + this.id + ", laborAccountName=" + this.laborAccountName + ", hours=" + this.hours + ", amount=" + this.amount + ")";
    }

    public PaysheetTeamAssignmentItem(int i, String laborAccountName, double d, double d2) {
        Intrinsics.checkNotNullParameter(laborAccountName, "laborAccountName");
        this.id = i;
        this.laborAccountName = laborAccountName;
        this.hours = d;
        this.amount = d2;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    public final void setLaborAccountName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.laborAccountName = str;
    }

    public final double getHours() {
        return this.hours;
    }

    public final void setHours(double d) {
        this.hours = d;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final void setAmount(double d) {
        this.amount = d;
    }
}
