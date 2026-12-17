package com.cccis.cccone.views.home.timeclock.location;

import kotlin.Metadata;

/* JADX INFO: compiled from: LocationAccessRouting.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/location/LocationAccessData;", "", "isDeviceLocationEnabled", "", "shouldShowRationale", "<init>", "(ZZ)V", "()Z", "getShouldShowRationale", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocationAccessData {
    public static final int $stable = 0;
    private final boolean isDeviceLocationEnabled;
    private final boolean shouldShowRationale;

    public static /* synthetic */ LocationAccessData copy$default(LocationAccessData locationAccessData, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = locationAccessData.isDeviceLocationEnabled;
        }
        if ((i & 2) != 0) {
            z2 = locationAccessData.shouldShowRationale;
        }
        return locationAccessData.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDeviceLocationEnabled() {
        return this.isDeviceLocationEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldShowRationale() {
        return this.shouldShowRationale;
    }

    public final LocationAccessData copy(boolean isDeviceLocationEnabled, boolean shouldShowRationale) {
        return new LocationAccessData(isDeviceLocationEnabled, shouldShowRationale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationAccessData)) {
            return false;
        }
        LocationAccessData locationAccessData = (LocationAccessData) other;
        return this.isDeviceLocationEnabled == locationAccessData.isDeviceLocationEnabled && this.shouldShowRationale == locationAccessData.shouldShowRationale;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isDeviceLocationEnabled) * 31) + Boolean.hashCode(this.shouldShowRationale);
    }

    public String toString() {
        return "LocationAccessData(isDeviceLocationEnabled=" + this.isDeviceLocationEnabled + ", shouldShowRationale=" + this.shouldShowRationale + ")";
    }

    public LocationAccessData(boolean z, boolean z2) {
        this.isDeviceLocationEnabled = z;
        this.shouldShowRationale = z2;
    }

    public final boolean isDeviceLocationEnabled() {
        return this.isDeviceLocationEnabled;
    }

    public final boolean getShouldShowRationale() {
        return this.shouldShowRationale;
    }
}
