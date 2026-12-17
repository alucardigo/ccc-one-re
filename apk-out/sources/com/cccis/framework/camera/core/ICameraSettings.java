package com.cccis.framework.camera.core;

import android.util.Size;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ICameraSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/core/ICameraSettings;", "", "isAFAreasSupported", "", "isAFMeteringSupported", "isFlashSupported", "isAutoFocusSupported", "isAutoExposureSupported", "isZoomSupported", "isWideAngleLensSupported", "exposureSettings", "Lcom/cccis/framework/camera/core/ExposureSettings;", "getExposureSettings", "()Lcom/cccis/framework/camera/core/ExposureSettings;", "maxZoomLevel", "", "getMaxZoomLevel", "()Ljava/lang/Float;", "supportedPreviewSizes", "", "Landroid/util/Size;", "getSupportedPreviewSizes", "()Ljava/util/List;", "supportedPictureSizes", "getSupportedPictureSizes", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraSettings {
    ExposureSettings getExposureSettings();

    Float getMaxZoomLevel();

    List<Size> getSupportedPictureSizes();

    List<Size> getSupportedPreviewSizes();

    boolean isAFAreasSupported();

    boolean isAFMeteringSupported();

    boolean isAutoExposureSupported();

    boolean isAutoFocusSupported();

    boolean isFlashSupported();

    boolean isWideAngleLensSupported();

    boolean isZoomSupported();
}
