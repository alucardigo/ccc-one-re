package com.cccis.cccone.views.vinScan.vinCapture;

import kotlin.Metadata;

/* JADX INFO: compiled from: ManualVinAnalyticsInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;", "", "scanTimeSeconds", "", "isLocalError", "", "isServerError", "<init>", "(DZZ)V", "getScanTimeSeconds", "()D", "()Z", "entryReason", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManualVinAnalyticsInfo {
    public static final int $stable = 0;
    private final boolean isLocalError;
    private final boolean isServerError;
    private final double scanTimeSeconds;

    public static /* synthetic */ ManualVinAnalyticsInfo copy$default(ManualVinAnalyticsInfo manualVinAnalyticsInfo, double d, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = manualVinAnalyticsInfo.scanTimeSeconds;
        }
        if ((i & 2) != 0) {
            z = manualVinAnalyticsInfo.isLocalError;
        }
        if ((i & 4) != 0) {
            z2 = manualVinAnalyticsInfo.isServerError;
        }
        return manualVinAnalyticsInfo.copy(d, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getScanTimeSeconds() {
        return this.scanTimeSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLocalError() {
        return this.isLocalError;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsServerError() {
        return this.isServerError;
    }

    public final ManualVinAnalyticsInfo copy(double scanTimeSeconds, boolean isLocalError, boolean isServerError) {
        return new ManualVinAnalyticsInfo(scanTimeSeconds, isLocalError, isServerError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualVinAnalyticsInfo)) {
            return false;
        }
        ManualVinAnalyticsInfo manualVinAnalyticsInfo = (ManualVinAnalyticsInfo) other;
        return Double.compare(this.scanTimeSeconds, manualVinAnalyticsInfo.scanTimeSeconds) == 0 && this.isLocalError == manualVinAnalyticsInfo.isLocalError && this.isServerError == manualVinAnalyticsInfo.isServerError;
    }

    public int hashCode() {
        return (((Double.hashCode(this.scanTimeSeconds) * 31) + Boolean.hashCode(this.isLocalError)) * 31) + Boolean.hashCode(this.isServerError);
    }

    public String toString() {
        return "ManualVinAnalyticsInfo(scanTimeSeconds=" + this.scanTimeSeconds + ", isLocalError=" + this.isLocalError + ", isServerError=" + this.isServerError + ")";
    }

    public ManualVinAnalyticsInfo(double d, boolean z, boolean z2) {
        this.scanTimeSeconds = d;
        this.isLocalError = z;
        this.isServerError = z2;
    }

    public final double getScanTimeSeconds() {
        return this.scanTimeSeconds;
    }

    public final boolean isLocalError() {
        return this.isLocalError;
    }

    public final boolean isServerError() {
        return this.isServerError;
    }

    public final String entryReason() {
        if (this.isServerError) {
            return "Server Error";
        }
        if (this.isLocalError) {
            return "Local Error";
        }
        return this.scanTimeSeconds > 5.0d ? "Unable to Scan" : "No Scan";
    }
}
