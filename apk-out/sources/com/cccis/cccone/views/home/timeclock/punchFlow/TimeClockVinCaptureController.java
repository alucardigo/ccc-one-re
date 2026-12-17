package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.graphics.Bitmap;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.vinScan.vinCapture.CaptureView;
import com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinDecodeResult;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.barcodeScanner.VinScannerConfiguration;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.barcodeScanner.captureHandler.VinScanDecodeResult;
import com.cccis.framework.barcodeScanner.captureHandler.VinScannerHandler;
import com.cccis.framework.core.android.device.DeviceOrientation;
import com.cccis.framework.core.android.videoCapture.camera.CameraManager;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.zxing.BarcodeFormat;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: TimeClockVinCaptureController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010I\u001a\u00020\u000eJ\u0006\u0010J\u001a\u00020\u000eJ\u0006\u0010K\u001a\u00020\u000eJ\u0006\u0010L\u001a\u00020\u000eJ\u000e\u0010M\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020.J\b\u0010O\u001a\u0004\u0018\u00010)J\u000e\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020HJ\u0006\u0010R\u001a\u00020\u000eJ\u0015\u0010S\u001a\u00020\u000e2\u0006\u0010T\u001a\u00020U¢\u0006\u0004\bV\u0010WJ\b\u0010X\u001a\u00020\u000eH\u0002J\b\u0010Y\u001a\u00020\u000eH\u0002J\b\u0010Z\u001a\u00020\u000eH\u0002J\u0018\u0010[\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020_H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R,\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u000e0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R&\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR&\u0010(\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001aR(\u0010,\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020.0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR$\u00102\u001a\u00020.2\u0006\u00101\u001a\u00020.@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00107\u001a\u0002062\u0006\u00101\u001a\u000206@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/TimeClockVinCaptureController;", "", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lkotlinx/coroutines/CoroutineScope;)V", "captureView", "Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "getCaptureView", "()Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "onScanStarted", "Lkotlin/Function0;", "", "getOnScanStarted", "()Lkotlin/jvm/functions/Function0;", "setOnScanStarted", "(Lkotlin/jvm/functions/Function0;)V", "onWorkfiles", "Lkotlin/Function1;", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getOnWorkfiles", "()Lkotlin/jvm/functions/Function1;", "setOnWorkfiles", "(Lkotlin/jvm/functions/Function1;)V", "onNoWorkfile", "getOnNoWorkfile", "setOnNoWorkfile", "onDecodeError", "", "getOnDecodeError", "setOnDecodeError", "onCameraAccessDenied", "getOnCameraAccessDenied", "setOnCameraAccessDenied", "onVinCaptureFailed", "getOnVinCaptureFailed", "setOnVinCaptureFailed", "onZoomBoundsReady", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/ZoomBounds;", "getOnZoomBoundsReady", "setOnZoomBoundsReady", "onResolveVinLocally", "", "", "getOnResolveVinLocally", "setOnResolveVinLocally", "value", "isCaptureEnabled", "()Z", "setCaptureEnabled", "(Z)V", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "captureMode", "getCaptureMode", "()Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "setCaptureMode", "(Lcom/cccis/framework/barcodeScanner/VinCaptureMode;)V", "root", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/TimeClockVinCaptureRootController;", "videoCaptureVc", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;", "vinScanHandler", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinScannerHandler;", "started", "paused", "pendingResumeJob", "Lkotlinx/coroutines/Job;", "torchOn", "lastZoomRatio", "", "start", "onResume", "onPause", "dispose", "setTorch", DebugKt.DEBUG_PROPERTY_VALUE_ON, "zoomBounds", "applyZoomRatio", "ratio", "resumeScanning", "resumeScanningAfterDelay", "duration", "Lkotlin/time/Duration;", "resumeScanningAfterDelay-LRDsOJo", "(J)V", "cancelPendingResume", "onCameraReady", "applyBarcodeFormats", "handleVinCaptured", "result", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult;", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockVinCaptureController {
    public static final int $stable = 8;
    private final BaseActivity activity;
    private VinCaptureMode captureMode;
    private final CaptureView captureView;
    private boolean isCaptureEnabled;
    private float lastZoomRatio;
    private Function0<Unit> onCameraAccessDenied;
    private Function1<? super Throwable, Unit> onDecodeError;
    private Function0<Unit> onNoWorkfile;
    private Function1<? super String, Boolean> onResolveVinLocally;
    private Function0<Unit> onScanStarted;
    private Function1<? super Throwable, Unit> onVinCaptureFailed;
    private Function1<? super List<? extends WorkFile>, Unit> onWorkfiles;
    private Function1<? super ZoomBounds, Unit> onZoomBoundsReady;
    private boolean paused;
    private Job pendingResumeJob;
    private final TimeClockVinCaptureRootController root;
    private final CoroutineScope scope;
    private boolean started;
    private boolean torchOn;
    private VideoCaptureViewController videoCaptureVc;
    private VinScannerHandler vinScanHandler;

    static final boolean onResolveVinLocally$lambda$0(String str) {
        return false;
    }

    public TimeClockVinCaptureController(BaseActivity activity, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.activity = activity;
        this.scope = scope;
        this.captureView = new CaptureView(activity);
        this.onScanStarted = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onWorkfiles = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinCaptureController.onWorkfiles$lambda$0((List) obj);
            }
        };
        this.onNoWorkfile = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onDecodeError = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinCaptureController.onDecodeError$lambda$0((Throwable) obj);
            }
        };
        this.onCameraAccessDenied = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onVinCaptureFailed = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinCaptureController.onVinCaptureFailed$lambda$0((Throwable) obj);
            }
        };
        this.onZoomBoundsReady = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinCaptureController.onZoomBoundsReady$lambda$0((ZoomBounds) obj);
            }
        };
        this.onResolveVinLocally = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeClockVinCaptureController.onResolveVinLocally$lambda$0((String) obj));
            }
        };
        this.isCaptureEnabled = true;
        this.captureMode = VinCaptureMode.BarCode;
        this.root = new TimeClockVinCaptureRootController(activity);
        this.lastZoomRatio = 1.0f;
    }

    public final CaptureView getCaptureView() {
        return this.captureView;
    }

    public final Function0<Unit> getOnScanStarted() {
        return this.onScanStarted;
    }

    public final void setOnScanStarted(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onScanStarted = function0;
    }

    static final Unit onWorkfiles$lambda$0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<List<? extends WorkFile>, Unit> getOnWorkfiles() {
        return this.onWorkfiles;
    }

    public final void setOnWorkfiles(Function1<? super List<? extends WorkFile>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onWorkfiles = function1;
    }

    public final Function0<Unit> getOnNoWorkfile() {
        return this.onNoWorkfile;
    }

    public final void setOnNoWorkfile(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onNoWorkfile = function0;
    }

    static final Unit onDecodeError$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<Throwable, Unit> getOnDecodeError() {
        return this.onDecodeError;
    }

    public final void setOnDecodeError(Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onDecodeError = function1;
    }

    public final Function0<Unit> getOnCameraAccessDenied() {
        return this.onCameraAccessDenied;
    }

    public final void setOnCameraAccessDenied(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onCameraAccessDenied = function0;
    }

    static final Unit onVinCaptureFailed$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<Throwable, Unit> getOnVinCaptureFailed() {
        return this.onVinCaptureFailed;
    }

    public final void setOnVinCaptureFailed(Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onVinCaptureFailed = function1;
    }

    static final Unit onZoomBoundsReady$lambda$0(ZoomBounds it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<ZoomBounds, Unit> getOnZoomBoundsReady() {
        return this.onZoomBoundsReady;
    }

    public final void setOnZoomBoundsReady(Function1<? super ZoomBounds, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onZoomBoundsReady = function1;
    }

    public final Function1<String, Boolean> getOnResolveVinLocally() {
        return this.onResolveVinLocally;
    }

    public final void setOnResolveVinLocally(Function1<? super String, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onResolveVinLocally = function1;
    }

    /* JADX INFO: renamed from: isCaptureEnabled, reason: from getter */
    public final boolean getIsCaptureEnabled() {
        return this.isCaptureEnabled;
    }

    public final void setCaptureEnabled(boolean z) {
        if (this.isCaptureEnabled == z) {
            return;
        }
        this.isCaptureEnabled = z;
        if (z || !this.started) {
            return;
        }
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.stopVideoCapture();
    }

    public final VinCaptureMode getCaptureMode() {
        return this.captureMode;
    }

    public final void setCaptureMode(VinCaptureMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.captureMode == value) {
            return;
        }
        this.captureMode = value;
        if (this.started) {
            VinScannerHandler vinScannerHandler = this.vinScanHandler;
            if (vinScannerHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScanHandler");
                vinScannerHandler = null;
            }
            vinScannerHandler.reset();
            applyBarcodeFormats();
        }
    }

    public final void start() {
        if (this.started) {
            return;
        }
        this.root.setOnVinCapturedListener(new C10801(this));
        this.root.setOnCameraInitializedListener(new AnonymousClass2(this));
        this.root.setOnCameraAccessDeniedListener(new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockVinCaptureController.start$lambda$0(this.f$0);
            }
        });
        this.root.setOnVinCaptureFailedListener(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockVinCaptureController.start$lambda$1(this.f$0, (Throwable) obj, (DataCaptureSource) obj2);
            }
        });
        this.root.execute();
        VideoCaptureViewController videoCaptureViewController = new VideoCaptureViewController(this.activity, this.captureView, this.root);
        this.videoCaptureVc = videoCaptureViewController;
        videoCaptureViewController.setDelegate(this.root);
        TimeClockVinCaptureRootController timeClockVinCaptureRootController = this.root;
        VideoCaptureViewController videoCaptureViewController2 = this.videoCaptureVc;
        VideoCaptureViewController videoCaptureViewController3 = null;
        if (videoCaptureViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            videoCaptureViewController2 = null;
        }
        timeClockVinCaptureRootController.addViewController(videoCaptureViewController2);
        VideoCaptureViewController videoCaptureViewController4 = this.videoCaptureVc;
        if (videoCaptureViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            videoCaptureViewController4 = null;
        }
        videoCaptureViewController4.execute();
        VinScannerHandler vinScannerHandler = new VinScannerHandler(this.root.getDeviceOrientationService());
        this.vinScanHandler = vinScannerHandler;
        vinScannerHandler.setDelegate(this.root);
        applyBarcodeFormats();
        VideoCaptureViewController videoCaptureViewController5 = this.videoCaptureVc;
        if (videoCaptureViewController5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            videoCaptureViewController5 = null;
        }
        VinScannerHandler vinScannerHandler2 = this.vinScanHandler;
        if (vinScannerHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanHandler");
            vinScannerHandler2 = null;
        }
        videoCaptureViewController5.registerVideoCaptureHandler(vinScannerHandler2);
        this.root.getDeviceOrientationService().beginListening();
        this.started = true;
        VideoCaptureViewController videoCaptureViewController6 = this.videoCaptureVc;
        if (videoCaptureViewController6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
        } else {
            videoCaptureViewController3 = videoCaptureViewController6;
        }
        videoCaptureViewController3.activate();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeClockVinCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C10801 extends FunctionReferenceImpl implements Function2<VinScanDecodeResult, DataCaptureSource, Unit> {
        C10801(Object obj) {
            super(2, obj, TimeClockVinCaptureController.class, "handleVinCaptured", "handleVinCaptured(Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult;Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(VinScanDecodeResult vinScanDecodeResult, DataCaptureSource dataCaptureSource) {
            invoke2(vinScanDecodeResult, dataCaptureSource);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(VinScanDecodeResult p0, DataCaptureSource p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((TimeClockVinCaptureController) this.receiver).handleVinCaptured(p0, p1);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockVinCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, TimeClockVinCaptureController.class, "onCameraReady", "onCameraReady()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((TimeClockVinCaptureController) this.receiver).onCameraReady();
        }
    }

    static final Unit start$lambda$0(TimeClockVinCaptureController timeClockVinCaptureController) {
        timeClockVinCaptureController.onCameraAccessDenied.invoke();
        return Unit.INSTANCE;
    }

    static final Unit start$lambda$1(TimeClockVinCaptureController timeClockVinCaptureController, Throwable error, DataCaptureSource dataCaptureSource) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(dataCaptureSource, "<unused var>");
        timeClockVinCaptureController.onVinCaptureFailed.invoke(error);
        return Unit.INSTANCE;
    }

    public final void onResume() {
        if (this.started) {
            this.paused = false;
            this.root.getDeviceOrientationService().beginListening();
            this.root.getHapticFeedback().restart();
            VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
            if (videoCaptureViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
                videoCaptureViewController = null;
            }
            videoCaptureViewController.onResume();
        }
    }

    public final void onPause() {
        if (this.started) {
            this.paused = true;
            cancelPendingResume();
            this.root.getDeviceOrientationService().endListening();
            VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
            if (videoCaptureViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
                videoCaptureViewController = null;
            }
            videoCaptureViewController.onPause();
        }
    }

    public final void dispose() {
        if (this.started) {
            this.started = false;
            cancelPendingResume();
            this.root.getDeviceOrientationService().endListening();
            VinScannerHandler vinScannerHandler = this.vinScanHandler;
            VideoCaptureViewController videoCaptureViewController = null;
            if (vinScannerHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScanHandler");
                vinScannerHandler = null;
            }
            vinScannerHandler.end();
            VideoCaptureViewController videoCaptureViewController2 = this.videoCaptureVc;
            if (videoCaptureViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            } else {
                videoCaptureViewController = videoCaptureViewController2;
            }
            videoCaptureViewController.deactivate();
            this.root.dispose();
            this.activity.getWindow().clearFlags(128);
        }
    }

    public final void setTorch(boolean on) {
        this.torchOn = on;
        if (this.started) {
            VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
            if (videoCaptureViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
                videoCaptureViewController = null;
            }
            videoCaptureViewController.getCameraManager().setTorchState(on);
        }
    }

    public final ZoomBounds zoomBounds() {
        Integer num;
        if (!this.started) {
            return null;
        }
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            videoCaptureViewController = null;
        }
        List<Integer> cameraZoomRatio = videoCaptureViewController.getCameraManager().getCameraZoomRatio();
        if (cameraZoomRatio == null || (num = (Integer) CollectionsKt.lastOrNull((List) cameraZoomRatio)) == null) {
            return null;
        }
        return new ZoomBounds(1.0f, num.intValue() / 100.0f);
    }

    public final void applyZoomRatio(float ratio) {
        this.lastZoomRatio = ratio;
        if (this.started) {
            VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
            Integer next = null;
            if (videoCaptureViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
                videoCaptureViewController = null;
            }
            CameraManager cameraManager = videoCaptureViewController.getCameraManager();
            List<Integer> cameraZoomRatio = cameraManager.getCameraZoomRatio();
            if (cameraZoomRatio == null) {
                return;
            }
            int cameraMaxZoom = cameraManager.getCameraMaxZoom();
            Iterator<Integer> it = new IntRange(0, cameraMaxZoom).iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    float fAbs = Math.abs((cameraZoomRatio.get(next.intValue()).floatValue() / 100.0f) - ratio);
                    do {
                        Integer next2 = it.next();
                        float fAbs2 = Math.abs((cameraZoomRatio.get(next2.intValue()).floatValue() / 100.0f) - ratio);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            next = next2;
                            fAbs = fAbs2;
                        }
                    } while (it.hasNext());
                }
            }
            Integer num = next;
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == cameraMaxZoom) {
                    iIntValue--;
                }
                cameraManager.applyNewZoom(RangesKt.coerceAtLeast(iIntValue, 0));
            }
        }
    }

    public final void resumeScanning() {
        if (this.started && !this.paused && this.isCaptureEnabled) {
            VinScannerHandler vinScannerHandler = this.vinScanHandler;
            VideoCaptureViewController videoCaptureViewController = null;
            if (vinScannerHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScanHandler");
                vinScannerHandler = null;
            }
            vinScannerHandler.reset();
            VideoCaptureViewController videoCaptureViewController2 = this.videoCaptureVc;
            if (videoCaptureViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            } else {
                videoCaptureViewController = videoCaptureViewController2;
            }
            videoCaptureViewController.startVideoCapture();
        }
    }

    /* JADX INFO: renamed from: resumeScanningAfterDelay-LRDsOJo, reason: not valid java name */
    public final void m11063resumeScanningAfterDelayLRDsOJo(long duration) {
        cancelPendingResume();
        this.pendingResumeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TimeClockVinCaptureController$resumeScanningAfterDelay$1(duration, this, null), 3, null);
    }

    private final void cancelPendingResume() {
        Job job = this.pendingResumeJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pendingResumeJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCameraReady() {
        if (this.started) {
            if (this.torchOn) {
                VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
                if (videoCaptureViewController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
                    videoCaptureViewController = null;
                }
                videoCaptureViewController.getCameraManager().setTorchState(true);
            }
            applyZoomRatio(this.lastZoomRatio);
            ZoomBounds zoomBounds = zoomBounds();
            if (zoomBounds != null) {
                this.onZoomBoundsReady.invoke(zoomBounds);
            }
            resumeScanning();
        }
    }

    private final void applyBarcodeFormats() {
        VinScannerHandler vinScannerHandler = this.vinScanHandler;
        if (vinScannerHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanHandler");
            vinScannerHandler = null;
        }
        vinScannerHandler.getZxingHandler().configureZxing(null, VinScannerConfiguration.INSTANCE.getSupportedBarcodeFormats(this.captureMode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleVinCaptured(VinScanDecodeResult result, DataCaptureSource captureSource) {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVc;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVc");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.stopVideoCapture();
        if (this.isCaptureEnabled) {
            this.root.getHapticFeedback().vibrateAndBeep();
            this.onScanStarted.invoke();
            if (this.onResolveVinLocally.invoke(result.vin).booleanValue()) {
                return;
            }
            VinCaptureMode vinCaptureMode = result.barcodeFormat == BarcodeFormat.CODE_39 ? VinCaptureMode.BarCode : VinCaptureMode.QRCode;
            String str = result.vin;
            String str2 = result.text;
            BarcodeFormat barcodeFormat = result.barcodeFormat;
            Bitmap bitmap = result.barcodeImage;
            Object obj = result.interfaceOrientation;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.cccis.framework.core.android.device.DeviceOrientation");
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain(), null, new AnonymousClass1(result, new VinCaptureInfo(str, str2, barcodeFormat, vinCaptureMode, bitmap, (DeviceOrientation) obj, captureSource), null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$handleVinCaptured$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockVinCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureController$handleVinCaptured$1", f = "TimeClockVinCaptureController.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, nl = {228}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VinScanDecodeResult $result;
        final /* synthetic */ VinCaptureInfo $vinCaptureInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VinScanDecodeResult vinScanDecodeResult, VinCaptureInfo vinCaptureInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = vinScanDecodeResult;
            this.$vinCaptureInfo = vinCaptureInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockVinCaptureController.this.new AnonymousClass1(this.$result, this.$vinCaptureInfo, continuation);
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
                    obj = TimeClockVinCaptureController.this.root.getVinScannerViewModel().decodeVinAsync(this.$result.vin, this.$vinCaptureInfo, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                VinDecodeResult vinDecodeResult = (VinDecodeResult) obj;
                boolean z = vinDecodeResult instanceof VinDecodeResult.ExistingWorkfiles;
                TimeClockVinCaptureController timeClockVinCaptureController = TimeClockVinCaptureController.this;
                if (z) {
                    timeClockVinCaptureController.getOnWorkfiles().invoke(((VinDecodeResult.ExistingWorkfiles) vinDecodeResult).getWorkfiles());
                } else {
                    timeClockVinCaptureController.getOnNoWorkfile().invoke();
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                TracerKt.getTracerX().traceError("VIN decode failed", KMPErrorFactory.INSTANCE.createError(th));
                TimeClockVinCaptureController.this.getOnDecodeError().invoke(th);
            }
            return Unit.INSTANCE;
        }
    }
}
