package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: Estimate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\tR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateTotals;", "", "<init>", "()V", "totalPartAmt", "", "getTotalPartAmt", "()Ljava/lang/Double;", "setTotalPartAmt", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "totalMaterialAmt", "getTotalMaterialAmt", "setTotalMaterialAmt", "insurancePayAmount", "getInsurancePayAmount", "setInsurancePayAmount", "totalOtherAmt", "getTotalOtherAmt", "setTotalOtherAmt", "totalLaborAmt", "getTotalLaborAmt", "setTotalLaborAmt", "customerPayAmount", "getCustomerPayAmount", "setCustomerPayAmount", "grandTotal", "getGrandTotal", "setGrandTotal", "estimateVersion", "", "getEstimateVersion", "()Ljava/lang/String;", "setEstimateVersion", "(Ljava/lang/String;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateTotals {
    private Double customerPayAmount;
    private String estimateVersion;
    private Double grandTotal;
    private Double insurancePayAmount;
    private Double totalLaborAmt;
    private Double totalMaterialAmt;
    private Double totalOtherAmt;
    private Double totalPartAmt;

    public final Double getTotalPartAmt() {
        return this.totalPartAmt;
    }

    public final void setTotalPartAmt(Double d) {
        this.totalPartAmt = d;
    }

    public final Double getTotalMaterialAmt() {
        return this.totalMaterialAmt;
    }

    public final void setTotalMaterialAmt(Double d) {
        this.totalMaterialAmt = d;
    }

    public final Double getInsurancePayAmount() {
        return this.insurancePayAmount;
    }

    public final void setInsurancePayAmount(Double d) {
        this.insurancePayAmount = d;
    }

    public final Double getTotalOtherAmt() {
        return this.totalOtherAmt;
    }

    public final void setTotalOtherAmt(Double d) {
        this.totalOtherAmt = d;
    }

    public final Double getTotalLaborAmt() {
        return this.totalLaborAmt;
    }

    public final void setTotalLaborAmt(Double d) {
        this.totalLaborAmt = d;
    }

    public final Double getCustomerPayAmount() {
        return this.customerPayAmount;
    }

    public final void setCustomerPayAmount(Double d) {
        this.customerPayAmount = d;
    }

    public final Double getGrandTotal() {
        return this.grandTotal;
    }

    public final void setGrandTotal(Double d) {
        this.grandTotal = d;
    }

    public final String getEstimateVersion() {
        return this.estimateVersion;
    }

    public final void setEstimateVersion(String str) {
        this.estimateVersion = str;
    }
}
