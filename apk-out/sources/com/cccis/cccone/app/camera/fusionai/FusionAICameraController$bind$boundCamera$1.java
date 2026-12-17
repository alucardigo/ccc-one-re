package com.cccis.cccone.app.camera.fusionai;

import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/camera/core/Camera;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController$bind$boundCamera$1", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FusionAICameraController$bind$boundCamera$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Camera>, Object> {
    final /* synthetic */ CameraSelector $cameraSelector;
    final /* synthetic */ ImageAnalysis $imageAnalysisUseCase;
    final /* synthetic */ ImageCapture $imageCaptureUseCase;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ Preview $previewUseCase;
    final /* synthetic */ ProcessCameraProvider $provider;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraController$bind$boundCamera$1(ProcessCameraProvider processCameraProvider, LifecycleOwner lifecycleOwner, CameraSelector cameraSelector, Preview preview, ImageCapture imageCapture, ImageAnalysis imageAnalysis, Continuation<? super FusionAICameraController$bind$boundCamera$1> continuation) {
        super(2, continuation);
        this.$provider = processCameraProvider;
        this.$lifecycleOwner = lifecycleOwner;
        this.$cameraSelector = cameraSelector;
        this.$previewUseCase = preview;
        this.$imageCaptureUseCase = imageCapture;
        this.$imageAnalysisUseCase = imageAnalysis;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraController$bind$boundCamera$1(this.$provider, this.$lifecycleOwner, this.$cameraSelector, this.$previewUseCase, this.$imageCaptureUseCase, this.$imageAnalysisUseCase, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Camera> continuation) {
        return ((FusionAICameraController$bind$boundCamera$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$provider.unbindAll();
        return this.$provider.bindToLifecycle(this.$lifecycleOwner, this.$cameraSelector, this.$previewUseCase, this.$imageCaptureUseCase, this.$imageAnalysisUseCase);
    }
}
