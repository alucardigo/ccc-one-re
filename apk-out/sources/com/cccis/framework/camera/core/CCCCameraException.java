package com.cccis.framework.camera.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/core/CCCCameraException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "innerEx", "failedState", "Lcom/cccis/framework/camera/core/CameraFailedState;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;Lcom/cccis/framework/camera/core/CameraFailedState;)V", "getFailedState", "()Lcom/cccis/framework/camera/core/CameraFailedState;", "setFailedState", "(Lcom/cccis/framework/camera/core/CameraFailedState;)V", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCCameraException extends Exception {
    private CameraFailedState failedState;

    public /* synthetic */ CCCCameraException(String str, Exception exc, CameraFailedState cameraFailedState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : exc, (i & 4) != 0 ? CameraFailedState.Unknown : cameraFailedState);
    }

    public final CameraFailedState getFailedState() {
        return this.failedState;
    }

    public final void setFailedState(CameraFailedState cameraFailedState) {
        Intrinsics.checkNotNullParameter(cameraFailedState, "<set-?>");
        this.failedState = cameraFailedState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCCameraException(String message, Exception exc, CameraFailedState failedState) {
        super(message, exc);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(failedState, "failedState");
        this.failedState = failedState;
    }
}
