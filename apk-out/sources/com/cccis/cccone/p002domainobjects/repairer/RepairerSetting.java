package com.cccis.cccone.p002domainobjects.repairer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairerSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\r\u001a\u00020\u0005HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/domainobjects/repairer/RepairerSetting;", "", "overallGoalPercent", "", "isTotalLossPredictionEnabled", "", "<init>", "(Ljava/lang/Double;Z)V", "getOverallGoalPercent", "()Ljava/lang/Double;", "Ljava/lang/Double;", "()Z", "component1", "component2", "copy", "(Ljava/lang/Double;Z)Lcom/cccis/cccone/domainobjects/repairer/RepairerSetting;", "equals", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RepairerSetting {
    private final boolean isTotalLossPredictionEnabled;
    private final Double overallGoalPercent;

    public static /* synthetic */ RepairerSetting copy$default(RepairerSetting repairerSetting, Double d, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            d = repairerSetting.overallGoalPercent;
        }
        if ((i & 2) != 0) {
            z = repairerSetting.isTotalLossPredictionEnabled;
        }
        return repairerSetting.copy(d, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getOverallGoalPercent() {
        return this.overallGoalPercent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsTotalLossPredictionEnabled() {
        return this.isTotalLossPredictionEnabled;
    }

    public final RepairerSetting copy(Double overallGoalPercent, boolean isTotalLossPredictionEnabled) {
        return new RepairerSetting(overallGoalPercent, isTotalLossPredictionEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairerSetting)) {
            return false;
        }
        RepairerSetting repairerSetting = (RepairerSetting) other;
        return Intrinsics.areEqual((Object) this.overallGoalPercent, (Object) repairerSetting.overallGoalPercent) && this.isTotalLossPredictionEnabled == repairerSetting.isTotalLossPredictionEnabled;
    }

    public int hashCode() {
        Double d = this.overallGoalPercent;
        return ((d == null ? 0 : d.hashCode()) * 31) + Boolean.hashCode(this.isTotalLossPredictionEnabled);
    }

    public String toString() {
        return "RepairerSetting(overallGoalPercent=" + this.overallGoalPercent + ", isTotalLossPredictionEnabled=" + this.isTotalLossPredictionEnabled + ")";
    }

    public RepairerSetting(Double d, boolean z) {
        this.overallGoalPercent = d;
        this.isTotalLossPredictionEnabled = z;
    }

    public final Double getOverallGoalPercent() {
        return this.overallGoalPercent;
    }

    public final boolean isTotalLossPredictionEnabled() {
        return this.isTotalLossPredictionEnabled;
    }
}
