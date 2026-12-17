package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetOtherPay.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003JB\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013¨\u0006+"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetOtherPay;", "", "id", "", "description", "", "hours", "", "amount", "otherPayType", "<init>", "(ILjava/lang/String;Ljava/lang/Double;DLjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getHours", "()Ljava/lang/Double;", "setHours", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getAmount", "()D", "setAmount", "(D)V", "getOtherPayType", "setOtherPayType", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/Double;DLjava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/PaysheetOtherPay;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetOtherPay {
    private double amount;
    private String description;
    private Double hours;
    private int id;
    private String otherPayType;

    public static /* synthetic */ PaysheetOtherPay copy$default(PaysheetOtherPay paysheetOtherPay, int i, String str, Double d, double d2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paysheetOtherPay.id;
        }
        if ((i2 & 2) != 0) {
            str = paysheetOtherPay.description;
        }
        if ((i2 & 4) != 0) {
            d = paysheetOtherPay.hours;
        }
        if ((i2 & 8) != 0) {
            d2 = paysheetOtherPay.amount;
        }
        if ((i2 & 16) != 0) {
            str2 = paysheetOtherPay.otherPayType;
        }
        String str3 = str2;
        Double d3 = d;
        return paysheetOtherPay.copy(i, str, d3, d2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOtherPayType() {
        return this.otherPayType;
    }

    public final PaysheetOtherPay copy(int id, String description, Double hours, double amount, String otherPayType) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(otherPayType, "otherPayType");
        return new PaysheetOtherPay(id, description, hours, amount, otherPayType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetOtherPay)) {
            return false;
        }
        PaysheetOtherPay paysheetOtherPay = (PaysheetOtherPay) other;
        return this.id == paysheetOtherPay.id && Intrinsics.areEqual(this.description, paysheetOtherPay.description) && Intrinsics.areEqual((Object) this.hours, (Object) paysheetOtherPay.hours) && Double.compare(this.amount, paysheetOtherPay.amount) == 0 && Intrinsics.areEqual(this.otherPayType, paysheetOtherPay.otherPayType);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + this.description.hashCode()) * 31;
        Double d = this.hours;
        return ((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + Double.hashCode(this.amount)) * 31) + this.otherPayType.hashCode();
    }

    public String toString() {
        return "PaysheetOtherPay(id=" + this.id + ", description=" + this.description + ", hours=" + this.hours + ", amount=" + this.amount + ", otherPayType=" + this.otherPayType + ")";
    }

    public PaysheetOtherPay(int i, String description, Double d, double d2, String otherPayType) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(otherPayType, "otherPayType");
        this.id = i;
        this.description = description;
        this.hours = d;
        this.amount = d2;
        this.otherPayType = otherPayType;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final Double getHours() {
        return this.hours;
    }

    public final void setHours(Double d) {
        this.hours = d;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final void setAmount(double d) {
        this.amount = d;
    }

    public final String getOtherPayType() {
        return this.otherPayType;
    }

    public final void setOtherPayType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.otherPayType = str;
    }
}
