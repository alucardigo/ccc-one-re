package com.cccis.cccone.p002domainobjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Estimate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010!\u001a\u00020\"R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006#"}, d2 = {"Lcom/cccis/cccone/domainobjects/Estimate;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "totals", "Lcom/cccis/cccone/domainobjects/EstimateTotals;", "getTotals", "()Lcom/cccis/cccone/domainobjects/EstimateTotals;", "setTotals", "(Lcom/cccis/cccone/domainobjects/EstimateTotals;)V", "estimateLineItems", "", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "getEstimateLineItems", "()Ljava/util/List;", "setEstimateLineItems", "(Ljava/util/List;)V", "estimatingPlatform", "", "getEstimatingPlatform", "()Ljava/lang/String;", "setEstimatingPlatform", "(Ljava/lang/String;)V", "latestSupplementNumber", "getLatestSupplementNumber", "setLatestSupplementNumber", "isTotalLoss", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Estimate {
    private List<EstimateLineItem> estimateLineItems;
    private String estimatingPlatform;
    private Long id;
    private String latestSupplementNumber;
    private EstimateTotals totals;

    public final Long getId() {
        return this.id;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final EstimateTotals getTotals() {
        return this.totals;
    }

    public final void setTotals(EstimateTotals estimateTotals) {
        this.totals = estimateTotals;
    }

    public final List<EstimateLineItem> getEstimateLineItems() {
        return this.estimateLineItems;
    }

    public final void setEstimateLineItems(List<EstimateLineItem> list) {
        this.estimateLineItems = list;
    }

    public final String getEstimatingPlatform() {
        return this.estimatingPlatform;
    }

    public final void setEstimatingPlatform(String str) {
        this.estimatingPlatform = str;
    }

    public final String getLatestSupplementNumber() {
        return this.latestSupplementNumber;
    }

    public final void setLatestSupplementNumber(String str) {
        this.latestSupplementNumber = str;
    }

    public final boolean isTotalLoss() {
        return Intrinsics.areEqual(this.latestSupplementNumber, EstimateKt.TOTAL_LOSS_SUPPLEMENT_CODE);
    }
}
