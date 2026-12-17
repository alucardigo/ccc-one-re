package com.cccis.framework.camera.core.camera1;

import android.hardware.Camera;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CCCCamera1.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J<\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\b\u0012\u00060\nR\u00020\u0003\u0012\u0004\u0012\u00020\u00070\t2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\b\u0012\u00060\nR\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/IAndroidCamera1;", "", "getCameraInstance", "Landroid/hardware/Camera;", "getAndroidCameraId", "", "applyParameters", "", "paramBuilder", "Lkotlin/Function1;", "Landroid/hardware/Camera$Parameters;", "appliedBlock", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAndroidCamera1 {
    void applyParameters(Function1<? super Camera.Parameters, Unit> paramBuilder, Function1<? super Camera.Parameters, Unit> appliedBlock);

    int getAndroidCameraId();

    Camera getCameraInstance();

    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void applyParameters$default(IAndroidCamera1 iAndroidCamera1, Function1 function1, Function1 function2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyParameters");
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        iAndroidCamera1.applyParameters(function1, function2);
    }
}
