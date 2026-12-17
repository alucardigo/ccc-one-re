package com.cccis.framework.camera.core.camera2.blocking;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.media.ImageReader;
import com.cccis.framework.camera.core.CameraNotReady;
import com.cccis.framework.camera.core.IBlockingCamera;
import com.cccis.framework.camera.core.ICameraCallback;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.core.camera2.CCCCamera2;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: BlockingCamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/blocking/BlockingCamera2;", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2;", "Lcom/cccis/framework/camera/core/IBlockingCamera;", "context", "Landroid/content/Context;", "callback", "Lcom/cccis/framework/camera/core/ICameraCallback;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/camera/core/ICameraCallback;)V", "takePhoto", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockingCamera2 extends CCCCamera2 implements IBlockingCamera {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingCamera2(Context context, ICameraCallback iCameraCallback) {
        super(context, iCameraCallback);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BlockingCamera2(Context context, ICameraCallback iCameraCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : iCameraCallback);
    }

    @Override // com.cccis.framework.camera.core.IBlockingCamera
    public Object takePhoto(Continuation<? super TakePhotoResult> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        Tracer.traceInfo("Taking a new Blocking Photo....", new Object[0]);
        CameraCaptureSession cameraCaptureSession = getCameraCaptureSession();
        CameraDevice cameraDevice = getCameraDevice();
        ImageReader imageReader = getImageReader();
        if (cameraCaptureSession != null && cameraDevice != null && imageReader != null) {
            if (isCameraClosed()) {
                Result.Companion companion = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m12054constructorimpl(new TakePhotoResult(null, CameraNotReady.INSTANCE, null, 4, null)));
            } else {
                takePhotoAsync(new Function1<TakePhotoResult, Unit>() { // from class: com.cccis.framework.camera.core.camera2.blocking.BlockingCamera2$takePhoto$2$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(TakePhotoResult takePhotoResult) {
                        invoke2(takePhotoResult);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(TakePhotoResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        boolean zIsActive = JobKt.isActive(safeContinuation2.get$context());
                        Continuation<TakePhotoResult> continuation2 = safeContinuation2;
                        if (zIsActive) {
                            Result.Companion companion2 = Result.INSTANCE;
                            continuation2.resumeWith(Result.m12054constructorimpl(result));
                        } else {
                            Result.Companion companion3 = Result.INSTANCE;
                            continuation2.resumeWith(Result.m12054constructorimpl(new TakePhotoResult(null, null, null, 6, null)));
                        }
                    }
                });
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
