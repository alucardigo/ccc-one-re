package com.cccis.framework.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ICameraController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0005\u001a\u00020\u0006H&J\u0014\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\bH&J$\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH&J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\bH&J\u001f\u0010\u001b\u001a\u00020\b\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u0002H\u001cH&¢\u0006\u0002\u0010\u001fJ`\u0010 \u001a\u00020\b\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u0002H\u001c2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fj\u0004\u0018\u0001`\"2)\u0010#\u001a%\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\b\u0018\u00010$j\u0004\u0018\u0001`)H&¢\u0006\u0002\u0010*J\n\u0010+\u001a\u0004\u0018\u00010,H&J\u000f\u0010-\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020,H&J\b\u00101\u001a\u00020\u0015H&J\u0010\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u00064À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/core/ICameraController;", "", "isCameraWideAngle", "", "()Z", "getCameraSettings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "setFocusRegion", "", "region", "Landroid/graphics/Rect;", "startPreviewAsync", "stopPreviewAsync", "releaseCam", "stopped", "Lkotlin/Function0;", "setFlashMode", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "setExposureCompensation", "exposureCompensation", "", "setZoomLevel", "", "zoomLevel", "", "resetZoom", "openCamera", "TPreviewLayer", "Landroid/view/View;", "previewLayer", "(Landroid/view/View;)V", "switchFrontOrBackCamera", "onCompleted", "Lcom/cccis/framework/core/common/callbacks/OnComplete;", "onError", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getPreviewSize", "Landroid/util/Size;", "getCameraOrientation", "()Ljava/lang/Integer;", "setPreviewSize", "previewSize", "getCameraId", "restoreCameraId", "id", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICameraController {
    int getCameraId();

    Integer getCameraOrientation();

    ICameraSettings getCameraSettings();

    Size getPreviewSize();

    boolean isCameraWideAngle();

    <TPreviewLayer extends View> void openCamera(TPreviewLayer previewLayer);

    void resetZoom();

    void restoreCameraId(int id);

    void setExposureCompensation(int exposureCompensation);

    void setFlashMode(FlashMode flashMode);

    void setFocusRegion(Rect region);

    void setPreviewSize(Size previewSize);

    String setZoomLevel(float zoomLevel);

    void startPreviewAsync();

    void stopPreviewAsync(boolean releaseCam, Function0<Unit> stopped);

    <TPreviewLayer extends View> void switchFrontOrBackCamera(TPreviewLayer previewLayer, Function0<Unit> onCompleted, Function1<? super Throwable, Unit> onError);

    /* JADX INFO: compiled from: ICameraController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void setFocusRegion$default(ICameraController iCameraController, Rect rect, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFocusRegion");
        }
        if ((i & 1) != 0) {
            rect = null;
        }
        iCameraController.setFocusRegion(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void stopPreviewAsync$default(ICameraController iCameraController, boolean z, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPreviewAsync");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        iCameraController.stopPreviewAsync(z, function0);
    }
}
