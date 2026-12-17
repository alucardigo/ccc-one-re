package com.cccis.framework.camera.core.camera1;

import com.cccis.framework.camera.core.IBlockingCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Camera1Controller.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"RESUME_CONTINUOUS_AUTO_FOCUS_DELAY_MS", "", "BEGIN_AUTO_FOCUS_DELAY_MS", "LOG_CATEGORY", "", "WIDE_ANGLE_CAMERA_ID_KEY", "asCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/framework/camera/core/IBlockingCamera;", "FrameworkCamera"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Camera1ControllerKt {
    private static final long BEGIN_AUTO_FOCUS_DELAY_MS = 350;
    private static final String LOG_CATEGORY = "CAMERA";
    private static final long RESUME_CONTINUOUS_AUTO_FOCUS_DELAY_MS = 5000;
    private static final String WIDE_ANGLE_CAMERA_ID_KEY = "WIDE_ANGLE_CAMERA_ID";

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope asCoroutineScope(IBlockingCamera iBlockingCamera) {
        Intrinsics.checkNotNull(iBlockingCamera, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
        return (CoroutineScope) iBlockingCamera;
    }
}
