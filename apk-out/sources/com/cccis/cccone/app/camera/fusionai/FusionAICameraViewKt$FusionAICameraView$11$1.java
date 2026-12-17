package com.cccis.cccone.app.camera.fusionai;

import androidx.camera.core.CameraState;
import androidx.camera.core.SurfaceRequest;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$11$1", f = "FusionAICameraView.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {TypedValues.CycleType.TYPE_ALPHA, 411, 458, TypedValues.PositionType.TYPE_DRAWPATH, 532, 538}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "settleMs", "$this$LaunchedEffect", "lastError", "settleMs", "maxBindAttempts", "attemptIndex", "$i$a$-repeat-FusionAICameraViewKt$FusionAICameraView$11$1$1", "$this$LaunchedEffect", "lastError", "bindResult", "$this$invokeSuspend_u24lambda_u240_u243", "settleMs", "maxBindAttempts", "attemptIndex", "$i$a$-repeat-FusionAICameraViewKt$FusionAICameraView$11$1$1", "$i$a$-runCatching-FusionAICameraViewKt$FusionAICameraView$11$1$1$1", "$this$LaunchedEffect", "lastError", "ex", "settleMs", "maxBindAttempts", "attemptIndex", "$i$a$-repeat-FusionAICameraViewKt$FusionAICameraView$11$1$1", "attemptNumber", "$this$LaunchedEffect", "lastError", "bindError", "errorCode", "errorInfo", "settleMs", "maxBindAttempts", "$this$LaunchedEffect", "lastError", "bindError", "errorCode", "errorInfo", "settleMs", "maxBindAttempts"}, nl = {406, 457, 459, TypedValues.PositionType.TYPE_SIZE_PERCENT, 533, 539}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "I$0", "I$2", "I$3", "L$0", "L$1", "L$20", "L$21", "J$0", "I$0", "I$2", "I$3", "I$4", "L$0", "L$1", "L$20", "J$0", "I$0", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0"}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $bindGeneration$delegate;
    final /* synthetic */ MutableState<Long> $bindSettleDelayMs$delegate;
    final /* synthetic */ MutableState<Boolean> $captureEnabled$delegate;
    final /* synthetic */ FusionAICameraController $controller;
    final /* synthetic */ FusionAIDataDetectorFrameHandler $detectorFrameHandler;
    final /* synthetic */ MutableState<Boolean> $flashAvailable$delegate;
    final /* synthetic */ MutableState<Boolean> $flashEnabled$delegate;
    final /* synthetic */ FusionAICameraFrameHandler $frameHandler;
    final /* synthetic */ MutableState<Boolean> $hasShownBindError$delegate;
    final /* synthetic */ MutableState<Boolean> $isRecoveringFromCameraError$delegate;
    final /* synthetic */ MutableState<Integer> $lensFacing$delegate;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ MutableState<CameraPresentationError> $pendingCameraError$delegate;
    final /* synthetic */ MutableState<SurfaceRequest> $surfaceRequest$delegate;
    final /* synthetic */ MutableState<Boolean> $wasReleasedOnPause$delegate;
    final /* synthetic */ MutableState<Float> $zoomMax$delegate;
    final /* synthetic */ MutableState<Float> $zoomMin$delegate;
    final /* synthetic */ MutableState<Float> $zoomValue$delegate;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$19;
    Object L$2;
    Object L$20;
    Object L$21;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraRecoveryStrategy.values().length];
            try {
                iArr[CameraRecoveryStrategy.AUTO_RETRY_SLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraRecoveryStrategy.STOP_RETRYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraRecoveryStrategy.AUTO_RETRY_FAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraRecoveryStrategy.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewKt$FusionAICameraView$11$1(FusionAICameraController fusionAICameraController, MutableState<Boolean> mutableState, MutableState<SurfaceRequest> mutableState2, MutableState<Boolean> mutableState3, MutableState<Long> mutableState4, LifecycleOwner lifecycleOwner, FusionAICameraFrameHandler fusionAICameraFrameHandler, FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, MutableState<Integer> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<CameraPresentationError> mutableState8, MutableState<Integer> mutableState9, MutableState<Boolean> mutableState10, MutableState<Float> mutableState11, MutableState<Float> mutableState12, MutableState<Float> mutableState13, MutableState<Boolean> mutableState14, Continuation<? super FusionAICameraViewKt$FusionAICameraView$11$1> continuation) {
        super(2, continuation);
        this.$controller = fusionAICameraController;
        this.$isRecoveringFromCameraError$delegate = mutableState;
        this.$surfaceRequest$delegate = mutableState2;
        this.$captureEnabled$delegate = mutableState3;
        this.$bindSettleDelayMs$delegate = mutableState4;
        this.$lifecycleOwner = lifecycleOwner;
        this.$frameHandler = fusionAICameraFrameHandler;
        this.$detectorFrameHandler = fusionAIDataDetectorFrameHandler;
        this.$lensFacing$delegate = mutableState5;
        this.$flashEnabled$delegate = mutableState6;
        this.$flashAvailable$delegate = mutableState7;
        this.$pendingCameraError$delegate = mutableState8;
        this.$bindGeneration$delegate = mutableState9;
        this.$wasReleasedOnPause$delegate = mutableState10;
        this.$zoomMin$delegate = mutableState11;
        this.$zoomMax$delegate = mutableState12;
        this.$zoomValue$delegate = mutableState13;
        this.$hasShownBindError$delegate = mutableState14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FusionAICameraViewKt$FusionAICameraView$11$1 fusionAICameraViewKt$FusionAICameraView$11$1 = new FusionAICameraViewKt$FusionAICameraView$11$1(this.$controller, this.$isRecoveringFromCameraError$delegate, this.$surfaceRequest$delegate, this.$captureEnabled$delegate, this.$bindSettleDelayMs$delegate, this.$lifecycleOwner, this.$frameHandler, this.$detectorFrameHandler, this.$lensFacing$delegate, this.$flashEnabled$delegate, this.$flashAvailable$delegate, this.$pendingCameraError$delegate, this.$bindGeneration$delegate, this.$wasReleasedOnPause$delegate, this.$zoomMin$delegate, this.$zoomMax$delegate, this.$zoomValue$delegate, this.$hasShownBindError$delegate, continuation);
        fusionAICameraViewKt$FusionAICameraView$11$1.L$0 = obj;
        return fusionAICameraViewKt$FusionAICameraView$11$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$11$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:148:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:151:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:154:0x05fd A[Catch: Exception -> 0x05d6, CancellationException -> 0x0a8d, TRY_ENTER, TRY_LEAVE, TryCatch #29 {Exception -> 0x05d6, blocks: (B:145:0x05cd, B:154:0x05fd), top: B:341:0x05cd }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0605  */
    /* JADX WARN: Code duplicated, block: B:168:0x0656  */
    /* JADX WARN: Code duplicated, block: B:173:0x0662 A[Catch: Exception -> 0x0663, CancellationException -> 0x0a8d, TRY_LEAVE, TryCatch #20 {Exception -> 0x0663, blocks: (B:159:0x0608, B:171:0x065e, B:173:0x0662), top: B:324:0x065e }] */
    /* JADX WARN: Code duplicated, block: B:240:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:243:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:245:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:284:0x0584 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x02ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x058a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x065e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x05cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x0499  */
    /* JADX WARN: Code duplicated, block: B:94:0x049c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:243:0x0a22 -> B:244:0x0a31). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:245:0x0a52 -> B:246:0x0a81). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instruction units count: 3088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$11$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$0(MutableState mutableState, SurfaceRequest surfaceRequest) {
        mutableState.setValue(surfaceRequest);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$1(MutableState mutableState, MutableState mutableState2, SurfaceRequest surfaceRequest) {
        if (FusionAICameraViewKt.FusionAICameraView$lambda$8(mutableState) == surfaceRequest) {
            TracerKt.getTracerX().traceInfo("FusionAICameraView: active SurfaceRequest was cancelled by CameraX");
            mutableState.setValue(null);
            FusionAICameraViewKt.FusionAICameraView$lambda$12(mutableState2, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0$2(FusionAICameraController fusionAICameraController, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, CameraState cameraState) {
        if (cameraState.getType() != CameraState.Type.OPEN) {
            FusionAICameraViewKt.FusionAICameraView$lambda$12(mutableState, false);
        }
        CameraState.StateError error = cameraState.getError();
        if (error != null && !FusionAICameraViewKt.isTransientBindState(cameraState) && !FusionAICameraViewKt.FusionAICameraView$lambda$44(mutableState2)) {
            FusionAICameraViewKt.FusionAICameraView$lambda$45(mutableState2, true);
            CameraErrorInfo cameraErrorInfoCameraErrorInfoForCode = FusionAICameraViewKt.cameraErrorInfoForCode(error.getCode());
            TracerKt.getTracerX().traceWarning("FusionAICameraView: camera entered " + cameraState.getType() + " with error=" + error + " (code=" + error.getCode() + "). Resetting bindings.");
            fusionAICameraController.resetBindings(true);
            mutableState3.setValue(null);
            FusionAICameraViewKt.FusionAICameraView$lambda$21(mutableState4, false);
            FusionAICameraViewKt.FusionAICameraView$lambda$18(mutableState5, false);
            IllegalStateException cause = error.getCause();
            if (cause == null) {
                cause = new IllegalStateException("Camera entered " + cameraState.getType() + " with " + error);
            }
            mutableState6.setValue(new CameraPresentationError(cause, cameraErrorInfoCameraErrorInfoForCode.getUserMessage(), "Camera Error"));
            if (cameraErrorInfoCameraErrorInfoForCode.getRecovery() != CameraRecoveryStrategy.STOP_RETRYING) {
                FusionAICameraViewKt.FusionAICameraView$lambda$60(mutableState7, WhenMappings.$EnumSwitchMapping$0[cameraErrorInfoCameraErrorInfoForCode.getRecovery().ordinal()] == 1 ? 2000L : 500L);
                FusionAICameraViewKt.FusionAICameraView$lambda$36(mutableState8, FusionAICameraViewKt.FusionAICameraView$lambda$35(mutableState8) + 1);
            }
        }
        return Unit.INSTANCE;
    }
}
