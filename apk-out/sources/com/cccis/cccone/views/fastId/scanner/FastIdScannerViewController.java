package com.cccis.cccone.views.fastId.scanner;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.constants.SharedStateKeys;
import com.cccis.cccone.databinding.FastidScannerViewBinding;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.fastId.FastIdComponent;
import com.cccis.cccone.views.fastId.FastIdViewModel;
import com.cccis.cccone.views.fastId.FastIdViewModelKt;
import com.cccis.cccone.views.fastId.intro.FastIdIntroActivity;
import com.cccis.cccone.views.vinScan.VinScanGuidelineView;
import com.cccis.cccone.views.vinScan.vinCapture.CaptureView;
import com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewControllerKt;
import com.cccis.framework.barcodeScanner.BarcodeFormat_AnalyticsKt;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate;
import com.cccis.framework.barcodeScanner.captureHandler.ZxingHandler;
import com.cccis.framework.camera.ui.IZoomListener;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.camera.ui.ZoomDisplayItem;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.Overlay;
import com.cccis.framework.ui.android.UINavigator;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.android.DecodeResult;
import com.squareup.otto.Bus;
import io.ktor.http.ContentType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FastIdScannerViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \u0090\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0090\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010?\u001a\u00020@H\u0014J\u001a\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0014\u0010F\u001a\u0004\u0018\u00010E2\b\u0010G\u001a\u0004\u0018\u00010EH\u0016J\b\u0010H\u001a\u00020@H\u0014J\b\u0010I\u001a\u00020@H\u0014J\b\u0010J\u001a\u00020@H\u0016J\b\u0010K\u001a\u00020@H\u0016J\b\u0010L\u001a\u00020@H\u0014J\u000e\u0010M\u001a\u00020@2\u0006\u0010N\u001a\u00020OJ\b\u0010P\u001a\u00020@H\u0002J\u0018\u0010Q\u001a\u00020@2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020UH\u0016J\u001f\u0010V\u001a\u00020@2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010\\J+\u0010^\u001a\u00020@\"\u0004\b\u0000\u0010_2\u0006\u0010`\u001a\u0002H_2\u0006\u0010T\u001a\u00020U2\u0006\u0010a\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010bJ\u001c\u0010c\u001a\u0004\u0018\u00010d2\n\u0010e\u001a\u00060fj\u0002`gH\u0082@¢\u0006\u0002\u0010hJ\u0018\u0010i\u001a\u0004\u0018\u00010C2\u0006\u0010j\u001a\u00020kH\u0082@¢\u0006\u0002\u0010lJ\b\u0010m\u001a\u00020@H\u0016J\u0010\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020\u000eH\u0016J\b\u0010q\u001a\u00020@H\u0016J\n\u0010r\u001a\u0004\u0018\u00010sH\u0016J\b\u0010t\u001a\u00020@H\u0002J\b\u0010u\u001a\u00020@H\u0002J\b\u0010v\u001a\u00020@H\u0002J\b\u0010w\u001a\u00020@H\u0002J\u0010\u0010x\u001a\u00020@2\u0006\u0010y\u001a\u00020oH\u0016J\u0012\u0010z\u001a\u0004\u0018\u00010{2\u0006\u0010|\u001a\u00020}H\u0016J\u0018\u0010~\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f2\u0007\u0010\u0081\u0001\u001a\u00020}H\u0016J\u0012\u0010\u0088\u0001\u001a\u00020@2\u0007\u0010\u0089\u0001\u001a\u00020}H\u0002J\t\u0010\u008d\u0001\u001a\u00020@H\u0002J\t\u0010\u008e\u0001\u001a\u00020@H\u0016J\u0014\u0010\u008f\u0001\u001a\u0004\u0018\u00010{2\u0007\u0010\u0089\u0001\u001a\u00020}H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u000e\u0010]\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0082\u0001\u001a\u0004\u0018\u00010}X\u0096\u000e¢\u0006\u0015\n\u0003\u0010\u0087\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010\u008a\u0001\u001a\u0004\u0018\u00010}X\u0096\u000e¢\u0006\u0015\n\u0003\u0010\u0087\u0001\u001a\u0006\b\u008b\u0001\u0010\u0084\u0001\"\u0006\b\u008c\u0001\u0010\u0086\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/cccis/cccone/views/fastId/scanner/FastIdScannerViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$Delegate;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController$IVideoScanZoomControl;", "activity", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;)V", "binding", "Lcom/cccis/cccone/databinding/FastidScannerViewBinding;", "isFastIdCaptured", "", "videoCaptureVC", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;", "zxingHandler", "Lcom/cccis/framework/barcodeScanner/captureHandler/ZxingHandler;", "loadingViewController", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "captureView", "Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "getCaptureView", "()Lcom/cccis/cccone/views/vinScan/vinCapture/CaptureView;", "overlayView", "Lcom/cccis/cccone/views/vinScan/VinScanGuidelineView;", "getOverlayView", "()Lcom/cccis/cccone/views/vinScan/VinScanGuidelineView;", "zoomControl", "Lcom/cccis/framework/camera/ui/ZoomControl;", "getZoomControl", "()Lcom/cccis/framework/camera/ui/ZoomControl;", "hapticFeedback", "Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "getHapticFeedback", "()Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "setHapticFeedback", "(Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;)V", "viewModel", "Lcom/cccis/cccone/views/fastId/FastIdViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/fastId/FastIdViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/fastId/FastIdViewModel;)V", "workfileLauncher", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "getWorkfileLauncher", "()Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "setWorkfileLauncher", "(Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "sharedStateManger", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManger", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManger", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "run", "", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onActivated", "onDeactivated", "onPause", "onResume", "onDispose", "onLearnMorePressed", "sender", "Landroid/widget/Button;", "navToFastIdIntro", "onDataCaptureFailed", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "onProcessingFrame", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "frameCount", "Lkotlin/UInt;", "onProcessingFrame-Qn1smSk", "(Landroid/graphics/Bitmap;I)V", "isShowingDataCapturedError", "onDataCaptured", "TData", "result", "didCorrectOCR", "(Ljava/lang/Object;Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;Z)V", "onDecodeAndLaunchWorkfileError", "Lcom/cccis/framework/ui/android/Overlay;", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeAndLaunchWorkfile", "workfileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCameraInitialized", "getInitialZoom", "", "shouldReset", "onCameraAccessDenied", "getFramingRect", "Landroid/graphics/Rect;", "startCapture", "stopCapture", "restartCapture", "onFastIDCompleted", "initZoomControl", "defaultZoom", "setZoomLevel", "", "zoomLevel", "", "createZoomDisplayMap", "", "Lcom/cccis/framework/camera/ui/ZoomDisplayItem;", "maxZoom", "lastZoomLevel", "getLastZoomLevel", "()Ljava/lang/Float;", "setLastZoomLevel", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "setDefaultZoomLevel", "zoom", "lastRequestedZoomLevel", "getLastRequestedZoomLevel", "setLastRequestedZoomLevel", "resetZoom", "registerZoomListener", "onZoomLevelChanged", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdScannerViewController extends ActivityViewController<BaseActivity, View> implements IVideoCaptureHandlerDelegate, VideoCaptureViewController.Delegate, VideoCaptureViewController.IVideoScanZoomControl {
    private final FastidScannerViewBinding binding;

    @Inject
    public IVibrateBeepManager hapticFeedback;
    private boolean isFastIdCaptured;
    private boolean isShowingDataCapturedError;
    private Float lastRequestedZoomLevel;
    private Float lastZoomLevel;
    private LoadingViewController loadingViewController;

    @Inject
    public SharedStateManager sharedStateManger;

    @Inject
    public UINavigator uiNavigator;
    private VideoCaptureViewController videoCaptureVC;

    @Inject
    public FastIdViewModel viewModel;

    @Inject
    public IWorkfileLauncher workfileLauncher;
    private ZxingHandler zxingHandler;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public Rect getFramingRect() {
        return null;
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate
    public void onDataCaptureFailed(Throwable error, DataCaptureSource captureSource) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
    }

    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate
    /* JADX INFO: renamed from: onProcessingFrame-Qn1smSk, reason: not valid java name */
    public void mo10990onProcessingFrameQn1smSk(Bitmap image, int frameCount) {
        Intrinsics.checkNotNullParameter(image, "image");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastIdScannerViewController(BaseActivity activity, View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        FastidScannerViewBinding fastidScannerViewBindingBind = FastidScannerViewBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(fastidScannerViewBindingBind, "bind(...)");
        this.binding = fastidScannerViewBindingBind;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastIdScannerViewController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/fastId/scanner/FastIdScannerViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/fastId/scanner/FastIdScannerViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FastIdScannerViewController createInstance(BaseActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.fastid_scanner_view, (ViewGroup) null, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new FastIdScannerViewController(activity, viewInflate);
        }
    }

    private final CaptureView getCaptureView() {
        CaptureView captureView = this.binding.captureView;
        Intrinsics.checkNotNullExpressionValue(captureView, "captureView");
        return captureView;
    }

    private final VinScanGuidelineView getOverlayView() {
        VinScanGuidelineView vinScanGuidelineView = this.binding.vinScanGuidelineView;
        Intrinsics.checkNotNullExpressionValue(vinScanGuidelineView, "vinScanGuidelineView");
        return vinScanGuidelineView;
    }

    private final ZoomControl getZoomControl() {
        ZoomControl zoomControl = this.binding.zoomControl;
        Intrinsics.checkNotNullExpressionValue(zoomControl, "zoomControl");
        return zoomControl;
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

    public final FastIdViewModel getViewModel() {
        FastIdViewModel fastIdViewModel = this.viewModel;
        if (fastIdViewModel != null) {
            return fastIdViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(FastIdViewModel fastIdViewModel) {
        Intrinsics.checkNotNullParameter(fastIdViewModel, "<set-?>");
        this.viewModel = fastIdViewModel;
    }

    public final IWorkfileLauncher getWorkfileLauncher() {
        IWorkfileLauncher iWorkfileLauncher = this.workfileLauncher;
        if (iWorkfileLauncher != null) {
            return iWorkfileLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileLauncher");
        return null;
    }

    public final void setWorkfileLauncher(IWorkfileLauncher iWorkfileLauncher) {
        Intrinsics.checkNotNullParameter(iWorkfileLauncher, "<set-?>");
        this.workfileLauncher = iWorkfileLauncher;
    }

    public final UINavigator getUiNavigator() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
    }

    public final SharedStateManager getSharedStateManger() {
        SharedStateManager sharedStateManager = this.sharedStateManger;
        if (sharedStateManager != null) {
            return sharedStateManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStateManger");
        return null;
    }

    public final void setSharedStateManger(SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(sharedStateManager, "<set-?>");
        this.sharedStateManger = sharedStateManager;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.title = EventNames.Categories.EVENT_CATEGORY_FASTID;
        setScreenName(ScreenNames.SCREEN_NAME_FASTID);
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        LoadingViewController loadingViewControllerCreate = companion.create(activity, "Loading workfile...");
        this.loadingViewController = loadingViewControllerCreate;
        if (loadingViewControllerCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingViewController");
            loadingViewControllerCreate = null;
        }
        addViewController(loadingViewControllerCreate);
        ZxingHandler zxingHandler = new ZxingHandler();
        this.zxingHandler = zxingHandler;
        zxingHandler.setDelegate(this);
        ZxingHandler zxingHandler2 = this.zxingHandler;
        if (zxingHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zxingHandler");
            zxingHandler2 = null;
        }
        zxingHandler2.configureZxing(null, CollectionsKt.listOf(BarcodeFormat.QR_CODE));
        TActivity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        VideoCaptureViewController videoCaptureViewController = new VideoCaptureViewController((BaseActivity) activity2, getCaptureView(), this);
        this.videoCaptureVC = videoCaptureViewController;
        videoCaptureViewController.setDelegate(this);
        VideoCaptureViewController videoCaptureViewController2 = this.videoCaptureVC;
        if (videoCaptureViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController2 = null;
        }
        ZxingHandler zxingHandler3 = this.zxingHandler;
        if (zxingHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zxingHandler");
            zxingHandler3 = null;
        }
        videoCaptureViewController2.registerVideoCaptureHandler(zxingHandler3);
        VideoCaptureViewController videoCaptureViewController3 = this.videoCaptureVC;
        if (videoCaptureViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController3 = null;
        }
        addViewController(videoCaptureViewController3);
        VideoCaptureViewController videoCaptureViewController4 = this.videoCaptureVC;
        if (videoCaptureViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController4 = null;
        }
        videoCaptureViewController4.execute();
        VinScanGuidelineView.setupForQrCode$default(getOverlayView(), 0.0f, 1, null);
        this.binding.button1.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FastIdScannerViewController.run$lambda$0(this.f$0, view);
            }
        });
    }

    static final void run$lambda$0(FastIdScannerViewController fastIdScannerViewController, View view) {
        Button button1 = fastIdScannerViewController.binding.button1;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        fastIdScannerViewController.onLearnMorePressed(button1);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof FastIdComponent) {
            FastIdComponent.INSTANCE.inject(instance, (FastIdComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            return ((AuthenticatedViewControllerComponent) parentComponent).getFastIdComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.keyboardManager.hideKeyboard();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.stopVideoCapture();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onPause() {
        super.onPause();
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.onPause();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        super.onResume();
        getHapticFeedback().restart();
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.onResume();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.stopVideoCapture();
        IVibrateBeepManager hapticFeedback = getHapticFeedback();
        if (hapticFeedback != null) {
            try {
                hapticFeedback.close();
            } catch (IOException unused) {
            }
        }
        super.onDispose();
    }

    public final void onLearnMorePressed(Button sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_FASTID, EventNames.EVENT_NAME_FASTID_LEARN_MORE, "");
        navToFastIdIntro();
    }

    private final void navToFastIdIntro() {
        getSharedStateManger().setItem(SharedStateKeys.FastIdIntroIsFirstTimeStateKey, false);
        getUiNavigator().setNextUI(FastIdIntroActivity.class).setExitTransitionResourceId(com.cccis.framework.ui.R.anim.hold).setEnterTransitionResourceId(com.cccis.framework.ui.R.anim.slide_in_bottom).setSubsequentTransitions(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom).showNextUI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.framework.barcodeScanner.captureHandler.IVideoCaptureHandlerDelegate
    public <TData> void onDataCaptured(TData result, DataCaptureSource captureSource, boolean didCorrectOCR) {
        DecodeResult decodeResult;
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        if (this.isFastIdCaptured || this.isShowingDataCapturedError || (decodeResult = (DecodeResult) result) == null) {
            return;
        }
        Tracer.traceDebug("Barcode has been found:  %s", decodeResult.text);
        this.isFastIdCaptured = true;
        getHapticFeedback().vibrateAndBeep();
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        VideoCaptureViewController videoCaptureViewController2 = null;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        decodeResult.setTotalFramesProcessed(videoCaptureViewController.getFrameCount());
        VideoCaptureViewController videoCaptureViewController3 = this.videoCaptureVC;
        if (videoCaptureViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController3 = null;
        }
        Date startTime = videoCaptureViewController3.getStartTime();
        if (startTime != null) {
            decodeResult.setCaptureTimeSec(DateTimeUtil.millisBetween(new Date(), startTime) / 1000);
        }
        if (decodeResult.getCaptureTimeSec() < 8.0d) {
            IAnalyticsService iAnalyticsService = this.analyticsService;
            BarcodeFormat barcodeFormat = decodeResult.barcodeFormat;
            iAnalyticsService.mo11318trackEvent(EventNames.Categories.EVENT_CATEGORY_FASTID, EventNames.EVENT_NAME_VEHICLE_VIN_SCAN_FRAME_PROCESSING_TIME, barcodeFormat != null ? BarcodeFormat_AnalyticsKt.toAnalyticsLabel(barcodeFormat) : null, Long.valueOf(decodeResult.getTotalFramesProcessed()));
        }
        if (decodeResult.getCaptureTimeSec() <= 20.0d) {
            this.analyticsService.mo11323trackTiming(EventNames.Categories.EVENT_CATEGORY_FASTID, ((long) decodeResult.getCaptureTimeSec()) * 1000, EventNames.EVENT_NAME_FAST_ID_CAPTURE_TIME, null);
        }
        try {
            String text = decodeResult.text;
            Intrinsics.checkNotNullExpressionValue(text, "text");
            long j = Long.parseLong(text);
            CoroutineScope defaultThreadScope = CoroutineApplicationScope.INSTANCE.getDefaultThreadScope();
            Bus eventBus = this.eventBus;
            Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
            CoroutineScope_ReauthKt.launchWithRetryOnReauth(defaultThreadScope, eventBus, new C10622(j, null), new AnonymousClass3(j, null));
            VideoCaptureViewController videoCaptureViewController4 = this.videoCaptureVC;
            if (videoCaptureViewController4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            } else {
                videoCaptureViewController2 = videoCaptureViewController4;
            }
            videoCaptureViewController2.stopVideoCapture();
        } catch (NumberFormatException e) {
            this.isShowingDataCapturedError = true;
            stopCapture();
            this.isFastIdCaptured = false;
            this.appDialog.displayError(new CCCBusinessLogicException("Decoded FastID QRCode does not contain a workfile Id", e, 0, 4, null), WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_MESSAGE, WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    FastIdScannerViewController.onDataCaptured$lambda$1(this.f$0, dialogInterface);
                }
            });
        }
    }

    static final void onDataCaptured$lambda$1(FastIdScannerViewController fastIdScannerViewController, DialogInterface dialogInterface) {
        fastIdScannerViewController.setBackIndicatorEnabled(true);
        fastIdScannerViewController.configureBackIndicator();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new FastIdScannerViewController$onDataCaptured$workfileId$1$1(fastIdScannerViewController, null), 3, null);
        fastIdScannerViewController.isShowingDataCapturedError = false;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDataCaptured$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastIdScannerViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDataCaptured$2", f = "FastIdScannerViewController.kt", i = {1}, l = {247, 249}, m = "invokeSuspend", n = {"ex"}, nl = {248, 250}, s = {"L$0"}, v = 2)
    static final class C10622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $workfileId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10622(long j, Continuation<? super C10622> continuation) {
            super(2, continuation);
            this.$workfileId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastIdScannerViewController.this.new C10622(this.$workfileId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        
            if (r6.this$0.decodeAndLaunchWorkfile(r6.$workfileId, r6) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1e
                if (r1 == r2) goto L16
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L16:
                java.lang.Object r6 = r6.L$0
                java.lang.Exception r6 = (java.lang.Exception) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4b
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L22
                goto L37
            L22:
                r7 = move-exception
                goto L3a
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController r7 = com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController.this     // Catch: java.lang.Exception -> L22
                long r4 = r6.$workfileId     // Catch: java.lang.Exception -> L22
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L22
                r6.label = r3     // Catch: java.lang.Exception -> L22
                java.lang.Object r6 = com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController.access$decodeAndLaunchWorkfile(r7, r4, r1)     // Catch: java.lang.Exception -> L22
                if (r6 != r0) goto L37
                goto L49
            L37:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L3a:
                com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController r1 = com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController.this
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.L$0 = r7
                r6.label = r2
                java.lang.Object r6 = com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController.access$onDecodeAndLaunchWorkfileError(r1, r7, r3)
                if (r6 != r0) goto L4a
            L49:
                return r0
            L4a:
                r6 = r7
            L4b:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController.C10622.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDataCaptured$3, reason: invalid class name */
    /* JADX INFO: compiled from: FastIdScannerViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDataCaptured$3", f = "FastIdScannerViewController.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, nl = {254}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $workfileId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long j, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$workfileId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastIdScannerViewController.this.new AnonymousClass3(this.$workfileId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FastIdScannerViewController.this.decodeAndLaunchWorkfile(this.$workfileId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDecodeAndLaunchWorkfileError$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastIdScannerViewController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/ui/android/Overlay;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDecodeAndLaunchWorkfileError$2", f = "FastIdScannerViewController.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, nl = {261}, s = {}, v = 2)
    static final class C10632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Overlay>, Object> {
        final /* synthetic */ Exception $ex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10632(Exception exc, Continuation<? super C10632> continuation) {
            super(2, continuation);
            this.$ex = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastIdScannerViewController.this.new C10632(this.$ex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Overlay> continuation) {
            return ((C10632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingViewController loadingViewController = FastIdScannerViewController.this.loadingViewController;
                if (loadingViewController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingViewController");
                    loadingViewController = null;
                }
                this.label = 1;
                if (loadingViewController.hideAsync(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FastIdScannerViewController.this.isShowingDataCapturedError = true;
            String localizedMessage = this.$ex.getLocalizedMessage();
            String str = WorkfileErrorKt.WORKFILE_LOCATION_ERROR_MESSAGE;
            if (!Intrinsics.areEqual(localizedMessage, WorkfileErrorKt.WORKFILE_LOCATION_ERROR_MESSAGE)) {
                str = WorkfileErrorKt.WORKFILE_CLOSED_ERROR_MESSAGE;
                if (!Intrinsics.areEqual(localizedMessage, WorkfileErrorKt.WORKFILE_CLOSED_ERROR_MESSAGE)) {
                    str = WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_MESSAGE;
                }
            }
            ApplicationDialog applicationDialog = FastIdScannerViewController.this.appDialog;
            Exception exc = this.$ex;
            final FastIdScannerViewController fastIdScannerViewController = FastIdScannerViewController.this;
            return applicationDialog.displayError(exc, str, WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onDecodeAndLaunchWorkfileError$2$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    FastIdScannerViewController.C10632.invokeSuspend$lambda$0(fastIdScannerViewController, dialogInterface);
                }
            });
        }

        static final void invokeSuspend$lambda$0(FastIdScannerViewController fastIdScannerViewController, DialogInterface dialogInterface) {
            fastIdScannerViewController.setBackIndicatorEnabled(true);
            fastIdScannerViewController.configureBackIndicator();
            fastIdScannerViewController.restartCapture();
            fastIdScannerViewController.isShowingDataCapturedError = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onDecodeAndLaunchWorkfileError(Exception exc, Continuation<? super Overlay> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C10632(exc, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$decodeAndLaunchWorkfile$2, reason: invalid class name */
    /* JADX INFO: compiled from: FastIdScannerViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$decodeAndLaunchWorkfile$2", f = "FastIdScannerViewController.kt", i = {1, 2, 2, 2}, l = {282, 290, 294}, m = "invokeSuspend", n = {"workfile", "workfile", "it", "$i$a$-let-FastIdScannerViewController$decodeAndLaunchWorkfile$2$1"}, nl = {EditColorViewControllerKt.EDIT_INTERIOR_COLOR_REQUEST_CODE, 292, 295}, s = {"L$0", "L$0", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ long $workfileId;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workfileId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastIdScannerViewController.this.new AnonymousClass2(this.$workfileId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0096  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WorkFile workFile;
            FastIdScannerViewController fastIdScannerViewController;
            final FastIdScannerViewController fastIdScannerViewController2;
            IWorkfileLauncher workfileLauncher;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FastIdScannerViewController.this.stopCapture();
                LoadingViewController loadingViewController = FastIdScannerViewController.this.loadingViewController;
                if (loadingViewController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingViewController");
                    loadingViewController = null;
                }
                loadingViewController.show();
                this.label = 1;
                obj = FastIdScannerViewController.this.getViewModel().decodeFastIdAsync(this.$workfileId, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fastIdScannerViewController2 = (FastIdScannerViewController) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        fastIdScannerViewController2.onFastIDCompleted();
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        e = e;
                        fastIdScannerViewController2.isShowingDataCapturedError = true;
                        return fastIdScannerViewController2.appDialog.displayError(e, WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_MESSAGE, WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$decodeAndLaunchWorkfile$2$$ExternalSyntheticLambda0
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                FastIdScannerViewController.AnonymousClass2.invokeSuspend$lambda$0$0(fastIdScannerViewController2, dialogInterface);
                            }
                        });
                    }
                }
                workFile = (WorkFile) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (workFile != null) {
                    return null;
                }
                fastIdScannerViewController = FastIdScannerViewController.this;
                try {
                    workfileLauncher = fastIdScannerViewController.getWorkfileLauncher();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                    this.L$1 = fastIdScannerViewController;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(workFile);
                    this.I$0 = 0;
                    this.label = 3;
                    if (workfileLauncher.launchWorkfileAsync(workFile, this) != coroutine_suspended) {
                        fastIdScannerViewController2 = fastIdScannerViewController;
                        fastIdScannerViewController2.onFastIDCompleted();
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    fastIdScannerViewController2 = fastIdScannerViewController;
                    fastIdScannerViewController2.isShowingDataCapturedError = true;
                    return fastIdScannerViewController2.appDialog.displayError(e, WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_MESSAGE, WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$decodeAndLaunchWorkfile$2$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            FastIdScannerViewController.AnonymousClass2.invokeSuspend$lambda$0$0(fastIdScannerViewController2, dialogInterface);
                        }
                    });
                }
            }
            ResultKt.throwOnFailure(obj);
            workFile = (WorkFile) obj;
            FastIdScannerViewController.this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LAUNCHED, EventNames.Categories.EVENT_CATEGORY_FASTID);
            LoadingViewController loadingViewController2 = FastIdScannerViewController.this.loadingViewController;
            if (loadingViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingViewController");
                loadingViewController2 = null;
            }
            this.L$0 = workFile;
            this.label = 2;
            if (loadingViewController2.hideAsync(this) != coroutine_suspended) {
                if (workFile != null) {
                    return null;
                }
                fastIdScannerViewController = FastIdScannerViewController.this;
                workfileLauncher = fastIdScannerViewController.getWorkfileLauncher();
                this.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                this.L$1 = fastIdScannerViewController;
                this.L$2 = SpillingKt.nullOutSpilledVariable(workFile);
                this.I$0 = 0;
                this.label = 3;
                if (workfileLauncher.launchWorkfileAsync(workFile, this) != coroutine_suspended) {
                    fastIdScannerViewController2 = fastIdScannerViewController;
                    fastIdScannerViewController2.onFastIDCompleted();
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$0(FastIdScannerViewController fastIdScannerViewController, DialogInterface dialogInterface) {
            fastIdScannerViewController.setBackIndicatorEnabled(true);
            fastIdScannerViewController.configureBackIndicator();
            fastIdScannerViewController.restartCapture();
            fastIdScannerViewController.isShowingDataCapturedError = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object decodeAndLaunchWorkfile(long j, Continuation<Object> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(j, null), continuation);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.Delegate
    public void onCameraInitialized() {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.startVideoCapture();
        initZoomControl(VideoCaptureViewController.IVideoScanZoomControl.getInitialZoom$default(this, false, 1, null));
        getOverlayView().getStatusLabel().setVisibility(8);
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.getOverlayView().setBackgroundColor(0);
            }
        }, 500L);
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
        getOverlayView().getStatusLabel().setTextColor(ContextCompat.getColor(this.context, android.R.color.holo_red_dark));
        getOverlayView().getStatusLabel().setText(FastIdViewModelKt.CameraAccessDeniedText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCapture() {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        ZxingHandler zxingHandler = null;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.startVideoCapture();
        ZxingHandler zxingHandler2 = this.zxingHandler;
        if (zxingHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zxingHandler");
        } else {
            zxingHandler = zxingHandler2;
        }
        zxingHandler.reset();
        this.isFastIdCaptured = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopCapture() {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        ZxingHandler zxingHandler = null;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        videoCaptureViewController.stopVideoCapture();
        ZxingHandler zxingHandler2 = this.zxingHandler;
        if (zxingHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zxingHandler");
        } else {
            zxingHandler = zxingHandler2;
        }
        zxingHandler.end();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartCapture() {
        stopCapture();
        startCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFastIDCompleted() {
        ((BaseActivity) this.activity).finishAfterTransition();
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public void initZoomControl(int defaultZoom) {
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        float cameraMaxZoom = videoCaptureViewController.getCameraManager().getCameraMaxZoom();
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
            Exception exc = e;
            VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
            if (videoCaptureViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
                videoCaptureViewController = null;
            }
            Tracer.traceError(exc, "Failed to set Zoom level to " + zoomLevel + ".  camId: " + videoCaptureViewController.getCameraManager().getCameraId(), new Object[0]);
            return null;
        }
    }

    private static final void setZoomLevel$setZoomLevelCore(FastIdScannerViewController fastIdScannerViewController, float f) {
        int iMax = Math.max((int) f, 0);
        VideoCaptureViewController videoCaptureViewController = fastIdScannerViewController.videoCaptureVC;
        VideoCaptureViewController videoCaptureViewController2 = null;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        if (iMax == videoCaptureViewController.getCameraManager().getCameraMaxZoom()) {
            iMax--;
        }
        int iMax2 = Math.max(0, iMax);
        VideoCaptureViewController videoCaptureViewController3 = fastIdScannerViewController.videoCaptureVC;
        if (videoCaptureViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
        } else {
            videoCaptureViewController2 = videoCaptureViewController3;
        }
        videoCaptureViewController2.getCameraManager().applyNewZoom(iMax2);
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController.IVideoScanZoomControl
    public List<ZoomDisplayItem> createZoomDisplayMap(float maxZoom) {
        int i;
        ArrayList arrayList = new ArrayList();
        VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
        if (videoCaptureViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
            videoCaptureViewController = null;
        }
        List<Integer> cameraZoomRatio = videoCaptureViewController.getCameraManager().getCameraZoomRatio();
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
        getZoomControl().setZoomListener(new IZoomListener() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController.registerZoomListener.1
            @Override // com.cccis.framework.camera.ui.IZoomListener
            public String onZoomChanged(float zoomLevel) {
                if (Intrinsics.areEqual(FastIdScannerViewController.this.getLastZoomLevel(), zoomLevel)) {
                    return null;
                }
                FastIdScannerViewController.this.setLastZoomLevel(Float.valueOf(zoomLevel));
                return FastIdScannerViewController.this.onZoomLevelChanged(zoomLevel);
            }
        });
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onZoomLevelChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: FastIdScannerViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onZoomLevelChanged$1", f = "FastIdScannerViewController.kt", i = {}, l = {449}, m = "invokeSuspend", n = {}, nl = {451}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ float $zoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(float f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$zoom = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastIdScannerViewController.this.new AnonymousClass1(this.$zoom, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onZoomLevelChanged$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FastIdScannerViewController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.fastId.scanner.FastIdScannerViewController$onZoomLevelChanged$1$1", f = "FastIdScannerViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            final /* synthetic */ float $zoom;
            int label;
            final /* synthetic */ FastIdScannerViewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01171(FastIdScannerViewController fastIdScannerViewController, float f, Continuation<? super C01171> continuation) {
                super(2, continuation);
                this.this$0 = fastIdScannerViewController;
                this.$zoom = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01171(this.this$0, this.$zoom, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((C01171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new C01171(FastIdScannerViewController.this, this.$zoom, null), this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String onZoomLevelChanged(float zoom) {
        try {
            return (String) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(zoom, null), 1, null);
        } catch (Exception e) {
            Exception exc = e;
            VideoCaptureViewController videoCaptureViewController = this.videoCaptureVC;
            if (videoCaptureViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCaptureVC");
                videoCaptureViewController = null;
            }
            Tracer.traceError(exc, "Failed to set zoom value to " + zoom + ".  camId: " + videoCaptureViewController.getCameraManager().getCameraId(), new Object[0]);
            return null;
        }
    }
}
