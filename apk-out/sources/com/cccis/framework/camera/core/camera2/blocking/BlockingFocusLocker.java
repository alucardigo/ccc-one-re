package com.cccis.framework.camera.core.camera2.blocking;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.camera2.CCCCamera2;
import com.cccis.framework.camera.core.camera2.CaptureRequestSettings;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockingFocusLocker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/blocking/BlockingFocusLocker;", "", "camera", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2;", "<init>", "(Lcom/cccis/framework/camera/core/camera2/CCCCamera2;)V", "lockFocusContinuation", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/framework/camera/core/CameraFocusState;", "onLockFocusCompleted", "", "autoFocusState", "lockFocus", "builder", "Landroid/hardware/camera2/CaptureRequest$Builder;", "(Landroid/hardware/camera2/CaptureRequest$Builder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockingFocusLocker {
    private final CCCCamera2 camera;
    private Continuation<? super CameraFocusState> lockFocusContinuation;

    public BlockingFocusLocker(CCCCamera2 camera) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.camera = camera;
    }

    public final void onLockFocusCompleted(CameraFocusState autoFocusState) {
        Intrinsics.checkNotNullParameter(autoFocusState, "autoFocusState");
        Continuation<? super CameraFocusState> continuation = this.lockFocusContinuation;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl(autoFocusState));
        }
        this.lockFocusContinuation = null;
    }

    public final Object lockFocus(CaptureRequest.Builder builder, Continuation<? super CameraFocusState> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation safeContinuation2 = safeContinuation;
        this.lockFocusContinuation = safeContinuation2;
        try {
            CameraCaptureSession captureSession = this.camera.getCameraDeviceState().getCaptureSession();
            Handler handler = this.camera.getCameraDeviceState().getHandler();
            CameraCaptureSession.CaptureCallback captureCallback = this.camera.getCameraDeviceState().getCaptureCallback();
            if (captureSession != null && handler != null && captureCallback != null) {
                CaptureRequestSettings.INSTANCE.setAutoFocusTriggerStart(builder);
                captureSession.capture(builder.build(), captureCallback, handler);
                CaptureRequestSettings.INSTANCE.setAutoFocusTriggerIdle(builder);
            }
        } catch (CameraAccessException e) {
            CameraAccessException cameraAccessException = e;
            Tracer.traceError(cameraAccessException, "Failed trying to lock focus", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(cameraAccessException)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
