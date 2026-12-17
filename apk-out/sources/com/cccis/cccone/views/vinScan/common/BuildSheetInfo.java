package com.cccis.cccone.views.vinScan.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseVinScanStepViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "", "isConfidenceHigh", "", "wasBuildSheetUsed", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWasBuildSheetUsed", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BuildSheetInfo {
    public static final int $stable = 0;
    private final Boolean isConfidenceHigh;
    private final Boolean wasBuildSheetUsed;

    public static /* synthetic */ BuildSheetInfo copy$default(BuildSheetInfo buildSheetInfo, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = buildSheetInfo.isConfidenceHigh;
        }
        if ((i & 2) != 0) {
            bool2 = buildSheetInfo.wasBuildSheetUsed;
        }
        return buildSheetInfo.copy(bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsConfidenceHigh() {
        return this.isConfidenceHigh;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWasBuildSheetUsed() {
        return this.wasBuildSheetUsed;
    }

    public final BuildSheetInfo copy(Boolean isConfidenceHigh, Boolean wasBuildSheetUsed) {
        return new BuildSheetInfo(isConfidenceHigh, wasBuildSheetUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildSheetInfo)) {
            return false;
        }
        BuildSheetInfo buildSheetInfo = (BuildSheetInfo) other;
        return Intrinsics.areEqual(this.isConfidenceHigh, buildSheetInfo.isConfidenceHigh) && Intrinsics.areEqual(this.wasBuildSheetUsed, buildSheetInfo.wasBuildSheetUsed);
    }

    public int hashCode() {
        Boolean bool = this.isConfidenceHigh;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.wasBuildSheetUsed;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "BuildSheetInfo(isConfidenceHigh=" + this.isConfidenceHigh + ", wasBuildSheetUsed=" + this.wasBuildSheetUsed + ")";
    }

    public BuildSheetInfo(Boolean bool, Boolean bool2) {
        this.isConfidenceHigh = bool;
        this.wasBuildSheetUsed = bool2;
    }

    public final Boolean isConfidenceHigh() {
        return this.isConfidenceHigh;
    }

    public final Boolean getWasBuildSheetUsed() {
        return this.wasBuildSheetUsed;
    }
}
