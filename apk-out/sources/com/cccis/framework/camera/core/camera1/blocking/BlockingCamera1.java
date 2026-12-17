package com.cccis.framework.camera.core.camera1.blocking;

import android.content.Context;
import com.cccis.framework.camera.core.IBlockingCamera;
import com.cccis.framework.camera.core.ICameraCallback;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.core.camera1.CCCCamera1;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: BlockingCamera1.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/blocking/BlockingCamera1;", "Lcom/cccis/framework/camera/core/camera1/CCCCamera1;", "Lcom/cccis/framework/camera/core/IBlockingCamera;", "context", "Landroid/content/Context;", "callback", "Lcom/cccis/framework/camera/core/ICameraCallback;", "cameraId", "", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/camera/core/ICameraCallback;I)V", "takePhoto", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BlockingCamera1 extends CCCCamera1 implements IBlockingCamera {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingCamera1(Context context, ICameraCallback iCameraCallback, int i) {
        super(context, iCameraCallback, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.cccis.framework.camera.core.IBlockingCamera
    public Object takePhoto(Continuation<? super TakePhotoResult> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        Tracer.traceDebug("Taking a new Blocking Photo....", new Object[0]);
        takePhotoAsync(new Function1<TakePhotoResult, Unit>() { // from class: com.cccis.framework.camera.core.camera1.blocking.BlockingCamera1$takePhoto$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TakePhotoResult takePhotoResult) {
                invoke2(takePhotoResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TakePhotoResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                boolean zIsActive = cancellableContinuationImpl2.isActive();
                CancellableContinuation<TakePhotoResult> cancellableContinuation = cancellableContinuationImpl2;
                if (zIsActive) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m12054constructorimpl(result));
                    return;
                }
                Tracer.traceInfo("takePhotoAsync callback continuation is no longer active.  Continuation will not be resumed.  isCompleted = " + cancellableContinuation.isCompleted() + " isCancelled = " + cancellableContinuationImpl2.isCancelled(), new Object[0]);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
