package com.cccis.cccone.xrfmobile.services.location;

import kotlin.Metadata;

/* JADX INFO: compiled from: GeoLocationModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/location/GeofenceCheckResult;", "", "isWithinRadius", "", "distanceInMeters", "", "<init>", "(ZD)V", "()Z", "getDistanceInMeters", "()D", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceCheckResult {
    private final double distanceInMeters;
    private final boolean isWithinRadius;

    public static /* synthetic */ GeofenceCheckResult copy$default(GeofenceCheckResult geofenceCheckResult, boolean z, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            z = geofenceCheckResult.isWithinRadius;
        }
        if ((i & 2) != 0) {
            d = geofenceCheckResult.distanceInMeters;
        }
        return geofenceCheckResult.copy(z, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsWithinRadius() {
        return this.isWithinRadius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDistanceInMeters() {
        return this.distanceInMeters;
    }

    public final GeofenceCheckResult copy(boolean isWithinRadius, double distanceInMeters) {
        return new GeofenceCheckResult(isWithinRadius, distanceInMeters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceCheckResult)) {
            return false;
        }
        GeofenceCheckResult geofenceCheckResult = (GeofenceCheckResult) other;
        return this.isWithinRadius == geofenceCheckResult.isWithinRadius && Double.compare(this.distanceInMeters, geofenceCheckResult.distanceInMeters) == 0;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isWithinRadius) * 31) + Double.hashCode(this.distanceInMeters);
    }

    public String toString() {
        return "GeofenceCheckResult(isWithinRadius=" + this.isWithinRadius + ", distanceInMeters=" + this.distanceInMeters + ")";
    }

    public GeofenceCheckResult(boolean z, double d) {
        this.isWithinRadius = z;
        this.distanceInMeters = d;
    }

    public final boolean isWithinRadius() {
        return this.isWithinRadius;
    }

    public final double getDistanceInMeters() {
        return this.distanceInMeters;
    }
}
