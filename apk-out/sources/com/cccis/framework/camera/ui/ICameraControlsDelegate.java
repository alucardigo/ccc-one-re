package com.cccis.framework.camera.ui;

import android.graphics.PointF;
import com.cccis.framework.camera.core.FlashMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "", "onFlashModeChanged", "", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "onZoomLevelChanged", "", "zoom", "", "onResetZoom", "onShutterReleased", "onFocalPointChanged", "focalPoint", "Landroid/graphics/PointF;", "onExposureCompensationChanged", "exposureCompenstation", "", "onSwitchFrontOrBackCamera", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraControlsDelegate {
    void onExposureCompensationChanged(int exposureCompenstation);

    void onFlashModeChanged(FlashMode flashMode);

    void onFocalPointChanged(PointF focalPoint);

    void onResetZoom();

    void onShutterReleased();

    void onSwitchFrontOrBackCamera();

    String onZoomLevelChanged(float zoom);
}
