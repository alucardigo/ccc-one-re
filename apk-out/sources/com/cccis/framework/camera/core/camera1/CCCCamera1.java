package com.cccis.framework.camera.core.camera1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Size;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.cccis.framework.camera.core.AutoFitTextureView;
import com.cccis.framework.camera.core.CCCCameraException;
import com.cccis.framework.camera.core.CameraCaptureState;
import com.cccis.framework.camera.core.CameraFailedState;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.CameraState;
import com.cccis.framework.camera.core.FlashMode;
import com.cccis.framework.camera.core.ICamera;
import com.cccis.framework.camera.core.ICameraCallback;
import com.cccis.framework.camera.core.ICameraSettings;
import com.cccis.framework.camera.core.PhotoCaptureResultParams;
import com.cccis.framework.camera.core.ShutterState;
import com.cccis.framework.camera.core.TakePhotoError;
import com.cccis.framework.camera.core.TakePhotoException;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.ConcurrencyUtilKt;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: CCCCamera1.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002stB#\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010$\u001a\u00020\u0012H\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0014H\u0016J\n\u0010&\u001a\u0004\u0018\u00010#H\u0016J\n\u0010-\u001a\u0004\u0018\u00010,H\u0016J\b\u0010<\u001a\u00020;H\u0016J\b\u0010=\u001a\u00020\nH\u0016J\b\u0010>\u001a\u00020?H\u0007J\b\u0010@\u001a\u00020\u0018H\u0016J\u0012\u0010A\u001a\u00020?2\b\u0010B\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010C\u001a\u00020?2\u0006\u0010D\u001a\u00020\u0016H\u0002J\b\u0010E\u001a\u00020\nH\u0002J\u0018\u0010H\u001a\u00020?2\u0006\u0010I\u001a\u00020J2\u0006\u0010\"\u001a\u00020#H\u0016J-\u0010K\u001a\u00020?2\b\u0010L\u001a\u0004\u0018\u00010\u00182\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020?\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016¢\u0006\u0002\u0010PJ\u001e\u0010Q\u001a\u00020?2\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020?\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016J\u001e\u0010R\u001a\u00020?2\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020?\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016J\u001e\u0010S\u001a\u00020?2\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020?\u0018\u00010Nj\u0004\u0018\u0001`OH\u0016J \u0010T\u001a\u00020?2\u0016\u0010M\u001a\u0012\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020?0Uj\u0002`WH\u0016J\u0014\u0010X\u001a\u00020Y2\n\u0010Z\u001a\u00060[R\u00020,H\u0002J \u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\n2\u000e\u0010_\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010`H\u0002J\b\u0010a\u001a\u00020?H\u0002J\b\u0010b\u001a\u00020cH\u0002J\u0010\u0010d\u001a\u00020?2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010e\u001a\u00020?2\b\u0010f\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010g\u001a\u00020\u00182\u0006\u0010h\u001a\u00020\nH\u0002J\b\u0010i\u001a\u00020,H\u0002J\u000e\u0010j\u001a\b\u0018\u00010[R\u00020,H\u0002J\u0014\u0010k\u001a\u00020?2\n\u0010l\u001a\u00060[R\u00020,H\u0002J:\u0010m\u001a\u00020?2\u0016\u0010n\u001a\u0012\u0012\b\u0012\u00060[R\u00020,\u0012\u0004\u0012\u00020?0U2\u0018\u0010o\u001a\u0014\u0012\b\u0012\u00060[R\u00020,\u0012\u0004\u0012\u00020?\u0018\u00010UH\u0016J\u000e\u0010p\u001a\u00020?2\u0006\u0010q\u001a\u00020rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u001b\u001a\u00060\u001cR\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010F\u001a\u00060GR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/CCCCamera1;", "Lcom/cccis/framework/camera/core/ICamera;", "Lcom/cccis/framework/camera/core/camera1/IAndroidCamera1;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "callback", "Lcom/cccis/framework/camera/core/ICameraCallback;", "cameraId", "", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/camera/core/ICameraCallback;I)V", "getCameraId", "()I", "setCameraId", "(I)V", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "cropRegion", "Landroid/graphics/Rect;", "cameraCaptureState", "Lcom/cccis/framework/camera/core/CameraCaptureState;", "hasSurface", "", "cameraState", "Lcom/cccis/framework/camera/core/CameraState;", "surfaceCallback", "Lcom/cccis/framework/camera/core/camera1/CCCCamera1$SurfaceCallback;", "getSurfaceCallback", "()Lcom/cccis/framework/camera/core/camera1/CCCCamera1$SurfaceCallback;", "value", "isPreviewing", "()Z", "previewSize", "Landroid/util/Size;", "getFlashMode", "getCropRegion", "getPreviewSize", "coroutineContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "getCoroutineContext", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "camera", "Landroid/hardware/Camera;", "getCameraInstance", "surfaceView", "Landroid/view/SurfaceView;", "getSurfaceView", "()Landroid/view/SurfaceView;", "setSurfaceView", "(Landroid/view/SurfaceView;)V", "textureView", "Landroid/view/TextureView;", "getTextureView", "()Landroid/view/TextureView;", "setTextureView", "(Landroid/view/TextureView;)V", "settings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "getSettings", "getAndroidCameraId", "onActivityDestroy", "", "isCameraStateReady", "setCropRegion", "region", "updateCaptureState", "captureState", "getBackCameraId", "textureListener", "Lcom/cccis/framework/camera/core/camera1/CCCCamera1$TextureListener;", "initializePreviewSurface", "previewLayer", "Landroid/view/View;", "initializeCameraAsync", "shouldResetZoom", "completion", "Lkotlin/Function0;", "Lcom/cccis/framework/camera/core/camera2/CompletionHandler;", "(Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V", "releaseCameraAsync", "startPreviewAsync", "stopPreviewAsync", "takePhotoAsync", "Lkotlin/Function1;", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "Lcom/cccis/framework/camera/core/camera2/CameraPhotoCompletionHandler;", "createPhotoCaptureResultParams", "Lcom/cccis/framework/camera/core/PhotoCaptureResultParams;", "cameraParams", "Landroid/hardware/Camera$Parameters;", "getZoomNumber", "", "zoomLevel", "zoomRatios", "", "onQuickShutter", "getCurrentFlashMode", "", "setFlashMode", "setFocusAtRegion", "focusRegion", "tryOpenCamera", "camId", "getCamera1OrThrow", "getCameraParameters", "setCameraParameters", "params", "applyParameters", "paramBuilder", "appliedBlock", "notifyOnFocusChanged", "focusState", "Lcom/cccis/framework/camera/core/CameraFocusState;", "TextureListener", "SurfaceCallback", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCCamera1 implements ICamera, IAndroidCamera1, CoroutineScope, LifecycleObserver {
    private final ICameraCallback callback;
    private Camera camera;
    private CameraCaptureState cameraCaptureState;
    private int cameraId;
    private CameraState cameraState;
    private final Context context;
    private final ExecutorCoroutineDispatcher coroutineContext;
    private Rect cropRegion;
    private FlashMode flashMode;
    private boolean hasSurface;
    private boolean isPreviewing;
    private Size previewSize;
    private ICameraSettings settings;
    private final SurfaceCallback surfaceCallback;
    private SurfaceView surfaceView;
    private final TextureListener textureListener;
    private TextureView textureView;

    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[CameraState.values().length];
            try {
                iArr[CameraState.Opening.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraState.Closing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraState.Closed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraState.Open.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CameraCaptureState.values().length];
            try {
                iArr2[CameraCaptureState.WaitingNonPrecapture.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[FlashMode.values().length];
            try {
                iArr3[FlashMode.Auto.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[FlashMode.On.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[FlashMode.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[FlashMode.Torch.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private final int getBackCameraId() {
        return 0;
    }

    public CCCCamera1(Context context, ICameraCallback iCameraCallback, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.callback = iCameraCallback;
        this.cameraId = i;
        this.flashMode = i == 1 ? FlashMode.Off : FlashMode.Auto;
        this.cameraState = CameraState.Closed;
        this.surfaceCallback = new SurfaceCallback();
        this.previewSize = new Size(0, 0);
        this.coroutineContext = ConcurrencyUtilKt.singleThreadDispatcher();
        this.settings = Camera1SettingsKt.getDefaultCamera1Settings();
        this.textureListener = new TextureListener();
    }

    public /* synthetic */ CCCCamera1(Context context, ICameraCallback iCameraCallback, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : iCameraCallback, i);
    }

    public final int getCameraId() {
        return this.cameraId;
    }

    public final void setCameraId(int i) {
        this.cameraId = i;
    }

    public final SurfaceCallback getSurfaceCallback() {
        return this.surfaceCallback;
    }

    /* JADX INFO: renamed from: isPreviewing, reason: from getter */
    public final boolean getIsPreviewing() {
        return this.isPreviewing;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public FlashMode getFlashMode() {
        return this.flashMode;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public Rect getCropRegion() {
        return this.cropRegion;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public Size getPreviewSize() {
        return this.previewSize;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public ExecutorCoroutineDispatcher getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.framework.camera.core.camera1.IAndroidCamera1
    /* JADX INFO: renamed from: getCameraInstance, reason: from getter */
    public Camera getCamera() {
        return this.camera;
    }

    public final SurfaceView getSurfaceView() {
        return this.surfaceView;
    }

    public final void setSurfaceView(SurfaceView surfaceView) {
        this.surfaceView = surfaceView;
    }

    public final TextureView getTextureView() {
        return this.textureView;
    }

    public final void setTextureView(TextureView textureView) {
        this.textureView = textureView;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public ICameraSettings getSettings() {
        return this.settings;
    }

    @Override // com.cccis.framework.camera.core.camera1.IAndroidCamera1
    /* JADX INFO: renamed from: getAndroidCameraId, reason: from getter */
    public int getCameraId() {
        return this.cameraId;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        SurfaceHolder holder;
        try {
            Tracer.traceInfo("Camera Activity has been destroyed", new Object[0]);
            JobKt__JobKt.cancel$default((CoroutineContext) getCoroutineContext(), (CancellationException) null, 1, (Object) null);
            getCoroutineContext().close();
            Object obj = this.context;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) obj).getLifecycleRegistry().removeObserver(this);
            SurfaceView surfaceView = this.surfaceView;
            if (surfaceView == null || (holder = surfaceView.getHolder()) == null) {
                return;
            }
            holder.removeCallback(this.surfaceCallback);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed while trying to cancel camera coroutine context", new Object[0]);
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public boolean isCameraStateReady() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cameraState.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4) {
            return this.camera != null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void setCropRegion(Rect region) {
        this.cropRegion = region;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCaptureState(CameraCaptureState captureState) {
        ICameraCallback iCameraCallback;
        if (this.cameraCaptureState == captureState) {
            return;
        }
        this.cameraCaptureState = captureState;
        if ((captureState == null ? -1 : WhenMappings.$EnumSwitchMapping$1[captureState.ordinal()]) == 1 && (iCameraCallback = this.callback) != null) {
            iCameraCallback.onShutterStateChanged(ShutterState.Closed);
        }
        ICameraCallback iCameraCallback2 = this.callback;
        if (iCameraCallback2 != null) {
            iCameraCallback2.onCameraCaptureStateChanged(captureState);
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void initializePreviewSurface(View previewLayer, Size previewSize) throws IOException {
        Camera camera;
        Camera camera2;
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Tracer.traceInfo("Camera initializingPreviewSurface...", new Object[0]);
        if (!isCameraStateReady()) {
            Tracer.traceInfo("Camera has been released while initializing the preview layer.  Aborting.", new Object[0]);
            return;
        }
        int cameraId = getCameraId();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(cameraId, cameraInfo);
        boolean z = cameraInfo.facing == 1;
        int i = cameraInfo.orientation;
        if (z) {
            i -= 180;
        }
        int i2 = i;
        final Size optimalPictureSize = CameraUtil.INSTANCE.getOptimalPictureSize(1.7777778f, this.settings.getSupportedPictureSizes(), this.settings.getSupportedPreviewSizes(), z);
        IAndroidCamera1.applyParameters$default(this, new Function1() { // from class: com.cccis.framework.camera.core.camera1.CCCCamera1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCCamera1.initializePreviewSurface$lambda$0$0(optimalPictureSize, (Camera.Parameters) obj);
            }
        }, null, 2, null);
        boolean z2 = this.camera == null;
        Tracer.traceDebug("Configuring Preview Display...CameraIsNull?=" + z2 + ", State = " + this.cameraState + ", HasSurface=" + this.hasSurface, new Object[0]);
        if (!isCameraStateReady()) {
            Tracer.traceInfo("Camera has been released while initializing the preview layer.  Aborting.", new Object[0]);
            return;
        }
        Camera camera3 = this.camera;
        if (camera3 != null) {
            this.previewSize = CameraUtil.INSTANCE.configurePreviewDisplay(camera3, this.settings.getSupportedPreviewSizes(), optimalPictureSize, i2, this.context);
        }
        TextureView textureView = previewLayer instanceof TextureView ? (TextureView) previewLayer : null;
        this.textureView = textureView;
        SurfaceView surfaceView = previewLayer instanceof SurfaceView ? (SurfaceView) previewLayer : null;
        this.surfaceView = surfaceView;
        if (!this.hasSurface) {
            if (textureView != null) {
                textureView.setSurfaceTextureListener(this.textureListener);
                return;
            }
            return;
        }
        if (surfaceView != null && (camera2 = this.camera) != null) {
            camera2.setPreviewDisplay(surfaceView.getHolder());
        }
        TextureView textureView2 = this.textureView;
        if (textureView2 != null && (camera = this.camera) != null) {
            camera.setPreviewTexture(textureView2.getSurfaceTexture());
        }
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onCameraReadyForPreview();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializePreviewSurface$lambda$0$0(Size size, Camera.Parameters it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPictureSize(size.getWidth(), size.getHeight());
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void initializeCameraAsync(Boolean shouldResetZoom, Function0<Unit> completion) {
        Tracer.traceInfo("CCCCamera1::InitializingCameraAsync", new Object[0]);
        if (this.cameraState == CameraState.Opening) {
            Tracer.traceInfo("InitializingCameraAsync was aborted as camera is currently transition from opening to open state", new Object[0]);
        } else {
            this.cameraState = CameraState.Opening;
            BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(shouldResetZoom, completion, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.CCCCamera1$initializeCameraAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.CCCCamera1$initializeCameraAsync$1", f = "CCCCamera1.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completion;
        final /* synthetic */ Boolean $shouldResetZoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Boolean bool, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$shouldResetZoom = bool;
            this.$completion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCCamera1.this.new AnonymousClass1(this.$shouldResetZoom, this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int cameraId = CCCCamera1.this.getCameraId();
                if (CCCCamera1.this.tryOpenCamera(cameraId)) {
                    boolean zIsFlashSupported = CCCCamera1.this.settings.isFlashSupported();
                    ICameraCallback iCameraCallback = CCCCamera1.this.callback;
                    if (iCameraCallback != null) {
                        iCameraCallback.onCameraOpened(cameraId, zIsFlashSupported, this.$shouldResetZoom);
                    }
                    Function0<Unit> function0 = this.$completion;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            } catch (Exception e) {
                ICameraCallback iCameraCallback2 = CCCCamera1.this.callback;
                if (iCameraCallback2 != null) {
                    iCameraCallback2.onCameraError(new CCCCameraException("Failed to initialize camera", e, CameraFailedState.OpenFailed));
                }
                CCCCamera1.this.cameraState = CameraState.Closed;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void releaseCameraAsync(Function0<Unit> completion) {
        Tracer.traceInfo("Releasing Camera id: " + this.cameraId + " at state [" + this.cameraState + "]", new Object[0]);
        if (this.cameraState == CameraState.Opening) {
            Tracer.traceWarning("Not Releasing Camera " + this.cameraId + " at state [" + this.cameraState + "]", new Object[0]);
            return;
        }
        this.cameraState = this.camera == null ? CameraState.Closed : CameraState.Closing;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12561(completion, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.CCCCamera1$releaseCameraAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.CCCCamera1$releaseCameraAsync$1", f = "CCCCamera1.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12561(Function0<Unit> function0, Continuation<? super C12561> continuation) {
            super(2, continuation);
            this.$completion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCCamera1.this.new C12561(this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    Camera camera = CCCCamera1.this.camera;
                    if (camera != null) {
                        CCCCamera1 cCCCamera1 = CCCCamera1.this;
                        cCCCamera1.cameraState = CameraState.Closed;
                        cCCCamera1.camera = null;
                        Tracer.traceInfo("Native Releasing Camera id: " + cCCCamera1.getCameraId() + "...", new Object[0]);
                        camera.release();
                        Tracer.traceInfo("Native Released Camera id: " + cCCCamera1.getCameraId(), new Object[0]);
                        ICameraCallback iCameraCallback = cCCCamera1.callback;
                        if (iCameraCallback != null) {
                            iCameraCallback.onCameraClosed(cCCCamera1.getCameraId());
                        }
                    }
                    Function0<Unit> function0 = this.$completion;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } catch (Exception e) {
                    ICameraCallback iCameraCallback2 = CCCCamera1.this.callback;
                    if (iCameraCallback2 != null) {
                        iCameraCallback2.onCameraError(new CCCCameraException("Failed to release camera id: " + CCCCamera1.this.getCameraId(), e, CameraFailedState.ReleaseFailed));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void startPreviewAsync(Function0<Unit> completion) {
        if (this.isPreviewing) {
            Camera camera = this.camera;
            if (camera != null) {
                camera.stopPreview();
            }
            this.isPreviewing = false;
        }
        Tracer.traceInfo("Starting preview....", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12571(completion, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.CCCCamera1$startPreviewAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.CCCCamera1$startPreviewAsync$1", f = "CCCCamera1.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12571(Function0<Unit> function0, Continuation<? super C12571> continuation) {
            super(2, continuation);
            this.$completion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCCamera1.this.new C12571(this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                boolean zIsCameraStateReady = CCCCamera1.this.isCameraStateReady();
                CCCCamera1 cCCCamera1 = CCCCamera1.this;
                if (!zIsCameraStateReady) {
                    Tracer.traceInfo("Previewing did not start because camera state is not ready.  " + cCCCamera1.cameraState, new Object[0]);
                } else if (!cCCCamera1.getIsPreviewing()) {
                    Camera camera = CCCCamera1.this.camera;
                    if (camera != null) {
                        CCCCamera1 cCCCamera2 = CCCCamera1.this;
                        Function0<Unit> function0 = this.$completion;
                        camera.startPreview();
                        cCCCamera2.isPreviewing = true;
                        Tracer.traceInfo("Preview Started.", new Object[0]);
                        if (function0 != null) {
                            function0.invoke();
                        }
                        ICameraCallback iCameraCallback = cCCCamera2.callback;
                        if (iCameraCallback != null) {
                            iCameraCallback.onCameraPreviewingStateChanged(true);
                        }
                        cCCCamera2.updateCaptureState(CameraCaptureState.Previewing);
                    }
                } else {
                    Function0<Unit> function1 = this.$completion;
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
            } catch (Exception e) {
                ICameraCallback iCameraCallback2 = CCCCamera1.this.callback;
                if (iCameraCallback2 != null) {
                    iCameraCallback2.onCameraError(new CCCCameraException("Failed to start preview", e, CameraFailedState.StartPreviewFailed));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera1.CCCCamera1$stopPreviewAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera1.CCCCamera1$stopPreviewAsync$1", f = "CCCCamera1.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12581(Function0<Unit> function0, Continuation<? super C12581> continuation) {
            super(2, continuation);
            this.$completion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCCamera1.this.new C12581(this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    Camera camera = CCCCamera1.this.camera;
                    if (camera != null) {
                        CCCCamera1 cCCCamera1 = CCCCamera1.this;
                        Function0<Unit> function0 = this.$completion;
                        if (cCCCamera1.isCameraStateReady()) {
                            Tracer.traceInfo("Camera stopping preview....", new Object[0]);
                            camera.stopPreview();
                            Tracer.traceInfo("Camera preview stopped", new Object[0]);
                            cCCCamera1.isPreviewing = false;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            ICameraCallback iCameraCallback = cCCCamera1.callback;
                            if (iCameraCallback != null) {
                                iCameraCallback.onCameraPreviewingStateChanged(false);
                            }
                            cCCCamera1.updateCaptureState(CameraCaptureState.WaitingPreview);
                        }
                    }
                } catch (Exception e) {
                    ICameraCallback iCameraCallback2 = CCCCamera1.this.callback;
                    if (iCameraCallback2 != null) {
                        iCameraCallback2.onCameraError(new CCCCameraException("Failed to stop preview", e, CameraFailedState.StopPreviewFailed));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void stopPreviewAsync(Function0<Unit> completion) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12581(completion, null), 3, null);
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void takePhotoAsync(final Function1<? super TakePhotoResult, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        try {
            if (isCameraStateReady() && this.isPreviewing) {
                final Camera camera = this.camera;
                if (camera != null) {
                    updateCaptureState(CameraCaptureState.WaitingNonPrecapture);
                    Camera.Parameters parameters = camera.getParameters();
                    parameters.setPictureFormat(256);
                    parameters.setJpegQuality(100);
                    camera.setParameters(parameters);
                    camera.setErrorCallback(new Camera.ErrorCallback() { // from class: com.cccis.framework.camera.core.camera1.CCCCamera1$$ExternalSyntheticLambda2
                        @Override // android.hardware.Camera.ErrorCallback
                        public final void onError(int i, Camera camera2) {
                            CCCCamera1.takePhotoAsync$lambda$0$0(this.f$0, completion, i, camera2);
                        }
                    });
                    ICameraCallback iCameraCallback = this.callback;
                    if (iCameraCallback != null) {
                        iCameraCallback.onShutterStateChanged(ShutterState.Opening);
                    }
                    camera.takePicture(new Camera.ShutterCallback() { // from class: com.cccis.framework.camera.core.camera1.CCCCamera1$$ExternalSyntheticLambda3
                        @Override // android.hardware.Camera.ShutterCallback
                        public final void onShutter() {
                            this.f$0.onQuickShutter();
                        }
                    }, null, new Camera.PictureCallback() { // from class: com.cccis.framework.camera.core.camera1.CCCCamera1$$ExternalSyntheticLambda4
                        @Override // android.hardware.Camera.PictureCallback
                        public final void onPictureTaken(byte[] bArr, Camera camera2) {
                            CCCCamera1.takePhotoAsync$lambda$0$2(this.f$0, completion, camera, bArr, camera2);
                        }
                    });
                    return;
                }
                return;
            }
            completion.invoke(new TakePhotoResult(null, null, null, 6, null));
        } catch (Exception e) {
            completion.invoke(new TakePhotoResult(null, new TakePhotoException(e), null, 4, null));
            updateCaptureState(CameraCaptureState.ReadyToCapturePhoto);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void takePhotoAsync$lambda$0$0(CCCCamera1 cCCCamera1, Function1 function1, int i, Camera camera) {
        ICameraCallback iCameraCallback = cCCCamera1.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onShutterStateChanged(ShutterState.Closed);
        }
        function1.invoke(new TakePhotoResult(null, new TakePhotoError(i), null, 4, null));
        cCCCamera1.updateCaptureState(CameraCaptureState.ReadyToCapturePhoto);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void takePhotoAsync$lambda$0$2(CCCCamera1 cCCCamera1, Function1 function1, Camera camera, byte[] bArr, Camera camera2) {
        ICameraCallback iCameraCallback = cCCCamera1.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onShutterStateChanged(ShutterState.Closed);
        }
        Camera.Parameters parameters = camera.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        function1.invoke(new TakePhotoResult(bArr, null, cCCCamera1.createPhotoCaptureResultParams(parameters), 2, null));
        if (cCCCamera1.isCameraStateReady()) {
            camera.startPreview();
            cCCCamera1.updateCaptureState(CameraCaptureState.Previewing);
        }
    }

    private final PhotoCaptureResultParams createPhotoCaptureResultParams(Camera.Parameters cameraParams) {
        return new PhotoCaptureResultParams(getZoomNumber(cameraParams.getZoom(), cameraParams.getZoomRatios()), getFlashMode(), cameraParams.getExposureCompensation(), cameraParams.flatten());
    }

    private final double getZoomNumber(int zoomLevel, List<Integer> zoomRatios) {
        if (zoomRatios != null) {
            return ((double) zoomRatios.get(zoomLevel).intValue()) / 100.0d;
        }
        return 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onQuickShutter() {
        Tracer.traceInfo("Shutter pressed, about to receive an picture callback...", new Object[0]);
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onShutterStateChanged(ShutterState.Opened);
        }
    }

    private final String getCurrentFlashMode() {
        int i = WhenMappings.$EnumSwitchMapping$2[this.flashMode.ordinal()];
        if (i == 1) {
            return DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
        }
        if (i == 2) {
            return DebugKt.DEBUG_PROPERTY_VALUE_ON;
        }
        if (i == 3) {
            return DebugKt.DEBUG_PROPERTY_VALUE_OFF;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "torch";
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void setFlashMode(FlashMode flashMode) {
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        if (this.settings.isFlashSupported()) {
            this.flashMode = flashMode;
            IAndroidCamera1.applyParameters$default(this, new Function1() { // from class: com.cccis.framework.camera.core.camera1.CCCCamera1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CCCCamera1.setFlashMode$lambda$0(this.f$0, (Camera.Parameters) obj);
                }
            }, null, 2, null);
        }
    }

    static final Unit setFlashMode$lambda$0(CCCCamera1 cCCCamera1, Camera.Parameters params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String currentFlashMode = cCCCamera1.getCurrentFlashMode();
        if (params.getSupportedFlashModes().contains(currentFlashMode)) {
            params.setFlashMode(currentFlashMode);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void setFocusAtRegion(Rect focusRegion) {
        this.cropRegion = focusRegion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean tryOpenCamera(int camId) {
        try {
            Tracer.traceInfo("Opening Camera.  Id: " + camId, new Object[0]);
            Camera camera = this.camera;
            if (camera != null) {
                camera.release();
            }
            Camera cameraOpen = Camera.open(camId);
            Intrinsics.checkNotNull(cameraOpen);
            this.settings = new Camera1SettingsFactory(cameraOpen).createInstance();
            this.camera = cameraOpen;
            this.cameraState = CameraState.Open;
            Object obj = this.context;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) obj).getLifecycleRegistry().addObserver(this);
            Tracer.traceInfo("Camera Id: " + camId + " opened.", new Object[0]);
            return true;
        } catch (Exception e) {
            ICameraCallback iCameraCallback = this.callback;
            if (iCameraCallback != null) {
                iCameraCallback.onCameraError(new CCCCameraException("Failed to open Camera id: " + camId, e, CameraFailedState.OpenFailed));
            }
            return false;
        }
    }

    private final Camera getCamera1OrThrow() {
        Camera camera = getCamera();
        if (camera != null) {
            return camera;
        }
        throw new IllegalStateException("Camera has not been open and cannot be used at this time");
    }

    private final Camera.Parameters getCameraParameters() {
        if (isCameraStateReady()) {
            return getCamera1OrThrow().getParameters();
        }
        return null;
    }

    private final void setCameraParameters(Camera.Parameters params) {
        if (!isCameraStateReady()) {
            Tracer.traceInfo("Camera has been released while setting camera parameters.  Aborting.", new Object[0]);
            return;
        }
        getCamera1OrThrow().setParameters(params);
        Tracer.traceInfo("Camera1 parameters have been applied at state [" + this.cameraState + "]", new Object[0]);
    }

    @Override // com.cccis.framework.camera.core.camera1.IAndroidCamera1
    public void applyParameters(Function1<? super Camera.Parameters, Unit> paramBuilder, Function1<? super Camera.Parameters, Unit> appliedBlock) throws CCCCameraException {
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        try {
            Tracer.traceInfo("Applying Camera parameters at state [" + this.cameraState + "]", new Object[0]);
            Camera.Parameters cameraParameters = getCameraParameters();
            if (cameraParameters != null) {
                paramBuilder.invoke(cameraParameters);
                setCameraParameters(cameraParameters);
            }
            Camera.Parameters cameraParameters2 = getCameraParameters();
            if (cameraParameters2 == null || appliedBlock == null) {
                return;
            }
            appliedBlock.invoke(cameraParameters2);
        } catch (Exception e) {
            throw new CCCCameraException("Failed to apply new camera parameters at state [" + this.cameraState + "]", e, null, 4, null);
        }
    }

    public final void notifyOnFocusChanged(CameraFocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onFocusStateChanged(focusState);
        }
    }

    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/CCCCamera1$TextureListener;", "Landroid/view/TextureView$SurfaceTextureListener;", "<init>", "(Lcom/cccis/framework/camera/core/camera1/CCCCamera1;)V", "onSurfaceTextureSizeChanged", "", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureUpdated", "onSurfaceTextureDestroyed", "", "onSurfaceTextureAvailable", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class TextureListener implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
        }

        public TextureListener() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            Tracer.traceInfo("onSurfaceTextureSizeChanged", new Object[0]);
            Context context = CCCCamera1.this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            TextureView textureView = CCCCamera1.this.getTextureView();
            Intrinsics.checkNotNull(textureView, "null cannot be cast to non-null type com.cccis.framework.camera.core.AutoFitTextureView");
            ((AutoFitTextureView) textureView).configureTransform(rotation, CCCCamera1.this.previewSize, width, height);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            Tracer.traceInfo("onSurfaceTextureDestroyed", new Object[0]);
            CCCCamera1.this.hasSurface = false;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            try {
                Tracer.traceInfo("onSurfaceTextureAvailable", new Object[0]);
                CCCCamera1.this.hasSurface = true;
                if (CCCCamera1.this.isCameraStateReady()) {
                    int i = CCCCamera1.this.context.getResources().getConfiguration().orientation;
                    CCCCamera1 cCCCamera1 = CCCCamera1.this;
                    if (i == 2) {
                        TextureView textureView = cCCCamera1.getTextureView();
                        Intrinsics.checkNotNull(textureView, "null cannot be cast to non-null type com.cccis.framework.camera.core.AutoFitTextureView");
                        ((AutoFitTextureView) textureView).setAspectRatio(width, height);
                    } else {
                        TextureView textureView2 = cCCCamera1.getTextureView();
                        Intrinsics.checkNotNull(textureView2, "null cannot be cast to non-null type com.cccis.framework.camera.core.AutoFitTextureView");
                        ((AutoFitTextureView) textureView2).setAspectRatio(height, width);
                    }
                    Camera camera = CCCCamera1.this.camera;
                    if (camera != null) {
                        CCCCamera1 cCCCamera2 = CCCCamera1.this;
                        camera.setPreviewTexture(surface);
                        Camera.Parameters parameters = camera.getParameters();
                        if (parameters != null) {
                            parameters.setPreviewSize(cCCCamera2.previewSize.getWidth(), cCCCamera2.previewSize.getHeight());
                        }
                        ICameraCallback iCameraCallback = cCCCamera2.callback;
                        if (iCameraCallback != null) {
                            iCameraCallback.onCameraReadyForPreview();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Tracer.traceInfo("Camera has been released while setting the preview texture.  Aborting.", new Object[0]);
            } catch (Exception e) {
                ICameraCallback iCameraCallback2 = CCCCamera1.this.callback;
                if (iCameraCallback2 != null) {
                    iCameraCallback2.onCameraError(new CCCCameraException("Failed to set Camera preview display", e, CameraFailedState.PreviewDisplayFailed));
                }
            }
        }
    }

    /* JADX INFO: compiled from: CCCCamera1.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/core/camera1/CCCCamera1$SurfaceCallback;", "Landroid/view/SurfaceHolder$Callback;", "<init>", "(Lcom/cccis/framework/camera/core/camera1/CCCCamera1;)V", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceDestroyed", "surfaceCreated", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class SurfaceCallback implements SurfaceHolder.Callback {
        public SurfaceCallback() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Tracer.traceInfo("surfaceChanged", new Object[0]);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Tracer.traceInfo("onSurfaceDestroyed", new Object[0]);
            CCCCamera1.this.hasSurface = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Tracer.traceInfo("onSurfaceCreated", new Object[0]);
            CCCCamera1.this.hasSurface = true;
            try {
                if (CCCCamera1.this.isCameraStateReady()) {
                    Camera camera = CCCCamera1.this.camera;
                    if (camera != null) {
                        CCCCamera1 cCCCamera1 = CCCCamera1.this;
                        camera.setPreviewDisplay(holder);
                        Camera.Parameters parameters = camera.getParameters();
                        if (parameters != null) {
                            parameters.setPreviewSize(cCCCamera1.previewSize.getWidth(), cCCCamera1.previewSize.getHeight());
                            camera.setParameters(parameters);
                        }
                        ICameraCallback iCameraCallback = cCCCamera1.callback;
                        if (iCameraCallback != null) {
                            iCameraCallback.onCameraReadyForPreview();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Tracer.traceInfo("Camera has been released while setting the preview display.  Aborting.", new Object[0]);
            } catch (Exception e) {
                ICameraCallback iCameraCallback2 = CCCCamera1.this.callback;
                if (iCameraCallback2 != null) {
                    iCameraCallback2.onCameraError(new CCCCameraException("Failed to set Camera preview display", e, CameraFailedState.PreviewDisplayFailed));
                }
            }
        }
    }
}
