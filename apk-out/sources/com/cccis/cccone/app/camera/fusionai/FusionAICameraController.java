package com.cccis.cccone.app.camera.fusionai;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.AudioManager;
import android.media.MediaActionSound;
import android.net.Uri;
import android.os.Looper;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraState;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.MeteringPoint;
import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceOrientedMeteringPointFactory;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Jp\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0-2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0-2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001e0-H\u0086@¢\u0006\u0002\u00101J$\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001b2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001e0-H\u0002J\b\u00104\u001a\u00020\u001eH\u0002J$\u00105\u001a\u00020\u001e2\f\u00106\u001a\b\u0012\u0004\u0012\u00020!072\f\u00108\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u000e\u00109\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010>J\u0006\u0010?\u001a\u00020(J\u000e\u0010@\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010:J\u000e\u0010A\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020CJ\u000e\u0010D\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020(J\u000e\u0010F\u001a\u00020\u001e2\u0006\u0010G\u001a\u00020\u0019J.\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020C2\u0006\u0010K\u001a\u00020C2\u0006\u0010L\u001a\u00020CH\u0086@¢\u0006\u0002\u0010MJ\u0016\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010QJ\u000e\u0010R\u001a\u00020\u001e2\u0006\u0010S\u001a\u00020(J\b\u0010T\u001a\u00020(H\u0002J\u0010\u0010U\u001a\u00020O2\u0006\u0010V\u001a\u00020WH\u0002J\u0018\u0010X\u001a\u00020O2\u0006\u0010Y\u001a\u00020O2\u0006\u0010Z\u001a\u00020WH\u0002J(\u0010[\u001a\u00020O2\u0006\u0010\\\u001a\u00020O2\u0006\u0010V\u001a\u00020W2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010]\u001a\u00020(H\u0002J\u0010\u0010^\u001a\u00020O2\u0006\u0010Y\u001a\u00020OH\u0002J \u0010_\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001b2\u0006\u0010`\u001a\u00020\u00152\u0006\u0010E\u001a\u00020(H\u0002J\u0006\u0010a\u001a\u00020\u001eJ\u000e\u0010b\u001a\u00020\u001e2\u0006\u0010c\u001a\u00020(J\u000e\u0010d\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010:J\u0016\u0010e\u001a\u00020\u001e2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001e0gH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00070\u0007¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FusionAICameraController;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mainExecutor", "Ljava/util/concurrent/Executor;", "Lorg/jspecify/annotations/NonNull;", "analysisExecutor", "Ljava/util/concurrent/ExecutorService;", "captureExecutor", "audioManager", "Landroid/media/AudioManager;", "shutterSound", "Landroid/media/MediaActionSound;", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "preview", "Landroidx/camera/core/Preview;", "imageCapture", "Landroidx/camera/core/ImageCapture;", "imageAnalysis", "Landroidx/camera/core/ImageAnalysis;", "targetRotation", "", "camera", "Landroidx/camera/core/Camera;", "firstFrameDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "", "cameraStateObserver", "Landroidx/lifecycle/Observer;", "Landroidx/camera/core/CameraState;", "bind", "Lcom/cccis/cccone/app/camera/fusionai/CameraBindResult;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "lensFacing", "flashEnabled", "", "frameHandlers", "", "Lcom/cccis/cccone/app/camera/fusionai/IFusionAICameraFrameHandler;", "onSurfaceRequested", "Lkotlin/Function1;", "Landroidx/camera/core/SurfaceRequest;", "onSurfaceRequestCancelled", "onCameraStateChanged", "(Landroidx/lifecycle/LifecycleOwner;IZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCameraState", "activeCamera", "clearCameraStateObserver", "removeObserverOnMain", "source", "Landroidx/lifecycle/LiveData;", "observer", "awaitFirstFrame", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitValidBinding", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasActiveCaptureBinding", "awaitCameraOpen", "setZoomRatio", "ratio", "", "setFlashEnabled", "enabled", "setTargetRotation", Key.ROTATION, "startFocusAt", "x", "y", "surfaceWidth", "surfaceHeight", "(FFFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "capturePhoto", "Landroid/graphics/Bitmap;", "currentLensFacing", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playShutterClick", "isShutterSoundOn", "isShutterSoundEnabled", "decodeSampledFallbackBitmap", "imagePath", "", "rotateBitmapIfNeeded", "bitmap", "path", "normalizeCapturedBitmap", "decodedBitmap", "applyExifRotation", "mirrorBitmap", "applyFlashState", "activeCapture", "dispose", "resetBindings", "clearProvider", "getCameraProvider", "runOnMainBlocking", "action", "Lkotlin/Function0;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraController {
    public static final int $stable = 8;
    private final ExecutorService analysisExecutor;
    private final AudioManager audioManager;
    private Camera camera;
    private ProcessCameraProvider cameraProvider;
    private Observer<CameraState> cameraStateObserver;
    private final ExecutorService captureExecutor;
    private final Context context;
    private CompletableDeferred<Unit> firstFrameDeferred;
    private ImageAnalysis imageAnalysis;
    private ImageCapture imageCapture;
    private final Executor mainExecutor;
    private Preview preview;
    private final MediaActionSound shutterSound;
    private int targetRotation;

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController", f = "FusionAICameraView.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1148, WindowSizeClass.WIDTH_DP_LARGE_LOWER_BOUND, 1217}, m = "bind", n = {"lifecycleOwner", "frameHandlers", "onSurfaceRequested", "onSurfaceRequestCancelled", "onCameraStateChanged", "lensFacing", "flashEnabled", "lifecycleOwner", "frameHandlers", "onSurfaceRequested", "onSurfaceRequestCancelled", "onCameraStateChanged", "provider", "firstFrameSignal", "previewUseCase", "imageCaptureUseCase", "imageAnalysisUseCase", "cameraSelector", "lensFacing", "flashEnabled", "lifecycleOwner", "frameHandlers", "onSurfaceRequested", "onSurfaceRequestCancelled", "onCameraStateChanged", "provider", "firstFrameSignal", "previewUseCase", "imageCaptureUseCase", "imageAnalysisUseCase", "cameraSelector", "boundCamera", "lensFacing", "flashEnabled"}, nl = {1149, 1211, 1221}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAICameraController.this.bind(null, 0, false, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$startFocusAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController", f = "FusionAICameraView.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1371}, m = "startFocusAt", n = {"activeCamera", "factory", "point", "action", "$this$startFocusAt_u24lambda_u240", "x", "y", "surfaceWidth", "surfaceHeight", "$i$a$-runCatching-FusionAICameraController$startFocusAt$2"}, nl = {1392}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "F$0", "F$1", "F$2", "F$3", "I$0"}, v = 2)
    static final class C08411 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        float F$3;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C08411(Continuation<? super C08411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAICameraController.this.startFocusAt(0.0f, 0.0f, 0.0f, 0.0f, this);
        }
    }

    public FusionAICameraController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Executor mainExecutor = ContextCompat.getMainExecutor(context);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        this.mainExecutor = mainExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.analysisExecutor = executorServiceNewSingleThreadExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.captureExecutor = executorServiceNewSingleThreadExecutor2;
        this.audioManager = (AudioManager) context.getSystemService(AudioManager.class);
        MediaActionSound mediaActionSound = new MediaActionSound();
        mediaActionSound.load(0);
        this.shutterSound = mediaActionSound;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0155  */
    /* JADX WARN: Code duplicated, block: B:33:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0291, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r5, r2) == r3) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bind(androidx.lifecycle.LifecycleOwner r23, int r24, boolean r25, java.util.List<? extends com.cccis.cccone.app.camera.fusionai.IFusionAICameraFrameHandler> r26, kotlin.jvm.functions.Function1<? super androidx.camera.core.SurfaceRequest, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super androidx.camera.core.SurfaceRequest, kotlin.Unit> r28, kotlin.jvm.functions.Function1<? super androidx.camera.core.CameraState, kotlin.Unit> r29, kotlin.coroutines.Continuation<? super com.cccis.cccone.app.camera.fusionai.CameraBindResult> r30) {
        /*
            Method dump skipped, instruction units count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraController.bind(androidx.lifecycle.LifecycleOwner, int, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1$0(Function1 function1, final Function1 function2, final SurfaceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.addRequestCancellationListener(new Executor() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new Runnable() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FusionAICameraController.bind$lambda$1$0$0(function2, request);
            }
        });
        function1.invoke(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1$0$0(Function1 function1, SurfaceRequest surfaceRequest) {
        Intrinsics.checkNotNull(surfaceRequest);
        function1.invoke(surfaceRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$0(CompletableDeferred completableDeferred, List list, ImageProxy imageProxy) throws Exception {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        ImageProxy imageProxy2 = imageProxy;
        try {
            ImageProxy imageProxy3 = imageProxy2;
            completableDeferred.complete(Unit.INSTANCE);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((IFusionAICameraFrameHandler) obj).canAcceptFrame()) {
                    arrayList.add(obj);
                }
            }
            ArrayList<IFusionAICameraFrameHandler> arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                AutoCloseableKt.closeFinally(imageProxy2, null);
                return;
            }
            for (IFusionAICameraFrameHandler iFusionAICameraFrameHandler : arrayList2) {
                Pair pairRequestedFrameSize = FusionAICameraViewKt.requestedFrameSize(iFusionAICameraFrameHandler, imageProxy3.getWidth(), imageProxy3.getHeight());
                FusionAICameraPreviewFrame fusionAIFrame$default = FusionAICameraFrameHandlerKt.toFusionAIFrame$default(imageProxy3, ((Number) pairRequestedFrameSize.component1()).intValue(), ((Number) pairRequestedFrameSize.component2()).intValue(), null, 4, null);
                if (fusionAIFrame$default != null) {
                    iFusionAICameraFrameHandler.onFrameReady(fusionAIFrame$default);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(imageProxy2, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(imageProxy2, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$bind$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController$bind$2", f = "FusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C08392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Camera $boundCamera;
        final /* synthetic */ boolean $flashEnabled;
        final /* synthetic */ ImageCapture $imageCaptureUseCase;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08392(Camera camera, ImageCapture imageCapture, boolean z, Continuation<? super C08392> continuation) {
            super(2, continuation);
            this.$boundCamera = camera;
            this.$imageCaptureUseCase = imageCapture;
            this.$flashEnabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraController.this.new C08392(this.$boundCamera, this.$imageCaptureUseCase, this.$flashEnabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FusionAICameraController.this.applyFlashState(this.$boundCamera, this.$imageCaptureUseCase, this.$flashEnabled);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void observeCameraState(Camera activeCamera, final Function1<? super CameraState, Unit> onCameraStateChanged) {
        clearCameraStateObserver();
        Observer<CameraState> observer = new Observer() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FusionAICameraController.observeCameraState$lambda$0(onCameraStateChanged, (CameraState) obj);
            }
        };
        this.cameraStateObserver = observer;
        activeCamera.getCameraInfo().getCameraState().observeForever(observer);
    }

    static final void observeCameraState$lambda$0(Function1 function1, CameraState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        function1.invoke(state);
    }

    private final void clearCameraStateObserver() {
        Camera camera = this.camera;
        Observer<CameraState> observer = this.cameraStateObserver;
        if (camera != null && observer != null) {
            LiveData<CameraState> cameraState = camera.getCameraInfo().getCameraState();
            Intrinsics.checkNotNullExpressionValue(cameraState, "getCameraState(...)");
            removeObserverOnMain(cameraState, observer);
        }
        this.cameraStateObserver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeObserverOnMain(final LiveData<CameraState> source, final Observer<CameraState> observer) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            source.removeObserver(observer);
        } else {
            this.mainExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    source.removeObserver(observer);
                }
            });
        }
    }

    public final Object awaitFirstFrame(Continuation<? super Unit> continuation) {
        CompletableDeferred<Unit> completableDeferred = this.firstFrameDeferred;
        if (completableDeferred == null) {
            throw new IllegalStateException("Camera preview frame wait requested before bind".toString());
        }
        Object objAwait = completableDeferred.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$awaitValidBinding$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController$awaitValidBinding$2", f = "FusionAICameraView.kt", i = {}, l = {1272, 1273}, m = "invokeSuspend", n = {}, nl = {1273, 1274}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        
            if (r4.this$0.awaitFirstFrame(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3d
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2f
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.cccis.cccone.app.camera.fusionai.FusionAICameraController r5 = com.cccis.cccone.app.camera.fusionai.FusionAICameraController.this
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r3
                java.lang.Object r5 = com.cccis.cccone.app.camera.fusionai.FusionAICameraController.access$awaitCameraOpen(r5, r1)
                if (r5 != r0) goto L2f
                goto L3c
            L2f:
                com.cccis.cccone.app.camera.fusionai.FusionAICameraController r5 = com.cccis.cccone.app.camera.fusionai.FusionAICameraController.this
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r2
                java.lang.Object r4 = r5.awaitFirstFrame(r1)
                if (r4 != r0) goto L3d
            L3c:
                return r0
            L3d:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object awaitValidBinding(long j, Continuation<? super Unit> continuation) {
        Object objWithTimeout = TimeoutKt.withTimeout(j, new AnonymousClass2(null), continuation);
        return objWithTimeout == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithTimeout : Unit.INSTANCE;
    }

    public final boolean hasActiveCaptureBinding() {
        CameraInfo cameraInfo;
        LiveData<CameraState> cameraState;
        CameraState value;
        Camera camera = this.camera;
        if (camera == null || this.imageCapture == null || this.preview == null) {
            return false;
        }
        return ((camera == null || (cameraInfo = camera.getCameraInfo()) == null || (cameraState = cameraInfo.getCameraState()) == null || (value = cameraState.getValue()) == null) ? null : value.getType()) == CameraState.Type.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.cccis.cccone.app.camera.fusionai.FusionAICameraController$awaitCameraOpen$3$observer$1] */
    public final Object awaitCameraOpen(Continuation<? super Unit> continuation) throws CameraBindException {
        Camera camera = this.camera;
        if (camera == null) {
            throw new IllegalStateException("Camera state wait requested before camera was bound".toString());
        }
        final LiveData<CameraState> cameraState = camera.getCameraInfo().getCameraState();
        Intrinsics.checkNotNullExpressionValue(cameraState, "getCameraState(...)");
        CameraState value = cameraState.getValue();
        if (value != null) {
            CameraState.StateError error = value.getError();
            if (value.getType() == CameraState.Type.OPEN) {
                return Unit.INSTANCE;
            }
            if (!FusionAICameraViewKt.isTransientBindState(value) && error != null) {
                throw new CameraBindException(error.getCode(), "Camera entered " + value.getType() + " during bind: " + error, error.getCause());
            }
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final ?? r3 = new Observer<CameraState>() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$awaitCameraOpen$3$observer$1
            @Override // androidx.lifecycle.Observer
            public void onChanged(CameraState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                CameraState.StateError error2 = state.getError();
                if (state.getType() != CameraState.Type.OPEN) {
                    if (FusionAICameraViewKt.isTransientBindState(state) || error2 == null) {
                        return;
                    }
                    this.this$0.removeObserverOnMain(cameraState, this);
                    if (cancellableContinuationImpl2.isActive()) {
                        CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(new CameraBindException(error2.getCode(), "Camera entered " + state.getType() + " during bind: " + error2, error2.getCause()))));
                        return;
                    }
                    return;
                }
                this.this$0.removeObserverOnMain(cameraState, this);
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<Unit> cancellableContinuation2 = cancellableContinuationImpl2;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation2.resumeWith(Result.m12054constructorimpl(Unit.INSTANCE));
                }
            }
        };
        cameraState.observeForever((Observer) r3);
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$awaitCameraOpen$3$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.this$0.removeObserverOnMain(cameraState, r3);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void setZoomRatio(float ratio) {
        CameraControl cameraControl;
        Camera camera = this.camera;
        if (camera == null || (cameraControl = camera.getCameraControl()) == null) {
            return;
        }
        cameraControl.setZoomRatio(ratio);
    }

    public final void setFlashEnabled(boolean enabled) {
        ImageCapture imageCapture;
        Camera camera = this.camera;
        if (camera == null || (imageCapture = this.imageCapture) == null) {
            return;
        }
        applyFlashState(camera, imageCapture, enabled);
    }

    public final void setTargetRotation(int rotation) {
        this.targetRotation = rotation;
        ImageCapture imageCapture = this.imageCapture;
        if (imageCapture != null) {
            imageCapture.setTargetRotation(rotation);
        }
        ImageAnalysis imageAnalysis = this.imageAnalysis;
        if (imageAnalysis != null) {
            imageAnalysis.setTargetRotation(rotation);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object startFocusAt(float f, float f2, float f3, float f4, Continuation<? super Boolean> continuation) {
        C08411 c08411;
        Object objM12054constructorimpl;
        if (continuation instanceof C08411) {
            c08411 = (C08411) continuation;
            if ((c08411.label & Integer.MIN_VALUE) != 0) {
                c08411.label -= Integer.MIN_VALUE;
            } else {
                c08411 = new C08411(continuation);
            }
        } else {
            c08411 = new C08411(continuation);
        }
        Object objWithContext = c08411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08411.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Camera camera = this.camera;
                if (camera == null) {
                    return Boxing.boxBoolean(false);
                }
                SurfaceOrientedMeteringPointFactory surfaceOrientedMeteringPointFactory = new SurfaceOrientedMeteringPointFactory(f3, f4);
                MeteringPoint meteringPointCreatePoint = surfaceOrientedMeteringPointFactory.createPoint(f, f2);
                Intrinsics.checkNotNullExpressionValue(meteringPointCreatePoint, "createPoint(...)");
                FocusMeteringAction focusMeteringActionBuild = new FocusMeteringAction.Builder(meteringPointCreatePoint).setAutoCancelDuration(3L, TimeUnit.SECONDS).build();
                Intrinsics.checkNotNullExpressionValue(focusMeteringActionBuild, "build(...)");
                Result.Companion companion = Result.INSTANCE;
                FusionAICameraController fusionAICameraController = this;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                FusionAICameraController$startFocusAt$2$1 fusionAICameraController$startFocusAt$2$1 = new FusionAICameraController$startFocusAt$2$1(camera, focusMeteringActionBuild, this, null);
                c08411.L$0 = SpillingKt.nullOutSpilledVariable(camera);
                c08411.L$1 = SpillingKt.nullOutSpilledVariable(surfaceOrientedMeteringPointFactory);
                c08411.L$2 = SpillingKt.nullOutSpilledVariable(meteringPointCreatePoint);
                c08411.L$3 = SpillingKt.nullOutSpilledVariable(focusMeteringActionBuild);
                c08411.L$4 = SpillingKt.nullOutSpilledVariable(this);
                c08411.F$0 = f;
                c08411.F$1 = f2;
                c08411.F$2 = f3;
                c08411.F$3 = f4;
                c08411.I$0 = 0;
                c08411.label = 1;
                objWithContext = BuildersKt.withContext(main, fusionAICameraController$startFocusAt$2$1, c08411);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = c08411.I$0;
                float f5 = c08411.F$3;
                float f6 = c08411.F$2;
                float f7 = c08411.F$1;
                float f8 = c08411.F$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            objM12054constructorimpl = Result.m12054constructorimpl(Boxing.boxBoolean(((Boolean) objWithContext).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m12060isFailureimpl(objM12054constructorimpl) ? Boxing.boxBoolean(false) : objM12054constructorimpl;
    }

    public final Object capturePhoto(final int i, Continuation<? super Bitmap> continuation) throws IOException {
        ImageCapture imageCapture = this.imageCapture;
        if (imageCapture == null) {
            throw new IllegalStateException("ImageCapture not initialized".toString());
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final File fileCreateTempFile = File.createTempFile("fusion_ai_camera_", ".jpg", this.context.getCacheDir());
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$capturePhoto$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                fileCreateTempFile.delete();
            }
        });
        ImageCapture.OutputFileOptions outputFileOptionsBuild = new ImageCapture.OutputFileOptions.Builder(fileCreateTempFile).build();
        Intrinsics.checkNotNullExpressionValue(outputFileOptionsBuild, "build(...)");
        imageCapture.m1077lambda$takePicture$2$androidxcameracoreImageCapture(outputFileOptionsBuild, this.captureExecutor, new ImageCapture.OnImageSavedCallback() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$capturePhoto$2$2
            @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
            public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
                Object objM12054constructorimpl;
                boolean z;
                Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
                try {
                    FusionAICameraController fusionAICameraController = this.this$0;
                    File file = fileCreateTempFile;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        FusionAICameraController$capturePhoto$2$2 fusionAICameraController$capturePhoto$2$2 = this;
                        objM12054constructorimpl = Result.m12054constructorimpl(ImageUtil.loadSampledDownImage(fusionAICameraController.context, Uri.fromFile(file), 2048, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                    }
                    File file2 = fileCreateTempFile;
                    FusionAICameraController fusionAICameraController2 = this.this$0;
                    Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
                    if (thM12057exceptionOrNullimpl == null) {
                        z = false;
                    } else {
                        TracerKt.getTracerX().traceWarning("FusionAICameraView: loadSampledDownImage failed for captured file, falling back to sampled BitmapFactory.decodeFile. path=" + file2.getAbsolutePath());
                        TracerKt.getTracerX().traceError("FusionAICameraView: sampled decode failure details", KMPErrorFactory.INSTANCE.createError(thM12057exceptionOrNullimpl));
                        String absolutePath = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        objM12054constructorimpl = fusionAICameraController2.decodeSampledFallbackBitmap(absolutePath);
                        z = true;
                    }
                    Intrinsics.checkNotNullExpressionValue(objM12054constructorimpl, "getOrElse(...)");
                    FusionAICameraController fusionAICameraController3 = this.this$0;
                    String absolutePath2 = fileCreateTempFile.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    Bitmap bitmapNormalizeCapturedBitmap = fusionAICameraController3.normalizeCapturedBitmap((Bitmap) objM12054constructorimpl, absolutePath2, i, z);
                    CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m12054constructorimpl(bitmapNormalizeCapturedBitmap));
                } catch (Throwable th2) {
                    try {
                        CancellableContinuation<Bitmap> cancellableContinuation2 = cancellableContinuationImpl2;
                        Result.Companion companion4 = Result.INSTANCE;
                        cancellableContinuation2.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(th2)));
                    } finally {
                        fileCreateTempFile.delete();
                    }
                }
            }

            @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
            public void onError(ImageCaptureException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                fileCreateTempFile.delete();
                CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl2;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(exception)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void playShutterClick(boolean isShutterSoundOn) {
        if (isShutterSoundEnabled() && isShutterSoundOn) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FusionAICameraController fusionAICameraController = this;
                this.shutterSound.play(0);
                Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final boolean isShutterSoundEnabled() {
        AudioManager audioManager = this.audioManager;
        Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getRingerMode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return false;
        }
        return numValueOf == null || numValueOf.intValue() != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap decodeSampledFallbackBitmap(String imagePath) {
        Object objM12054constructorimpl;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(imagePath, options);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = RangesKt.coerceAtLeast(ImageUtil.calculateInSampleSize(options.outWidth, options.outHeight, 2048, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT), 1);
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options2.inDither = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            FusionAICameraController fusionAICameraController = this;
            objM12054constructorimpl = Result.m12054constructorimpl(BitmapFactory.decodeFile(imagePath, options2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = null;
        }
        Bitmap bitmap = (Bitmap) objM12054constructorimpl;
        if (bitmap != null) {
            return bitmap;
        }
        TracerKt.getTracerX().traceWarning("FusionAICameraView: sampled BitmapFactory.decodeFile fallback failed, attempting full decode. path=" + imagePath);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(imagePath);
        if (bitmapDecodeFile != null) {
            return bitmapDecodeFile;
        }
        throw new IllegalStateException("Unable to decode captured image".toString());
    }

    private final Bitmap rotateBitmapIfNeeded(Bitmap bitmap, String path) {
        int attributeInt = new ExifInterface(path).getAttributeInt("Orientation", 1);
        Matrix matrix = new Matrix();
        switch (attributeInt) {
            case 2:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                break;
            case 4:
                matrix.postScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.postRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.postRotate(90.0f);
                break;
            case 7:
                matrix.postRotate(270.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.postRotate(270.0f);
                break;
            default:
                return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap normalizeCapturedBitmap(Bitmap decodedBitmap, String imagePath, int currentLensFacing, boolean applyExifRotation) {
        Bitmap bitmapRotateBitmapIfNeeded = applyExifRotation ? rotateBitmapIfNeeded(decodedBitmap, imagePath) : decodedBitmap;
        if (bitmapRotateBitmapIfNeeded != decodedBitmap) {
            FusionAICameraViewKt.safeRecycle(decodedBitmap);
        }
        if (currentLensFacing != 0) {
            return bitmapRotateBitmapIfNeeded;
        }
        Bitmap bitmapMirrorBitmap = mirrorBitmap(bitmapRotateBitmapIfNeeded);
        if (bitmapMirrorBitmap != bitmapRotateBitmapIfNeeded) {
            FusionAICameraViewKt.safeRecycle(bitmapRotateBitmapIfNeeded);
        }
        return bitmapMirrorBitmap;
    }

    private final Bitmap mirrorBitmap(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(-1.0f, 1.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyFlashState(Camera activeCamera, ImageCapture activeCapture, boolean enabled) {
        boolean zHasFlashUnit = activeCamera.getCameraInfo().hasFlashUnit();
        activeCapture.setFlashMode((enabled && zHasFlashUnit) ? 1 : 2);
        activeCamera.getCameraControl().enableTorch(enabled && zHasFlashUnit);
    }

    public final void dispose() {
        clearCameraStateObserver();
        runOnMainBlocking(new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraController.dispose$lambda$0(this.f$0);
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            FusionAICameraController fusionAICameraController = this;
            this.shutterSound.release();
            Result.m12054constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        this.preview = null;
        this.imageCapture = null;
        this.imageAnalysis = null;
        this.camera = null;
        this.cameraProvider = null;
        this.firstFrameDeferred = null;
        this.analysisExecutor.shutdownNow();
        this.captureExecutor.shutdownNow();
    }

    static final Unit dispose$lambda$0(FusionAICameraController fusionAICameraController) {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProcessCameraProvider processCameraProvider = fusionAICameraController.cameraProvider;
            if (processCameraProvider != null) {
                processCameraProvider.unbindAll();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m12054constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public final void resetBindings(boolean clearProvider) {
        clearCameraStateObserver();
        runOnMainBlocking(new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraController.resetBindings$lambda$0(this.f$0);
            }
        });
        this.preview = null;
        this.imageCapture = null;
        this.imageAnalysis = null;
        this.camera = null;
        this.firstFrameDeferred = null;
        if (clearProvider) {
            this.cameraProvider = null;
        }
    }

    static final Unit resetBindings$lambda$0(FusionAICameraController fusionAICameraController) {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProcessCameraProvider processCameraProvider = fusionAICameraController.cameraProvider;
            if (processCameraProvider != null) {
                processCameraProvider.unbindAll();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m12054constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$getCameraProvider$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraController$getCameraProvider$2", f = "FusionAICameraView.kt", i = {0, 0}, l = {1736}, m = "invokeSuspend", n = {"$this$withContext", "$i$f$suspendCancellableCoroutine"}, nl = {1736}, s = {"L$0", "I$0"}, v = 2)
    static final class C08402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProcessCameraProvider>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C08402(Continuation<? super C08402> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08402 c08402 = FusionAICameraController.this.new C08402(continuation);
            c08402.L$0 = obj;
            return c08402;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProcessCameraProvider> continuation) {
            return ((C08402) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FusionAICameraController fusionAICameraController = FusionAICameraController.this;
            this.L$0 = coroutineScope;
            this.L$1 = fusionAICameraController;
            this.I$0 = 0;
            this.label = 1;
            C08402 c08402 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c08402), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            final ListenableFuture<ProcessCameraProvider> companion = ProcessCameraProvider.INSTANCE.getInstance(fusionAICameraController.context);
            companion.addListener(new Runnable() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$getCameraProvider$2$1$1
                @Override // java.lang.Runnable
                public final void run() {
                    Object objM12054constructorimpl;
                    ListenableFuture<ProcessCameraProvider> listenableFuture = companion;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM12054constructorimpl = Result.m12054constructorimpl(listenableFuture.get());
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                    }
                    CancellableContinuation<ProcessCameraProvider> cancellableContinuation = cancellableContinuationImpl2;
                    if (Result.m12061isSuccessimpl(objM12054constructorimpl)) {
                        Result.Companion companion4 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl((ProcessCameraProvider) objM12054constructorimpl));
                    }
                    CancellableContinuation<ProcessCameraProvider> cancellableContinuation2 = cancellableContinuationImpl2;
                    Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
                    if (thM12057exceptionOrNullimpl != null) {
                        Result.Companion companion5 = Result.INSTANCE;
                        cancellableContinuation2.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(thM12057exceptionOrNullimpl)));
                    }
                }
            }, ContextCompat.getMainExecutor(fusionAICameraController.context));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(c08402);
            }
            return result == coroutine_suspended ? coroutine_suspended : result;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCameraProvider(Continuation<? super ProcessCameraProvider> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C08402(null), continuation);
    }

    private final void runOnMainBlocking(final Function0<Unit> action) {
        boolean zAwait;
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            action.invoke();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mainExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraController$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                FusionAICameraController.runOnMainBlocking$lambda$0(action, countDownLatch);
            }
        });
        try {
            zAwait = countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            TracerKt.getTracerX().traceWarning("FusionAICameraView: runOnMainBlocking interrupted while waiting for main thread action");
            Thread.currentThread().interrupt();
            zAwait = false;
        }
        if (zAwait) {
            return;
        }
        TracerKt.getTracerX().traceWarning("FusionAICameraView: runOnMainBlocking timed out after 2000ms waiting for main thread action; continuing without guarantee of completion");
    }

    static final void runOnMainBlocking$lambda$0(Function0 function0, CountDownLatch countDownLatch) {
        try {
            function0.invoke();
        } finally {
            countDownLatch.countDown();
        }
    }
}
