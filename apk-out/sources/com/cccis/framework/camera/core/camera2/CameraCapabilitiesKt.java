package com.cccis.framework.camera.core.camera2;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraCapabilities.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toCameraHardwareLevel", "Lcom/cccis/framework/camera/core/camera2/CameraHardwareLevel;", "", "FrameworkCamera"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CameraCapabilitiesKt {
    public static final CameraHardwareLevel toCameraHardwareLevel(int i) {
        if (i == 0) {
            return CameraHardwareLevel.Limited;
        }
        if (i == 1) {
            return CameraHardwareLevel.Full;
        }
        if (i == 2) {
            return CameraHardwareLevel.Legacy;
        }
        if (i == 3) {
            return CameraHardwareLevel.Level3;
        }
        if (i == 4) {
            return CameraHardwareLevel.External;
        }
        return CameraHardwareLevel.Unknown;
    }
}
