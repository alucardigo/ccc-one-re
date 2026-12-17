package com.cccis.framework.camera.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: ICameraSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toFlashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "", "FrameworkCamera"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ICameraSettingsKt {
    public static final FlashMode toFlashMode(int i) {
        FlashMode[] flashModeArrValues = FlashMode.values();
        if (i >= 0 && i < flashModeArrValues.length) {
            return flashModeArrValues[i];
        }
        throw new IllegalArgumentException("invalid flash mode value " + i);
    }
}
