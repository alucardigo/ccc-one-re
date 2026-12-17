package com.cccis.cccone.xrfmobile.services.location;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GeoLocationUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0016\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0001H\u0002\u001a\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"EARTH_RADIUS_METERS", "", "FEET_PER_METER", "haversineDistanceMeters", "from", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", TypedValues.TransitionType.S_TO, "feetToMeters", "feet", "", "toRadians", "checkGeofence", "Lcom/cccis/cccone/xrfmobile/services/location/GeofenceCheckResult;", FirebaseAnalytics.Param.LOCATION, "center", "radiusInFeet", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GeoLocationUtilKt {
    private static final double EARTH_RADIUS_METERS = 6371000.0d;
    private static final double FEET_PER_METER = 3.28084d;

    public static final double feetToMeters(int i) {
        return ((double) i) / FEET_PER_METER;
    }

    private static final double toRadians(double d) {
        return (d * 3.141592653589793d) / 180.0d;
    }

    public static final double haversineDistanceMeters(GeoCoordinates from, GeoCoordinates to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        double radians = toRadians(from.getLatitude());
        double radians2 = toRadians(to.getLatitude());
        double radians3 = toRadians(to.getLatitude() - from.getLatitude());
        double d = radians3 / 2.0d;
        double radians4 = toRadians(to.getLongitude() - from.getLongitude()) / 2.0d;
        return 2.0d * Math.asin(Math.sqrt(RangesKt.coerceIn((Math.sin(d) * Math.sin(d)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(radians4) * Math.sin(radians4)), 0.0d, 1.0d))) * EARTH_RADIUS_METERS;
    }

    public static final GeofenceCheckResult checkGeofence(GeoCoordinates location, GeoCoordinates center, int i) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(center, "center");
        double dHaversineDistanceMeters = haversineDistanceMeters(location, center);
        return new GeofenceCheckResult(dHaversineDistanceMeters <= feetToMeters(i), dHaversineDistanceMeters);
    }
}
