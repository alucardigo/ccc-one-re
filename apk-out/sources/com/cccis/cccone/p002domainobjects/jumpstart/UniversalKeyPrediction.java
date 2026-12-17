package com.cccis.cccone.p002domainobjects.jumpstart;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartBeginResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJR\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\u000e¨\u0006$"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "", "laborHours", "", "universalKey", "", "locationId", "", "damageProbability", "operation", "operationProbability", "<init>", "(Ljava/lang/Double;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)V", "getLaborHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUniversalKey", "()I", "getLocationId", "()Ljava/lang/String;", "getDamageProbability", "getOperation", "getOperationProbability", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Double;ILjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UniversalKeyPrediction {
    private final Double damageProbability;
    private final Double laborHours;
    private final String locationId;
    private final String operation;
    private final Double operationProbability;
    private final int universalKey;

    public static /* synthetic */ UniversalKeyPrediction copy$default(UniversalKeyPrediction universalKeyPrediction, Double d, int i, String str, Double d2, String str2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = universalKeyPrediction.laborHours;
        }
        if ((i2 & 2) != 0) {
            i = universalKeyPrediction.universalKey;
        }
        if ((i2 & 4) != 0) {
            str = universalKeyPrediction.locationId;
        }
        if ((i2 & 8) != 0) {
            d2 = universalKeyPrediction.damageProbability;
        }
        if ((i2 & 16) != 0) {
            str2 = universalKeyPrediction.operation;
        }
        if ((i2 & 32) != 0) {
            d3 = universalKeyPrediction.operationProbability;
        }
        String str3 = str2;
        Double d4 = d3;
        return universalKeyPrediction.copy(d, i, str, d2, str3, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getLaborHours() {
        return this.laborHours;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUniversalKey() {
        return this.universalKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getDamageProbability() {
        return this.damageProbability;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getOperationProbability() {
        return this.operationProbability;
    }

    public final UniversalKeyPrediction copy(Double laborHours, int universalKey, String locationId, Double damageProbability, String operation, Double operationProbability) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new UniversalKeyPrediction(laborHours, universalKey, locationId, damageProbability, operation, operationProbability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalKeyPrediction)) {
            return false;
        }
        UniversalKeyPrediction universalKeyPrediction = (UniversalKeyPrediction) other;
        return Intrinsics.areEqual((Object) this.laborHours, (Object) universalKeyPrediction.laborHours) && this.universalKey == universalKeyPrediction.universalKey && Intrinsics.areEqual(this.locationId, universalKeyPrediction.locationId) && Intrinsics.areEqual((Object) this.damageProbability, (Object) universalKeyPrediction.damageProbability) && Intrinsics.areEqual(this.operation, universalKeyPrediction.operation) && Intrinsics.areEqual((Object) this.operationProbability, (Object) universalKeyPrediction.operationProbability);
    }

    public int hashCode() {
        Double d = this.laborHours;
        int iHashCode = (((d == null ? 0 : d.hashCode()) * 31) + Integer.hashCode(this.universalKey)) * 31;
        String str = this.locationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.damageProbability;
        int iHashCode3 = (((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31) + this.operation.hashCode()) * 31;
        Double d3 = this.operationProbability;
        return iHashCode3 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "UniversalKeyPrediction(laborHours=" + this.laborHours + ", universalKey=" + this.universalKey + ", locationId=" + this.locationId + ", damageProbability=" + this.damageProbability + ", operation=" + this.operation + ", operationProbability=" + this.operationProbability + ")";
    }

    public UniversalKeyPrediction(Double d, int i, String str, Double d2, String operation, Double d3) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.laborHours = d;
        this.universalKey = i;
        this.locationId = str;
        this.damageProbability = d2;
        this.operation = operation;
        this.operationProbability = d3;
    }

    public final Double getLaborHours() {
        return this.laborHours;
    }

    public final int getUniversalKey() {
        return this.universalKey;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final Double getDamageProbability() {
        return this.damageProbability;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final Double getOperationProbability() {
        return this.operationProbability;
    }
}
