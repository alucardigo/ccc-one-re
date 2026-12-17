package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import androidx.camera.core.SurfaceRequest;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.common.objectmodel.Size;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1", f = "FusionAICameraView.kt", i = {0, 1, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6}, l = {577, 579, 593, 616, 641, 662, 755}, m = "invokeSuspend", n = {"shouldUseFrontScreenFlash", "shouldUseFrontScreenFlash", "shouldUseFrontScreenFlash", "bitmap", "classificationResult", "encodedThumbnailBytes", "encodedImageBytes", "thumbnailBitmap", "shouldUseFrontScreenFlash", "bitmap", "classificationResult", "encodedThumbnailBytes", "encodedImageBytes", "thumbnailBitmap", "ex", "encodeError", "shouldUseFrontScreenFlash", "bitmap", "classificationResult", "encodedThumbnailBytes", "encodedImageBytes", "thumbnailBitmap", "thumbnailBytes", "imageBytes", "shouldUseFrontScreenFlash", "shouldUseFrontScreenFlash"}, nl = {579, 583, 594, 635, ProgressIndicatorKt.SecondLineHeadDelay, 667, 757}, s = {"I$0", "I$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$0"}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $bindGeneration$delegate;
    final /* synthetic */ MutableState<Boolean> $captureEnabled$delegate;
    final /* synthetic */ FusionAICameraController $controller;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<Integer> $deviceCaptureRotation$delegate;
    final /* synthetic */ MutableState<Boolean> $flashAvailable$delegate;
    final /* synthetic */ MutableState<Boolean> $flashEnabled$delegate;
    final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $frontFlashOverlayAlpha;
    final /* synthetic */ boolean $isCameraSoundOn;
    final /* synthetic */ MutableState<Boolean> $isCaptureInFlight$delegate;
    final /* synthetic */ MutableState<Boolean> $isLifecycleStarted$delegate;
    final /* synthetic */ MutableState<Boolean> $isRecoveringFromCameraError$delegate;
    final /* synthetic */ MutableState<Integer> $lensFacing$delegate;
    final /* synthetic */ State<FusionAICameraModel> $model$delegate;
    final /* synthetic */ Function0<Boolean> $onBeforeCapture;
    final /* synthetic */ Function4<byte[], byte[], PhotoClassificationResult, Continuation<? super Boolean>, Object> $onPhotoCaptured;
    final /* synthetic */ MutableState<CameraPresentationError> $pendingCameraError$delegate;
    final /* synthetic */ MutableState<Boolean> $pendingResetAfterCapture$delegate;
    final /* synthetic */ MutableState<PhotoClassificationResult> $photoClassificationResult$delegate;
    final /* synthetic */ MutableState<Boolean> $shouldRebindOnStart$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $shutterOverlayAlpha;
    final /* synthetic */ MutableState<SurfaceRequest> $surfaceRequest$delegate;
    final /* synthetic */ FusionAICameraViewModel $viewModel;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1(FusionAICameraController fusionAICameraController, FusionAICameraFrameHandler fusionAICameraFrameHandler, Animatable<Float, AnimationVector1D> animatable, boolean z, CoroutineScope coroutineScope, FusionAICameraViewModel fusionAICameraViewModel, Function0<Boolean> function0, MutableState<Boolean> mutableState, MutableState<SurfaceRequest> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<CameraPresentationError> mutableState5, MutableState<Integer> mutableState6, MutableState<Boolean> mutableState7, MutableState<Integer> mutableState8, MutableState<Boolean> mutableState9, MutableState<Integer> mutableState10, Animatable<Float, AnimationVector1D> animatable2, MutableState<PhotoClassificationResult> mutableState11, State<FusionAICameraModel> state, Function4<? super byte[], ? super byte[], ? super PhotoClassificationResult, ? super Continuation<? super Boolean>, ? extends Object> function4, MutableState<Boolean> mutableState12, MutableState<Boolean> mutableState13, MutableState<Boolean> mutableState14, Continuation<? super FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1> continuation) {
        super(2, continuation);
        this.$controller = fusionAICameraController;
        this.$frameHandler = fusionAICameraFrameHandler;
        this.$frontFlashOverlayAlpha = animatable;
        this.$isCameraSoundOn = z;
        this.$coroutineScope = coroutineScope;
        this.$viewModel = fusionAICameraViewModel;
        this.$onBeforeCapture = function0;
        this.$captureEnabled$delegate = mutableState;
        this.$surfaceRequest$delegate = mutableState2;
        this.$flashAvailable$delegate = mutableState3;
        this.$flashEnabled$delegate = mutableState4;
        this.$pendingCameraError$delegate = mutableState5;
        this.$bindGeneration$delegate = mutableState6;
        this.$isCaptureInFlight$delegate = mutableState7;
        this.$lensFacing$delegate = mutableState8;
        this.$isLifecycleStarted$delegate = mutableState9;
        this.$deviceCaptureRotation$delegate = mutableState10;
        this.$shutterOverlayAlpha = animatable2;
        this.$photoClassificationResult$delegate = mutableState11;
        this.$model$delegate = state;
        this.$onPhotoCaptured = function4;
        this.$isRecoveringFromCameraError$delegate = mutableState12;
        this.$pendingResetAfterCapture$delegate = mutableState13;
        this.$shouldRebindOnStart$delegate = mutableState14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1(this.$controller, this.$frameHandler, this.$frontFlashOverlayAlpha, this.$isCameraSoundOn, this.$coroutineScope, this.$viewModel, this.$onBeforeCapture, this.$captureEnabled$delegate, this.$surfaceRequest$delegate, this.$flashAvailable$delegate, this.$flashEnabled$delegate, this.$pendingCameraError$delegate, this.$bindGeneration$delegate, this.$isCaptureInFlight$delegate, this.$lensFacing$delegate, this.$isLifecycleStarted$delegate, this.$deviceCaptureRotation$delegate, this.$shutterOverlayAlpha, this.$photoClassificationResult$delegate, this.$model$delegate, this.$onPhotoCaptured, this.$isRecoveringFromCameraError$delegate, this.$pendingResetAfterCapture$delegate, this.$shouldRebindOnStart$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x037b A[Catch: CancellationException -> 0x007c, all -> 0x00b8, Exception -> 0x0612, TRY_ENTER, TryCatch #2 {CancellationException -> 0x007c, blocks: (B:8:0x0046, B:116:0x044c, B:12:0x0073, B:139:0x058e, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:151:0x0611), top: B:191:0x0018, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0381 A[Catch: CancellationException -> 0x007c, all -> 0x00b8, Exception -> 0x0612, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x007c, blocks: (B:8:0x0046, B:116:0x044c, B:12:0x0073, B:139:0x058e, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:151:0x0611), top: B:191:0x0018, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:108:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:110:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x03f9 A[Catch: CancellationException -> 0x007c, all -> 0x00b8, Exception -> 0x0612, TRY_ENTER, TryCatch #2 {CancellationException -> 0x007c, blocks: (B:8:0x0046, B:116:0x044c, B:12:0x0073, B:139:0x058e, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:151:0x0611), top: B:191:0x0018, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0444  */
    /* JADX WARN: Code duplicated, block: B:115:0x0446  */
    /* JADX WARN: Code duplicated, block: B:119:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:121:0x04db A[PHI: r3
  0x04db: PHI (r3v10 int) = (r3v0 int), (r3v54 int) binds: [B:174:0x071f, B:120:0x04d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x04ef A[PHI: r3
  0x04ef: PHI (r3v9 int) = (r3v0 int), (r3v54 int) binds: [B:174:0x071f, B:120:0x04d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x058c  */
    /* JADX WARN: Code duplicated, block: B:142:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:144:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:145:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:158:0x0626  */
    /* JADX WARN: Code duplicated, block: B:160:0x0629 A[Catch: all -> 0x00b8, TryCatch #8 {all -> 0x00b8, blocks: (B:8:0x0046, B:116:0x044c, B:182:0x075d, B:183:0x0772, B:153:0x0613, B:155:0x061b, B:160:0x0629, B:163:0x0647, B:164:0x0654, B:166:0x065d, B:167:0x06a0, B:170:0x06b1, B:161:0x0633, B:12:0x0073, B:139:0x058e, B:17:0x0095, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:25:0x00b1, B:60:0x01ec, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:80:0x02c0, B:82:0x02d5, B:84:0x02db, B:86:0x02e8, B:151:0x0611, B:57:0x01d4), top: B:191:0x0018, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0633 A[Catch: all -> 0x00b8, TryCatch #8 {all -> 0x00b8, blocks: (B:8:0x0046, B:116:0x044c, B:182:0x075d, B:183:0x0772, B:153:0x0613, B:155:0x061b, B:160:0x0629, B:163:0x0647, B:164:0x0654, B:166:0x065d, B:167:0x06a0, B:170:0x06b1, B:161:0x0633, B:12:0x0073, B:139:0x058e, B:17:0x0095, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:25:0x00b1, B:60:0x01ec, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:80:0x02c0, B:82:0x02d5, B:84:0x02db, B:86:0x02e8, B:151:0x0611, B:57:0x01d4), top: B:191:0x0018, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0647 A[Catch: all -> 0x00b8, TryCatch #8 {all -> 0x00b8, blocks: (B:8:0x0046, B:116:0x044c, B:182:0x075d, B:183:0x0772, B:153:0x0613, B:155:0x061b, B:160:0x0629, B:163:0x0647, B:164:0x0654, B:166:0x065d, B:167:0x06a0, B:170:0x06b1, B:161:0x0633, B:12:0x0073, B:139:0x058e, B:17:0x0095, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:25:0x00b1, B:60:0x01ec, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:80:0x02c0, B:82:0x02d5, B:84:0x02db, B:86:0x02e8, B:151:0x0611, B:57:0x01d4), top: B:191:0x0018, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0654 A[Catch: all -> 0x00b8, TryCatch #8 {all -> 0x00b8, blocks: (B:8:0x0046, B:116:0x044c, B:182:0x075d, B:183:0x0772, B:153:0x0613, B:155:0x061b, B:160:0x0629, B:163:0x0647, B:164:0x0654, B:166:0x065d, B:167:0x06a0, B:170:0x06b1, B:161:0x0633, B:12:0x0073, B:139:0x058e, B:17:0x0095, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:25:0x00b1, B:60:0x01ec, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:80:0x02c0, B:82:0x02d5, B:84:0x02db, B:86:0x02e8, B:151:0x0611, B:57:0x01d4), top: B:191:0x0018, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x065d A[Catch: all -> 0x00b8, TryCatch #8 {all -> 0x00b8, blocks: (B:8:0x0046, B:116:0x044c, B:182:0x075d, B:183:0x0772, B:153:0x0613, B:155:0x061b, B:160:0x0629, B:163:0x0647, B:164:0x0654, B:166:0x065d, B:167:0x06a0, B:170:0x06b1, B:161:0x0633, B:12:0x0073, B:139:0x058e, B:17:0x0095, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:25:0x00b1, B:60:0x01ec, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:80:0x02c0, B:82:0x02d5, B:84:0x02db, B:86:0x02e8, B:151:0x0611, B:57:0x01d4), top: B:191:0x0018, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x06a0 A[Catch: all -> 0x00b8, TryCatch #8 {all -> 0x00b8, blocks: (B:8:0x0046, B:116:0x044c, B:182:0x075d, B:183:0x0772, B:153:0x0613, B:155:0x061b, B:160:0x0629, B:163:0x0647, B:164:0x0654, B:166:0x065d, B:167:0x06a0, B:170:0x06b1, B:161:0x0633, B:12:0x0073, B:139:0x058e, B:17:0x0095, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:25:0x00b1, B:60:0x01ec, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:80:0x02c0, B:82:0x02d5, B:84:0x02db, B:86:0x02e8, B:151:0x0611, B:57:0x01d4), top: B:191:0x0018, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x06af  */
    /* JADX WARN: Code duplicated, block: B:173:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:176:0x0723 A[DONT_INVERT, PHI: r3
  0x0723: PHI (r3v8 int) = (r3v0 int), (r3v9 int), (r3v10 int), (r3v54 int) binds: [B:172:0x06fd, B:122:0x04ef, B:121:0x04db, B:118:0x04b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:177:0x0725  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b2 A[PHI: r3
  0x01b2: PHI (r3v30 int) = (r3v21 int), (r3v28 int), (r3v31 int) binds: [B:49:0x0186, B:54:0x01ae, B:33:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ec A[Catch: all -> 0x00b8, Exception -> 0x00bb, CancellationException -> 0x00c2, PHI: r3 r4
  0x01ec: PHI (r3v32 int) = (r3v30 int), (r3v37 int) binds: [B:58:0x01e8, B:26:0x00b4] A[DONT_GENERATE, DONT_INLINE]
  0x01ec: PHI (r4v53 java.lang.Object) = (r4v52 java.lang.Object), (r4v80 java.lang.Object) binds: [B:58:0x01e8, B:26:0x00b4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {CancellationException -> 0x00c2, blocks: (B:25:0x00b1, B:60:0x01ec, B:57:0x01d4), top: B:191:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01f8 A[Catch: CancellationException -> 0x007c, all -> 0x00b8, Exception -> 0x00bb, TryCatch #2 {CancellationException -> 0x007c, blocks: (B:8:0x0046, B:116:0x044c, B:12:0x0073, B:139:0x058e, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:151:0x0611), top: B:191:0x0018, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0215 A[Catch: CancellationException -> 0x007c, all -> 0x00b8, Exception -> 0x00bb, TryCatch #2 {CancellationException -> 0x007c, blocks: (B:8:0x0046, B:116:0x044c, B:12:0x0073, B:139:0x058e, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:151:0x0611), top: B:191:0x0018, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0303 A[Catch: CancellationException -> 0x007c, all -> 0x00b8, Exception -> 0x0612, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x007c, blocks: (B:8:0x0046, B:116:0x044c, B:12:0x0073, B:139:0x058e, B:90:0x02fd, B:92:0x0303, B:101:0x037b, B:103:0x0381, B:112:0x03f9, B:136:0x051f, B:149:0x060d, B:150:0x0610, B:61:0x01f0, B:63:0x01f8, B:65:0x0206, B:66:0x0210, B:68:0x0215, B:70:0x0221, B:79:0x02b1, B:151:0x0611), top: B:191:0x0018, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0338  */
    /* JADX WARN: Code duplicated, block: B:97:0x035a  */
    /* JADX WARN: Code duplicated, block: B:99:0x036d  */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0757, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r31.$frontFlashOverlayAlpha, kotlin.coroutines.jvm.internal.Boxing.boxFloat(0.0f), androidx.compose.animation.core.AnimationSpecKt.tween$default(120, 0, null, 6, null), null, null, r31, 12, null) == r2) goto L179;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x03f9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 2046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$1", f = "FusionAICameraView.kt", i = {}, l = {587, 588}, m = "invokeSuspend", n = {}, nl = {588, 589}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Animatable<Float, AnimationVector1D> $shutterOverlayAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$shutterOverlayAlpha = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$shutterOverlayAlpha, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r11.$shutterOverlayAlpha, kotlin.coroutines.jvm.internal.Boxing.boxFloat(0.0f), androidx.compose.animation.core.AnimationSpecKt.tween$default(250, 0, null, 6, null), null, null, r11, 12, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r12)
                goto L58
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L35
            L1e:
                kotlin.ResultKt.throwOnFailure(r12)
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r12 = r11.$shutterOverlayAlpha
                r1 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                r4 = r11
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r11.label = r3
                java.lang.Object r12 = r12.snapTo(r1, r4)
                if (r12 != r0) goto L35
                goto L57
            L35:
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r3 = r11.$shutterOverlayAlpha
                r12 = 0
                java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
                r12 = 0
                r1 = 6
                r5 = 250(0xfa, float:3.5E-43)
                r6 = 0
                androidx.compose.animation.core.TweenSpec r12 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r12, r6, r1, r6)
                r5 = r12
                androidx.compose.animation.core.AnimationSpec r5 = (androidx.compose.animation.core.AnimationSpec) r5
                r8 = r11
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r11.label = r2
                r7 = 0
                r9 = 12
                r10 = 0
                java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L58
            L57:
                return r0
            L58:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$2", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Ref.ObjectRef<byte[]> $encodedImageBytes;
        final /* synthetic */ Ref.ObjectRef<byte[]> $encodedThumbnailBytes;
        final /* synthetic */ Ref.ObjectRef<Bitmap> $thumbnailBitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<Bitmap> objectRef, Bitmap bitmap, Ref.ObjectRef<byte[]> objectRef2, Ref.ObjectRef<byte[]> objectRef3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$thumbnailBitmap = objectRef;
            this.$bitmap = bitmap;
            this.$encodedThumbnailBytes = objectRef2;
            this.$encodedImageBytes = objectRef3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$thumbnailBitmap, this.$bitmap, this.$encodedThumbnailBytes, this.$encodedImageBytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, byte[]] */
        /* JADX WARN: Type inference failed for: r4v7, types: [T, byte[]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            Bitmap bitmap2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$thumbnailBitmap.element = ImageUtil.resizeImage(this.$bitmap, new Size(150, 150));
            try {
                Bitmap bitmap3 = this.$thumbnailBitmap.element;
                Intrinsics.checkNotNull(bitmap3);
                ?? jpegByteArray = FusionAICameraViewKt.toJpegByteArray(bitmap3, 50);
                if (jpegByteArray == 0) {
                    throw new IllegalStateException("Unable to encode captured Fusion AI thumbnail");
                }
                ?? jpegByteArray2 = FusionAICameraViewKt.toJpegByteArray(this.$bitmap, 100);
                if (jpegByteArray2 == 0) {
                    throw new IllegalStateException("Unable to encode captured Fusion AI image");
                }
                this.$encodedThumbnailBytes.element = jpegByteArray;
                this.$encodedImageBytes.element = jpegByteArray2;
                if (this.$thumbnailBitmap.element != this.$bitmap && (bitmap2 = this.$thumbnailBitmap.element) != null) {
                    FusionAICameraViewKt.safeRecycle(bitmap2);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                if (this.$thumbnailBitmap.element != this.$bitmap && (bitmap = this.$thumbnailBitmap.element) != null) {
                    FusionAICameraViewKt.safeRecycle(bitmap);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$3", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $captureEnabled$delegate;
        final /* synthetic */ IllegalStateException $encodeError;
        final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
        final /* synthetic */ State<FusionAICameraModel> $model$delegate;
        final /* synthetic */ MutableState<CameraPresentationError> $pendingCameraError$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(IllegalStateException illegalStateException, FusionAICameraFrameHandler fusionAICameraFrameHandler, MutableState<CameraPresentationError> mutableState, MutableState<Boolean> mutableState2, State<FusionAICameraModel> state, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$encodeError = illegalStateException;
            this.$frameHandler = fusionAICameraFrameHandler;
            this.$pendingCameraError$delegate = mutableState;
            this.$captureEnabled$delegate = mutableState2;
            this.$model$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$encodeError, this.$frameHandler, this.$pendingCameraError$delegate, this.$captureEnabled$delegate, this.$model$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MutableState<CameraPresentationError> mutableState = this.$pendingCameraError$delegate;
            IllegalStateException illegalStateException = this.$encodeError;
            IllegalStateException illegalStateException2 = illegalStateException;
            String message = illegalStateException.getMessage();
            if (message == null) {
                message = "Capture failed";
            }
            mutableState.setValue(new CameraPresentationError(illegalStateException2, message, "Camera Error"));
            FusionAICameraViewKt.FusionAICameraView$lambda$12(this.$captureEnabled$delegate, true);
            this.$frameHandler.setActive(FusionAICameraViewKt.FusionAICameraView$lambda$61(this.$model$delegate).isDetecting());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4", f = "FusionAICameraView.kt", i = {1, 2}, l = {669, 670, 678}, m = "invokeSuspend", n = {"shouldReEnableCapture", "ex"}, nl = {670, 674, 688}, s = {"Z$0", "L$0"}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $captureEnabled$delegate;
        final /* synthetic */ PhotoClassificationResult $classificationResult;
        final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
        final /* synthetic */ byte[] $imageBytes;
        final /* synthetic */ State<FusionAICameraModel> $model$delegate;
        final /* synthetic */ Function4<byte[], byte[], PhotoClassificationResult, Continuation<? super Boolean>, Object> $onPhotoCaptured;
        final /* synthetic */ MutableState<CameraPresentationError> $pendingCameraError$delegate;
        final /* synthetic */ byte[] $thumbnailBytes;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Function4<? super byte[], ? super byte[], ? super PhotoClassificationResult, ? super Continuation<? super Boolean>, ? extends Object> function4, byte[] bArr, byte[] bArr2, PhotoClassificationResult photoClassificationResult, FusionAICameraFrameHandler fusionAICameraFrameHandler, MutableState<Boolean> mutableState, State<FusionAICameraModel> state, MutableState<CameraPresentationError> mutableState2, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$onPhotoCaptured = function4;
            this.$imageBytes = bArr;
            this.$thumbnailBytes = bArr2;
            this.$classificationResult = photoClassificationResult;
            this.$frameHandler = fusionAICameraFrameHandler;
            this.$captureEnabled$delegate = mutableState;
            this.$model$delegate = state;
            this.$pendingCameraError$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$onPhotoCaptured, this.$imageBytes, this.$thumbnailBytes, this.$classificationResult, this.$frameHandler, this.$captureEnabled$delegate, this.$model$delegate, this.$pendingCameraError$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1.AnonymousClass4.AnonymousClass1(r5, r10.$frameHandler, r10.$captureEnabled$delegate, r10.$model$delegate, null), r10) == r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1.AnonymousClass4.AnonymousClass2(r0, r10.$frameHandler, r10.$pendingCameraError$delegate, r10.$captureEnabled$delegate, r10.$model$delegate, null), r10) == r1) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L2f
                if (r0 == r4) goto L27
                if (r0 == r3) goto L22
                if (r0 != r2) goto L1a
                java.lang.Object r10 = r10.L$0
                java.lang.Exception r10 = (java.lang.Exception) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto La5
            L1a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L22:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                goto La5
            L27:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                goto L43
            L2b:
                r0 = move-exception
                r11 = r0
                r4 = r11
                goto L6b
            L2f:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.jvm.functions.Function4<byte[], byte[], com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r11 = r10.$onPhotoCaptured     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                byte[] r0 = r10.$imageBytes     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                byte[] r5 = r10.$thumbnailBytes     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult r6 = r10.$classificationResult     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                r10.label = r4     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                java.lang.Object r11 = r11.invoke(r0, r5, r6, r10)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                if (r11 != r1) goto L43
                goto La4
            L43:
                java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                boolean r5 = r11.booleanValue()     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                kotlinx.coroutines.MainCoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$1 r4 = new com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$1     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                com.cccis.cccone.app.camera.fusionai.FusionAICameraFrameHandler r6 = r10.$frameHandler     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                androidx.compose.runtime.MutableState<java.lang.Boolean> r7 = r10.$captureEnabled$delegate     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                androidx.compose.runtime.State<com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel> r8 = r10.$model$delegate     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                r0 = r10
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                r10.Z$0 = r5     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                r10.label = r3     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r11, r4, r0)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> La8
                if (r10 != r1) goto La5
                goto La4
            L6b:
                com.cccis.cccone.xrfmobile.core.tracing.Tracer r11 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
                com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r0 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
                r3 = r4
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                java.lang.Throwable r0 = r0.createError(r3)
                java.lang.String r3 = "FusionAICameraView: onPhotoCaptured callback failed"
                r11.traceError(r3, r0)
                kotlinx.coroutines.MainCoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getMain()
                kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
                com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$2 r3 = new com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$2
                com.cccis.cccone.app.camera.fusionai.FusionAICameraFrameHandler r5 = r10.$frameHandler
                androidx.compose.runtime.MutableState<com.cccis.cccone.app.camera.fusionai.CameraPresentationError> r6 = r10.$pendingCameraError$delegate
                androidx.compose.runtime.MutableState<java.lang.Boolean> r7 = r10.$captureEnabled$delegate
                androidx.compose.runtime.State<com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel> r8 = r10.$model$delegate
                r9 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9)
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r0 = r10
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r10.L$0 = r4
                r10.label = r2
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r11, r3, r0)
                if (r10 != r1) goto La5
            La4:
                return r1
            La5:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            La8:
                r0 = move-exception
                r10 = r0
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: FusionAICameraView.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$1", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MutableState<Boolean> $captureEnabled$delegate;
            final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
            final /* synthetic */ State<FusionAICameraModel> $model$delegate;
            final /* synthetic */ boolean $shouldReEnableCapture;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(boolean z, FusionAICameraFrameHandler fusionAICameraFrameHandler, MutableState<Boolean> mutableState, State<FusionAICameraModel> state, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$shouldReEnableCapture = z;
                this.$frameHandler = fusionAICameraFrameHandler;
                this.$captureEnabled$delegate = mutableState;
                this.$model$delegate = state;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$shouldReEnableCapture, this.$frameHandler, this.$captureEnabled$delegate, this.$model$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    FusionAICameraViewKt.FusionAICameraView$lambda$12(this.$captureEnabled$delegate, this.$shouldReEnableCapture);
                    this.$frameHandler.setActive(this.$shouldReEnableCapture && FusionAICameraViewKt.FusionAICameraView$lambda$61(this.$model$delegate).isDetecting());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: FusionAICameraView.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1$4$2", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MutableState<Boolean> $captureEnabled$delegate;
            final /* synthetic */ Exception $ex;
            final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
            final /* synthetic */ State<FusionAICameraModel> $model$delegate;
            final /* synthetic */ MutableState<CameraPresentationError> $pendingCameraError$delegate;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Exception exc, FusionAICameraFrameHandler fusionAICameraFrameHandler, MutableState<CameraPresentationError> mutableState, MutableState<Boolean> mutableState2, State<FusionAICameraModel> state, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$ex = exc;
                this.$frameHandler = fusionAICameraFrameHandler;
                this.$pendingCameraError$delegate = mutableState;
                this.$captureEnabled$delegate = mutableState2;
                this.$model$delegate = state;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$ex, this.$frameHandler, this.$pendingCameraError$delegate, this.$captureEnabled$delegate, this.$model$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MutableState<CameraPresentationError> mutableState = this.$pendingCameraError$delegate;
                Exception exc = this.$ex;
                Exception exc2 = exc;
                String message = exc.getMessage();
                if (message == null) {
                    message = "Capture failed";
                }
                mutableState.setValue(new CameraPresentationError(exc2, message, "Camera Error"));
                FusionAICameraViewKt.FusionAICameraView$lambda$12(this.$captureEnabled$delegate, true);
                this.$frameHandler.setActive(FusionAICameraViewKt.FusionAICameraView$lambda$61(this.$model$delegate).isDetecting());
                return Unit.INSTANCE;
            }
        }
    }
}
