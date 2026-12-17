package com.cccis.cccone.app.camera.fusionai;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.OrientationEventListener;
import androidx.camera.compose.CameraXViewfinderKt;
import androidx.camera.core.CameraState;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.SurfaceRequest;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.FusionAIDataDetectorFrameHandler;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.AIModelResultInfo;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\u000fH\u0002\u001a\u0084\u0002\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152]\u0010\u0016\u001aY\b\u0001\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u001d¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u00172&\b\u0002\u0010!\u001a \b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\"2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010$2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00110&2\b\b\u0002\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u000e2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010$2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010$H\u0007¢\u0006\u0002\u0010,\u001a\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0001H\u0000\u001a\u0017\u00100\u001a\u0004\u0018\u00010\u00012\u0006\u00101\u001a\u000202H\u0000¢\u0006\u0002\u00103\u001a\f\u00104\u001a\u00020\u000e*\u000202H\u0002\u001a\f\u00105\u001a\u00020\u000e*\u000202H\u0002\u001a\u0018\u00106\u001a\u0004\u0018\u00010\u0018*\u0002072\b\b\u0002\u00108\u001a\u00020\u0001H\u0000\u001a\f\u00109\u001a\u00020\u0011*\u000207H\u0000\u001a,\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006@²\u0006\n\u0010A\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010CX\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010F\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020IX\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020IX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020IX\u008a\u008e\u0002²\u0006\f\u0010L\u001a\u0004\u0018\u00010MX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010Q\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010R\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010U\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020XX\u008a\u0084\u0002²\u0006\n\u0010Y\u001a\u00020ZX\u008a\u0084\u0002²\u0006\f\u0010[\u001a\u0004\u0018\u00010\u001dX\u008a\u0084\u0002²\u0006\f\u0010\\\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010]\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010_X\u008a\u008e\u0002²\u0006\n\u0010`\u001a\u00020aX\u008a\u008e\u0002"}, d2 = {"THUMBNAIL_JPEG_QUALITY", "", "FRONT_FLASH_PRE_CAPTURE_DELAY_MS", "", "FRONT_FLASH_FADE_OUT_DURATION_MS", "CAMERA_STARTUP_TIMEOUT_MS", "CAMERA_RETRY_DELAY_MS", "MANUAL_MODE_SWIPE_THRESHOLD", "Landroidx/compose/ui/unit/Dp;", "F", "FUSION_AI_CAPTURE_MAX_WIDTH", "FUSION_AI_CAPTURE_MAX_HEIGHT", "MAIN_THREAD_ACTION_TIMEOUT_MS", "isTransientBindState", "", "Landroidx/camera/core/CameraState;", "FusionAICameraView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "onPhotoCaptured", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "imageBytes", "thumbnailBytes", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "classificationResult", "Lkotlin/coroutines/Continuation;", "", "onDataDetectorFrame", "Lkotlin/Function2;", "onDataDetectorInactive", "Lkotlin/Function0;", "onThumbnailTapped", "Lkotlin/Function1;", "", "initialLensFacing", "isCameraSoundOn", "onDismissed", "onBeforeCapture", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "cameraErrorInfoForCode", "Lcom/cccis/cccone/app/camera/fusionai/CameraErrorInfo;", "code", "extractCameraErrorCode", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "(Ljava/lang/Throwable;)Ljava/lang/Integer;", "isInvalidCameraBindingError", "isCameraClosedCaptureError", "toJpegByteArray", "Landroid/graphics/Bitmap;", "quality", "safeRecycle", "requestedFrameSize", "Lkotlin/Pair;", "handler", "Lcom/cccis/cccone/app/camera/fusionai/IFusionAICameraFrameHandler;", "width", "height", "androidApp", "deviceCaptureRotation", "surfaceRequest", "Landroidx/camera/core/SurfaceRequest;", "captureEnabled", "lensFacing", "flashEnabled", "flashAvailable", "zoomValue", "", "zoomMin", "zoomMax", "pendingCameraError", "Lcom/cccis/cccone/app/camera/fusionai/CameraPresentationError;", "bindGeneration", "hasShownBindError", "shouldRebindOnStart", "isRecoveringFromCameraError", "isLifecycleStarted", "isCaptureInFlight", "pendingResetAfterCapture", "wasReleasedOnPause", "bindSettleDelayMs", "model", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "hudModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "viewModelPhotoClassificationResult", "photoClassificationResult", "isDataDetectorFrameHandlerActive", "focusBox", "Lcom/cccis/cccone/app/camera/fusionai/FocusBoxState;", "focusResult", "Lcom/cccis/cccone/app/camera/fusionai/FocusResult;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraViewKt {
    private static final long CAMERA_RETRY_DELAY_MS = 1500;
    private static final long CAMERA_STARTUP_TIMEOUT_MS = 2500;
    private static final int FRONT_FLASH_FADE_OUT_DURATION_MS = 120;
    private static final long FRONT_FLASH_PRE_CAPTURE_DELAY_MS = 80;
    private static final int FUSION_AI_CAPTURE_MAX_HEIGHT = 1536;
    private static final int FUSION_AI_CAPTURE_MAX_WIDTH = 2048;
    private static final long MAIN_THREAD_ACTION_TIMEOUT_MS = 2000;
    private static final float MANUAL_MODE_SWIPE_THRESHOLD = Dp.m9424constructorimpl(40.0f);
    private static final int THUMBNAIL_JPEG_QUALITY = 50;

    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FocusResult.values().length];
            try {
                iArr2[FocusResult.FOCUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[FocusResult.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[FocusResult.FOCUSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit FusionAICameraView$lambda$95(FusionAICameraViewModel fusionAICameraViewModel, Modifier modifier, Function4 function4, Function2 function2, Function0 function0, Function1 function1, int i, boolean z, Function0 function3, Function0 function5, int i2, int i3, Composer composer, int i4) {
        FusionAICameraView(fusionAICameraViewModel, modifier, function4, function2, function0, function1, i, z, function3, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTransientBindState(CameraState cameraState) {
        CameraState.StateError error = cameraState.getError();
        return error != null && error.getCause() == null && (cameraState.getType() == CameraState.Type.CLOSING || cameraState.getType() == CameraState.Type.CLOSED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$0$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16, types: [androidx.compose.runtime.SnapshotMutationPolicy, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r14v43 */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v1 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void FusionAICameraView(final com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r106, androidx.compose.ui.Modifier r107, final kotlin.jvm.functions.Function4<? super byte[], ? super byte[], ? super com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r108, kotlin.jvm.functions.Function2<? super byte[], ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r109, kotlin.jvm.functions.Function0<kotlin.Unit> r110, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r111, int r112, final boolean r113, kotlin.jvm.functions.Function0<kotlin.Unit> r114, kotlin.jvm.functions.Function0<java.lang.Boolean> r115, androidx.compose.runtime.Composer r116, final int r117, final int r118) {
        /*
            Method dump skipped, instruction units count: 4717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt.FusionAICameraView(com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, int, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FusionAICameraView$lambda$2(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$3(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$3$1$orientationListener$1] */
    public static final DisposableEffectResult FusionAICameraView$lambda$6$0(Context context, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Context applicationContext = context.getApplicationContext();
        final ?? r3 = new OrientationEventListener(applicationContext) { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$3$1$orientationListener$1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int orientation) {
                int i;
                if (orientation == -1) {
                    return;
                }
                MutableState<Integer> mutableState2 = mutableState;
                if (45 <= orientation && orientation < 135) {
                    i = 3;
                } else if (135 > orientation || orientation >= 225) {
                    i = (225 > orientation || orientation >= 315) ? 0 : 1;
                } else {
                    i = 2;
                }
                FusionAICameraViewKt.FusionAICameraView$lambda$3(mutableState2, i);
            }
        };
        if (r3.canDetectOrientation()) {
            r3.enable();
        }
        return new DisposableEffectResult() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$lambda$6$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                disable();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceRequest FusionAICameraView$lambda$8(MutableState<SurfaceRequest> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FusionAICameraView$lambda$14(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void FusionAICameraView$lambda$15(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$17(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final float FusionAICameraView$lambda$23(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$24(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FusionAICameraView$lambda$26(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$27(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FusionAICameraView$lambda$29(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$30(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CameraPresentationError FusionAICameraView$lambda$32(MutableState<CameraPresentationError> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FusionAICameraView$lambda$35(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$36(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$38(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FusionAICameraView$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$44(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$47(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FusionAICameraView$lambda$48(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FusionAICameraView$lambda$50(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$53(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$54(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FusionAICameraView$lambda$56(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FusionAICameraView$lambda$57(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long FusionAICameraView$lambda$59(MutableState<Long> mutableState) {
        return mutableState.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$60(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoClassificationResult FusionAICameraView$lambda$65(MutableState<PhotoClassificationResult> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean FusionAICameraView$lambda$68(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FusionAICameraView$lambda$69(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final FocusBoxState FusionAICameraView$lambda$71(MutableState<FocusBoxState> mutableState) {
        return mutableState.getValue();
    }

    private static final FocusResult FusionAICameraView$lambda$74(MutableState<FocusResult> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$82$0(FusionAICameraViewModel fusionAICameraViewModel, AIModelResultInfo aiModelResultInfo, byte[] imageBytes) {
        Intrinsics.checkNotNullParameter(aiModelResultInfo, "aiModelResultInfo");
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        fusionAICameraViewModel.onPhotoClassified(aiModelResultInfo.getResult(), imageBytes);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$updateAutoLabelFrameHandlerState(FusionAICameraFrameHandler fusionAICameraFrameHandler, FusionAICameraModel fusionAICameraModel) {
        fusionAICameraFrameHandler.setActive(fusionAICameraModel.isDetecting());
        fusionAICameraFrameHandler.setMLModelIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$updateDataDetectorFrameHandlerState(Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> function2, FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, Function0<Unit> function0, MutableState<Boolean> mutableState, FusionAICameraModel fusionAICameraModel, FusionAICameraHUDModel fusionAICameraHUDModel) {
        boolean z = (fusionAICameraModel.resolveDataDetectorClassifications(fusionAICameraModel.detectorTriggerClassification(fusionAICameraHUDModel), fusionAICameraHUDModel).isEmpty() || !fusionAICameraModel.isPreviewing() || fusionAICameraModel.isRetakeMode() || function2 == null || !fusionAICameraModel.getAreDetectorEnginesReady()) ? false : true;
        fusionAIDataDetectorFrameHandler.setActive(z);
        if (FusionAICameraView$lambda$68(mutableState) != z) {
            FusionAICameraView$lambda$69(mutableState, z);
            if (z || function0 == null) {
                return;
            }
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$releaseBindingsAfterStop(FusionAICameraController fusionAICameraController, MutableState<SurfaceRequest> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
        fusionAICameraController.resetBindings(true);
        mutableState.setValue(null);
        FusionAICameraView$lambda$12(mutableState2, false);
        FusionAICameraView$lambda$21(mutableState3, false);
        FusionAICameraView$lambda$18(mutableState4, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult FusionAICameraView$lambda$90$0(final LifecycleOwner lifecycleOwner, final MutableState mutableState, final FusionAICameraController fusionAICameraController, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, final MutableState mutableState8, final MutableState mutableState9, final MutableState mutableState10, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                FusionAICameraViewKt.FusionAICameraView$lambda$90$0$0(mutableState, fusionAICameraController, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$lambda$90$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$lambda$90$0$0(MutableState mutableState, FusionAICameraController fusionAICameraController, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            if (FusionAICameraView$lambda$50(mutableState)) {
                return;
            }
            FusionAICameraView$releaseBindingsAfterStop(fusionAICameraController, mutableState2, mutableState3, mutableState4, mutableState5);
            FusionAICameraView$lambda$57(mutableState6, true);
            return;
        }
        if (i == 2) {
            if (FusionAICameraView$lambda$56(mutableState6)) {
                FusionAICameraView$lambda$57(mutableState6, false);
                FusionAICameraView$lambda$36(mutableState7, FusionAICameraView$lambda$35(mutableState7) + 1);
                return;
            }
            return;
        }
        if (i == 3) {
            FusionAICameraView$lambda$48(mutableState8, true);
            FusionAICameraView$lambda$57(mutableState6, false);
            if (FusionAICameraView$lambda$53(mutableState9) || !FusionAICameraView$lambda$41(mutableState10)) {
                return;
            }
            FusionAICameraView$lambda$42(mutableState10, false);
            FusionAICameraView$lambda$36(mutableState7, FusionAICameraView$lambda$35(mutableState7) + 1);
            return;
        }
        if (i != 4) {
            return;
        }
        FusionAICameraView$lambda$48(mutableState8, false);
        FusionAICameraView$lambda$12(mutableState3, false);
        if (FusionAICameraView$lambda$50(mutableState)) {
            TracerKt.getTracerX().traceInfo("FusionAICameraView: lifecycle stopped during active capture, deferring camera teardown until capture finishes");
            FusionAICameraView$lambda$54(mutableState9, true);
        } else if (FusionAICameraView$lambda$56(mutableState6)) {
            TracerKt.getTracerX().traceInfo("FusionAICameraView: lifecycle stopped after pause-release, skipping duplicate release");
        } else {
            TracerKt.getTracerX().traceInfo("FusionAICameraView: lifecycle stopped, releasing camera bindings");
            FusionAICameraView$releaseBindingsAfterStop(fusionAICameraController, mutableState2, mutableState3, mutableState4, mutableState5);
        }
        FusionAICameraView$lambda$42(mutableState10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FusionAICameraView$onCapturePhoto(CoroutineScope coroutineScope, FusionAICameraController fusionAICameraController, FusionAICameraFrameHandler fusionAICameraFrameHandler, Animatable<Float, AnimationVector1D> animatable, boolean z, FusionAICameraViewModel fusionAICameraViewModel, Function0<Boolean> function0, MutableState<Boolean> mutableState, MutableState<SurfaceRequest> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<CameraPresentationError> mutableState5, MutableState<Integer> mutableState6, MutableState<Boolean> mutableState7, MutableState<Integer> mutableState8, MutableState<Boolean> mutableState9, MutableState<Integer> mutableState10, Animatable<Float, AnimationVector1D> animatable2, MutableState<PhotoClassificationResult> mutableState11, State<FusionAICameraModel> state, Function4<? super byte[], ? super byte[], ? super PhotoClassificationResult, ? super Continuation<? super Boolean>, ? extends Object> function4, MutableState<Boolean> mutableState12, MutableState<Boolean> mutableState13, MutableState<Boolean> mutableState14) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FusionAICameraViewKt$FusionAICameraView$onCapturePhoto$1(fusionAICameraController, fusionAICameraFrameHandler, animatable, z, coroutineScope, fusionAICameraViewModel, function0, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, animatable2, mutableState11, state, function4, mutableState12, mutableState13, mutableState14, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$0(final boolean z, final State state, final FusionAICameraViewModel fusionAICameraViewModel, State state2, CoroutineScope coroutineScope, FusionAICameraController fusionAICameraController, Animatable animatable, Animatable animatable2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, State state3, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        Float f;
        Object obj;
        float f2;
        float f3;
        final Animatable animatable3;
        long jColor;
        CoroutineScope coroutineScope2 = coroutineScope;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C799@36520L234,805@36838L871,820@37754L1915,793@36202L3485:FusionAICameraView.kt#taq6j");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1213025400, i2, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraView.<anonymous>.<anonymous> (FusionAICameraView.kt:790)");
            }
            float fM9377getMaxWidthimpl = Constraints.m9377getMaxWidthimpl(BoxWithConstraints.mo1938getConstraintsmsEJaDk());
            float fM9376getMaxHeightimpl = Constraints.m9376getMaxHeightimpl(BoxWithConstraints.mo1938getConstraintsmsEJaDk());
            SurfaceRequest surfaceRequestFusionAICameraView$lambda$8 = FusionAICameraView$lambda$8(mutableState);
            Intrinsics.checkNotNull(surfaceRequestFusionAICameraView$lambda$8);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            float f4 = MANUAL_MODE_SWIPE_THRESHOLD;
            ComposerKt.sourceInformationMarkerStart(composer, 1781287618, "CC(remember):FusionAICameraView.kt#9igjgp");
            boolean zChanged = composer.changed(z) | composer.changed(state) | composer.changedInstance(fusionAICameraViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FusionAICameraViewKt.FusionAICameraView$lambda$94$0$0$0(z, fusionAICameraViewModel, state, ((Boolean) obj2).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM10626horizontalSwipePassthroughlG28NQ4 = HorizontalSwipePassthroughViewKt.m10626horizontalSwipePassthroughlG28NQ4(modifierFillMaxSize$default, f4, (Function1) objRememberedValue);
            Float fValueOf = Float.valueOf(FusionAICameraView$lambda$26(mutableState2));
            Float fValueOf2 = Float.valueOf(FusionAICameraView$lambda$29(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1781298431, "CC(remember):FusionAICameraView.kt#9igjgp");
            boolean zChanged2 = composer.changed(state2) | composer.changedInstance(coroutineScope2) | composer.changedInstance(fusionAICameraController);
            FusionAICameraViewKt$FusionAICameraView$13$1$2$1 fusionAICameraViewKt$FusionAICameraView$13$1$2$1RememberedValue = composer.rememberedValue();
            if (zChanged2 || fusionAICameraViewKt$FusionAICameraView$13$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                f = fValueOf2;
                obj = null;
                FusionAICameraViewKt$FusionAICameraView$13$1$2$1 fusionAICameraViewKt$FusionAICameraView$13$1$2$1 = new FusionAICameraViewKt$FusionAICameraView$13$1$2$1(state2, coroutineScope2, mutableState2, mutableState3, mutableState4, fusionAICameraController);
                coroutineScope2 = coroutineScope2;
                fusionAICameraViewKt$FusionAICameraView$13$1$2$1RememberedValue = fusionAICameraViewKt$FusionAICameraView$13$1$2$1;
                composer.updateRememberedValue(fusionAICameraViewKt$FusionAICameraView$13$1$2$1RememberedValue);
            } else {
                f = fValueOf2;
                obj = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM10626horizontalSwipePassthroughlG28NQ4, fValueOf, f, (PointerInputEventHandler) fusionAICameraViewKt$FusionAICameraView$13$1$2$1RememberedValue);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1781328787, "CC(remember):FusionAICameraView.kt#9igjgp");
            boolean zChanged3 = composer.changed(fM9377getMaxWidthimpl) | composer.changed(fM9376getMaxHeightimpl) | composer.changedInstance(coroutineScope2) | composer.changedInstance(animatable) | composer.changedInstance(fusionAICameraController);
            FusionAICameraViewKt$FusionAICameraView$13$1$3$1 fusionAICameraViewKt$FusionAICameraView$13$1$3$1RememberedValue = composer.rememberedValue();
            if (zChanged3 || fusionAICameraViewKt$FusionAICameraView$13$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                FusionAICameraViewKt$FusionAICameraView$13$1$3$1 fusionAICameraViewKt$FusionAICameraView$13$1$3$1 = new FusionAICameraViewKt$FusionAICameraView$13$1$3$1(fM9377getMaxWidthimpl, fM9376getMaxHeightimpl, coroutineScope2, mutableState5, mutableState6, animatable, fusionAICameraController);
                f2 = fM9377getMaxWidthimpl;
                f3 = fM9376getMaxHeightimpl;
                animatable3 = animatable;
                fusionAICameraViewKt$FusionAICameraView$13$1$3$1RememberedValue = fusionAICameraViewKt$FusionAICameraView$13$1$3$1;
                composer.updateRememberedValue(fusionAICameraViewKt$FusionAICameraView$13$1$3$1RememberedValue);
            } else {
                f3 = fM9376getMaxHeightimpl;
                f2 = fM9377getMaxWidthimpl;
                animatable3 = animatable;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CameraXViewfinderKt.CameraXViewfinder(surfaceRequestFusionAICameraView$lambda$8, SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, unit, (PointerInputEventHandler) fusionAICameraViewKt$FusionAICameraView$13$1$3$1RememberedValue), null, null, null, null, composer, 0, 60);
            FocusBoxState focusBoxStateFusionAICameraView$lambda$71 = FusionAICameraView$lambda$71(mutableState5);
            if (focusBoxStateFusionAICameraView$lambda$71 != null) {
                composer.startReplaceGroup(-611356754);
                ComposerKt.sourceInformation(composer, "857@39926L7,869@40763L31,871@40888L31,867@40678L334");
                float fM9424constructorimpl = Dp.m9424constructorimpl(50.0f);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer);
                float fMo1631toPx0680j_4 = ((Density) objConsume).mo1631toPx0680j_4(fM9424constructorimpl);
                float f5 = fMo1631toPx0680j_4 / 2.0f;
                final int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(Float.intBitsToFloat((int) (focusBoxStateFusionAICameraView$lambda$71.m10604getTapOffsetF1C5BW0() >> 32)) - f5), 0, MathKt.roundToInt(RangesKt.coerceAtLeast(f2 - fMo1631toPx0680j_4, 0.0f)));
                final int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(Float.intBitsToFloat((int) (focusBoxStateFusionAICameraView$lambda$71.m10604getTapOffsetF1C5BW0() & 4294967295L)) - f5), 0, MathKt.roundToInt(RangesKt.coerceAtLeast(f3 - fMo1631toPx0680j_4, 0.0f)));
                int i3 = WhenMappings.$EnumSwitchMapping$1[FusionAICameraView$lambda$74(mutableState6).ordinal()];
                if (i3 == 1) {
                    jColor = ColorKt.Color(4278241363L);
                } else if (i3 == 2) {
                    jColor = ColorKt.Color(4294945600L);
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jColor = Color.INSTANCE.m6624getWhite0d7_KjU();
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1781423191, "CC(remember):FusionAICameraView.kt#9igjgp");
                boolean zChanged4 = composer.changed(iCoerceIn) | composer.changed(iCoerceIn2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FusionAICameraViewKt.FusionAICameraView$lambda$94$0$4$0(iCoerceIn, iCoerceIn2, (Density) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(OffsetKt.offset(companion, (Function1) objRememberedValue2), fM9424constructorimpl);
                ComposerKt.sourceInformationMarkerStart(composer, 1781427191, "CC(remember):FusionAICameraView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(animatable3);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FusionAICameraViewKt.FusionAICameraView$lambda$94$0$5$0(animatable3, (GraphicsLayerScope) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BoxKt.Box(BorderKt.m1467borderxT4_qwU$default(GraphicsLayerModifierKt.graphicsLayer(modifierM2090size3ABfNKs, (Function1) objRememberedValue3), Dp.m9424constructorimpl(1.0f), jColor, null, 4, null), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-610192022);
                composer.endReplaceGroup();
            }
            if (FusionAICameraView$lambda$62(state3).isCameraGridVisible()) {
                composer.startReplaceGroup(-610046198);
                ComposerKt.sourceInformation(composer, "878@41189L280");
                FusionAICameraHudViewKt.m10607CameraGridViewuDo3WH8(3, 3, 2.0f, Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj), composer, 28086, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-609738678);
                composer.endReplaceGroup();
            }
            if (((Number) animatable2.getValue()).floatValue() > 0.0f) {
                composer.startReplaceGroup(-609576300);
                ComposerKt.sourceInformation(composer, "889@41665L206");
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), ((Number) animatable2.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-609339894);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$0$0$0(boolean z, FusionAICameraViewModel fusionAICameraViewModel, State state, boolean z2) {
        if (z && !FusionAICameraView$lambda$61(state).isRetakeMode()) {
            fusionAICameraViewModel.onManualSwipeGesture(z2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$0$5$0(Animatable animatable, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(((Number) animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$2$0(FusionAIDataDetectorFrameHandler fusionAIDataDetectorFrameHandler, Function0 function0, Function0 function1, MutableState mutableState) {
        fusionAIDataDetectorFrameHandler.setActive(false);
        FusionAICameraView$lambda$69(mutableState, false);
        if (function0 != null) {
            function0.invoke();
        }
        if (function1 != null) {
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$4$0(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, FusionAICameraController fusionAICameraController) {
        if (FusionAICameraView$lambda$20(mutableState)) {
            FusionAICameraView$lambda$18(mutableState2, !FusionAICameraView$lambda$17(mutableState2));
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FusionAICameraViewKt$FusionAICameraView$13$5$1$1(fusionAICameraController, mutableState2, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$5$0(CoroutineScope coroutineScope, MutableState mutableState, FusionAICameraController fusionAICameraController, float f) {
        FusionAICameraView$lambda$24(mutableState, f);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FusionAICameraViewKt$FusionAICameraView$13$6$1$1(fusionAICameraController, f, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$6$0(CoroutineScope coroutineScope, FusionAICameraController fusionAICameraController, FusionAICameraFrameHandler fusionAICameraFrameHandler, Animatable animatable, boolean z, FusionAICameraViewModel fusionAICameraViewModel, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, Animatable animatable2, MutableState mutableState11, State state, Function4 function4, MutableState mutableState12, MutableState mutableState13, MutableState mutableState14) {
        FusionAICameraView$onCapturePhoto(coroutineScope, fusionAICameraController, fusionAICameraFrameHandler, animatable, z, fusionAICameraViewModel, function0, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, animatable2, mutableState11, state, function4, mutableState12, mutableState13, mutableState14);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraView$lambda$94$7$0(MutableState mutableState) {
        FusionAICameraView$lambda$15(mutableState, FusionAICameraView$lambda$14(mutableState) == 1 ? 0 : 1);
        return Unit.INSTANCE;
    }

    public static final CameraErrorInfo cameraErrorInfoForCode(int i) {
        switch (i) {
            case 1:
                return new CameraErrorInfo("Too many camera apps are running. Please close other camera apps and try again.", CameraRecoveryStrategy.AUTO_RETRY_SLOW);
            case 2:
                return new CameraErrorInfo("Camera is in use by another app. Please close it and try again.", CameraRecoveryStrategy.AUTO_RETRY_SLOW);
            case 3:
                return new CameraErrorInfo("Camera encountered a temporary error. Reinitializing.", CameraRecoveryStrategy.AUTO_RETRY_FAST);
            case 4:
                return new CameraErrorInfo("This camera configuration is not supported on your device.", CameraRecoveryStrategy.STOP_RETRYING);
            case 5:
                return new CameraErrorInfo("Camera has been disabled by your device's security policy.", CameraRecoveryStrategy.STOP_RETRYING);
            case 6:
                return new CameraErrorInfo("A fatal camera error occurred. Please close the camera and restart the app.", CameraRecoveryStrategy.STOP_RETRYING);
            case 7:
                return new CameraErrorInfo("Camera is unavailable while Do Not Disturb mode is active.", CameraRecoveryStrategy.STOP_RETRYING);
            default:
                return new CameraErrorInfo("Camera failed to start. Please close and reopen the camera.", CameraRecoveryStrategy.UNKNOWN);
        }
    }

    public static final Integer extractCameraErrorCode(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(error, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewKt.extractCameraErrorCode$lambda$0((Throwable) obj);
            }
        }), new Function1<Object, Boolean>() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$extractCameraErrorCode$$inlined$filterIsInstance$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof CameraBindException);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        CameraBindException cameraBindException = (CameraBindException) SequencesKt.firstOrNull(sequenceFilter);
        if (cameraBindException != null) {
            return Integer.valueOf(cameraBindException.getErrorCode());
        }
        return null;
    }

    static final Throwable extractCameraErrorCode$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInvalidCameraBindingError(Throwable th) {
        return StringsKt.contains((CharSequence) SequencesKt.joinToString$default(SequencesKt.mapNotNull(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewKt.isInvalidCameraBindingError$lambda$0((Throwable) obj);
            }
        }), new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewKt.isInvalidCameraBindingError$lambda$1((Throwable) obj);
            }
        }), " | ", null, null, 0, null, null, 62, null), (CharSequence) "Not bound to a valid Camera", true);
    }

    static final Throwable isInvalidCameraBindingError$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    static final String isInvalidCameraBindingError$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isCameraClosedCaptureError(Throwable th) {
        String message;
        return (th instanceof ImageCaptureException) && (message = th.getMessage()) != null && StringsKt.contains((CharSequence) message, (CharSequence) "Camera is closed", true);
    }

    public static /* synthetic */ byte[] toJpegByteArray$default(Bitmap bitmap, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 90;
        }
        return toJpegByteArray(bitmap, i);
    }

    public static final byte[] toJpegByteArray(Bitmap bitmap, int i) {
        Object objM12054constructorimpl;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                objM12054constructorimpl = Result.m12054constructorimpl(byteArray);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th3));
        }
        return (byte[]) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    public static final void safeRecycle(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Integer, Integer> requestedFrameSize(IFusionAICameraFrameHandler iFusionAICameraFrameHandler, int i, int i2) {
        Integer requestedFrameEdge = iFusionAICameraFrameHandler.getRequestedFrameEdge();
        if (requestedFrameEdge != null) {
            int iIntValue = requestedFrameEdge.intValue();
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
        }
        Integer maxFrameEdge = iFusionAICameraFrameHandler.getMaxFrameEdge();
        if (maxFrameEdge != null) {
            float fMin = Math.min(1.0f, maxFrameEdge.intValue() / Math.max(i, i2));
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(i * fMin), 1)), Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(i2 * fMin), 1)));
        }
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult FusionAICameraView$lambda$5$0(final FusionAICameraController fusionAICameraController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$lambda$5$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                fusionAICameraController.dispose();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset FusionAICameraView$lambda$94$0$4$0(int i, int i2, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m9543boximpl(IntOffset.m9546constructorimpl((((long) i2) & 4294967295L) | (((long) i) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAICameraModel FusionAICameraView$lambda$61(State<FusionAICameraModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAICameraHUDModel FusionAICameraView$lambda$62(State<FusionAICameraHUDModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhotoClassificationResult FusionAICameraView$lambda$63(State<PhotoClassificationResult> state) {
        return state.getValue();
    }
}
