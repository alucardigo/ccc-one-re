package com.cccis.cccone.rfmobilex.fusionai.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionPhotoCaptureAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\fJ\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fJ\u0016\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/analytics/FusionPhotoCaptureAnalytics;", "", "<init>", "()V", "PhotoLaunchModeAuto", "Lcom/cccis/cccone/rfmobilex/fusionai/analytics/FusionPhotoCaptureAnalyticsEvent;", "getPhotoLaunchModeAuto", "()Lcom/cccis/cccone/rfmobilex/fusionai/analytics/FusionPhotoCaptureAnalyticsEvent;", "PhotoLaunchModeManual", "getPhotoLaunchModeManual", "PhotoManualModeSelected", "origin", "", "predictionClassification", "PhotoCapturedModeAuto", "classification", "PhotoCapturedModeManual", "ErrorLaunchModeAuto", "getErrorLaunchModeAuto", "photoGraphicMenu", "label", "modelNotLoadedAtCameraLaunch", "modelName", "modelLoadedError", "modelPackageId", "reason", "aiBestDeviceComputeUnit", "deviceModel", "computeUnit", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionPhotoCaptureAnalytics {
    public static final FusionPhotoCaptureAnalytics INSTANCE = new FusionPhotoCaptureAnalytics();
    private static final FusionPhotoCaptureAnalyticsEvent PhotoLaunchModeAuto = new FusionPhotoCaptureAnalyticsEvent("photo_launch_mode", "Auto", null, 4, null);
    private static final FusionPhotoCaptureAnalyticsEvent PhotoLaunchModeManual = new FusionPhotoCaptureAnalyticsEvent("photo_launch_mode", "Manual", null, 4, null);
    private static final FusionPhotoCaptureAnalyticsEvent ErrorLaunchModeAuto = new FusionPhotoCaptureAnalyticsEvent("error_launch_mode_auto", null, null, 6, null);

    private FusionPhotoCaptureAnalytics() {
    }

    public final FusionPhotoCaptureAnalyticsEvent getPhotoLaunchModeAuto() {
        return PhotoLaunchModeAuto;
    }

    public final FusionPhotoCaptureAnalyticsEvent getPhotoLaunchModeManual() {
        return PhotoLaunchModeManual;
    }

    public final FusionPhotoCaptureAnalyticsEvent PhotoManualModeSelected(String origin, String predictionClassification) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(predictionClassification, "predictionClassification");
        return new FusionPhotoCaptureAnalyticsEvent("photo_manual_mode_selected", predictionClassification, origin);
    }

    public final FusionPhotoCaptureAnalyticsEvent PhotoCapturedModeAuto(String classification) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        return new FusionPhotoCaptureAnalyticsEvent("photo_captured_mode", "Auto", classification);
    }

    public final FusionPhotoCaptureAnalyticsEvent PhotoCapturedModeManual(String classification) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        return new FusionPhotoCaptureAnalyticsEvent("photo_captured_mode", "Manual", classification);
    }

    public final FusionPhotoCaptureAnalyticsEvent getErrorLaunchModeAuto() {
        return ErrorLaunchModeAuto;
    }

    public final FusionPhotoCaptureAnalyticsEvent photoGraphicMenu(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new FusionPhotoCaptureAnalyticsEvent("photo_graphic_menu", label, null, 4, null);
    }

    public final FusionPhotoCaptureAnalyticsEvent modelNotLoadedAtCameraLaunch(String modelName) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        return new FusionPhotoCaptureAnalyticsEvent("no_model_" + modelName, null, null, 6, null);
    }

    public final FusionPhotoCaptureAnalyticsEvent modelLoadedError(String modelPackageId, String reason) {
        Intrinsics.checkNotNullParameter(modelPackageId, "modelPackageId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new FusionPhotoCaptureAnalyticsEvent("error_model_load_" + modelPackageId, reason, null, 4, null);
    }

    public final FusionPhotoCaptureAnalyticsEvent aiBestDeviceComputeUnit(String deviceModel, String computeUnit) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(computeUnit, "computeUnit");
        return new FusionPhotoCaptureAnalyticsEvent("fusion_auto_launch", computeUnit, deviceModel);
    }
}
