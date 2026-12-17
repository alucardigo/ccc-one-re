package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: Estimate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateInfo;", "", "<init>", "()V", "estimateGrossAmount", "", "getEstimateGrossAmount", "()Ljava/lang/Double;", "setEstimateGrossAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateInfo {
    private Double estimateGrossAmount;

    public final Double getEstimateGrossAmount() {
        return this.estimateGrossAmount;
    }

    public final void setEstimateGrossAmount(Double d) {
        this.estimateGrossAmount = d;
    }
}
