package com.cccis.cccone.p002domainobjects.estimating;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionRequestAndResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003Jt\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/CreateSessionRequest;", "", "estimateUnitType", "", "userId", "", "repairFacilityId", "", "repairerId", "payloadSource", "workfileId", "estimator", "Lcom/cccis/cccone/domainobjects/estimating/Estimator;", "payload", "overrideLock", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Lcom/cccis/cccone/domainobjects/estimating/Estimator;Ljava/lang/String;Z)V", "getEstimateUnitType", "()Ljava/lang/String;", "getUserId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRepairFacilityId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRepairerId", "getPayloadSource", "getWorkfileId", "getEstimator", "()Lcom/cccis/cccone/domainobjects/estimating/Estimator;", "getPayload", "getOverrideLock", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Lcom/cccis/cccone/domainobjects/estimating/Estimator;Ljava/lang/String;Z)Lcom/cccis/cccone/domainobjects/estimating/CreateSessionRequest;", "equals", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateSessionRequest {
    private final String estimateUnitType;
    private final Estimator estimator;
    private final boolean overrideLock;
    private final String payload;
    private final String payloadSource;
    private final Integer repairFacilityId;
    private final Integer repairerId;
    private final Long userId;
    private final Long workfileId;

    public static /* synthetic */ CreateSessionRequest copy$default(CreateSessionRequest createSessionRequest, String str, Long l, Integer num, Integer num2, String str2, Long l2, Estimator estimator, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createSessionRequest.estimateUnitType;
        }
        if ((i & 2) != 0) {
            l = createSessionRequest.userId;
        }
        if ((i & 4) != 0) {
            num = createSessionRequest.repairFacilityId;
        }
        if ((i & 8) != 0) {
            num2 = createSessionRequest.repairerId;
        }
        if ((i & 16) != 0) {
            str2 = createSessionRequest.payloadSource;
        }
        if ((i & 32) != 0) {
            l2 = createSessionRequest.workfileId;
        }
        if ((i & 64) != 0) {
            estimator = createSessionRequest.estimator;
        }
        if ((i & 128) != 0) {
            str3 = createSessionRequest.payload;
        }
        if ((i & 256) != 0) {
            z = createSessionRequest.overrideLock;
        }
        String str4 = str3;
        boolean z2 = z;
        Long l3 = l2;
        Estimator estimator2 = estimator;
        String str5 = str2;
        Integer num3 = num;
        return createSessionRequest.copy(str, l, num3, num2, str5, l3, estimator2, str4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEstimateUnitType() {
        return this.estimateUnitType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRepairerId() {
        return this.repairerId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayloadSource() {
        return this.payloadSource;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Estimator getEstimator() {
        return this.estimator;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getOverrideLock() {
        return this.overrideLock;
    }

    public final CreateSessionRequest copy(String estimateUnitType, Long userId, Integer repairFacilityId, Integer repairerId, String payloadSource, Long workfileId, Estimator estimator, String payload, boolean overrideLock) {
        Intrinsics.checkNotNullParameter(estimateUnitType, "estimateUnitType");
        Intrinsics.checkNotNullParameter(payloadSource, "payloadSource");
        return new CreateSessionRequest(estimateUnitType, userId, repairFacilityId, repairerId, payloadSource, workfileId, estimator, payload, overrideLock);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateSessionRequest)) {
            return false;
        }
        CreateSessionRequest createSessionRequest = (CreateSessionRequest) other;
        return Intrinsics.areEqual(this.estimateUnitType, createSessionRequest.estimateUnitType) && Intrinsics.areEqual(this.userId, createSessionRequest.userId) && Intrinsics.areEqual(this.repairFacilityId, createSessionRequest.repairFacilityId) && Intrinsics.areEqual(this.repairerId, createSessionRequest.repairerId) && Intrinsics.areEqual(this.payloadSource, createSessionRequest.payloadSource) && Intrinsics.areEqual(this.workfileId, createSessionRequest.workfileId) && Intrinsics.areEqual(this.estimator, createSessionRequest.estimator) && Intrinsics.areEqual(this.payload, createSessionRequest.payload) && this.overrideLock == createSessionRequest.overrideLock;
    }

    public int hashCode() {
        int iHashCode = this.estimateUnitType.hashCode() * 31;
        Long l = this.userId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.repairFacilityId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.repairerId;
        int iHashCode4 = (((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.payloadSource.hashCode()) * 31;
        Long l2 = this.workfileId;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Estimator estimator = this.estimator;
        int iHashCode6 = (iHashCode5 + (estimator == null ? 0 : estimator.hashCode())) * 31;
        String str = this.payload;
        return ((iHashCode6 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.overrideLock);
    }

    public String toString() {
        return "CreateSessionRequest(estimateUnitType=" + this.estimateUnitType + ", userId=" + this.userId + ", repairFacilityId=" + this.repairFacilityId + ", repairerId=" + this.repairerId + ", payloadSource=" + this.payloadSource + ", workfileId=" + this.workfileId + ", estimator=" + this.estimator + ", payload=" + this.payload + ", overrideLock=" + this.overrideLock + ")";
    }

    public CreateSessionRequest(String estimateUnitType, Long l, Integer num, Integer num2, String payloadSource, Long l2, Estimator estimator, String str, boolean z) {
        Intrinsics.checkNotNullParameter(estimateUnitType, "estimateUnitType");
        Intrinsics.checkNotNullParameter(payloadSource, "payloadSource");
        this.estimateUnitType = estimateUnitType;
        this.userId = l;
        this.repairFacilityId = num;
        this.repairerId = num2;
        this.payloadSource = payloadSource;
        this.workfileId = l2;
        this.estimator = estimator;
        this.payload = str;
        this.overrideLock = z;
    }

    public /* synthetic */ CreateSessionRequest(String str, Long l, Integer num, Integer num2, String str2, Long l2, Estimator estimator, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l, num, num2, str2, l2, (i & 64) != 0 ? null : estimator, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? false : z);
    }

    public final String getEstimateUnitType() {
        return this.estimateUnitType;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final Integer getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final Integer getRepairerId() {
        return this.repairerId;
    }

    public final String getPayloadSource() {
        return this.payloadSource;
    }

    public final Long getWorkfileId() {
        return this.workfileId;
    }

    public final Estimator getEstimator() {
        return this.estimator;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final boolean getOverrideLock() {
        return this.overrideLock;
    }
}
