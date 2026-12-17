package com.cccis.framework.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J1\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H&¢\u0006\u0002\u0010\u0011J \u0010\u0012\u001a\u00020\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H&J \u0010\u0013\u001a\u00020\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H&J \u0010\u0014\u001a\u00020\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H&J \u0010\u0015\u001a\u00020\u00072\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0016j\u0002`\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u001bH&J\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&J\n\u0010 \u001a\u0004\u0018\u00010\u001fH&J\n\u0010!\u001a\u0004\u0018\u00010\u000bH&J\u0014\u0010\"\u001a\u00020\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001fH&¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/core/ICamera;", "", "isCameraStateReady", "", "getSettings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "initializePreviewSurface", "", "previewLayer", "Landroid/view/View;", "previewSize", "Landroid/util/Size;", "initializeCameraAsync", "shouldResetZoom", "completion", "Lkotlin/Function0;", "Lcom/cccis/framework/camera/core/camera2/CompletionHandler;", "(Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V", "releaseCameraAsync", "startPreviewAsync", "stopPreviewAsync", "takePhotoAsync", "Lkotlin/Function1;", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "Lcom/cccis/framework/camera/core/camera2/CameraPhotoCompletionHandler;", "setFlashMode", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "getFlashMode", "setCropRegion", "region", "Landroid/graphics/Rect;", "getCropRegion", "getPreviewSize", "setFocusAtRegion", "focusRegion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICamera {
    Rect getCropRegion();

    FlashMode getFlashMode();

    Size getPreviewSize();

    ICameraSettings getSettings();

    void initializeCameraAsync(Boolean shouldResetZoom, Function0<Unit> completion);

    void initializePreviewSurface(View previewLayer, Size previewSize);

    boolean isCameraStateReady();

    void releaseCameraAsync(Function0<Unit> completion);

    void setCropRegion(Rect region);

    void setFlashMode(FlashMode flashMode);

    void setFocusAtRegion(Rect focusRegion);

    void startPreviewAsync(Function0<Unit> completion);

    void stopPreviewAsync(Function0<Unit> completion);

    void takePhotoAsync(Function1<? super TakePhotoResult, Unit> completion);

    /* JADX INFO: compiled from: ICamera.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void initializeCameraAsync$default(ICamera iCamera, Boolean bool, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeCameraAsync");
        }
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        iCamera.initializeCameraAsync(bool, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void releaseCameraAsync$default(ICamera iCamera, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: releaseCameraAsync");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        iCamera.releaseCameraAsync(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void startPreviewAsync$default(ICamera iCamera, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPreviewAsync");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        iCamera.startPreviewAsync(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void stopPreviewAsync$default(ICamera iCamera, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPreviewAsync");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        iCamera.stopPreviewAsync(function0);
    }

    static /* synthetic */ void setFocusAtRegion$default(ICamera iCamera, Rect rect, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFocusAtRegion");
        }
        if ((i & 1) != 0) {
            rect = null;
        }
        iCamera.setFocusAtRegion(rect);
    }
}
