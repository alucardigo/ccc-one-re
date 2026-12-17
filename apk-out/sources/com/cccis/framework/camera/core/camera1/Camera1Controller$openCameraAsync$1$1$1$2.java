package com.cccis.framework.camera.core.camera1;

import android.util.Size;
import android.view.SurfaceView;
import com.cccis.framework.camera.core.CameraCaptureState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Camera1Controller.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.framework.camera.core.camera1.Camera1Controller$openCameraAsync$1$1$1$2", f = "Camera1Controller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class Camera1Controller$openCameraAsync$1$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Exception, Unit> $failed;
    final /* synthetic */ Function0<Unit> $opened;
    final /* synthetic */ SurfaceView $this_run;
    int label;
    final /* synthetic */ Camera1Controller this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    Camera1Controller$openCameraAsync$1$1$1$2(Camera1Controller camera1Controller, SurfaceView surfaceView, Function0<Unit> function0, Function1<? super Exception, Unit> function1, Continuation<? super Camera1Controller$openCameraAsync$1$1$1$2> continuation) {
        super(2, continuation);
        this.this$0 = camera1Controller;
        this.$this_run = surfaceView;
        this.$opened = function0;
        this.$failed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Camera1Controller$openCameraAsync$1$1$1$2(this.this$0, this.$this_run, this.$opened, this.$failed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Camera1Controller$openCameraAsync$1$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            this.this$0.getCamera().initializePreviewSurface(this.$this_run, new Size(this.$this_run.getWidth(), this.$this_run.getHeight()));
            this.$this_run.setVisibility(0);
            Function0<Unit> function0 = this.$opened;
            if (function0 != null) {
                function0.invoke();
            }
            this.this$0.getDelegate().onCameraCaptureStateChanged(CameraCaptureState.ReadyToCapturePhoto);
        } catch (Exception e) {
            this.this$0.getDelegate().onCameraError(e);
            Function1<Exception, Unit> function1 = this.$failed;
            if (function1 != null) {
                function1.invoke(e);
            }
        }
        return Unit.INSTANCE;
    }
}
