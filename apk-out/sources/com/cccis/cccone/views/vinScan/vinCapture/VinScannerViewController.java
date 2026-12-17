package com.cccis.cccone.views.vinScan.vinCapture;

import android.R;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.Menu;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.fastId.FastIdViewModelKt;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.cccone.views.vinScan.VinScanGuidelineView;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromVinScan;
import com.cccis.framework.barcodeScanner.BarcodeFormat_AnalyticsKt;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.barcodeScanner.VinScannerConfiguration;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate;
import com.cccis.framework.barcodeScanner.captureHandler.VinScanDecodeResult;
import com.cccis.framework.barcodeScanner.captureHandler.VinScannerHandler;
import com.cccis.framework.barcodeScanner.errors.VinScanValidationError;
import com.cccis.framework.camera.ui.IZoomListener;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.camera.ui.ZoomDisplayItem;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.device.DeviceOrientation;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.android.DecodeResult;
import io.ktor.http.ContentType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: VinScannerViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006BS\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010A\u001a\u00020BH\u0014J\u0018\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0016J\u0018\u0010H\u001a\u00020B2\u0006\u0010I\u001a\u00020J2\u0006\u0010F\u001a\u00020GH\u0016J\u001f\u0010K\u001a\u00020B2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0018\u0010R\u001a\u00020B2\u0006\u0010S\u001a\u00020\n2\u0006\u0010<\u001a\u00020\nH\u0002J\b\u0010T\u001a\u00020BH\u0002J\b\u0010U\u001a\u00020BH\u0002J\b\u0010V\u001a\u00020BH\u0002J\u0010\u0010W\u001a\u00020B2\u0006\u0010X\u001a\u00020\nH\u0002J\b\u0010Y\u001a\u00020BH\u0014J\u0006\u0010Z\u001a\u00020BJ\b\u0010[\u001a\u00020BH\u0014J\b\u0010\\\u001a\u00020BH\u0016J\b\u0010]\u001a\u00020BH\u0016J\b\u0010^\u001a\u00020BH\u0016J\u0018\u0010_\u001a\u00020B2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020cH\u0002J\b\u0010d\u001a\u00020BH\u0002J\"\u0010e\u001a\u00020B2\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020i2\b\b\u0002\u0010j\u001a\u000204H\u0002J\u0010\u0010m\u001a\u0002042\u0006\u0010k\u001a\u00020lH\u0016J0\u0010n\u001a\u00020B2\u0006\u0010h\u001a\u00020i2\u0006\u0010o\u001a\u00020p2\b\u0010q\u001a\u0004\u0018\u00010r2\u0006\u0010s\u001a\u000204H\u0096@¢\u0006\u0002\u0010tJ\b\u0010u\u001a\u00020BH\u0016J\u0010\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u000204H\u0016J\b\u0010y\u001a\u00020BH\u0016J\b\u0010z\u001a\u00020{H\u0016J\u000e\u0010|\u001a\u00020B2\u0006\u00103\u001a\u000204J \u0010}\u001a\u00020B2\r\u0010~\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010{J\t\u0010\u0082\u0001\u001a\u00020BH\u0016J\t\u0010\u0083\u0001\u001a\u00020BH\u0014J\u0012\u0010\u0084\u0001\u001a\u00020B2\u0007\u0010\u0085\u0001\u001a\u00020wH\u0017J\u0015\u0010\u0086\u0001\u001a\u0004\u0018\u00010g2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0016J\u001b\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00012\b\u0010\u008c\u0001\u001a\u00030\u0088\u0001H\u0016J\u0013\u0010\u0093\u0001\u001a\u00020B2\b\u0010\u0094\u0001\u001a\u00030\u0088\u0001H\u0002J\t\u0010\u0098\u0001\u001a\u00020BH\u0002J\t\u0010\u0099\u0001\u001a\u00020BH\u0016J\u0015\u0010\u009a\u0001\u001a\u0004\u0018\u00010g2\b\u0010\u0094\u0001\u001a\u00030\u0088\u0001H\u0002R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000206X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u000e\u0010;\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u00020\n2\u0006\u0010<\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000R%\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u0001X\u0096\u000e¢\u0006\u0015\n\u0003\u0010\u0092\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R%\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0088\u0001X\u0096\u000e¢\u0006\u0015\n\u0003\u0010\u0092\u0001\u001a\u0006\b\u0096\u0001\u0010\u008f\u0001\"\u0006\b\u0097\u0001\u0010\u0091\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/BaseVinScannerViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerView;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVinScannerCaptureHandlerDelegate;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$IVideoScanZoomControl;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "captureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "viewModel", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "workFileIdToUpdate", "", "addVinSource", "Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "workFileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/framework/barcodeScanner/VinCaptureMode;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerView;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;Lcom/cccis/framework/ui/android/INavigationController;Ljava/lang/Long;Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "captureView", "Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "getCaptureView", "()Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "zoomControl", "Lcom/cccis/framework/camera/ui/ZoomControl;", "getZoomControl", "()Lcom/cccis/framework/camera/ui/ZoomControl;", "videoCaptureVC", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;", "getVideoCaptureVC", "()Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;", "setVideoCaptureVC", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;)V", "hapticFeedback", "Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "getHapticFeedback", "()Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "setHapticFeedback", "(Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;)V", "deviceOrientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "getDeviceOrientationService", "()Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "setDeviceOrientationService", "(Lcom/cccis/framework/core/android/device/IDeviceOrientationService;)V", "isTorchEnabled", "", "vinScanHandler", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinScannerHandler;", "getVinScanHandler", "()Lcom/cccis/framework/barcodeScanner/captureHandler/VinScannerHandler;", "setVinScanHandler", "(Lcom/cccis/framework/barcodeScanner/captureHandler/VinScannerHandler;)V", "_captureMode", "newValue", "getCaptureMode", "()Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "setCaptureMode", "(Lcom/cccis/framework/barcodeScanner/VinCaptureMode;)V", "run", "", "onVinCaptured", "result", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult;", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "onVinCaptureFailed", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onProcessingFrame", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "frameCount", "Lkotlin/UInt;", "onProcessingFrame-Qn1smSk", "(Landroid/graphics/Bitmap;I)V", "didSetCaptureMode", "oldValue", "startCapture", "stopCapture", "restartCapture", "setupGuidelineView", "mode", "onDeactivated", "logLastVinValidationError", "onActivated", "onResume", "onPause", "onDecodeErrorDismissHandler", "displayMetricsUI", "decodeResult", "Lcom/google/zxing/client/android/DecodeResult;", "completion", "Landroid/content/DialogInterface$OnClickListener;", "onErrorVideoCaptureRestart", "decodeVinImageAsync", "vin", "", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "retriedOnce", "menu", "Landroid/view/Menu;", "onPrepareOptionsMenu", "onVehicleSelected", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "buildSheetApplied", "(Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCameraInitialized", "getInitialZoom", "", "shouldReset", "onCameraAccessDenied", "getFramingRect", "Landroid/graphics/Rect;", "setTorch", "setBarcodeFormats", "formats", "", "Lcom/google/zxing/BarcodeFormat;", "cropFrame", "onNavAway", "onDispose", "initZoomControl", "defaultZoom", "setZoomLevel", "zoomLevel", "", "createZoomDisplayMap", "", "Lcom/cccis/framework/camera/ui/ZoomDisplayItem;", "maxZoom", "lastZoomLevel", "getLastZoomLevel", "()Ljava/lang/Float;", "setLastZoomLevel", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "setDefaultZoomLevel", "zoom", "lastRequestedZoomLevel", "getLastRequestedZoomLevel", "setLastRequestedZoomLevel", "resetZoom", "registerZoomListener", "onZoomLevelChanged", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScannerViewController extends BaseVinScannerViewController<VinScannerView, VinScannerViewModel> implements IVinScannerCaptureHandlerDelegate, VideoCaptureViewController.Delegate, VideoCaptureViewController.IVideoScanZoomControl {
    public static final int $stable = 8;
    private VinCaptureMode _captureMode;
    private VinCaptureMode captureMode;

    @Inject
    public IDeviceOrientationService deviceOrientationService;

    @Inject
    public IVibrateBeepManager hapticFeedback;
    private boolean isTorchEnabled;
    private Float lastRequestedZoomLevel;
    private Float lastZoomLevel;
    private Menu menu;
    public VideoCaptureViewController videoCaptureVC;
    public VinScannerHandler vinScanHandler;

    /* JADX INFO: compiled from: VinScannerViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VinCaptureMode.values().length];
            try {
                iArr[VinCaptureMode.BarCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VinCaptureMode.QRCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VinCaptureMode.Manual.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinScannerViewController(VinScannerMode vinScanMode, VinCaptureMode captureMode, BaseActivity activity, VinScannerView view, VinScannerViewModel viewModel, INavigationController navigator, Long l, AddVinToWorkfileSource addVinToWorkfileSource, IWorkfileRepository workFileRepository) {
        super(vinScanMode, activity, view, viewModel, navigator, l, addVinToWorkfileSource, workFileRepository);
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        Intrinsics.checkNotNullParameter(captureMode, "captureMode");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(workFileRepository, "workFileRepository");
        this.captureMode = VinCaptureMode.BarCode;
        this._captureMode = captureMode;
        setupGuidelineView(captureMode);
    }

    public final CaptureView getCaptureView() {
        return ((VinScannerView) this.view).getCaptureView();
    }

    public final ZoomControl getZoomControl() {
        return ((VinScannerView) this.view).getZoomControl();
    }

    public final VideoCaptureViewController getVideoCaptureVC() {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController != null) {
            return videoCaptureViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
        return null;
    }

    public final void setVideoCaptureVC(VideoCaptureViewController videoCaptureViewController) {
        Intrinsics.checkNotNullParameter(videoCaptureViewController, "<set-?>");
        this.videoCaptureVC = videoCaptureViewController;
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

    public final VinScannerHandler getVinScanHandler() {
        VinScannerHandler vinScannerHandler = this.vinScanHandler;
        if (vinScannerHandler != null) {
            return vinScannerHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vinScanHandler");
        return null;
    }

    public final void setVinScanHandler(VinScannerHandler vinScannerHandler) {
        Intrinsics.checkNotNullParameter(vinScannerHandler, "<set-?>");
        this.vinScanHandler = vinScannerHandler;
    }

    /* JADX INFO: renamed from: getCaptureMode, reason: from getter */
    public final VinCaptureMode get_captureMode() {
        return this._captureMode;
    }

    public final void setCaptureMode(VinCaptureMode newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        didSetCaptureMode(this.captureMode, newValue);
        this._captureMode = newValue;
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        super.run();
        setVinScanHandler(new VinScannerHandler(getDeviceOrientationService()));
        getVinScanHandler().setDelegate(this);
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        setVideoCaptureVC(new VideoCaptureViewController((BaseActivity) activity, getCaptureView(), this));
        getVideoCaptureVC().setDelegate(this);
        getVideoCaptureVC().registerVideoCaptureHandler(getVinScanHandler());
        addViewController(getVideoCaptureVC());
        getVideoCaptureVC().execute();
        ((VinScannerView) this.view).getMetricsSwitch().setVisibility(8);
        ((VinScannerView) this.view).getPreviewImage().setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate
    public void onVinCaptured(final VinScanDecodeResult result, DataCaptureSource captureSource) {
        VinCaptureMode vinCaptureMode;
        String string;
        String str;
        final VinCaptureInfo vinCaptureInfo;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        getHapticFeedback().vibrateAndBeep();
        Tracer.traceInfo("Barcode has been found:  %s", result.text);
        if (result.barcodeFormat == BarcodeFormat.CODE_39) {
            vinCaptureMode = VinCaptureMode.BarCode;
        } else {
            vinCaptureMode = VinCaptureMode.QRCode;
        }
        VinCaptureMode vinCaptureMode2 = vinCaptureMode;
        if (captureSource == DataCaptureSource.BarcodeReader) {
            BarcodeFormat barcodeFormat = result.barcodeFormat;
            if (barcodeFormat != null) {
                string = BarcodeFormat_AnalyticsKt.toAnalyticsLabel(barcodeFormat);
            } else {
                str = null;
            }
            if (result.getCaptureTimeSec() <= 20.0d) {
                this.analyticsService.mo11323trackTiming(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, ((long) result.getCaptureTimeSec()) * 1000, EventNames.EVENT_NAME_VEHICLE_VIN_CAPTURE_TIME, str);
            }
            if (result.getCaptureTimeSec() < 8.0d) {
                this.analyticsService.mo11318trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_VEHICLE_VIN_SCAN_FRAME_PROCESSING_TIME, str, Long.valueOf(result.getTotalFramesProcessed()));
            }
            if (result.getDidCorrectOCR()) {
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_VEHICLE_VIN_OCR_CORRECTED, null);
            }
            getVideoCaptureVC().stopVideoCapture();
            String str2 = result.vin;
            String str3 = result.text;
            BarcodeFormat barcodeFormat2 = result.barcodeFormat;
            Bitmap bitmap = result.barcodeImage;
            Object obj = result.interfaceOrientation;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.cccis.framework.core.android.device.DeviceOrientation");
            vinCaptureInfo = new VinCaptureInfo(str2, str3, barcodeFormat2, vinCaptureMode2, bitmap, (DeviceOrientation) obj, captureSource);
            if (((VinScannerView) this.view).getMetricsSwitch().isChecked()) {
                displayMetricsUI(result, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        VinScannerViewController.decodeVinImageAsync$default(this.f$0, result.vin, vinCaptureInfo, false, 4, null);
                    }
                });
            } else {
                decodeVinImageAsync$default(this, result.vin, vinCaptureInfo, false, 4, null);
            }
        }
        string = captureSource.toString();
        str = string;
        if (result.getCaptureTimeSec() <= 20.0d) {
            this.analyticsService.mo11323trackTiming(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, ((long) result.getCaptureTimeSec()) * 1000, EventNames.EVENT_NAME_VEHICLE_VIN_CAPTURE_TIME, str);
        }
        if (result.getCaptureTimeSec() < 8.0d) {
            this.analyticsService.mo11318trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_VEHICLE_VIN_SCAN_FRAME_PROCESSING_TIME, str, Long.valueOf(result.getTotalFramesProcessed()));
        }
        if (result.getDidCorrectOCR()) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_VEHICLE_VIN_OCR_CORRECTED, null);
        }
        getVideoCaptureVC().stopVideoCapture();
        String str4 = result.vin;
        String str5 = result.text;
        BarcodeFormat barcodeFormat3 = result.barcodeFormat;
        Bitmap bitmap2 = result.barcodeImage;
        Object obj2 = result.interfaceOrientation;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.cccis.framework.core.android.device.DeviceOrientation");
        vinCaptureInfo = new VinCaptureInfo(str4, str5, barcodeFormat3, vinCaptureMode2, bitmap2, (DeviceOrientation) obj2, captureSource);
        if (((VinScannerView) this.view).getMetricsSwitch().isChecked()) {
            displayMetricsUI(result, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    VinScannerViewController.decodeVinImageAsync$default(this.f$0, result.vin, vinCaptureInfo, false, 4, null);
                }
            });
        } else {
            decodeVinImageAsync$default(this, result.vin, vinCaptureInfo, false, 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate
    public void onVinCaptureFailed(Throwable error, DataCaptureSource captureSource) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        ((VinScannerViewModel) getViewModel()).setLastVINValidationError((VinScanValidationError) error);
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVinScannerCaptureHandlerDelegate
    /* JADX INFO: renamed from: onProcessingFrame-Qn1smSk */
    public void mo11064onProcessingFrameQn1smSk(Bitmap image, int frameCount) {
        Intrinsics.checkNotNullParameter(image, "image");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new VinScannerViewController$onProcessingFrame$1(this, image, null), 3, null);
    }

    private final void didSetCaptureMode(VinCaptureMode oldValue, VinCaptureMode newValue) {
        if (newValue != VinCaptureMode.Manual) {
            getVinScanHandler().reset();
            setupGuidelineView(newValue);
        }
        if (oldValue == VinCaptureMode.Manual) {
            restartCapture();
        } else if (newValue == VinCaptureMode.Manual) {
            stopCapture();
        }
    }

    private final void startCapture() {
        getVideoCaptureVC().startVideoCapture();
        getVinScanHandler().reset();
        getDeviceOrientationService().beginListening();
    }

    private final void stopCapture() {
        getVideoCaptureVC().stopVideoCapture();
        getVinScanHandler().end();
        getDeviceOrientationService().endListening();
    }

    private final void restartCapture() {
        stopCapture();
        startCapture();
    }

    private final void setupGuidelineView(VinCaptureMode mode) {
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            this.title = "BARCODE";
            VinScanGuidelineView.setupForBarCode$default(((VinScannerView) this.view).getGuidelineView(), 0.0f, 1, null);
        } else if (i == 2) {
            this.title = "QR CODE";
            VinScanGuidelineView.setupForQrCode$default(((VinScannerView) this.view).getGuidelineView(), 0.0f, 1, null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            stopCapture();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        ((VinScannerViewModel) getViewModel()).setLastVINDecodeServerError(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void logLastVinValidationError() {
        VinScanValidationError lastVINValidationError = ((VinScannerViewModel) getViewModel()).getLastVINValidationError();
        if (lastVINValidationError != null) {
            Tracer.traceError(lastVINValidationError, "", new Object[0]);
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_VINDECODE, EventNames.EVENT_NAME_ERROR_VIN_UNABLE_TO_DECODE, null);
            ((VinScannerViewModel) getViewModel()).resetVinValidationError();
        }
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        getDeviceOrientationService().beginListening();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        super.onResume();
        getDeviceOrientationService().beginListening();
        getHapticFeedback().restart();
        getVideoCaptureVC().onResume();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onPause() {
        super.onPause();
        getDeviceOrientationService().endListening();
        getVideoCaptureVC().onPause();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController
    public void onDecodeErrorDismissHandler() {
        onErrorVideoCaptureRestart();
    }

    private final void displayMetricsUI(DecodeResult decodeResult, DialogInterface.OnClickListener completion) {
        int totalFramesProcessed = decodeResult.getTotalFramesProcessed();
        double captureTimeSec = decodeResult.getCaptureTimeSec();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("FPS: %.2f\nFrames: %d\nTime: %.2f", Arrays.copyOf(new Object[]{Double.valueOf(((double) totalFramesProcessed) / captureTimeSec), Integer.valueOf(totalFramesProcessed), Double.valueOf(captureTimeSec)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.appDialog.displayOkAlert(str, "Scan Performance", completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onErrorVideoCaptureRestart() {
        restartCapture();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$decodeVinImageAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: VinScannerViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$decodeVinImageAsync$1", f = "VinScannerViewController.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, nl = {325}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $retriedOnce;
        final /* synthetic */ String $vin;
        final /* synthetic */ VinCaptureInfo $vinCaptureInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, VinCaptureInfo vinCaptureInfo, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$vin = str;
            this.$vinCaptureInfo = vinCaptureInfo;
            this.$retriedOnce = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VinScannerViewController.this.new AnonymousClass1(this.$vin, this.$vinCaptureInfo, this.$retriedOnce, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v12 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VinScannerViewController vinScannerViewController = VinScannerViewController.this;
                    this.label = 1;
                    Object objDecodeVinAsync = vinScannerViewController.decodeVinAsync(this.$vin, this.$vinCaptureInfo, (VinScannerViewModel) vinScannerViewController.getViewModel(), this);
                    this = objDecodeVinAsync;
                    if (objDecodeVinAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Throwable th) {
                ((VinScannerViewModel) VinScannerViewController.this.getViewModel()).setLastVINDecodeServerError(th);
                boolean zIsDeviceOfflineNetworkError = ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(th);
                VinScannerViewController vinScannerViewController2 = VinScannerViewController.this;
                if (zIsDeviceOfflineNetworkError) {
                    ApplicationDialog applicationDialog = vinScannerViewController2.appDialog;
                    String string = ErrorAlertType.InternetConnection.toString();
                    final VinScannerViewController vinScannerViewController3 = VinScannerViewController.this;
                    vinScannerViewController2.setErrorOverlay(applicationDialog.displayError(th, null, string, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$decodeVinImageAsync$1$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            VinScannerViewController.AnonymousClass1.invokeSuspend$lambda$0(vinScannerViewController3, dialogInterface);
                        }
                    }));
                } else {
                    ApplicationDialog applicationDialog2 = vinScannerViewController2.appDialog;
                    String message = th.getMessage();
                    final VinScannerViewController vinScannerViewController4 = VinScannerViewController.this;
                    final boolean z = this.$retriedOnce;
                    final String str = this.$vin;
                    final VinCaptureInfo vinCaptureInfo = this.$vinCaptureInfo;
                    vinScannerViewController2.setErrorOverlay(applicationDialog2.displayError(th, message, Strings.VIN_DECODE_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$decodeVinImageAsync$1$$ExternalSyntheticLambda1
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            VinScannerViewController.AnonymousClass1.invokeSuspend$lambda$1(vinScannerViewController4, th, z, str, vinCaptureInfo, dialogInterface);
                        }
                    }));
                }
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(VinScannerViewController vinScannerViewController, DialogInterface dialogInterface) {
            vinScannerViewController.onErrorVideoCaptureRestart();
            vinScannerViewController.setErrorOverlay(null);
        }

        static final void invokeSuspend$lambda$1(VinScannerViewController vinScannerViewController, Throwable th, boolean z, String str, VinCaptureInfo vinCaptureInfo, DialogInterface dialogInterface) {
            vinScannerViewController.onErrorVideoCaptureRestart();
            vinScannerViewController.setErrorOverlay(null);
            if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(th) || z) {
                return;
            }
            vinScannerViewController.decodeVinImageAsync(str, vinCaptureInfo, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void decodeVinImageAsync$default(VinScannerViewController vinScannerViewController, String str, VinCaptureInfo vinCaptureInfo, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        vinScannerViewController.decodeVinImageAsync(str, vinCaptureInfo, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decodeVinImageAsync(String vin, VinCaptureInfo vinCaptureInfo, boolean retriedOnce) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(vin, vinCaptureInfo, retriedOnce, null), 3, null);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.menu = menu;
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController, com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate
    public Object onVehicleSelected(VinCaptureInfo vinCaptureInfo, Vehicle vehicle, StandardVehicle standardVehicle, boolean z, Continuation<? super Unit> continuation) {
        onVehicleDecoded(vinCaptureInfo, vehicle, standardVehicle, z);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public void onCameraInitialized() {
        ((VinScannerView) this.view).getGuidelineView().getStatusLabel().setVisibility(8);
        ((VinScannerView) this.view).getGuidelineView().post(new Runnable() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VinScannerViewController.onCameraInitialized$lambda$0(this.f$0);
            }
        });
        this.analyticsService.mo11316track(LaunchedFromVinScan.INSTANCE);
        startCapture();
        initZoomControl(VideoCaptureViewController.IVideoScanZoomControl.getInitialZoom$default(this, false, 1, null));
        if (getVideoCaptureVC().getCameraManager().isFlashModeSupported("torch")) {
            getVideoCaptureVC().getCameraManager().setTorchState(this.isTorchEnabled);
        } else {
            Menu menu = this.menu;
            if (menu != null) {
                hideTorchMenuItem(menu);
            }
        }
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ((VinScannerView) this.f$0.view).getGuidelineView().setBackgroundColor(0);
            }
        }, 500L);
    }

    static final void onCameraInitialized$lambda$0(VinScannerViewController vinScannerViewController) {
        Rect rect = new Rect(vinScannerViewController.getVideoCaptureVC().getCameraManager().getFramingRectInPreview());
        if (vinScannerViewController.get_captureMode() == VinCaptureMode.QRCode) {
            rect.inset(0, 0);
        } else {
            rect.inset(0, (int) (((double) rect.height()) * 0.25d));
        }
        Tracer.traceDebugC("Scanner", "Zxing guideline bounds: (" + rect.left + ", " + rect.top + "), (" + rect.width() + ", " + rect.height() + ")", new Object[0]);
        vinScannerViewController.setBarcodeFormats(VinScannerConfiguration.INSTANCE.getSupportedBarcodeFormats(vinScannerViewController._captureMode), rect);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public int getInitialZoom(boolean shouldReset) {
        Float lastZoomLevel;
        if (shouldReset || (lastZoomLevel = getLastZoomLevel()) == null) {
            return 0;
        }
        return (int) lastZoomLevel.floatValue();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public void onCameraAccessDenied() {
        ((VinScannerView) this.view).getGuidelineView().getStatusLabel().setTextColor(ContextCompat.getColor(this.context, R.color.holo_red_dark));
        ((VinScannerView) this.view).getGuidelineView().getStatusLabel().setText(FastIdViewModelKt.CameraAccessDeniedText);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public Rect getFramingRect() {
        return ((VinScannerView) this.view).getGuidelineView().getGuidelineBounds();
    }

    public final void setTorch(boolean isTorchEnabled) {
        this.isTorchEnabled = isTorchEnabled;
        getVideoCaptureVC().getCameraManager().setTorchState(isTorchEnabled);
    }

    public final void setBarcodeFormats(List<? extends BarcodeFormat> formats, Rect cropFrame) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        getVinScanHandler().getZxingHandler().configureZxing(cropFrame, formats);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController
    public void onNavAway() {
        getDeviceOrientationService().endListening();
        stopCapture();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        super.onDispose();
        logLastVinValidationError();
        IVibrateBeepManager hapticFeedback = getHapticFeedback();
        if (hapticFeedback != null) {
            try {
                hapticFeedback.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public void initZoomControl(int defaultZoom) {
        float cameraMaxZoom = getVideoCaptureVC().getCameraManager().getCameraMaxZoom();
        List<ZoomDisplayItem> listCreateZoomDisplayMap = createZoomDisplayMap(cameraMaxZoom);
        ZoomControl zoomControl = getZoomControl();
        zoomControl.setMax((int) cameraMaxZoom);
        if (zoomControl.getProgress() != defaultZoom) {
            zoomControl.setProgress(defaultZoom);
            setDefaultZoomLevel(defaultZoom);
        }
        zoomControl.setZoomDisplayMap(listCreateZoomDisplayMap);
        int progress = getZoomControl().getProgress();
        resetZoom();
        setZoomLevel(progress);
        registerZoomListener();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public String setZoomLevel(float zoomLevel) {
        if (Intrinsics.areEqual(getLastRequestedZoomLevel(), zoomLevel)) {
            return null;
        }
        setLastRequestedZoomLevel(Float.valueOf(zoomLevel));
        try {
            setZoomLevel$setZoomLevelCore(this, zoomLevel);
            return null;
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to set Zoom level to " + zoomLevel + ".  camId: " + getVideoCaptureVC().getCameraManager().getCameraId(), new Object[0]);
            return null;
        }
    }

    private static final void setZoomLevel$setZoomLevelCore(VinScannerViewController vinScannerViewController, float f) {
        int iMax = Math.max((int) f, 0);
        if (iMax == vinScannerViewController.getVideoCaptureVC().getCameraManager().getCameraMaxZoom()) {
            iMax--;
        }
        vinScannerViewController.getVideoCaptureVC().getCameraManager().applyNewZoom(Math.max(0, iMax));
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public List<ZoomDisplayItem> createZoomDisplayMap(float maxZoom) {
        int i;
        ArrayList arrayList = new ArrayList();
        List<Integer> cameraZoomRatio = getVideoCaptureVC().getCameraManager().getCameraZoomRatio();
        if (cameraZoomRatio != null && (i = (int) maxZoom) >= 0) {
            int i2 = 0;
            while (true) {
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(cameraZoomRatio.get(i2).intValue() / 100.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(new ZoomDisplayItem(i2, str + "x"));
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return arrayList;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public Float getLastZoomLevel() {
        return this.lastZoomLevel;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public void setLastZoomLevel(Float f) {
        this.lastZoomLevel = f;
    }

    private final void setDefaultZoomLevel(float zoom) {
        setLastZoomLevel(Float.valueOf(zoom));
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public Float getLastRequestedZoomLevel() {
        return this.lastRequestedZoomLevel;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public void setLastRequestedZoomLevel(Float f) {
        this.lastRequestedZoomLevel = f;
    }

    private final void resetZoom() {
        setLastRequestedZoomLevel(null);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public void registerZoomListener() {
        getZoomControl().setZoomListener(new IZoomListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController.registerZoomListener.1
            @Override // com.cccis.framework.camera.ui.IZoomListener
            public String onZoomChanged(float zoomLevel) {
                if (Intrinsics.areEqual(VinScannerViewController.this.getLastZoomLevel(), zoomLevel)) {
                    return null;
                }
                VinScannerViewController.this.setLastZoomLevel(Float.valueOf(zoomLevel));
                return VinScannerViewController.this.onZoomLevelChanged(zoomLevel);
            }
        });
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$onZoomLevelChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VinScannerViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$onZoomLevelChanged$1", f = "VinScannerViewController.kt", i = {}, l = {552}, m = "invokeSuspend", n = {}, nl = {554}, s = {}, v = 2)
    static final class C11351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ float $zoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11351(float f, Continuation<? super C11351> continuation) {
            super(2, continuation);
            this.$zoom = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VinScannerViewController.this.new C11351(this.$zoom, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C11351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$onZoomLevelChanged$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VinScannerViewController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController$onZoomLevelChanged$1$1", f = "VinScannerViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            final /* synthetic */ float $zoom;
            int label;
            final /* synthetic */ VinScannerViewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01241(VinScannerViewController vinScannerViewController, float f, Continuation<? super C01241> continuation) {
                super(2, continuation);
                this.this$0 = vinScannerViewController;
                this.$zoom = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01241(this.this$0, this.$zoom, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((C01241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.setZoomLevel(this.$zoom);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new C01241(VinScannerViewController.this, this.$zoom, null), this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String onZoomLevelChanged(float zoom) {
        try {
            return (String) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new C11351(zoom, null), 1, null);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to set zoom value to " + zoom + ".  camId: " + getVideoCaptureVC().getCameraManager().getCameraId(), new Object[0]);
            return null;
        }
    }
}
