package com.cccis.framework.camera.core.camera2;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import com.cccis.framework.camera.core.FlashMode;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureRequestSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CaptureRequestSettings;", "", "<init>", "()V", "Companion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CaptureRequestSettings {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CaptureRequestSettings.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\u001e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u001f"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CaptureRequestSettings$Companion;", "", "<init>", "()V", "setStillImageDefaults", "", "builder", "Landroid/hardware/camera2/CaptureRequest$Builder;", "setAutoExposurePrecaptureTriggerIdle", "requestBuilder", "setAutoExposurePrecaptureTriggerStart", "setAutoFocusTriggerCancel", "setAutoFocusTriggerIdle", "setAutoFocusTriggerStart", "setFlash", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "hardwareLevel", "Lcom/cccis/framework/camera/core/camera2/CameraHardwareLevel;", "hasSetting", "", "settings", "", "setting", "", "setCropRegion", "cropRegion", "Landroid/graphics/Rect;", "set3Auto", "cameraCharacteristics", "Landroid/hardware/camera2/CameraCharacteristics;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: CaptureRequestSettings.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FlashMode.values().length];
                try {
                    iArr[FlashMode.On.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FlashMode.Off.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void setStillImageDefaults(CaptureRequest.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.set(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
        }

        public final void setAutoExposurePrecaptureTriggerIdle(CaptureRequest.Builder requestBuilder) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            requestBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
        }

        public final void setAutoExposurePrecaptureTriggerStart(CaptureRequest.Builder requestBuilder) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            requestBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        }

        public final void setAutoFocusTriggerCancel(CaptureRequest.Builder requestBuilder) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        }

        public final void setAutoFocusTriggerIdle(CaptureRequest.Builder requestBuilder) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        }

        public final void setAutoFocusTriggerStart(CaptureRequest.Builder requestBuilder) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        }

        public final void setFlash(CaptureRequest.Builder builder, FlashMode flashMode, CameraHardwareLevel hardwareLevel) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(flashMode, "flashMode");
            Intrinsics.checkNotNullParameter(hardwareLevel, "hardwareLevel");
            int i = WhenMappings.$EnumSwitchMapping$0[flashMode.ordinal()];
            if (i == 1) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 3);
                builder.set(CaptureRequest.FLASH_MODE, 1);
            } else if (i == 2) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                builder.set(CaptureRequest.FLASH_MODE, 0);
            } else {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 2);
            }
        }

        private final boolean hasSetting(int[] settings, int setting) {
            if (settings == null) {
                return false;
            }
            for (int i : settings) {
                if (i == setting) {
                    return true;
                }
            }
            return false;
        }

        public final void setCropRegion(CaptureRequest.Builder requestBuilder, Rect cropRegion) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            requestBuilder.set(CaptureRequest.SCALER_CROP_REGION, cropRegion);
        }

        public final void set3Auto(CaptureRequest.Builder requestBuilder, CameraCharacteristics cameraCharacteristics, FlashMode flashMode) {
            Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
            Intrinsics.checkNotNullParameter(cameraCharacteristics, "cameraCharacteristics");
            Intrinsics.checkNotNullParameter(flashMode, "flashMode");
            requestBuilder.set(CaptureRequest.CONTROL_MODE, 1);
            try {
                if (!Intrinsics.areEqual((Float) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE), 0.0f)) {
                    if (CaptureRequestSettings.INSTANCE.hasSetting((int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES), 4)) {
                        requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 4);
                    } else {
                        requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                    }
                } else {
                    requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 0);
                }
                int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
                if (flashMode == FlashMode.On && CaptureRequestSettings.INSTANCE.hasSetting(iArr, 2)) {
                    requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 2);
                } else {
                    requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                }
                if (CaptureRequestSettings.INSTANCE.hasSetting((int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES), 1)) {
                    requestBuilder.set(CaptureRequest.CONTROL_AWB_MODE, 1);
                }
            } catch (NullPointerException e) {
                Tracer.traceError(e, "Failed to setup 3auto for camera", new Object[0]);
            }
        }
    }
}
