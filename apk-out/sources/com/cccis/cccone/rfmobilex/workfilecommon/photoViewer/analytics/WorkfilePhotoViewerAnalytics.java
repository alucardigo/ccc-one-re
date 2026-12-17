package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007J\u0016\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007J\u0016\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007J\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007J\u0016\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\n¨\u0006\""}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/analytics/WorkfilePhotoViewerAnalytics;", "", "<init>", "()V", "PhotoRetaken", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/analytics/WorkfilePhotoViewerAnalyticsEvent;", "classification", "", "PhotoDeleted", "getPhotoDeleted", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/analytics/WorkfilePhotoViewerAnalyticsEvent;", "PhotoFuelChanged", "getPhotoFuelChanged", "PhotoLicensePlateChanged", "getPhotoLicensePlateChanged", "PhotoLicenseStateChanged", "getPhotoLicenseStateChanged", "PhotoLicensePlateExpirationChanged", "getPhotoLicensePlateExpirationChanged", "PhotoOdometerChanged", "getPhotoOdometerChanged", "PhotoLabelChanged", "photoLabel", "PhotoOdometerDetected", "value", "PhotoDetectedOdometerChanged", "oldValue", "newValue", "PhotoLicensePlateNumberDetected", "PhotoDetectedLicenseNumberChanged", "PhotoLicensePlateStateDetected", "PhotoDetectedLicensePlateStateChanged", "PhotoFuelLevelDetected", "PhotoDetectedFuelLevelChanged", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerAnalytics {
    public static final WorkfilePhotoViewerAnalytics INSTANCE = new WorkfilePhotoViewerAnalytics();
    private static final WorkfilePhotoViewerAnalyticsEvent PhotoDeleted = new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_DELETED_PHOTO, null, null, null, 14, null);
    private static final WorkfilePhotoViewerAnalyticsEvent PhotoFuelChanged = new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_FUEL_GAUGE_ENTERED, null, null, null, 14, null);
    private static final WorkfilePhotoViewerAnalyticsEvent PhotoLicensePlateChanged = new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_LICENSE_PLATE_ENTERED, null, null, null, 14, null);
    private static final WorkfilePhotoViewerAnalyticsEvent PhotoLicenseStateChanged = new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_LICENSE_STATE_CHANGED, null, null, null, 14, null);
    private static final WorkfilePhotoViewerAnalyticsEvent PhotoLicensePlateExpirationChanged = new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_LICENSE_PLATE_EXPIRATION_ENTERED, null, null, null, 14, null);
    private static final WorkfilePhotoViewerAnalyticsEvent PhotoOdometerChanged = new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_ODOMETER_ENTERED, null, null, null, 14, null);

    private WorkfilePhotoViewerAnalytics() {
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoRetaken(String classification) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        return new WorkfilePhotoViewerAnalyticsEvent(EventNames.EVENT_NAME_PHOTO_RETAKEN, classification, null, null, 12, null);
    }

    public final WorkfilePhotoViewerAnalyticsEvent getPhotoDeleted() {
        return PhotoDeleted;
    }

    public final WorkfilePhotoViewerAnalyticsEvent getPhotoFuelChanged() {
        return PhotoFuelChanged;
    }

    public final WorkfilePhotoViewerAnalyticsEvent getPhotoLicensePlateChanged() {
        return PhotoLicensePlateChanged;
    }

    public final WorkfilePhotoViewerAnalyticsEvent getPhotoLicenseStateChanged() {
        return PhotoLicenseStateChanged;
    }

    public final WorkfilePhotoViewerAnalyticsEvent getPhotoLicensePlateExpirationChanged() {
        return PhotoLicensePlateExpirationChanged;
    }

    public final WorkfilePhotoViewerAnalyticsEvent getPhotoOdometerChanged() {
        return PhotoOdometerChanged;
    }

    public static /* synthetic */ WorkfilePhotoViewerAnalyticsEvent PhotoLabelChanged$default(WorkfilePhotoViewerAnalytics workfilePhotoViewerAnalytics, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return workfilePhotoViewerAnalytics.PhotoLabelChanged(str, str2);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoLabelChanged(String classification, String photoLabel) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        return new WorkfilePhotoViewerAnalyticsEvent("photo_label_changed", classification, null, photoLabel);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoOdometerDetected(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new WorkfilePhotoViewerAnalyticsEvent("odometer_detected", null, null, value, 2, null);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoDetectedOdometerChanged(String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return new WorkfilePhotoViewerAnalyticsEvent("detected_odometer_changed", oldValue, null, newValue);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoLicensePlateNumberDetected(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new WorkfilePhotoViewerAnalyticsEvent("license_plate_number_detected", null, null, value, 2, null);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoDetectedLicenseNumberChanged(String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return new WorkfilePhotoViewerAnalyticsEvent("detected_license_plate_number_changed", oldValue, null, newValue);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoLicensePlateStateDetected(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new WorkfilePhotoViewerAnalyticsEvent("license_plate_state_detected", null, null, value, 2, null);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoDetectedLicensePlateStateChanged(String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return new WorkfilePhotoViewerAnalyticsEvent("detected_license_plate_state_changed", oldValue, null, newValue);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoFuelLevelDetected(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new WorkfilePhotoViewerAnalyticsEvent("fuel_level_detected", null, null, value, 2, null);
    }

    public final WorkfilePhotoViewerAnalyticsEvent PhotoDetectedFuelLevelChanged(String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        return new WorkfilePhotoViewerAnalyticsEvent("detected_fuel_level_changed", oldValue, null, newValue);
    }
}
