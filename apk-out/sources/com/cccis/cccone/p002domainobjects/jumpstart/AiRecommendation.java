package com.cccis.cccone.p002domainobjects.jumpstart;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AiRecommendation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0002\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendation;", "", "isRecommended", "", "probability", "", "threshold", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getProbability", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getThreshold", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AiRecommendation {
    private final Boolean isRecommended;
    private final Double probability;
    private final Double threshold;

    public AiRecommendation() {
        this(null, null, null, 7, null);
    }

    public AiRecommendation(Boolean bool, Double d, Double d2) {
        this.isRecommended = bool;
        this.probability = d;
        this.threshold = d2;
    }

    public /* synthetic */ AiRecommendation(Boolean bool, Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : d, (i & 4) != 0 ? null : d2);
    }

    /* JADX INFO: renamed from: isRecommended, reason: from getter */
    public final Boolean getIsRecommended() {
        return this.isRecommended;
    }

    public final Double getProbability() {
        return this.probability;
    }

    public final Double getThreshold() {
        return this.threshold;
    }
}
