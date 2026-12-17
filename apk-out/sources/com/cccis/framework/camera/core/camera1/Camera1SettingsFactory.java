package com.cccis.framework.camera.core.camera1;

import android.hardware.Camera;
import android.util.Size;
import com.cccis.framework.camera.core.ExposureSettings;
import com.cccis.framework.camera.core.ICameraSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: Camera1Settings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/Camera1SettingsFactory;", "", "camera", "Landroid/hardware/Camera;", "<init>", "(Landroid/hardware/Camera;)V", "getCamera", "()Landroid/hardware/Camera;", "createInstance", "Lcom/cccis/framework/camera/core/ICameraSettings;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Camera1SettingsFactory {
    private final Camera camera;

    public Camera1SettingsFactory(Camera camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.camera = camera;
    }

    public final Camera getCamera() {
        return this.camera;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    public final ICameraSettings createInstance() {
        boolean z;
        ArrayList arrayListEmptyList;
        ArrayList arrayListEmptyList2;
        boolean z2 = this.camera.getParameters().getSupportedFlashModes() != null && this.camera.getParameters().getSupportedFlashModes().size() > 0;
        boolean z3 = this.camera.getParameters().getMaxNumFocusAreas() > 0;
        boolean z4 = this.camera.getParameters().getMaxNumFocusAreas() > 0;
        float maxZoom = this.camera.getParameters().getMaxZoom();
        float focalLength = this.camera.getParameters().getFocalLength();
        String focusMode = this.camera.getParameters().getFocusMode();
        Intrinsics.checkNotNullExpressionValue(focusMode, "getFocusMode(...)");
        if (StringsKt.contains$default((CharSequence) focusMode, (CharSequence) DebugKt.DEBUG_PROPERTY_VALUE_AUTO, false, 2, (Object) null)) {
            z = true;
        } else {
            String focusMode2 = this.camera.getParameters().getFocusMode();
            Intrinsics.checkNotNullExpressionValue(focusMode2, "getFocusMode(...)");
            if (StringsKt.contains$default((CharSequence) focusMode2, (CharSequence) "continuous-picture", false, 2, (Object) null)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean zIsZoomSupported = this.camera.getParameters().isZoomSupported();
        List<Integer> zoomRatios = this.camera.getParameters().getZoomRatios();
        List<Camera.Size> supportedPreviewSizes = this.camera.getParameters().getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<Camera.Size> list = supportedPreviewSizes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Camera.Size size : list) {
                arrayList.add(new Size(size.width, size.height));
            }
            arrayListEmptyList = arrayList;
        }
        List list2 = arrayListEmptyList;
        List<Camera.Size> supportedPictureSizes = this.camera.getParameters().getSupportedPictureSizes();
        if (supportedPictureSizes == null) {
            arrayListEmptyList2 = CollectionsKt.emptyList();
        } else {
            List<Camera.Size> list3 = supportedPictureSizes;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Camera.Size size2 : list3) {
                arrayList2.add(new Size(size2.width, size2.height));
            }
            arrayListEmptyList2 = arrayList2;
        }
        return new Camera1Settings(z2, z3, z4, Float.valueOf(maxZoom), Float.valueOf(focalLength), null, null, z, zIsZoomSupported, zoomRatios, Camera1Manager.INSTANCE.getWideAngleCameraId(), list2, arrayListEmptyList2, new ExposureSettings(this.camera.getParameters().getMinExposureCompensation(), this.camera.getParameters().getMaxExposureCompensation(), this.camera.getParameters().getExposureCompensationStep()));
    }
}
