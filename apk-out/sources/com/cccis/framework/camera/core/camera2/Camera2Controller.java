package com.cccis.framework.camera.core.camera2;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import com.cccis.framework.camera.core.BaseCameraController;
import com.cccis.framework.camera.core.CameraCaptureState;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.IBlockingCamera;
import com.cccis.framework.camera.core.ICamera;
import com.cccis.framework.camera.core.ICameraControllerDelegate;
import com.cccis.framework.camera.core.ICameraSettings;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.core.camera2.blocking.BlockingCamera2;
import com.cccis.framework.camera.core.camera2.blocking.BlockingFocusLocker;
import com.cccis.framework.core.android.videoCapture.camera.open.CameraFacing;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Camera2Controller.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u001f\u0010\u001a\u001a\u00020\u001b\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u0002H\u001cH\u0016¢\u0006\u0002\u0010\u001fJ`\u0010 \u001a\u00020\u001b\"\b\b\u0000\u0010\u001c*\u00020\u001d2\u0006\u0010\u001e\u001a\u0002H\u001c2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\"j\u0004\u0018\u0001`#2)\u0010$\u001a%\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u001b\u0018\u00010%j\u0004\u0018\u0001`*H\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u001bH\u0016J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u000202H\u0016J\n\u00104\u001a\u0004\u0018\u00010/H\u0016J\u000f\u00105\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0002\u00106J\u000e\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u000202H\u0016J\u0012\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020GH\u0016J\u0010\u0010H\u001a\u00020I2\u0006\u0010F\u001a\u00020GH\u0002J\u0012\u0010J\u001a\u00020\u001b2\b\u0010K\u001a\u0004\u0018\u00010IH\u0016R\u001a\u0010\t\u001a\u00020\nX\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006L"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/Camera2Controller;", "Lcom/cccis/framework/camera/core/BaseCameraController;", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "delegate", "Lcom/cccis/framework/camera/core/ICameraControllerDelegate;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/camera/core/ICameraControllerDelegate;)V", "camera", "Lcom/cccis/framework/camera/core/IBlockingCamera;", "getCamera", "()Lcom/cccis/framework/camera/core/IBlockingCamera;", "setCamera", "(Lcom/cccis/framework/camera/core/IBlockingCamera;)V", "getCameraSettings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "isCameraWideAngle", "", "()Z", "focusLocker", "Lcom/cccis/framework/camera/core/camera2/blocking/BlockingFocusLocker;", "getFocusLocker", "()Lcom/cccis/framework/camera/core/camera2/blocking/BlockingFocusLocker;", "focusLocker$delegate", "Lkotlin/Lazy;", "openCamera", "", "TPreviewLayer", "Landroid/view/View;", "previewLayer", "(Landroid/view/View;)V", "switchFrontOrBackCamera", "onComplete", "Lkotlin/Function0;", "Lcom/cccis/framework/core/common/callbacks/OnComplete;", "onError", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "resetZoom", "setPreviewSize", "previewSize", "Landroid/util/Size;", "restoreCameraId", "id", "", "getCameraId", "getPreviewSize", "getCameraOrientation", "()Ljava/lang/Integer;", "takePhoto", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCameraCaptureStateChanged", "captureState", "Lcom/cccis/framework/camera/core/CameraCaptureState;", "onFocusStateChanged", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/framework/camera/core/CameraFocusState;", "getCameraDeviceState", "Lcom/cccis/framework/camera/core/camera2/CameraDeviceState;", "setExposureCompensation", "exposureCompensation", "setZoomLevel", "", "zoomLevel", "", "calculateCropRegionWithZoom", "Landroid/graphics/Rect;", "setFocusRegion", "region", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Camera2Controller extends BaseCameraController implements CoroutineScope {
    private IBlockingCamera camera;

    /* JADX INFO: renamed from: focusLocker$delegate, reason: from kotlin metadata */
    private final Lazy focusLocker;

    /* JADX INFO: compiled from: Camera2Controller.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraCaptureState.values().length];
            try {
                iArr[CameraCaptureState.Previewing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraCaptureState.WaitingAFLock.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraCaptureState.WaitingPrecapture.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraCaptureState.WaitingNonPrecapture.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraCaptureState.ReadyToCapturePhoto.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public boolean isCameraWideAngle() {
        return false;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraController
    public void resetZoom() {
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void restoreCameraId(int id) {
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setPreviewSize(Size previewSize) {
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public <TPreviewLayer extends View> void switchFrontOrBackCamera(TPreviewLayer previewLayer, Function0<Unit> onComplete, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Camera2Controller(Context context, ICameraControllerDelegate delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.camera = new BlockingCamera2(context, this);
        this.focusLocker = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.core.camera2.Camera2Controller$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Camera2Controller.focusLocker_delegate$lambda$0(this.f$0);
            }
        });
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

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraController
    public ICameraSettings getCameraSettings() {
        return getCamera().getSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BlockingFocusLocker getFocusLocker() {
        return (BlockingFocusLocker) this.focusLocker.getValue();
    }

    static final BlockingFocusLocker focusLocker_delegate$lambda$0(Camera2Controller camera2Controller) {
        ICamera camera = camera2Controller.getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera2.CCCCamera2");
        return new BlockingFocusLocker((CCCCamera2) camera);
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraController
    public <TPreviewLayer extends View> void openCamera(TPreviewLayer previewLayer) {
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
        final TextureView textureView = (TextureView) previewLayer;
        ICamera.initializeCameraAsync$default(getCamera(), null, new Function0() { // from class: com.cccis.framework.camera.core.camera2.Camera2Controller$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Camera2Controller.openCamera$lambda$0$0(textureView, this);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCamera$lambda$0$0(TextureView textureView, Camera2Controller camera2Controller) {
        textureView.setVisibility(0);
        camera2Controller.getCamera().initializePreviewSurface(textureView, new Size(textureView.getWidth(), textureView.getHeight()));
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public int getCameraId() {
        return CameraFacing.BACK.ordinal();
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public Size getPreviewSize() {
        return getCamera().getPreviewSize();
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public Integer getCameraOrientation() {
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera2.CCCCamera2");
        CameraCharacteristics cameraCharacteristics = ((CCCCamera2) camera).getCameraCharacteristics();
        if (cameraCharacteristics != null) {
            return (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
        }
        return null;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.IBlockingCameraController
    public Object takePhoto(Continuation<? super TakePhotoResult> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new Camera2Controller$takePhoto$2$1(this, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraCallback
    public void onCameraCaptureStateChanged(CameraCaptureState captureState) {
        CameraFocusState autoFocusState;
        Intrinsics.checkNotNullParameter(captureState, "captureState");
        if (WhenMappings.$EnumSwitchMapping$0[captureState.ordinal()] == 5 && (autoFocusState = getCameraDeviceState().getAutoFocusState()) != null) {
            getFocusLocker().onLockFocusCompleted(autoFocusState);
        }
    }

    @Override // com.cccis.framework.camera.core.BaseCameraController, com.cccis.framework.camera.core.ICameraCallback
    public void onFocusStateChanged(CameraFocusState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        getDelegate().onAutoFocusStateChanged(state);
        Tracer.traceDebugC("Camera", state.name(), new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(state, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera2.Camera2Controller$onFocusStateChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: Camera2Controller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.camera2.Camera2Controller$onFocusStateChanged$1", f = "Camera2Controller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CameraFocusState $state;
        int label;
        final /* synthetic */ Camera2Controller this$0;

        /* JADX INFO: renamed from: com.cccis.framework.camera.core.camera2.Camera2Controller$onFocusStateChanged$1$WhenMappings */
        /* JADX INFO: compiled from: Camera2Controller.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CameraFocusState.values().length];
                try {
                    iArr[CameraFocusState.Focusing.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CameraFocusState.Focused.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CameraFocusState.FocusFailed.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CameraFocusState cameraFocusState, Camera2Controller camera2Controller, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = cameraFocusState;
            this.this$0 = camera2Controller;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$state, this.this$0, continuation);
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
            int i = WhenMappings.$EnumSwitchMapping$0[this.$state.ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    this.this$0.getFocusLocker().onLockFocusCompleted(this.$state);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final CameraDeviceState getCameraDeviceState() {
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera2.CCCCamera2");
        return ((CCCCamera2) camera).getCameraDeviceState();
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setExposureCompensation(int exposureCompensation) {
        throw new NotImplementedError("ExposureCompensation is not implemented for Camera2");
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public String setZoomLevel(float zoomLevel) {
        if (getCameraDeviceState().getPreviewRequestBuilder() == null) {
            return null;
        }
        Tracer.traceDebugC("Camera", "Setting Zoom to " + zoomLevel, new Object[0]);
        getCamera().setCropRegion(calculateCropRegionWithZoom(zoomLevel));
        return null;
    }

    private final Rect calculateCropRegionWithZoom(float zoomLevel) {
        ICamera camera = getCamera();
        Intrinsics.checkNotNull(camera, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera2.CCCCamera2");
        CameraCapabilities capabilities = ((CCCCamera2) camera).getCapabilities();
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Rect rect = (Rect) capabilities.getCameraCharacteristic(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        Float maxZoomLevel = getCameraSettings().getMaxZoomLevel();
        float fMin = Math.min(maxZoomLevel != null ? maxZoomLevel.floatValue() : 1.0f, zoomLevel);
        float fWidth = rect.width() / fMin;
        int iHeight = (int) ((rect.height() / fMin) / 2.0f);
        int i = (int) (fWidth / 2.0f);
        return new Rect(rect.centerX() - i, rect.centerY() - iHeight, rect.centerX() + i, rect.centerY() + iHeight);
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setFocusRegion(Rect region) {
        getCamera().setFocusAtRegion(region);
    }
}
