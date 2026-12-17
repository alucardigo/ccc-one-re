package com.cccis.framework.camera.core.camera1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Size;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;
import com.cccis.framework.camera.core.BaseCameraController;
import com.cccis.framework.camera.core.CCCCameraException;
import com.cccis.framework.camera.core.CameraCaptureState;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.FocusLockResult;
import com.cccis.framework.camera.core.IBlockingCamera;
import com.cccis.framework.camera.core.ICamera;
import com.cccis.framework.camera.core.ICameraControllerDelegate;
import com.cccis.framework.camera.core.ICameraPermissionDelegate;
import com.cccis.framework.camera.core.ICameraSettings;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.core.camera1.blocking.BlockingCamera1;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.HiResTimer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: Camera1Controller.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B/\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0)H\u0002J\n\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u000f\u0010,\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010-J\u0012\u0010.\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J \u00101\u001a\u00020'2\u0006\u00102\u001a\u00020\u001d2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010)H\u0016J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u00020+H\u0016J\b\u00106\u001a\u00020\u001aH\u0016J\u0010\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u001aH\u0016J\u000e\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020'H\u0002J\u0010\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u00020:H\u0002J\u000e\u0010?\u001a\u00020@H\u0082@¢\u0006\u0002\u0010;J&\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020@0GH\u0002J&\u0010H\u001a\u00020'2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020@0GH\u0002J\u0010\u0010I\u001a\u00020'2\u0006\u0010J\u001a\u00020KH\u0002J\b\u0010L\u001a\u00020'H\u0002J\b\u0010M\u001a\u00020'H\u0002J'\u0010N\u001a\u00020'2\u0006\u0010O\u001a\u00020\u001a2\u0006\u0010P\u001a\u00020\u001d2\b\u0010Q\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010RJ\u0010\u0010S\u001a\u00020'2\u0006\u0010T\u001a\u00020\u001dH\u0016J\u0010\u0010U\u001a\u00020'2\u0006\u0010V\u001a\u00020\u001aH\u0016J\u001c\u0010W\u001a\u00020\u001a2\n\u0010X\u001a\u00060YR\u00020C2\u0006\u0010Z\u001a\u00020\u001aH\u0002J\b\u0010[\u001a\u00020'H\u0002J\b\u0010\\\u001a\u00020CH\u0002J\u001a\u0010]\u001a\u00020'2\u0006\u0010^\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010CH\u0016J\b\u0010_\u001a\u00020'H\u0002J\u001a\u0010`\u001a\u00020'2\u0006\u0010a\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010CH\u0016J\u0012\u0010b\u001a\u0004\u0018\u00010c2\u0006\u0010d\u001a\u00020eH\u0016JO\u0010h\u001a\u00020'2\u0006\u0010O\u001a\u00020\u001a2\u0010\b\u0002\u0010i\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010)2\u001a\b\u0002\u0010j\u001a\u0014\u0012\b\u0012\u00060lj\u0002`m\u0012\u0004\u0012\u00020'\u0018\u00010k2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0002\u0010nJ\"\u0010o\u001a\u00020'2\u0006\u0010p\u001a\u00020\u001a2\u0006\u00103\u001a\u00020\u001d2\b\u0010\u0013\u001a\u0004\u0018\u00010CH\u0016Jb\u0010w\u001a\u00020'\"\b\b\u0000\u0010x*\u00020y2\u0006\u0010z\u001a\u0002Hx2\u0014\u0010i\u001a\u0010\u0012\u0004\u0012\u00020'\u0018\u00010)j\u0004\u0018\u0001`{2*\u0010j\u001a&\u0012\u0013\u0012\u00110|¢\u0006\f\b}\u0012\b\b~\u0012\u0004\b\b(\u007f\u0012\u0004\u0012\u00020'\u0018\u00010kj\u0005\u0018\u0001`\u0080\u0001H\u0016¢\u0006\u0003\u0010\u0081\u0001J!\u0010\u0082\u0001\u001a\u00020'\"\b\b\u0000\u0010x*\u00020y2\u0006\u0010z\u001a\u0002HxH\u0016¢\u0006\u0003\u0010\u0083\u0001J]\u0010\u0084\u0001\u001a\u00020'\"\b\b\u0000\u0010x*\u00020y2\u0006\u0010z\u001a\u0002Hx2\u0011\b\u0002\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010)2\u001b\b\u0002\u0010\u0086\u0001\u001a\u0014\u0012\b\u0012\u00060lj\u0002`m\u0012\u0004\u0012\u00020'\u0018\u00010k2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0003\u0010\u0087\u0001J\u0012\u0010\u0088\u0001\u001a\u00020'2\u0007\u0010\u0089\u0001\u001a\u00020\u001aH\u0002J\u0012\u0010\u008a\u0001\u001a\u00020'2\u0007\u0010\u008b\u0001\u001a\u00020\u001aH\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010f\u001a\u00020gX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010q\u001a\u0004\u0018\u00010rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010v¨\u0006\u008c\u0001"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/Camera1Controller;", "Lcom/cccis/framework/camera/core/BaseCameraController;", "Landroid/hardware/Camera$OnZoomChangeListener;", "Landroid/hardware/Camera$AutoFocusMoveCallback;", "Landroid/hardware/Camera$AutoFocusCallback;", "context", "Landroid/content/Context;", "delegate", "Lcom/cccis/framework/camera/core/ICameraControllerDelegate;", "appSettings", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "permissionDelegate", "Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/camera/core/ICameraControllerDelegate;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;Lcom/cccis/framework/core/android/security/IPermissionManager;Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;)V", "getContext", "()Landroid/content/Context;", "camera", "Lcom/cccis/framework/camera/core/IBlockingCamera;", "getCamera", "()Lcom/cccis/framework/camera/core/IBlockingCamera;", "setCamera", "(Lcom/cccis/framework/camera/core/IBlockingCamera;)V", "currentRotation", "", "Ljava/lang/Integer;", "isZooming", "", "orientationListener", "Landroid/view/OrientationEventListener;", "resetAutofocusJob", "Lkotlinx/coroutines/Job;", "androidCamera", "Lcom/cccis/framework/camera/core/camera1/IAndroidCamera1;", "isCameraWideAngle", "()Z", "detectWideAngleCamera", "", "completed", "Lkotlin/Function0;", "getPreviewSize", "Landroid/util/Size;", "getCameraOrientation", "()Ljava/lang/Integer;", "setFocusRegion", "region", "Landroid/graphics/Rect;", "stopPreviewAsync", "releaseCam", "stopped", "setPreviewSize", "previewSize", "getCameraId", "restoreCameraId", "id", "takePhoto", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onBeforeTakePhoto", "onAfterTakePhoto", "result", "tryLockFocus", "Lcom/cccis/framework/camera/core/FocusLockResult;", "lockFocusByAF", "cam", "Landroid/hardware/Camera;", "settings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "continuation", "Lkotlin/coroutines/Continuation;", "lockFocusByContinuousAF", "resetContinousAutoFocusAsync", "delayMs", "", "resetContinuousAFInternal", "initializeCameraOrientation", "onCameraOpened", "cameraId", "isFlashSupported", "shouldResetZoom", "(IZLjava/lang/Boolean;)V", "onCameraPreviewingStateChanged", "isPreviewing", "setExposureCompensation", "exposureCompensation", "clampExposureCompensation", "params", "Landroid/hardware/Camera$Parameters;", "value", "beginAutoFocus", "getCamera1OrThrow", "onAutoFocus", FirebaseAnalytics.Param.SUCCESS, "cancelAutoFocus", "onAutoFocusMoving", "start", "setZoomLevel", "", "zoomLevel", "", "isSwitchingCameras", "Ljava/util/concurrent/atomic/AtomicBoolean;", "switchCameraAsync", "onCompleted", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;)V", "onZoomChange", "zoomValue", "previewSurface", "Landroid/view/SurfaceView;", "getPreviewSurface", "()Landroid/view/SurfaceView;", "setPreviewSurface", "(Landroid/view/SurfaceView;)V", "switchFrontOrBackCamera", "TPreviewLayer", "Landroid/view/View;", "previewLayer", "Lcom/cccis/framework/core/common/callbacks/OnComplete;", "", "Lkotlin/ParameterName;", "name", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "openCamera", "(Landroid/view/View;)V", "openCameraAsync", "opened", "failed", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/Boolean;)V", "updateCameraOrientation", "orientation", "setCameraImageRotation", Key.ROTATION, "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Camera1Controller extends BaseCameraController implements Camera.OnZoomChangeListener, Camera.AutoFocusMoveCallback, Camera.AutoFocusCallback {
    private final IAndroidCamera1 androidCamera;
    private final ApplicationSettingsService appSettings;
    private IBlockingCamera camera;
    private final Context context;
    private Integer currentRotation;
    private final AtomicBoolean isSwitchingCameras;
    private boolean isZooming;
    private OrientationEventListener orientationListener;
    private final ICameraPermissionDelegate permissionDelegate;
    private final IPermissionManager permissionManager;
    private SurfaceView previewSurface;
    private Job resetAutofocusJob;

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.Camera1Controller$takePhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Camera1Controller.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.Camera1Controller", f = "Camera1Controller.kt", i = {}, l = {Token.LETEXPR}, m = "takePhoto", n = {}, nl = {Token.DEBUGGER}, s = {}, v = 2)
    static final class C12621 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12621(Continuation<? super C12621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Camera1Controller.this.takePhoto(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Camera1Controller(Context context, ICameraControllerDelegate delegate, ApplicationSettingsService appSettings, IPermissionManager permissionManager, ICameraPermissionDelegate permissionDelegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(appSettings, "appSettings");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(permissionDelegate, "permissionDelegate");
        this.context = context;
        this.appSettings = appSettings;
        this.permissionManager = permissionManager;
        this.permissionDelegate = permissionDelegate;
        this.camera = new BlockingCamera1(context, this, 0);
        IBlockingCamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.IAndroidCamera1");
        this.androidCamera = (IAndroidCamera1) camera;
        this.orientationListener = new OrientationEventListener(context) { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int orientation) {
                Camera1Controller.this.updateCameraOrientation(orientation);
            }
        };
        this.isSwitchingCameras = new AtomicBoolean(false);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController
    protected IBlockingCamera getCamera() {
        return this.camera;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController
    protected void setCamera(IBlockingCamera iBlockingCamera) {
        Intrinsics.checkNotNullParameter(iBlockingCamera, "<set-?>");
        this.camera = iBlockingCamera;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public boolean isCameraWideAngle() {
        int androidCameraId = this.androidCamera.getCameraId();
        Integer wideAngleCameraId = Camera1Manager.INSTANCE.getWideAngleCameraId();
        return wideAngleCameraId != null && androidCameraId == wideAngleCameraId.intValue();
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.Camera1Controller$detectWideAngleCamera$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Camera1Controller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.Camera1Controller$detectWideAngleCamera$1", f = "Camera1Controller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12601(Function0<Unit> function0, Continuation<? super C12601> continuation) {
            super(2, continuation);
            this.$completed = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Camera1Controller.this.new C12601(this.$completed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Camera1Manager.INSTANCE.setWideAngleCameraId((Integer) Camera1Controller.this.appSettings.getSetting("WIDE_ANGLE_CAMERA_ID"));
                if (Camera1Manager.INSTANCE.getWideAngleCameraId() == null) {
                    HiResTimer hiResTimer = new HiResTimer();
                    hiResTimer.start();
                    Integer numDetectWideAngleCamera = new Camera1Manager().detectWideAngleCamera();
                    int iIntValue = numDetectWideAngleCamera != null ? numDetectWideAngleCamera.intValue() : -1;
                    Camera1Controller.this.appSettings.setSetting("WIDE_ANGLE_CAMERA_ID", Boxing.boxInt(iIntValue));
                    hiResTimer.stop();
                    Tracer.traceDebug("Wide Angle CameraId is " + iIntValue + ".  Took " + hiResTimer.elapsedMillis() + " ms to detect", new Object[0]);
                }
                this.$completed.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void detectWideAngleCamera(Function0<Unit> completed) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12601(completed, null), 3, null);
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public Size getPreviewSize() {
        return getCamera().getPreviewSize();
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public Integer getCameraOrientation() {
        if (this.currentRotation == null) {
            initializeCameraOrientation();
        }
        return this.currentRotation;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setFocusRegion(final Rect region) {
        if (getCamera().isCameraStateReady() && region != null && getCameraSettings().isAutoFocusSupported() && getCameraSettings().isAFAreasSupported()) {
            ICamera camera = getCamera();
            Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
            if (((CCCCamera1) camera).getIsPreviewing()) {
                try {
                    Camera camera1OrThrow = getCamera1OrThrow();
                    ICamera camera2 = getCamera();
                    Intrinsics.checkNotNull(camera2, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
                    SurfaceView surfaceView = ((CCCCamera1) camera2).getSurfaceView();
                    Intrinsics.checkNotNull(surfaceView);
                    final List listListOf = CollectionsKt.listOf(new Camera.Area(CameraUtil.INSTANCE.convertTouchRegionToCameraCoordinates(region, new Size(surfaceView.getWidth(), surfaceView.getHeight())), 1000));
                    this.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Camera1Controller.setFocusRegion$lambda$0(listListOf, this, (Camera.Parameters) obj);
                        }
                    }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Camera1Controller.setFocusRegion$lambda$1(this.f$0, region, (Camera.Parameters) obj);
                        }
                    });
                    camera1OrThrow.cancelAutoFocus();
                    camera1OrThrow.autoFocus(this);
                    resetContinousAutoFocusAsync(5000L);
                } catch (Exception e) {
                    Tracer.traceError(new CCCCameraException("Failed to set Focus Region to: (" + region.toShortString() + "}", e, null, 4, null), "Unable to set Focus Region", new Object[0]);
                }
            }
        }
    }

    static final Unit setFocusRegion$lambda$0(List list, Camera1Controller camera1Controller, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getSupportedFocusModes().contains(DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
            params.setFocusMode(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        }
        params.setFocusAreas(list);
        if (camera1Controller.getCameraSettings().isAFMeteringSupported()) {
            params.setMeteringAreas(list);
        }
        return Unit.INSTANCE;
    }

    static final Unit setFocusRegion$lambda$1(Camera1Controller camera1Controller, Rect rect, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        camera1Controller.getCamera().setFocusAtRegion(rect);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraController
    public void stopPreviewAsync(boolean releaseCam, Function0<Unit> stopped) {
        Job job = this.resetAutofocusJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        super.stopPreviewAsync(releaseCam, stopped);
    }

    static final Unit setPreviewSize$lambda$0(Size size, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPreviewSize(size.getWidth(), size.getHeight());
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setPreviewSize(final Size previewSize) {
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        try {
            IAndroidCamera1.applyParameters$default(this.androidCamera, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.setPreviewSize$lambda$0(previewSize, (Camera.Parameters) obj);
                }
            }, null, 2, null);
        } catch (Exception e) {
            CCCCameraException cCCCameraException = new CCCCameraException("Failed to set the PreviewSize to (w=" + previewSize.getWidth() + " h=" + previewSize.getHeight() + ")", e, null, 4, null);
            int cameraId = getCameraId();
            StringBuilder sb = new StringBuilder("Unable to set the PreviewSize.  camId: ");
            sb.append(cameraId);
            Tracer.traceError(cCCCameraException, sb.toString(), new Object[0]);
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public int getCameraId() {
        return this.androidCamera.getCameraId();
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void restoreCameraId(int id) {
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        ((CCCCamera1) camera).setCameraId(id);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.IBlockingCameraController
    public Object takePhoto(Continuation<? super TakePhotoResult> continuation) {
        C12621 c12621;
        if (continuation instanceof C12621) {
            c12621 = (C12621) continuation;
            if ((c12621.label & Integer.MIN_VALUE) != 0) {
                c12621.label -= Integer.MIN_VALUE;
            } else {
                c12621 = new C12621(continuation);
            }
        } else {
            c12621 = new C12621(continuation);
        }
        Object objTakePhoto = c12621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12621.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTakePhoto);
            onBeforeTakePhoto();
            c12621.label = 1;
            objTakePhoto = super.takePhoto(c12621);
            if (objTakePhoto == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objTakePhoto);
        }
        TakePhotoResult takePhotoResult = (TakePhotoResult) objTakePhoto;
        onAfterTakePhoto(takePhotoResult);
        return takePhotoResult;
    }

    private final void onBeforeTakePhoto() {
        Tracer.traceInfo("Start Taking a photo", new Object[0]);
        Integer num = this.currentRotation;
        if (num != null) {
            setCameraImageRotation(num.intValue());
        }
    }

    private final void onAfterTakePhoto(TakePhotoResult result) {
        Tracer.traceInfo("Finished Taking a photo", new Object[0]);
        resetContinousAutoFocusAsync(0L);
        setExposureCompensation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object tryLockFocus(Continuation<? super FocusLockResult> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation safeContinuation2 = safeContinuation;
        Tracer.traceDebugC("CAMERA", "Trying to Lock Focus...", new Object[0]);
        Camera camera1OrThrow = getCamera1OrThrow();
        ICameraSettings cameraSettings = getCameraSettings();
        Camera.Area area = camera1OrThrow.getParameters().getFocusAreas() != null ? camera1OrThrow.getParameters().getFocusAreas().get(0) : null;
        Tracer.traceDebugC("CAMERA", "Locking Focus: current FocusMode is " + camera1OrThrow.getParameters().getFocusMode() + ", focusRegion is " + area, new Object[0]);
        String focusMode = camera1OrThrow.getParameters().getFocusMode();
        if (Intrinsics.areEqual(focusMode, "continuous-picture")) {
            lockFocusByContinuousAF(camera1OrThrow, cameraSettings, safeContinuation2);
        } else if (Intrinsics.areEqual(focusMode, DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
            lockFocusByAF(camera1OrThrow, cameraSettings, safeContinuation2);
        } else {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m12054constructorimpl(new FocusLockResult(null, !cameraSettings.isAutoFocusSupported())));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    private final void lockFocusByAF(Camera cam, final ICameraSettings settings, final Continuation<? super FocusLockResult> continuation) {
        final HiResTimer hiResTimer = new HiResTimer();
        hiResTimer.start();
        cam.cancelAutoFocus();
        cam.autoFocus(new Camera.AutoFocusCallback() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda12
            @Override // android.hardware.Camera.AutoFocusCallback
            public final void onAutoFocus(boolean z, Camera camera) {
                Camera1Controller.lockFocusByAF$lambda$0(hiResTimer, continuation, settings, z, camera);
            }
        });
    }

    static final void lockFocusByAF$lambda$0(HiResTimer hiResTimer, Continuation continuation, ICameraSettings iCameraSettings, boolean z, Camera camera) {
        hiResTimer.stop();
        Tracer.traceDebugC("CAMERA", "Took " + hiResTimer.elapsedMillis() + "ms to Lock Focus", new Object[0]);
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m12054constructorimpl(new FocusLockResult(Boolean.valueOf(z), iCameraSettings.isAutoFocusSupported() ^ true)));
    }

    private final void lockFocusByContinuousAF(final Camera cam, final ICameraSettings settings, final Continuation<? super FocusLockResult> continuation) {
        final HiResTimer hiResTimer = new HiResTimer();
        hiResTimer.start();
        cam.cancelAutoFocus();
        cam.autoFocus(new Camera.AutoFocusCallback() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda21
            @Override // android.hardware.Camera.AutoFocusCallback
            public final void onAutoFocus(boolean z, Camera camera) {
                Camera1Controller.lockFocusByContinuousAF$lambda$0(hiResTimer, settings, continuation, this, cam, z, camera);
            }
        });
    }

    static final void lockFocusByContinuousAF$lambda$0(HiResTimer hiResTimer, final ICameraSettings iCameraSettings, final Continuation continuation, Camera1Controller camera1Controller, final Camera camera, boolean z, Camera camera2) {
        hiResTimer.stop();
        Tracer.traceDebugC("CAMERA", "Took " + hiResTimer.elapsedMillis() + "ms to Lock Focus", new Object[0]);
        if (z || !iCameraSettings.isAutoFocusSupported()) {
            Tracer.traceDebugC("CAMERA", "Camera has a sharp focus.", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl(new FocusLockResult(Boolean.valueOf(z), !iCameraSettings.isAutoFocusSupported())));
        } else if (iCameraSettings.isAutoFocusSupported()) {
            Tracer.traceDebugC("CAMERA", "Camera does not have a sharp focus.  We are going to try to gain a better focus now...", new Object[0]);
            camera1Controller.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.lockFocusByContinuousAF$lambda$0$0((Camera.Parameters) obj);
                }
            }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.lockFocusByContinuousAF$lambda$0$1(camera, continuation, iCameraSettings, (Camera.Parameters) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lockFocusByContinuousAF$lambda$0$0(Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.setFocusMode(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lockFocusByContinuousAF$lambda$0$1(Camera camera, final Continuation continuation, final ICameraSettings iCameraSettings, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda10
            @Override // android.hardware.Camera.AutoFocusCallback
            public final void onAutoFocus(boolean z, Camera camera2) {
                Camera1Controller.lockFocusByContinuousAF$lambda$0$1$0(continuation, iCameraSettings, z, camera2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lockFocusByContinuousAF$lambda$0$1$0(Continuation continuation, ICameraSettings iCameraSettings, boolean z, Camera camera) {
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m12054constructorimpl(new FocusLockResult(Boolean.valueOf(z), !iCameraSettings.isAutoFocusSupported())));
    }

    private final void resetContinousAutoFocusAsync(long delayMs) {
        Tracer.traceInfo("resetContinousAutoFocusAsync", new Object[0]);
        Job job = this.resetAutofocusJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.resetAutofocusJob = BuildersKt__Builders_commonKt.launch$default(Camera1ControllerKt.asCoroutineScope(getCamera()), null, null, new C12611(delayMs, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.Camera1Controller$resetContinousAutoFocusAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Camera1Controller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.Camera1Controller$resetContinousAutoFocusAsync$1", f = "Camera1Controller.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, nl = {273}, s = {}, v = 2)
    static final class C12611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayMs;
        int label;
        final /* synthetic */ Camera1Controller this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12611(long j, Camera1Controller camera1Controller, Continuation<? super C12611> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = camera1Controller;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12611(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(this.$delayMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Job job = this.this$0.resetAutofocusJob;
                if (job != null && !job.isCancelled()) {
                    this.this$0.resetContinuousAFInternal();
                }
            } catch (CancellationException e) {
                Tracer.traceWarning("Failed to reset continuous auto-focus.  " + e.getLocalizedMessage(), new Object[0]);
            } catch (Exception e2) {
                Tracer.traceError(e2, "Failed to reset continuous auto-focus.  camId: " + this.this$0.getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetContinuousAFInternal() {
        Tracer.traceInfo("resetContinuousAFInternal", new Object[0]);
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        if (((CCCCamera1) camera).getIsPreviewing()) {
            try {
                Tracer.traceDebugC("CAMERA", "Applying default FocusAreas...", new Object[0]);
                final ICameraSettings cameraSettings = getCameraSettings();
                this.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Camera1Controller.resetContinuousAFInternal$lambda$0(cameraSettings, (Camera.Parameters) obj);
                    }
                }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Camera1Controller.resetContinuousAFInternal$lambda$1(this.f$0, (Camera.Parameters) obj);
                    }
                });
                getDelegate().onAutoFocusReset();
                beginAutoFocus();
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to resume continuous auto-focus.  camId: " + getCameraId(), new Object[0]);
            }
        }
    }

    static final Unit resetContinuousAFInternal$lambda$0(ICameraSettings iCameraSettings, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (iCameraSettings.isAFAreasSupported()) {
            params.setFocusAreas(null);
        }
        if (iCameraSettings.isAFMeteringSupported()) {
            params.setMeteringAreas(null);
        }
        return Unit.INSTANCE;
    }

    static final Unit resetContinuousAFInternal$lambda$1(Camera1Controller camera1Controller, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        camera1Controller.getCamera().setFocusAtRegion(null);
        return Unit.INSTANCE;
    }

    private final void initializeCameraOrientation() {
        IBlockingCamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.IAndroidCamera1");
        int androidCameraId = ((IAndroidCamera1) camera).getCameraId();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(androidCameraId, cameraInfo);
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        final int orientation = com.cccis.framework.camera.core.camera2.CameraUtil.INSTANCE.getOrientation(cameraInfo.orientation, ((Activity) context).getWindowManager().getDefaultDisplay().getRotation());
        this.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Camera1Controller.initializeCameraOrientation$lambda$0(orientation, (Camera.Parameters) obj);
            }
        }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Camera1Controller.initializeCameraOrientation$lambda$1(this.f$0, orientation, (Camera.Parameters) obj);
            }
        });
    }

    static final Unit initializeCameraOrientation$lambda$0(int i, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.setRotation(i);
        Tracer.traceInfo("Camera initialized with rotation=" + i, new Object[0]);
        return Unit.INSTANCE;
    }

    static final Unit initializeCameraOrientation$lambda$1(Camera1Controller camera1Controller, int i, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        camera1Controller.currentRotation = Integer.valueOf(i);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraCallback
    public void onCameraOpened(int cameraId, boolean isFlashSupported, Boolean shouldResetZoom) {
        super.onCameraOpened(cameraId, isFlashSupported, shouldResetZoom);
        IBlockingCamera camera = getCamera();
        IAndroidCamera1 iAndroidCamera1 = camera instanceof IAndroidCamera1 ? (IAndroidCamera1) camera : null;
        Camera cameraInstance = iAndroidCamera1 != null ? iAndroidCamera1.getCamera() : null;
        if (cameraInstance != null) {
            cameraInstance.setZoomChangeListener(this);
        }
        initializeCameraOrientation();
        setFlashMode(getCamera().getFlashMode());
        setExposureCompensation(0);
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraCallback
    public void onCameraPreviewingStateChanged(boolean isPreviewing) {
        OrientationEventListener orientationEventListener = this.orientationListener;
        if (!isPreviewing) {
            if (orientationEventListener != null) {
                orientationEventListener.disable();
                return;
            }
            return;
        }
        if (orientationEventListener != null) {
            orientationEventListener.enable();
        }
        ICameraSettings cameraSettings = getCameraSettings();
        Intrinsics.checkNotNull(cameraSettings, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.Camera1Settings");
        if (((Camera1Settings) cameraSettings).getHasAutoFocus()) {
            try {
                beginAutoFocus();
            } catch (CCCCameraException e) {
                Tracer.traceError(e, "Failed to start auto-focusing after camera preview state changed to previewing.  camId: " + getCameraId(), new Object[0]);
            }
        }
        getDelegate().onCameraCaptureStateChanged(CameraCaptureState.Previewing);
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setExposureCompensation(final int exposureCompensation) {
        try {
            this.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.setExposureCompensation$lambda$0(this.f$0, exposureCompensation, (Camera.Parameters) obj);
                }
            }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.setExposureCompensation$lambda$1((Camera.Parameters) obj);
                }
            });
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to set Exposure Compensation to " + exposureCompensation + ".  camId: " + getCameraId(), new Object[0]);
        }
    }

    static final Unit setExposureCompensation$lambda$0(Camera1Controller camera1Controller, int i, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.setExposureCompensation(camera1Controller.clampExposureCompensation(params, i));
        return Unit.INSTANCE;
    }

    static final Unit setExposureCompensation$lambda$1(Camera.Parameters updatedParams) {
        Intrinsics.checkNotNullParameter(updatedParams, "updatedParams");
        Tracer.traceDebugC("CAMERA", "Exposure Compensation set to " + updatedParams.getExposureCompensation(), new Object[0]);
        return Unit.INSTANCE;
    }

    private final int clampExposureCompensation(Camera.Parameters params, int value) {
        int minExposureCompensation = params.getMinExposureCompensation();
        int maxExposureCompensation = params.getMaxExposureCompensation();
        if (value >= minExposureCompensation) {
            minExposureCompensation = value;
        }
        return value > maxExposureCompensation ? maxExposureCompensation : minExposureCompensation;
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.Camera1Controller$beginAutoFocus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Camera1Controller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.Camera1Controller$beginAutoFocus$1", f = "Camera1Controller.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, nl = {395}, s = {}, v = 2)
    static final class C12591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12591(Continuation<? super C12591> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Camera1Controller.this.new C12591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(350L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            try {
                Tracer.traceInfo("Starting AutoFocus...", new Object[0]);
                Camera1Controller.this.cancelAutoFocus();
                IAndroidCamera1 iAndroidCamera1 = Camera1Controller.this.androidCamera;
                final Camera1Controller camera1Controller = Camera1Controller.this;
                Function1<? super Camera.Parameters, Unit> function1 = new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$beginAutoFocus$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Camera1Controller.C12591.invokeSuspend$lambda$0(camera1Controller, (Camera.Parameters) obj2);
                    }
                };
                final Camera1Controller camera1Controller2 = Camera1Controller.this;
                iAndroidCamera1.applyParameters(function1, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$beginAutoFocus$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Camera1Controller.C12591.invokeSuspend$lambda$1(camera1Controller2, (Camera.Parameters) obj2);
                    }
                });
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("Failed to begin AutoFocus", e, null, 4, null), "An error occurred while starting AF.  camId: " + Camera1Controller.this.getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$0(Camera1Controller camera1Controller, Camera.Parameters parameters) {
            Tracer.traceDebugC("CAMERA", "FocusMode is " + parameters.getFocusMode(), new Object[0]);
            if (!camera1Controller.getCamera().isCameraStateReady()) {
                return Unit.INSTANCE;
            }
            if (parameters.getSupportedFocusModes().contains("continuous-picture")) {
                camera1Controller.getCamera1OrThrow().setAutoFocusMoveCallback(camera1Controller);
                parameters.setFocusMode("continuous-picture");
            } else if (parameters.getSupportedFocusModes().contains(DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                parameters.setFocusMode(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
            } else {
                Tracer.traceWarning("CAMERA", "AutoFocus mode is not supported on this device");
            }
            Tracer.traceDebugC("CAMERA", "FocusMode changed to " + parameters.getFocusMode(), new Object[0]);
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$1(Camera1Controller camera1Controller, Camera.Parameters parameters) {
            if (Intrinsics.areEqual(parameters.getFocusMode(), DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                Tracer.traceDebugC("CAMERA", "Camera AutoFocus() invoked", new Object[0]);
                if (camera1Controller.getCamera().isCameraStateReady()) {
                    camera1Controller.getCamera1OrThrow().autoFocus(camera1Controller);
                    Tracer.traceDebugC("CAMERA", "Installed camera AF callback", new Object[0]);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void beginAutoFocus() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12591(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Camera getCamera1OrThrow() {
        Camera cameraInstance;
        IBlockingCamera camera = getCamera();
        IAndroidCamera1 iAndroidCamera1 = camera instanceof IAndroidCamera1 ? (IAndroidCamera1) camera : null;
        if (iAndroidCamera1 == null || (cameraInstance = iAndroidCamera1.getCamera()) == null) {
            throw new IllegalStateException("Camera has not been open and cannot be used at this time");
        }
        return cameraInstance;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean success, Camera camera) {
        CameraFocusState cameraFocusState = success ? CameraFocusState.Focused : CameraFocusState.FocusFailed;
        ICamera camera2 = getCamera();
        Intrinsics.checkNotNull(camera2, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        ((CCCCamera1) camera2).notifyOnFocusChanged(cameraFocusState);
        Tracer.traceDebugC("CAMERA", "Auto-focus state changed to " + cameraFocusState, new Object[0]);
        if (cameraFocusState == CameraFocusState.Focused) {
            cancelAutoFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelAutoFocus() {
        if (getCamera().isCameraStateReady()) {
            try {
                getCamera1OrThrow().cancelAutoFocus();
                Tracer.traceDebugC("CAMERA", "Cancelled auto-focus", new Object[0]);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to cancel auto-focus.  camId: " + getCameraId(), new Object[0]);
            }
        }
    }

    @Override // android.hardware.Camera.AutoFocusMoveCallback
    public void onAutoFocusMoving(boolean start, Camera camera) {
        CameraFocusState cameraFocusState = start ? CameraFocusState.Focusing : CameraFocusState.Focused;
        ICamera camera2 = getCamera();
        Intrinsics.checkNotNull(camera2, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        ((CCCCamera1) camera2).notifyOnFocusChanged(cameraFocusState);
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public String setZoomLevel(final float zoomLevel) {
        Tracer.traceDebug("zoomLevel " + zoomLevel + " requested...", new Object[0]);
        if (Intrinsics.areEqual(getLastRequestedZoomLevel(), zoomLevel) || this.isZooming || !getCameraSettings().isZoomSupported()) {
            return null;
        }
        if (!getCamera().isCameraStateReady()) {
            Tracer.traceInfo("Camera has been released before setting zoom.  Aborting.", new Object[0]);
            return null;
        }
        final boolean z = getCameraSettings().isWideAngleLensSupported() && this.androidCamera.getCameraId() != 1;
        Integer wideAngleCameraId = Camera1Manager.INSTANCE.getWideAngleCameraId();
        boolean z2 = zoomLevel == 0.0f && z;
        if (!z2) {
            setLastRequestedZoomLevel(Float.valueOf(zoomLevel));
        }
        try {
            if (z2 && wideAngleCameraId != null) {
                if (this.androidCamera.getCameraId() != wideAngleCameraId.intValue()) {
                    switchCameraAsync$default(this, wideAngleCameraId.intValue(), new Function0() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Camera1Controller.setZoomLevel$lambda$2(z, this);
                        }
                    }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Camera1Controller.setZoomLevel$lambda$3(this.f$0, (Exception) obj);
                        }
                    }, null, 8, null);
                }
                return null;
            }
            int androidCameraId = this.androidCamera.getCameraId();
            if (wideAngleCameraId != null && androidCameraId == wideAngleCameraId.intValue()) {
                Tracer.traceDebug("Camera switching to Back Cam at zoom level to " + zoomLevel, new Object[0]);
                switchCameraAsync$default(this, 0, new Function0() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Camera1Controller.setZoomLevel$lambda$4(this.f$0, zoomLevel, z);
                    }
                }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Camera1Controller.setZoomLevel$lambda$5(this.f$0, (Exception) obj);
                    }
                }, null, 8, null);
                return null;
            }
            setZoomLevel$setZoomLevelCore(z, this, zoomLevel);
            return null;
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to set Zoom level to " + zoomLevel + ".  camId: " + getCameraId(), new Object[0]);
            return null;
        }
    }

    private static final void setZoomLevel$setZoomLevelCore(boolean z, Camera1Controller camera1Controller, float f) {
        final int iMax = Math.max(z ? ((int) f) - 1 : (int) f, 0);
        Float maxZoomLevel = camera1Controller.getCamera().getSettings().getMaxZoomLevel();
        final boolean z2 = maxZoomLevel != null && iMax == ((int) maxZoomLevel.floatValue());
        camera1Controller.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Camera1Controller.setZoomLevel$setZoomLevelCore$lambda$0(z2, iMax, (Camera.Parameters) obj);
            }
        }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Camera1Controller.setZoomLevel$setZoomLevelCore$lambda$1((Camera.Parameters) obj);
            }
        });
    }

    static final Unit setZoomLevel$setZoomLevelCore$lambda$0(boolean z, int i, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (z) {
            i--;
        }
        int iMax = Math.max(0, i);
        Tracer.traceDebug("Setting zoom param to " + iMax + ".  ZoomValue = " + iMax + ", isMaxZoomLevel = " + z, new Object[0]);
        params.setZoom(iMax);
        return Unit.INSTANCE;
    }

    static final Unit setZoomLevel$setZoomLevelCore$lambda$1(Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Tracer.traceInfo("Zoom changed to " + it.getZoom() + " successfully", new Object[0]);
        return Unit.INSTANCE;
    }

    static final Unit setZoomLevel$lambda$2(boolean z, Camera1Controller camera1Controller) {
        setZoomLevel$setZoomLevelCore(z, camera1Controller, 0.0f);
        return Unit.INSTANCE;
    }

    static final Unit setZoomLevel$lambda$3(Camera1Controller camera1Controller, Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        camera1Controller.onCameraError(ex);
        return Unit.INSTANCE;
    }

    static final Unit setZoomLevel$lambda$4(Camera1Controller camera1Controller, float f, boolean z) {
        Float lastRequestedZoomLevel = camera1Controller.getLastRequestedZoomLevel();
        if (lastRequestedZoomLevel != null) {
            f = lastRequestedZoomLevel.floatValue();
        }
        setZoomLevel$setZoomLevelCore(z, camera1Controller, f);
        return Unit.INSTANCE;
    }

    static final Unit setZoomLevel$lambda$5(Camera1Controller camera1Controller, Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        camera1Controller.onCameraError(ex);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void switchCameraAsync$default(Camera1Controller camera1Controller, int i, Function0 function0, Function1 function1, Boolean bool, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        if ((i2 & 8) != 0) {
            bool = null;
        }
        camera1Controller.switchCameraAsync(i, function0, function1, bool);
    }

    private final void switchCameraAsync(final int cameraId, final Function0<Unit> onCompleted, final Function1<? super Exception, Unit> onError, final Boolean shouldResetZoom) {
        this.isSwitchingCameras.set(true);
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        ((CCCCamera1) camera).setCameraId(cameraId);
        stopPreviewAsync(true, new Function0() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Camera1Controller.switchCameraAsync$lambda$0(this.f$0, shouldResetZoom, onCompleted, onError, cameraId);
            }
        });
    }

    static final Unit switchCameraAsync$lambda$0(final Camera1Controller camera1Controller, Boolean bool, final Function0 function0, final Function1 function1, final int i) {
        SurfaceView surfaceView = camera1Controller.previewSurface;
        Intrinsics.checkNotNull(surfaceView);
        camera1Controller.openCameraAsync(surfaceView, new Function0() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Camera1Controller.switchCameraAsync$lambda$0$0(this.f$0, function0);
            }
        }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Camera1Controller.switchCameraAsync$lambda$0$1(this.f$0, function1, i, (Exception) obj);
            }
        }, bool);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit switchCameraAsync$lambda$0$0(Camera1Controller camera1Controller, Function0 function0) {
        camera1Controller.isSwitchingCameras.set(false);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit switchCameraAsync$lambda$0$1(Camera1Controller camera1Controller, Function1 function1, int i, Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        camera1Controller.isSwitchingCameras.set(false);
        if (function1 != null) {
            function1.invoke(new CCCCameraException("Failed to switch to camera " + i, ex, null, 4, null));
        }
        return Unit.INSTANCE;
    }

    @Override // android.hardware.Camera.OnZoomChangeListener
    public void onZoomChange(int zoomValue, boolean stopped, Camera camera) {
        this.isZooming = !stopped;
    }

    public final SurfaceView getPreviewSurface() {
        return this.previewSurface;
    }

    public final void setPreviewSurface(SurfaceView surfaceView) {
        this.previewSurface = surfaceView;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public <TPreviewLayer extends View> void switchFrontOrBackCamera(TPreviewLayer previewLayer, Function0<Unit> onCompleted, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        CCCCamera1 cCCCamera1 = (CCCCamera1) camera;
        if (cCCCamera1.getCameraId() == 0 || isCameraWideAngle()) {
            switchCameraAsync(1, onCompleted, onError, true);
        } else if (cCCCamera1.getCameraId() == 1) {
            switchCameraAsync(0, onCompleted, onError, true);
        }
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraController
    public <TPreviewLayer extends View> void openCamera(TPreviewLayer previewLayer) {
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
        if (this.permissionManager.hasPermission("android.permission.CAMERA")) {
            Tracer.traceInfo("Camera permissions are valid", new Object[0]);
            openCameraAsync$default(this, previewLayer, null, null, null, 14, null);
        } else {
            Tracer.traceInfo("Camera permissions are missing", new Object[0]);
            this.permissionDelegate.onMissingCameraPermission();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void openCameraAsync$default(Camera1Controller camera1Controller, View view, Function0 function0, Function1 function1, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        camera1Controller.openCameraAsync(view, function0, function1, bool);
    }

    private final <TPreviewLayer extends View> void openCameraAsync(TPreviewLayer previewLayer, final Function0<Unit> opened, final Function1<? super Exception, Unit> failed, final Boolean shouldResetZoom) {
        Tracer.traceInfo("Opening Camera...", new Object[0]);
        Intrinsics.checkNotNull(previewLayer, "null cannot be cast to non-null type android.view.SurfaceView");
        final SurfaceView surfaceView = (SurfaceView) previewLayer;
        this.previewSurface = surfaceView;
        detectWideAngleCamera(new Function0() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Camera1Controller.openCameraAsync$lambda$0$0(this.f$0, shouldResetZoom, surfaceView, opened, failed);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCameraAsync$lambda$0$0(final Camera1Controller camera1Controller, Boolean bool, final SurfaceView surfaceView, final Function0 function0, final Function1 function1) {
        camera1Controller.getCamera().initializeCameraAsync(bool, new Function0() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Camera1Controller.openCameraAsync$lambda$0$0$0(surfaceView, camera1Controller, function0, function1);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCameraAsync$lambda$0$0$0(SurfaceView surfaceView, Camera1Controller camera1Controller, Function0 function0, Function1 function1) {
        Tracer.traceInfo("Camera Initialized.", new Object[0]);
        SurfaceHolder holder = surfaceView.getHolder();
        Tracer.traceInfo("SurfaceCallback installed", new Object[0]);
        ICamera camera = camera1Controller.getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.CCCCamera1");
        holder.addCallback(((CCCCamera1) camera).getSurfaceCallback());
        BuildersKt__Builders_commonKt.launch$default(camera1Controller, Dispatchers.getMain(), null, new Camera1Controller$openCameraAsync$1$1$1$2(camera1Controller, surfaceView, function0, function1, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.Camera1Controller$updateCameraOrientation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Camera1Controller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.Camera1Controller$updateCameraOrientation$1", f = "Camera1Controller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $orientation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12631(int i, Continuation<? super C12631> continuation) {
            super(2, continuation);
            this.$orientation = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Camera1Controller.this.new C12631(this.$orientation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                IBlockingCamera camera = Camera1Controller.this.getCamera();
                Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.IAndroidCamera1");
                int androidCameraId = ((IAndroidCamera1) camera).getCameraId();
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(androidCameraId, cameraInfo);
                int i2 = ((this.$orientation + 45) / 90) * 90;
                if (cameraInfo.facing == 1) {
                    i = ((cameraInfo.orientation - i2) + 360) % 360;
                } else {
                    i = (cameraInfo.orientation + i2) % 360;
                }
                Integer num = Camera1Controller.this.currentRotation;
                if (num != null && num.intValue() == i) {
                    return Unit.INSTANCE;
                }
                Camera1Controller.this.setCameraImageRotation(i);
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("Get Camera Orientation failed", e, null, 4, null), "An error occurred while getting camera orientation.  camId: " + Camera1Controller.this.getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCameraOrientation(int orientation) {
        if (orientation == -1) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12631(orientation, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCameraImageRotation(final int rotation) {
        try {
            this.androidCamera.applyParameters(new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.setCameraImageRotation$lambda$0(rotation, (Camera.Parameters) obj);
                }
            }, new Function1() { // from class: com.cccis.framework.camera.core.camera1.Camera1Controller$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Camera1Controller.setCameraImageRotation$lambda$1(rotation, this, (Camera.Parameters) obj);
                }
            });
        } catch (Exception e) {
            Tracer.traceError(new CCCCameraException("Failed to update Camera rotation.", e, null, 4, null), "An error occurred while updating camera image orientation. camId: " + getCameraId(), new Object[0]);
        }
    }

    static final Unit setCameraImageRotation$lambda$0(int i, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.setRotation(i);
        return Unit.INSTANCE;
    }

    static final Unit setCameraImageRotation$lambda$1(int i, Camera1Controller camera1Controller, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Tracer.traceDebugC("CAMERA", "set currentRotation to " + i, new Object[0]);
        camera1Controller.currentRotation = Integer.valueOf(i);
        return Unit.INSTANCE;
    }
}
