package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.vinScan.VinScanActivityComponent;
import com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate;
import com.cccis.framework.barcodeScanner.captureHandler.VinScanDecodeResult;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentType;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockVinCaptureRootController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u00101\u001a\u00020\u001fH\u0016J\b\u00102\u001a\u00020\u001fH\u0016J\n\u00103\u001a\u0004\u0018\u000104H\u0016J\b\u00105\u001a\u00020\u001fH\u0014J\u0014\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000107H\u0016J\u001a\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u000107H\u0016J\u0018\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001eH\u0016J\u0018\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020%2\u0006\u0010?\u001a\u00020\u001eH\u0016J\u001f\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\b\u0010I\u001a\u00020\u001fH\u0014R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR,\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R,\u0010$\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u001f0)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-¨\u0006J"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/TimeClockVinCaptureRootController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/widget/FrameLayout;", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVinScannerCaptureHandlerDelegate;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;", "activity", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;)V", "vinScannerViewModel", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "getVinScannerViewModel", "()Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "setVinScannerViewModel", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;)V", "deviceOrientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "getDeviceOrientationService", "()Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "setDeviceOrientationService", "(Lcom/cccis/framework/core/android/device/IDeviceOrientationService;)V", "hapticFeedback", "Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "getHapticFeedback", "()Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "setHapticFeedback", "(Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;)V", "onVinCapturedListener", "Lkotlin/Function2;", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult;", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "", "getOnVinCapturedListener", "()Lkotlin/jvm/functions/Function2;", "setOnVinCapturedListener", "(Lkotlin/jvm/functions/Function2;)V", "onVinCaptureFailedListener", "", "getOnVinCaptureFailedListener", "setOnVinCaptureFailedListener", "onCameraInitializedListener", "Lkotlin/Function0;", "getOnCameraInitializedListener", "()Lkotlin/jvm/functions/Function0;", "setOnCameraInitializedListener", "(Lkotlin/jvm/functions/Function0;)V", "onCameraAccessDeniedListener", "getOnCameraAccessDeniedListener", "setOnCameraAccessDeniedListener", "onCameraInitialized", "onCameraAccessDenied", "getFramingRect", "Landroid/graphics/Rect;", "run", "createComponent", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "parentComponent", "inject", "instance", "", "component", "onVinCaptured", "result", "captureSource", "onVinCaptureFailed", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "onProcessingFrame", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "frameCount", "Lkotlin/UInt;", "onProcessingFrame-Qn1smSk", "(Landroid/graphics/Bitmap;I)V", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockVinCaptureRootController extends ActivityViewController<BaseActivity, FrameLayout> implements IVinScannerCaptureHandlerDelegate, VideoCaptureViewController.Delegate {
    public static final int $stable = 8;

    @Inject
    public IDeviceOrientationService deviceOrientationService;

    @Inject
    public IVibrateBeepManager hapticFeedback;
    private Function0<Unit> onCameraAccessDeniedListener;
    private Function0<Unit> onCameraInitializedListener;
    private Function2<? super Throwable, ? super DataCaptureSource, Unit> onVinCaptureFailedListener;
    private Function2<? super VinScanDecodeResult, ? super DataCaptureSource, Unit> onVinCapturedListener;

    @Inject
    public VinScannerViewModel vinScannerViewModel;

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public Rect getFramingRect() {
        return null;
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate
    /* JADX INFO: renamed from: onProcessingFrame-Qn1smSk, reason: not valid java name */
    public void mo11064onProcessingFrameQn1smSk(Bitmap image, int frameCount) {
        Intrinsics.checkNotNullParameter(image, "image");
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeClockVinCaptureRootController(BaseActivity activity) {
        super(activity, new FrameLayout(activity), (ActivityViewController) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.onVinCapturedListener = new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockVinCaptureRootController.onVinCapturedListener$lambda$0((VinScanDecodeResult) obj, (DataCaptureSource) obj2);
            }
        };
        this.onVinCaptureFailedListener = new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockVinCaptureRootController.onVinCaptureFailedListener$lambda$0((Throwable) obj, (DataCaptureSource) obj2);
            }
        };
        this.onCameraInitializedListener = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onCameraAccessDeniedListener = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
    }

    public final VinScannerViewModel getVinScannerViewModel() {
        VinScannerViewModel vinScannerViewModel = this.vinScannerViewModel;
        if (vinScannerViewModel != null) {
            return vinScannerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewModel");
        return null;
    }

    public final void setVinScannerViewModel(VinScannerViewModel vinScannerViewModel) {
        Intrinsics.checkNotNullParameter(vinScannerViewModel, "<set-?>");
        this.vinScannerViewModel = vinScannerViewModel;
    }

    public final IDeviceOrientationService getDeviceOrientationService() {
        IDeviceOrientationService iDeviceOrientationService = this.deviceOrientationService;
        if (iDeviceOrientationService != null) {
            return iDeviceOrientationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceOrientationService");
        return null;
    }

    public final void setDeviceOrientationService(IDeviceOrientationService iDeviceOrientationService) {
        Intrinsics.checkNotNullParameter(iDeviceOrientationService, "<set-?>");
        this.deviceOrientationService = iDeviceOrientationService;
    }

    public final IVibrateBeepManager getHapticFeedback() {
        IVibrateBeepManager iVibrateBeepManager = this.hapticFeedback;
        if (iVibrateBeepManager != null) {
            return iVibrateBeepManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hapticFeedback");
        return null;
    }

    public final void setHapticFeedback(IVibrateBeepManager iVibrateBeepManager) {
        Intrinsics.checkNotNullParameter(iVibrateBeepManager, "<set-?>");
        this.hapticFeedback = iVibrateBeepManager;
    }

    static final Unit onVinCapturedListener$lambda$0(VinScanDecodeResult vinScanDecodeResult, DataCaptureSource dataCaptureSource) {
        Intrinsics.checkNotNullParameter(vinScanDecodeResult, "<unused var>");
        Intrinsics.checkNotNullParameter(dataCaptureSource, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<VinScanDecodeResult, DataCaptureSource, Unit> getOnVinCapturedListener() {
        return this.onVinCapturedListener;
    }

    public final void setOnVinCapturedListener(Function2<? super VinScanDecodeResult, ? super DataCaptureSource, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onVinCapturedListener = function2;
    }

    static final Unit onVinCaptureFailedListener$lambda$0(Throwable th, DataCaptureSource dataCaptureSource) {
        Intrinsics.checkNotNullParameter(th, "<unused var>");
        Intrinsics.checkNotNullParameter(dataCaptureSource, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<Throwable, DataCaptureSource, Unit> getOnVinCaptureFailedListener() {
        return this.onVinCaptureFailedListener;
    }

    public final void setOnVinCaptureFailedListener(Function2<? super Throwable, ? super DataCaptureSource, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onVinCaptureFailedListener = function2;
    }

    public final Function0<Unit> getOnCameraInitializedListener() {
        return this.onCameraInitializedListener;
    }

    public final void setOnCameraInitializedListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onCameraInitializedListener = function0;
    }

    public final Function0<Unit> getOnCameraAccessDeniedListener() {
        return this.onCameraAccessDeniedListener;
    }

    public final void setOnCameraAccessDeniedListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onCameraAccessDeniedListener = function0;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public void onCameraInitialized() {
        this.onCameraInitializedListener.invoke();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public void onCameraAccessDenied() {
        this.onCameraAccessDeniedListener.invoke();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        TActivity tactivity = this.activity;
        IInjector iInjector = tactivity instanceof IInjector ? (IInjector) tactivity : null;
        IDaggerComponent daggerComponent = iInjector != null ? iInjector.getDaggerComponent() : null;
        AuthenticatedActivityComponent authenticatedActivityComponent = daggerComponent instanceof AuthenticatedActivityComponent ? (AuthenticatedActivityComponent) daggerComponent : null;
        if (authenticatedActivityComponent == null) {
            return super.createComponent(parentComponent);
        }
        return authenticatedActivityComponent.getVinScanComponentFactory().create();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (component instanceof VinScanActivityComponent) {
            VinScanActivityComponent.INSTANCE.inject(instance, (VinScanActivityComponent) component);
        } else {
            super.inject(instance, component);
        }
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate
    public void onVinCaptured(VinScanDecodeResult result, DataCaptureSource captureSource) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        this.onVinCapturedListener.invoke(result, captureSource);
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate
    public void onVinCaptureFailed(Throwable error, DataCaptureSource captureSource) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        this.onVinCaptureFailedListener.invoke(error, captureSource);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        if (this.hapticFeedback != null) {
            try {
                getHapticFeedback().close();
            } catch (IOException unused) {
            }
        }
        super.onDispose();
    }
}
