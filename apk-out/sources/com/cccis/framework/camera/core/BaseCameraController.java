package com.cccis.framework.camera.core;

import android.view.View;
import androidx.core.app.NotificationCompat;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.ConcurrencyUtilKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* JADX INFO: compiled from: BaseCameraController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001f\u0010\u001d\u001a\u00020\u001e\"\b\b\u0000\u0010\u001f*\u00020 2\u0006\u0010!\u001a\u0002H\u001fH&¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016J'\u0010&\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u001eH\u0016J\b\u0010,\u001a\u00020\u001eH\u0014J\b\u0010-\u001a\u00020\u001eH\u0014J\u0010\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020(H\u0016J\u0014\u00103\u001a\u00020\u001e2\n\u00104\u001a\u000605j\u0002`6H\u0016J\u0014\u00107\u001a\u00020\u001e2\n\u00104\u001a\u000605j\u0002`6H\u0016J\u0010\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020<H\u0016J\u000e\u0010=\u001a\u00020>H\u0096@¢\u0006\u0002\u0010?J\b\u0010@\u001a\u00020\u001eH\u0016J \u0010A\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020(2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010DH\u0016J\u0010\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u00020\u001eH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u00020\u0012X¤\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006I"}, d2 = {"Lcom/cccis/framework/camera/core/BaseCameraController;", "Lcom/cccis/framework/camera/core/ICameraCallback;", "Lcom/cccis/framework/camera/core/IBlockingCameraController;", "Lkotlinx/coroutines/CoroutineScope;", "delegate", "Lcom/cccis/framework/camera/core/ICameraControllerDelegate;", "<init>", "(Lcom/cccis/framework/camera/core/ICameraControllerDelegate;)V", "getDelegate", "()Lcom/cccis/framework/camera/core/ICameraControllerDelegate;", "lastRequestedZoomLevel", "", "getLastRequestedZoomLevel", "()Ljava/lang/Float;", "setLastRequestedZoomLevel", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "camera", "Lcom/cccis/framework/camera/core/IBlockingCamera;", "getCamera", "()Lcom/cccis/framework/camera/core/IBlockingCamera;", "setCamera", "(Lcom/cccis/framework/camera/core/IBlockingCamera;)V", "getCameraSettings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "coroutineContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "getCoroutineContext", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "openCamera", "", "TPreviewLayer", "Landroid/view/View;", "previewLayer", "(Landroid/view/View;)V", "onCameraClosed", "cameraId", "", "onCameraOpened", "isFlashSupported", "", "shouldResetZoom", "(IZLjava/lang/Boolean;)V", "onCameraReadyForPreview", "onCameraPreviewStarting", "onCameraPreviewStarted", "onShutterStateChanged", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/framework/camera/core/ShutterState;", "onCameraPreviewingStateChanged", "isPreviewing", "onCameraFailedInitialization", NotificationCompat.CATEGORY_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "onCameraError", "onCameraCaptureStateChanged", "captureState", "Lcom/cccis/framework/camera/core/CameraCaptureState;", "onFocusStateChanged", "Lcom/cccis/framework/camera/core/CameraFocusState;", "takePhoto", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPreviewAsync", "stopPreviewAsync", "releaseCam", "stopped", "Lkotlin/Function0;", "setFlashMode", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "resetZoom", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseCameraController implements ICameraCallback, IBlockingCameraController, CoroutineScope {
    private final ExecutorCoroutineDispatcher coroutineContext;
    private final ICameraControllerDelegate delegate;
    private Float lastRequestedZoomLevel;

    protected abstract IBlockingCamera getCamera();

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraPreviewingStateChanged(boolean isPreviewing) {
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public abstract <TPreviewLayer extends View> void openCamera(TPreviewLayer previewLayer);

    protected abstract void setCamera(IBlockingCamera iBlockingCamera);

    @Override // com.cccis.framework.camera.core.IBlockingCameraController
    public Object takePhoto(Continuation<? super TakePhotoResult> continuation) {
        return takePhoto$suspendImpl(this, continuation);
    }

    public BaseCameraController(ICameraControllerDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.coroutineContext = ConcurrencyUtilKt.singleThreadDispatcher();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ICameraControllerDelegate getDelegate() {
        return this.delegate;
    }

    protected final Float getLastRequestedZoomLevel() {
        return this.lastRequestedZoomLevel;
    }

    protected final void setLastRequestedZoomLevel(Float f) {
        this.lastRequestedZoomLevel = f;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public ICameraSettings getCameraSettings() {
        return getCamera().getSettings();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public ExecutorCoroutineDispatcher getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraClosed(int cameraId) {
        this.delegate.onCameraClosed(cameraId);
        Tracer.traceInfo("Camera id(" + cameraId + ") closed successfully", new Object[0]);
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraOpened(int cameraId, boolean isFlashSupported, Boolean shouldResetZoom) {
        this.delegate.onCameraOpened(cameraId, isFlashSupported, shouldResetZoom);
        Tracer.traceInfo("Camera id(" + cameraId + ") opened successfully", new Object[0]);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.core.BaseCameraController$onCameraReadyForPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseCameraController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.core.BaseCameraController$onCameraReadyForPreview$1", f = "BaseCameraController.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, nl = {36}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseCameraController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BaseCameraController.this.getDelegate().onCameraReadyForPreview(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BaseCameraController.this.startPreviewAsync();
            } catch (Exception e) {
                BaseCameraController.this.getDelegate().onCameraError(new CCCCameraException("An error occurred while trying to start camera preview", e, null, 4, null));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraReadyForPreview() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    protected void onCameraPreviewStarting() {
        Tracer.traceInfo("Preview starting for Camera id: " + getCameraId(), new Object[0]);
    }

    protected void onCameraPreviewStarted() {
        Tracer.traceInfo("Preview started for Camera id: " + getCameraId(), new Object[0]);
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onShutterStateChanged(ShutterState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.delegate.onShutterStateChanged(state);
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraFailedInitialization(Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
        this.delegate.onCameraError(err);
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraError(Exception err) {
        Intrinsics.checkNotNullParameter(err, "err");
        this.delegate.onCameraError(err);
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onCameraCaptureStateChanged(CameraCaptureState captureState) {
        Intrinsics.checkNotNullParameter(captureState, "captureState");
        this.delegate.onCameraCaptureStateChanged(captureState);
    }

    @Override // com.cccis.framework.camera.core.ICameraCallback
    public void onFocusStateChanged(CameraFocusState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.delegate.onAutoFocusStateChanged(state);
    }

    static /* synthetic */ Object takePhoto$suspendImpl(BaseCameraController baseCameraController, Continuation<? super TakePhotoResult> continuation) {
        return baseCameraController.getCamera().takePhoto(continuation);
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void startPreviewAsync() {
        Tracer.traceInfo("BaseCameraController::StartPreviewAsync", new Object[0]);
        onCameraPreviewStarting();
        getCamera().startPreviewAsync(new Function0() { // from class: com.cccis.framework.camera.core.BaseCameraController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCameraController.startPreviewAsync$lambda$0(this.f$0);
            }
        });
    }

    static final Unit startPreviewAsync$lambda$0(BaseCameraController baseCameraController) {
        baseCameraController.onCameraPreviewStarted();
        Tracer.traceInfo("Preview started for Camera id: " + baseCameraController.getCameraId(), new Object[0]);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void stopPreviewAsync(final boolean releaseCam, final Function0<Unit> stopped) {
        Tracer.traceInfo("Stopping preview for Camera id: " + getCameraId(), new Object[0]);
        getCamera().stopPreviewAsync(new Function0() { // from class: com.cccis.framework.camera.core.BaseCameraController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCameraController.stopPreviewAsync$lambda$0(this.f$0, releaseCam, stopped);
            }
        });
    }

    static final Unit stopPreviewAsync$lambda$0(final BaseCameraController baseCameraController, boolean z, final Function0 function0) {
        Tracer.traceInfo("Camera id: " + baseCameraController.getCameraId() + " stopped for camera", new Object[0]);
        if (z) {
            baseCameraController.getCamera().releaseCameraAsync(new Function0() { // from class: com.cccis.framework.camera.core.BaseCameraController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BaseCameraController.stopPreviewAsync$lambda$0$0(this.f$0, function0);
                }
            });
        } else {
            Tracer.traceInfo("Camera id: " + baseCameraController.getCameraId() + " stopped", new Object[0]);
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stopPreviewAsync$lambda$0$0(BaseCameraController baseCameraController, Function0 function0) {
        Tracer.traceInfo("Camera id: " + baseCameraController.getCameraId() + " stopped and released", new Object[0]);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void setFlashMode(FlashMode flashMode) {
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        try {
            getCamera().setFlashMode(flashMode);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to set flash mode to " + flashMode.name(), new Object[0]);
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraController
    public void resetZoom() {
        this.lastRequestedZoomLevel = null;
    }
}
