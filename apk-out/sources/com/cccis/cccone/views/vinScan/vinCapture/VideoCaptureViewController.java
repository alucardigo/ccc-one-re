package com.cccis.cccone.views.vinScan.vinCapture;

import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.framework.camera.ui.ZoomDisplayItem;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.android.videoCapture.camera.CameraConfigurationManager;
import com.cccis.framework.core.android.videoCapture.camera.CameraManager;
import com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.objectmodel.Size;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoCaptureViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 h2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0003hijB'\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010>\u001a\u00020\u001aH\u0002J\u000e\u0010?\u001a\u00020@2\u0006\u0010\u0015\u001a\u00020\u0011J\b\u0010A\u001a\u00020@H\u0014J\b\u0010B\u001a\u00020@H\u0014J\b\u0010C\u001a\u00020@H\u0014J\b\u0010D\u001a\u00020@H\u0016J\b\u0010E\u001a\u00020@H\u0016J+\u0010F\u001a\u00020@2\u0006\u0010G\u001a\u00020%2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020J0I2\u0006\u0010K\u001a\u00020LH\u0016¢\u0006\u0002\u0010MJ\u0018\u0010N\u001a\u00020@2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u00020@2\u0006\u0010S\u001a\u00020TH\u0016J(\u0010U\u001a\u00020@2\u0006\u0010S\u001a\u00020T2\u0006\u0010V\u001a\u00020%2\u0006\u0010W\u001a\u00020%2\u0006\u0010X\u001a\u00020%H\u0016J\u0010\u0010Y\u001a\u00020@2\u0006\u0010S\u001a\u00020TH\u0016J\b\u0010Z\u001a\u00020@H\u0002J\b\u0010[\u001a\u00020@H\u0016J\b\u0010\\\u001a\u00020@H\u0016J\u0010\u0010]\u001a\u00020@2\u0006\u0010^\u001a\u00020\u0018H\u0016J\u0010\u0010_\u001a\u00020@2\u0006\u0010^\u001a\u00020\u0018H\u0016J\u0012\u0010`\u001a\u00020\u00112\b\b\u0002\u0010a\u001a\u00020\u0011H\u0002J\b\u0010b\u001a\u00020@H\u0002J\u0012\u0010c\u001a\u00020@2\b\u0010d\u001a\u0004\u0018\u00010TH\u0002J\b\u0010e\u001a\u00020\rH\u0002J\b\u0010f\u001a\u00020@H\u0002J\b\u0010g\u001a\u00020@H\u0014R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010'¨\u0006k"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "Lcom/cccis/cccone/views/vinScan/vinCapture/IVideoCaptureViewController;", "Landroid/view/SurfaceHolder$Callback;", "Landroid/hardware/Camera$PreviewCallback;", "activity", Promotion.ACTION_VIEW, "parent", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "callbackBuffer", "", "initCameraLock", "", "isStarted", "", "hasSurface", "cameraPermissionGrantedAction", "Lcom/cccis/framework/core/common/objectmodel/Action;", "forceSurfaceViewDestroy", "videoCaptureHandlers", "Ljava/util/ArrayList;", "Lcom/cccis/framework/core/android/videoCapture/camera/IVideoCaptureHandler;", "videoCaptureThreadPool", "Ljava/util/concurrent/ExecutorService;", "requiredRuntimePermissions", "", "Lcom/cccis/framework/core/android/security/PermissionRequestInfo;", "startTime", "Ljava/util/Date;", "getStartTime", "()Ljava/util/Date;", "setStartTime", "(Ljava/util/Date;)V", "frameCount", "", "getFrameCount", "()I", "setFrameCount", "(I)V", "cameraManager", "Lcom/cccis/framework/core/android/videoCapture/camera/CameraManager;", "getCameraManager", "()Lcom/cccis/framework/core/android/videoCapture/camera/CameraManager;", "setCameraManager", "(Lcom/cccis/framework/core/android/videoCapture/camera/CameraManager;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "delegate", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;)V", "currentOrientation", "getCurrentOrientation", "createVideoCaptureThreadPool", "setForceSurfaceViewDestroy", "", "run", "onActivated", "onDeactivated", "onResume", "onPause", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onPreviewFrame", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "camera", "Landroid/hardware/Camera;", "surfaceCreated", "holder", "Landroid/view/SurfaceHolder;", "surfaceChanged", "format", "width", "height", "surfaceDestroyed", "releaseCamera", "startVideoCapture", "stopVideoCapture", "registerVideoCaptureHandler", "handler", "unregisterVideoCaptureHandler", "hasCameraPermission", "shouldRequestPermissions", "initializePreviewSurface", "initCamera", "surfaceHolder", "getCallbackBuffer", "setSurfaceViewFrame", "onDispose", "Companion", "Delegate", "IVideoScanZoomControl", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VideoCaptureViewController extends ActivityViewController<BaseActivity, CaptureView> implements IVideoCaptureViewController, SurfaceHolder.Callback, Camera.PreviewCallback {
    private byte[] callbackBuffer;

    @Inject
    public CameraManager cameraManager;
    private Action cameraPermissionGrantedAction;
    private Delegate delegate;

    @Inject
    public Bus eventBus;
    private boolean forceSurfaceViewDestroy;
    private int frameCount;
    private boolean hasSurface;
    private final Object initCameraLock;
    private boolean isStarted;
    private final List<PermissionRequestInfo> requiredRuntimePermissions;
    private Date startTime;
    private final ArrayList<IVideoCaptureHandler> videoCaptureHandlers;
    private ExecutorService videoCaptureThreadPool;
    public static final int $stable = 8;
    private static final String TAG = "VideoCaptureViewController";

    /* JADX INFO: compiled from: VideoCaptureViewController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;", "", "onCameraInitialized", "", "onCameraAccessDenied", "getFramingRect", "Landroid/graphics/Rect;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        Rect getFramingRect();

        void onCameraAccessDenied();

        void onCameraInitialized();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCaptureViewController(BaseActivity activity, CaptureView view, ActivityViewController<?, ?> parent) {
        super(activity, view, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.initCameraLock = new Object();
        this.videoCaptureHandlers = new ArrayList<>();
        this.requiredRuntimePermissions = CollectionsKt.listOf(new PermissionRequestInfo("android.permission.CAMERA", AppPermissions.Camera.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE));
    }

    public final Date getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(Date date) {
        this.startTime = date;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public final void setFrameCount(int i) {
        this.frameCount = i;
    }

    public final CameraManager getCameraManager() {
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager != null) {
            return cameraManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
        return null;
    }

    public final void setCameraManager(CameraManager cameraManager) {
        Intrinsics.checkNotNullParameter(cameraManager, "<set-?>");
        this.cameraManager = cameraManager;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    private final int getCurrentOrientation() {
        int rotation = ((BaseActivity) this.activity).getWindowManager().getDefaultDisplay().getRotation();
        if (this.context.getResources().getConfiguration().orientation == 2) {
            return (rotation == 0 || rotation == 1) ? 0 : 8;
        }
        return (rotation == 0 || rotation == 3) ? 1 : 9;
    }

    private final ExecutorService createVideoCaptureThreadPool() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return executorServiceNewFixedThreadPool;
    }

    public final void setForceSurfaceViewDestroy(boolean forceSurfaceViewDestroy) {
        this.forceSurfaceViewDestroy = forceSurfaceViewDestroy;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        ((BaseActivity) this.activity).getWindow().addFlags(128);
        this.hasSurface = false;
        this.cameraPermissionGrantedAction = new Action() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                VideoCaptureViewController.run$lambda$0(this.f$0);
            }
        };
    }

    static final void run$lambda$0(VideoCaptureViewController videoCaptureViewController) {
        videoCaptureViewController.forceSurfaceViewDestroy = true;
        videoCaptureViewController.onActivated();
        videoCaptureViewController.forceSurfaceViewDestroy = false;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        if (!hasCameraPermission$default(this, false, 1, null)) {
            Delegate delegate = this.delegate;
            if (delegate != null) {
                delegate.onCameraAccessDenied();
                return;
            }
            return;
        }
        Tracer.traceInfo("Initializing camera preview surface from onActivated", new Object[0]);
        initializePreviewSurface();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        try {
            releaseCamera();
            if (this.hasSurface) {
                return;
            }
            ((CaptureView) this.view).getSurfaceView().getHolder().removeCallback(this);
        } catch (Exception e) {
            Tracer.traceError(e, "VideoCaptureViewController::onDeactivated", new Object[0]);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        super.onResume();
        ((BaseActivity) this.activity).setRequestedOrientation(getCurrentOrientation());
        if (hasCameraPermission(false)) {
            Tracer.traceInfo("Initializing camera preview surface from onResume", new Object[0]);
            initializePreviewSurface();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onPause() {
        super.onPause();
        releaseCamera();
        if (this.hasSurface) {
            return;
        }
        ((CaptureView) this.view).getSurfaceView().getHolder().removeCallback(this);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 10) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                Tracer.traceInfo("Permissions granted", new Object[0]);
                Action action = this.cameraPermissionGrantedAction;
                if (action != null) {
                    action.invoke();
                    return;
                }
                return;
            }
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(final byte[] data, Camera camera) {
        ExecutorService executorService;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.frameCount++;
        try {
            if (!this.videoCaptureHandlers.isEmpty() && (executorService = this.videoCaptureThreadPool) != null) {
                executorService.submit(new Runnable() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoCaptureViewController.onPreviewFrame$lambda$0(this.f$0, data);
                    }
                });
            }
        } catch (RejectedExecutionException unused) {
        }
        if (this.isStarted) {
            camera.addCallbackBuffer(data);
        }
    }

    static final void onPreviewFrame$lambda$0(VideoCaptureViewController videoCaptureViewController, byte[] bArr) {
        Iterator<IVideoCaptureHandler> it = videoCaptureViewController.videoCaptureHandlers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IVideoCaptureHandler next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IVideoCaptureHandler iVideoCaptureHandler = next;
            try {
                Rect framingRectInPreview = videoCaptureViewController.getCameraManager().getFramingRectInPreview();
                if (framingRectInPreview != null) {
                    iVideoCaptureHandler.onFrameReady(bArr, framingRectInPreview.width(), framingRectInPreview.height(), videoCaptureViewController.frameCount);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to handle video buffer frame", new Object[0]);
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(final SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.hasSurface) {
            return;
        }
        this.hasSurface = true;
        if (this.isActivated) {
            Tracer.traceInfo("Initializing camera from surfaceCreated callback", new Object[0]);
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.initCamera(holder);
                }
            });
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.hasSurface = false;
        releaseCamera();
    }

    private final void releaseCamera() {
        stopVideoCapture();
        getCameraManager().closeDriver();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.IVideoCaptureViewController
    public void startVideoCapture() {
        if (!this.isStarted && this.permissionManager.hasPermission("android.permission.CAMERA")) {
            this.frameCount = 0;
            this.startTime = new Date();
            getCameraManager().startPreview();
            getCameraManager().installPreviewFrameCallback(this, getCallbackBuffer());
            this.isStarted = true;
            this.videoCaptureThreadPool = createVideoCaptureThreadPool();
        }
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.IVideoCaptureViewController
    public void stopVideoCapture() {
        getCameraManager().stopPreview();
        this.isStarted = false;
        ExecutorService executorService = this.videoCaptureThreadPool;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.IVideoCaptureViewController
    public void registerVideoCaptureHandler(IVideoCaptureHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (this.videoCaptureHandlers.contains(handler)) {
            return;
        }
        this.videoCaptureHandlers.add(handler);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.IVideoCaptureViewController
    public void unregisterVideoCaptureHandler(IVideoCaptureHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.videoCaptureHandlers.remove(handler);
    }

    static /* synthetic */ boolean hasCameraPermission$default(VideoCaptureViewController videoCaptureViewController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return videoCaptureViewController.hasCameraPermission(z);
    }

    private final boolean hasCameraPermission(boolean shouldRequestPermissions) {
        boolean zHasPermission = this.permissionManager.hasPermission("android.permission.CAMERA");
        return (zHasPermission || !shouldRequestPermissions) ? zHasPermission : this.permissionManager.requestPermissions(this.requiredRuntimePermissions, 10);
    }

    private final void initializePreviewSurface() {
        if (!ViewUtil.containsView((ViewGroup) this.view, ((CaptureView) this.view).getSurfaceView())) {
            ((CaptureView) this.view).addView(((CaptureView) this.view).getSurfaceView());
        }
        SurfaceHolder holder = ((CaptureView) this.view).getSurfaceView().getHolder();
        if (!this.hasSurface) {
            holder.addCallback(this);
            if (this.forceSurfaceViewDestroy) {
                holder.setFormat(-3);
                return;
            }
            return;
        }
        Tracer.traceInfo("Initializing camera from initializePreviewSurface", new Object[0]);
        initCamera(holder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initCamera(final SurfaceHolder surfaceHolder) {
        synchronized (this.initCameraLock) {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VideoCaptureViewController.initCamera$lambda$0$0(this.f$0, surfaceHolder);
                }
            }, 1L);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCamera$lambda$0$0(VideoCaptureViewController videoCaptureViewController, SurfaceHolder surfaceHolder) {
        try {
            Object systemService = videoCaptureViewController.context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            videoCaptureViewController.getCameraManager().setManualFramingRect(point.x, point.y);
            if (!videoCaptureViewController.getCameraManager().isDriverOpen()) {
                videoCaptureViewController.getCameraManager().openDriver(surfaceHolder);
            } else {
                Tracer.traceInfo("Setting preview display on camera:  SurfaceHolder is " + surfaceHolder, new Object[0]);
                videoCaptureViewController.getCameraManager().setPreviewDisplay(surfaceHolder);
            }
            videoCaptureViewController.setSurfaceViewFrame();
            Delegate delegate = videoCaptureViewController.delegate;
            if (delegate != null) {
                delegate.onCameraInitialized();
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Unexpected error initializing camera", new Object[0]);
        }
    }

    private final byte[] getCallbackBuffer() {
        byte[] bArr = this.callbackBuffer;
        if (bArr != null) {
            Intrinsics.checkNotNull(bArr);
            return bArr;
        }
        Point bestPreviewSize = getCameraManager().getConfigManager().getBestPreviewSize();
        byte[] bArr2 = new byte[ImageUtil.getBufferSizeForYUVColorSpace(bestPreviewSize.x, bestPreviewSize.y)];
        this.callbackBuffer = bArr2;
        Intrinsics.checkNotNull(bArr2, "null cannot be cast to non-null type kotlin.ByteArray");
        return bArr2;
    }

    private final void setSurfaceViewFrame() {
        Size size;
        int width = ((CaptureView) this.view).getWidth();
        int height = ((CaptureView) this.view).getHeight();
        CameraConfigurationManager configManager = getCameraManager().getConfigManager();
        Intrinsics.checkNotNullExpressionValue(configManager, "getConfigManager(...)");
        Point bestPreviewSize = configManager.getBestPreviewSize();
        int cwRotationFromDisplayToCamera = configManager.getCwRotationFromDisplayToCamera();
        if ((cwRotationFromDisplayToCamera == 90) | (cwRotationFromDisplayToCamera == 270)) {
            size = new Size(bestPreviewSize.y, bestPreviewSize.x);
        } else {
            size = new Size(bestPreviewSize.x, bestPreviewSize.y);
        }
        if (width > size.getWidth() || height > size.getHeight()) {
            float width2 = size.getWidth() / size.getHeight();
            float f = height * width2;
            size.setHeight((int) (f / width2));
            size.setWidth((int) f);
        }
        ViewGroup.LayoutParams layoutParams = ((CaptureView) this.view).getSurfaceView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = size.getWidth();
        layoutParams2.height = size.getHeight();
        ((CaptureView) this.view).getSurfaceView().setLayoutParams(layoutParams2);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        releaseCamera();
        super.onDispose();
    }

    /* JADX INFO: compiled from: VideoCaptureViewController.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH&J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH&J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0014H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$IVideoScanZoomControl;", "", "lastZoomLevel", "", "getLastZoomLevel", "()Ljava/lang/Float;", "setLastZoomLevel", "(Ljava/lang/Float;)V", "lastRequestedZoomLevel", "getLastRequestedZoomLevel", "setLastRequestedZoomLevel", "getInitialZoom", "", "shouldReset", "", "createZoomDisplayMap", "", "Lcom/cccis/framework/camera/ui/ZoomDisplayItem;", "maxZoom", "initZoomControl", "", "defaultZoom", "setZoomLevel", "", "zoomLevel", "registerZoomListener", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface IVideoScanZoomControl {
        List<ZoomDisplayItem> createZoomDisplayMap(float maxZoom);

        int getInitialZoom(boolean shouldReset);

        Float getLastRequestedZoomLevel();

        Float getLastZoomLevel();

        void initZoomControl(int defaultZoom);

        void registerZoomListener();

        void setLastRequestedZoomLevel(Float f);

        void setLastZoomLevel(Float f);

        String setZoomLevel(float zoomLevel);

        /* JADX INFO: compiled from: VideoCaptureViewController.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ int getInitialZoom$default(IVideoScanZoomControl iVideoScanZoomControl, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInitialZoom");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return iVideoScanZoomControl.getInitialZoom(z);
        }
    }
}
