package com.cccis.cccone.views.workFile.photoCapture.controller;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.async.IResult;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.PerfTraceNames;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.analytics.CameraInterrupted;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCaptured;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedFromCameraBrightnessChanged;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedFromCameraFlash;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedFromCameraZoom;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedMethod;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoRetaken;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment;
import com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewControllerKt;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoRequest;
import com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoResult;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotoMetaData;
import com.cccis.cccone.views.workFile.photoCapture.CaptureMethodLabel;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoCapture.PlaceholderLabel;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.framework.camera.CameraFragment;
import com.cccis.framework.camera.core.CCCCameraException;
import com.cccis.framework.camera.core.CameraFailedState;
import com.cccis.framework.camera.core.ICameraKt;
import com.cccis.framework.camera.core.PhotoCaptureResultParams;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.databinding.CameraViewBinding;
import com.cccis.framework.camera.ui.thumbnails.ThumbnailViewModel;
import com.cccis.framework.camera.ui.thumbnails.TrackableObject;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.android.tools.AnimationUtil;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.ApplicationDialog;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GuidanceKt;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: WorkfileCameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 w2\u00020\u0001:\u0001wB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020=H\u0016J\b\u0010A\u001a\u00020=H\u0016J\u0010\u0010B\u001a\u00020=2\u0006\u0010C\u001a\u00020DH\u0016J\u0012\u0010E\u001a\u00020=2\b\u0010F\u001a\u0004\u0018\u00010DH\u0016J\b\u0010K\u001a\u00020=H\u0016J\u0018\u0010L\u001a\u00020=2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020PH\u0014J\u0014\u0010Q\u001a\u00020=2\n\u0010R\u001a\u00060Sj\u0002`TH\u0016J\u001c\u0010U\u001a\u00020=2\u0006\u0010V\u001a\u00020W2\n\u0010R\u001a\u00060Sj\u0002`TH\u0014J@\u0010X\u001a\u00020=2\b\u0010Y\u001a\u0004\u0018\u00010W2\u0006\u0010Z\u001a\u00020[2\u001e\u0010\\\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0^\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0^0]H\u0094@¢\u0006\u0002\u0010_J.\u0010`\u001a\u00020=2\u001e\u0010\\\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^0]H\u0094@¢\u0006\u0002\u0010bJ¬\u0001\u0010c\u001a\u00020=2\u0006\u0010V\u001a\u00020W2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020g2:\u0010h\u001a6\b\u0001\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^0]\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0j\u0012\u0006\u0012\u0004\u0018\u00010k0i2@\u0010l\u001a<\b\u0001\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0^\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0^0]\u0012\u0004\u0012\u00020[\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0j\u0012\u0006\u0012\u0004\u0018\u00010k0mH\u0082@¢\u0006\u0002\u0010nJ\u001e\u0010o\u001a\u00020/2\u0006\u0010p\u001a\u00020W2\u0006\u0010Z\u001a\u00020[H\u0082@¢\u0006\u0002\u0010qJ\u0010\u0010r\u001a\u00020=2\u0006\u0010s\u001a\u00020tH\u0002J\u0010\u0010u\u001a\u00020=2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J.\u0010v\u001a\u00020=2\u001e\u0010\\\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0^0]H\u0082@¢\u0006\u0002\u0010bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0002\b\u0003\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010G\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006x"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraFragment;", "Lcom/cccis/framework/camera/CameraFragment;", "<init>", "()V", "attachmentProcessor", "Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;", "getAttachmentProcessor", "()Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;", "setAttachmentProcessor", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;)V", "photosController", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "getPhotosController", "()Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "setPhotosController", "(Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;)V", "captureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "getCaptureContext", "()Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "setCaptureContext", "(Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "setAppDialog", "(Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "defaultIsVisibleInsurance", "", "getDefaultIsVisibleInsurance", "()Z", "defaultIsVisibleInsurance$delegate", "Lkotlin/Lazy;", "isSaving", "Ljava/util/concurrent/atomic/AtomicBoolean;", "saveAttachmentsDeferred", "Lkotlinx/coroutines/Deferred;", "lastThumbnailTaken", "Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailViewModel;", WorkfileCameraFragment.INITIAL_ATTACHMENT_COUNT_SAVED_STATE_KEY, "", "onAttach", "", "context", "Landroid/content/Context;", "onResume", "onPause", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onViewStateRestored", "savedInstanceState", "captureTrace", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "getCaptureTrace", "()Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "onShutterReleased", "onTakePhotoSuccess", "imageBytes", "", "result", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "onCameraError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onProcessImageError", "guid", "", "onAfterProcessImage", "attachmentGuid", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "images", "Lkotlin/Pair;", "Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreviewImagesCreated", "Landroid/graphics/Bitmap;", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processImage", "photoUri", "Lcom/cccis/framework/core/android/net/UriPair;", "timeStampSeconds", "", "onBitmapsCreated", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "photosReadyHandler", "Lkotlin/Function3;", "(Ljava/lang/String;Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;Lcom/cccis/framework/core/android/net/UriPair;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replaceAttachment", "imageGuid", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackCameraAnalytics", "captureResultParams", "Lcom/cccis/framework/camera/core/PhotoCaptureResultParams;", "trackPhotoCapturedAnalytics", "renderImageToThumbnailTransition", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileCameraFragment extends CameraFragment {
    private static final String INITIAL_ATTACHMENT_COUNT_SAVED_STATE_KEY = "initialAttachmentCount";

    @Inject
    public IAnalyticsService analyticsService;

    @Inject
    public ApplicationDialog appDialog;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AttachmentProcessor attachmentProcessor;

    @Inject
    public WorkfilePhotoCaptureContext captureContext;
    private int initialAttachmentCount;
    private ThumbnailViewModel lastThumbnailTaken;

    @Inject
    public IWorkfilePhotoManager photosController;
    private Deferred<?> saveAttachmentsDeferred;

    @Inject
    public IWorkfileBusinessLogic workfileBusinessLogic;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: defaultIsVisibleInsurance$delegate, reason: from kotlin metadata */
    private final Lazy defaultIsVisibleInsurance = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(WorkfileCameraFragment.defaultIsVisibleInsurance_delegate$lambda$0(this.f$0));
        }
    });
    private final AtomicBoolean isSaving = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$processImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment", f = "WorkfileCameraFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {239, 257, 266, 269}, m = "processImage", n = {"guid", "captureContext", "photoUri", "onBitmapsCreated", "photosReadyHandler", "originalImageGuid", "request", "timeStampSeconds", "guid", "captureContext", "photoUri", "onBitmapsCreated", "photosReadyHandler", "originalImageGuid", "request", "result", "photoMetaData", "timeStampSeconds", "guid", "captureContext", "photoUri", "onBitmapsCreated", "photosReadyHandler", "originalImageGuid", "request", "result", "photoMetaData", "attachment", "timeStampSeconds", "guid", "captureContext", "photoUri", "onBitmapsCreated", "photosReadyHandler", "originalImageGuid", "request", "result", "photoMetaData", "attachment", "timeStampSeconds"}, nl = {245, 261, 269, 270}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0"}, v = 2)
    static final class C12071 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C12071(Continuation<? super C12071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileCameraFragment.this.processImage(null, null, null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$replaceAttachment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment", f = "WorkfileCameraFragment.kt", i = {0, 0, 0}, l = {EditColorViewControllerKt.EDIT_INTERIOR_COLOR_REQUEST_CODE}, m = "replaceAttachment", n = {"imageGuid", "attachment", "retakeSuccess"}, nl = {285}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C12101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12101(Continuation<? super C12101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileCameraFragment.this.replaceAttachment(null, null, this);
        }
    }

    protected Object onAfterProcessImage(String str, WorkFileAttachment workFileAttachment, Pair<TrackableObject<byte[]>, TrackableObject<byte[]>> pair, Continuation<? super Unit> continuation) {
        return onAfterProcessImage$suspendImpl(this, str, workFileAttachment, pair, continuation);
    }

    protected Object onPreviewImagesCreated(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        return onPreviewImagesCreated$suspendImpl(this, pair, continuation);
    }

    public final AttachmentProcessor getAttachmentProcessor() {
        AttachmentProcessor attachmentProcessor = this.attachmentProcessor;
        if (attachmentProcessor != null) {
            return attachmentProcessor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentProcessor");
        return null;
    }

    public final void setAttachmentProcessor(AttachmentProcessor attachmentProcessor) {
        Intrinsics.checkNotNullParameter(attachmentProcessor, "<set-?>");
        this.attachmentProcessor = attachmentProcessor;
    }

    public final IWorkfilePhotoManager getPhotosController() {
        IWorkfilePhotoManager iWorkfilePhotoManager = this.photosController;
        if (iWorkfilePhotoManager != null) {
            return iWorkfilePhotoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photosController");
        return null;
    }

    public final void setPhotosController(IWorkfilePhotoManager iWorkfilePhotoManager) {
        Intrinsics.checkNotNullParameter(iWorkfilePhotoManager, "<set-?>");
        this.photosController = iWorkfilePhotoManager;
    }

    public final WorkfilePhotoCaptureContext getCaptureContext() {
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext = this.captureContext;
        if (workfilePhotoCaptureContext != null) {
            return workfilePhotoCaptureContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("captureContext");
        return null;
    }

    public final void setCaptureContext(WorkfilePhotoCaptureContext workfilePhotoCaptureContext) {
        Intrinsics.checkNotNullParameter(workfilePhotoCaptureContext, "<set-?>");
        this.captureContext = workfilePhotoCaptureContext;
    }

    public final IWorkfileBusinessLogic getWorkfileBusinessLogic() {
        IWorkfileBusinessLogic iWorkfileBusinessLogic = this.workfileBusinessLogic;
        if (iWorkfileBusinessLogic != null) {
            return iWorkfileBusinessLogic;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
        return null;
    }

    public final void setWorkfileBusinessLogic(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(iWorkfileBusinessLogic, "<set-?>");
        this.workfileBusinessLogic = iWorkfileBusinessLogic;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    public final ApplicationDialog getAppDialog() {
        ApplicationDialog applicationDialog = this.appDialog;
        if (applicationDialog != null) {
            return applicationDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appDialog");
        return null;
    }

    public final void setAppDialog(ApplicationDialog applicationDialog) {
        Intrinsics.checkNotNullParameter(applicationDialog, "<set-?>");
        this.appDialog = applicationDialog;
    }

    static final boolean defaultIsVisibleInsurance_delegate$lambda$0(WorkfileCameraFragment workfileCameraFragment) {
        return !workfileCameraFragment.getAppViewModel().isUserTechnician();
    }

    private final boolean getDefaultIsVisibleInsurance() {
        return ((Boolean) this.defaultIsVisibleInsurance.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof IInjector) {
            IInjector iInjector = (IInjector) context;
            iInjector.inject(this, iInjector.getDaggerComponent());
        }
        super.onAttach(context);
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public void onResume() {
        List<WorkFileAttachment> attachments;
        super.onResume();
        this.isSaving.set(false);
        getIsTakingPhoto().set(false);
        WorkFileModel value = getWorkfileBusinessLogic().getWorkfileState().getValue();
        if (value == null || (attachments = value.getAttachments()) == null) {
            return;
        }
        this.initialAttachmentCount = attachments.size();
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        getAnalyticsService().mo11316track(new CameraInterrupted("Application Backgrounded"));
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt(INITIAL_ATTACHMENT_COUNT_SAVED_STATE_KEY, this.initialAttachmentCount);
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.initialAttachmentCount = savedInstanceState.getInt(INITIAL_ATTACHMENT_COUNT_SAVED_STATE_KEY, 0);
        }
    }

    private final IPerfTrace getCaptureTrace() {
        return IAnalyticsService.newPerfTrace$default(getAnalyticsService(), PerfTraceNames.CAMERA_PHOTO_CAPTURE, EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, null, 4, null);
    }

    @Override // com.cccis.framework.camera.CameraFragment, com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onShutterReleased() {
        if (!getCaptureContext().getIsRetake() && this.initialAttachmentCount + getPhotosCaptured().get() >= 300) {
            getAppDialog().displayOkAlert(WorkfilePhotoCaptureControllerKt.MAXIMUM_PHOTOS_REACHED_MESSAGE, WorkfilePhotoCaptureControllerKt.UNABLE_TO_ADD_PHOTO_TITLE, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WorkfileCameraFragment workfileCameraFragment = this.f$0;
                    BuildersKt__Builders_commonKt.launch$default(workfileCameraFragment, null, null, new WorkfileCameraFragment$onShutterReleased$1$1(workfileCameraFragment, null), 3, null);
                }
            });
        } else {
            getCaptureTrace().start();
            super.onShutterReleased();
        }
    }

    @Override // com.cccis.framework.camera.CameraFragment
    protected void onTakePhotoSuccess(byte[] imageBytes, TakePhotoResult result) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(result, "result");
        this.isSaving.set(true);
        getCaptureTrace().stop();
        PhotoCaptureResultParams captureResultParams = result.getCaptureResultParams();
        if (captureResultParams != null) {
            trackCameraAnalytics(captureResultParams);
        }
        long time = new Date().getTime() / 1000;
        if (!getShouldDismissAfterPhotoTaken()) {
            incrementPhotoCaptured();
            String strNewGuid = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
            getThumbnailList().addPrecaptureThumbnailGuid(strNewGuid);
            this.saveAttachmentsDeferred = GuidanceKt.async$default((CoroutineScope) this, NonCancellable.INSTANCE, (CoroutineStart) null, (Function2) new AnonymousClass2(imageBytes, strNewGuid, time, null), 2, (Object) null);
            return;
        }
        super.onTakePhotoSuccess(imageBytes, result);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onTakePhotoSuccess$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onTakePhotoSuccess$2", f = "WorkfileCameraFragment.kt", i = {1, 2}, l = {142, 156, Token.YIELD_STAR}, m = "invokeSuspend", n = {"saveImageResult", "ex"}, nl = {143, Token.TEMPLATE_CHARS, Token.TEMPLATE_CHARS}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $attachmentGuid;
        final /* synthetic */ byte[] $imageBytes;
        final /* synthetic */ long $timeStampSeconds;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(byte[] bArr, String str, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$imageBytes = bArr;
            this.$attachmentGuid = str;
            this.$timeStampSeconds = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileCameraFragment.this.new AnonymousClass2(this.$imageBytes, this.$attachmentGuid, this.$timeStampSeconds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
        
            if (r8.processImage(r17.$attachmentGuid, r8.getCaptureContext(), r0.getImageUri(), r17.$timeStampSeconds, new com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment.AnonymousClass2.AnonymousClass1(r17.this$0, null), new com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment.AnonymousClass2.C01332(r17.this$0, r17.$attachmentGuid, null), r17) == r2) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ed, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(2000, r17) == r2) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onTakePhotoSuccess$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "images", "Lkotlin/Pair;", "Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onTakePhotoSuccess$2$1", f = "WorkfileCameraFragment.kt", i = {0}, l = {157}, m = "invokeSuspend", n = {"images"}, nl = {158}, s = {"L$0"}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends TrackableObject<Bitmap>, ? extends TrackableObject<Bitmap>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WorkfileCameraFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WorkfileCameraFragment workfileCameraFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = workfileCameraFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends TrackableObject<Bitmap>, ? extends TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>) pair, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair = (Pair) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.label = 1;
                    if (this.this$0.onPreviewImagesCreated(pair, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onTakePhotoSuccess$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "", "images", "Lkotlin/Pair;", "Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onTakePhotoSuccess$2$2", f = "WorkfileCameraFragment.kt", i = {0, 0}, l = {159}, m = "invokeSuspend", n = {"images", "attachment"}, nl = {160}, s = {"L$0", "L$1"}, v = 2)
        static final class C01332 extends SuspendLambda implements Function3<Pair<? extends TrackableObject<byte[]>, ? extends TrackableObject<byte[]>>, WorkFileAttachment, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $attachmentGuid;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ WorkfileCameraFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01332(WorkfileCameraFragment workfileCameraFragment, String str, Continuation<? super C01332> continuation) {
                super(3, continuation);
                this.this$0 = workfileCameraFragment;
                this.$attachmentGuid = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends TrackableObject<byte[]>, ? extends TrackableObject<byte[]>> pair, WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation) {
                return invoke2((Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>) pair, workFileAttachment, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<TrackableObject<byte[]>, TrackableObject<byte[]>> pair, WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation) {
                C01332 c01332 = new C01332(this.this$0, this.$attachmentGuid, continuation);
                c01332.L$0 = pair;
                c01332.L$1 = workFileAttachment;
                return c01332.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair<TrackableObject<byte[]>, TrackableObject<byte[]>> pair = (Pair) this.L$0;
                WorkFileAttachment workFileAttachment = (WorkFileAttachment) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                    this.label = 1;
                    if (this.this$0.onAfterProcessImage(this.$attachmentGuid, workFileAttachment, pair, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onCameraError$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onCameraError$1", f = "WorkfileCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $ex;
        int label;

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onCameraError$1$WhenMappings */
        /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CameraFailedState.values().length];
                try {
                    iArr[CameraFailedState.OpenFailed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Exception exc, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ex = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileCameraFragment.this.new AnonymousClass1(this.$ex, continuation);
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
                ApplicationDialog appDialog = WorkfileCameraFragment.this.getAppDialog();
                final Exception exc = this.$ex;
                final WorkfileCameraFragment workfileCameraFragment = WorkfileCameraFragment.this;
                appDialog.displayError(exc, ICameraKt.GENERAL_CAMERA_ERROR_MESSAGE, "", new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$onCameraError$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        WorkfileCameraFragment.AnonymousClass1.invokeSuspend$lambda$0(exc, workfileCameraFragment, dialogInterface);
                    }
                });
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("An error occurred while handling onCameraError event", e, null, 4, null), "Failed to display camera error", new Object[0]);
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(Exception exc, WorkfileCameraFragment workfileCameraFragment, DialogInterface dialogInterface) {
            if (exc instanceof CCCCameraException) {
                if (WhenMappings.$EnumSwitchMapping$0[((CCCCameraException) exc).getFailedState().ordinal()] == 1) {
                    workfileCameraFragment.dismissCamera(0);
                }
            }
        }
    }

    @Override // com.cccis.framework.camera.CameraFragment, com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onCameraError(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(ex, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onProcessImageError(String guid, Exception ex) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(ex, "ex");
        getThumbnailList().removeThumbnail(guid);
    }

    static /* synthetic */ Object onAfterProcessImage$suspendImpl(WorkfileCameraFragment workfileCameraFragment, String str, WorkFileAttachment workFileAttachment, Pair<TrackableObject<byte[]>, TrackableObject<byte[]>> pair, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object onPreviewImagesCreated$suspendImpl(WorkfileCameraFragment workfileCameraFragment, Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        if (workfileCameraFragment.shouldExecuteAnimations()) {
            Object objRenderImageToThumbnailTransition = workfileCameraFragment.renderImageToThumbnailTransition(pair, continuation);
            return objRenderImageToThumbnailTransition == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRenderImageToThumbnailTransition : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0232  */
    /* JADX WARN: Code duplicated, block: B:33:0x0275  */
    /* JADX WARN: Code duplicated, block: B:35:0x0279  */
    /* JADX WARN: Code duplicated, block: B:38:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object processImage(final String str, WorkfilePhotoCaptureContext workfilePhotoCaptureContext, UriPair uriPair, long j, Function2<? super Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, ? super Continuation<? super Unit>, ? extends Object> function2, Function3<? super Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, ? super WorkFileAttachment, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) throws Exception {
        C12071 c12071;
        String imageGuid;
        final Function2<? super Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, ? super Continuation<? super Unit>, ? extends Object> function4;
        UriPair uriPair2;
        Function3<? super Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, ? super WorkFileAttachment, ? super Continuation<? super Unit>, ? extends Object> function5;
        long j2;
        Object obj;
        String str2;
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext2;
        ProcessPhotoRequest processPhotoRequest;
        WorkfilePhotoMetaData workfilePhotoMetaData;
        String str3;
        ProcessPhotoResult processPhotoResult;
        Function2<? super Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, ? super Continuation<? super Unit>, ? extends Object> function6;
        Function3<? super Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, ? super WorkFileAttachment, ? super Continuation<? super Unit>, ? extends Object> function7;
        ProcessPhotoRequest processPhotoRequest2;
        UriPair uriPair3;
        WorkFileAttachment workFileAttachment;
        Function3<? super Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, ? super WorkFileAttachment, ? super Continuation<? super Unit>, ? extends Object> function8;
        ProcessPhotoResult processPhotoResult2;
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext3;
        int i;
        IResult iResult;
        Uri internalUri;
        String path;
        if (continuation instanceof C12071) {
            c12071 = (C12071) continuation;
            if ((c12071.label & Integer.MIN_VALUE) != 0) {
                c12071.label -= Integer.MIN_VALUE;
            } else {
                c12071 = new C12071(continuation);
            }
        } else {
            c12071 = new C12071(continuation);
        }
        C12071 c12072 = c12071;
        Object objAddAttachment = c12072.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12072.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAddAttachment);
            Tracer.traceDebug("[Processing] captured image " + uriPair.getExternalUri(), new Object[0]);
            imageGuid = workfilePhotoCaptureContext.getImageGuid();
            ProcessPhotoRequest processPhotoRequest3 = new ProcessPhotoRequest(str, uriPair, null, null, Boxing.boxLong(j), false, null, true, null, PaddleTextPredictor.INPUT_WIDTH, null);
            AttachmentProcessor attachmentProcessor = getAttachmentProcessor();
            function4 = function2;
            Function2<? super Bitmap, ? super Bitmap, Unit> function9 = new Function2() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkfileCameraFragment.processImage$lambda$0(this.f$0, function4, str, (Bitmap) obj2, (Bitmap) obj3);
                }
            };
            c12072.L$0 = str;
            c12072.L$1 = workfilePhotoCaptureContext;
            uriPair2 = uriPair;
            c12072.L$2 = uriPair2;
            c12072.L$3 = SpillingKt.nullOutSpilledVariable(function4);
            function5 = function3;
            c12072.L$4 = function5;
            c12072.L$5 = imageGuid;
            c12072.L$6 = SpillingKt.nullOutSpilledVariable(processPhotoRequest3);
            j2 = j;
            c12072.J$0 = j2;
            c12072.label = 1;
            Object objProcessNewPhotoAsync = attachmentProcessor.processNewPhotoAsync(processPhotoRequest3, function9, c12072);
            obj = coroutine_suspended;
            if (objProcessNewPhotoAsync != obj) {
                str2 = str;
                workfilePhotoCaptureContext2 = workfilePhotoCaptureContext;
                processPhotoRequest = processPhotoRequest3;
                objAddAttachment = objProcessNewPhotoAsync;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    long j3 = c12072.J$0;
                    uriPair3 = (UriPair) c12072.L$2;
                    workfilePhotoCaptureContext3 = (WorkfilePhotoCaptureContext) c12072.L$1;
                    ResultKt.throwOnFailure(objAddAttachment);
                    i = 0;
                    trackPhotoCapturedAnalytics(workfilePhotoCaptureContext3);
                    Tracer.traceDebug("[Processing] finished for image " + uriPair3.getExternalUri(), new Object[i]);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j4 = c12072.J$0;
                uriPair3 = (UriPair) c12072.L$2;
                workfilePhotoCaptureContext3 = (WorkfilePhotoCaptureContext) c12072.L$1;
                ResultKt.throwOnFailure(objAddAttachment);
                iResult = (IResult) objAddAttachment;
                if (iResult.getError() != null) {
                    Throwable error = iResult.getError();
                    Intrinsics.checkNotNull(error);
                    internalUri = uriPair3.getInternalUri();
                    if (internalUri != null) {
                        path = internalUri.getPath();
                    } else {
                        path = null;
                    }
                    i = 0;
                    Tracer.traceError(error, "Failed to process photo for uri " + path, new Object[0]);
                } else {
                    i = 0;
                }
                Unit unit = Unit.INSTANCE;
                trackPhotoCapturedAnalytics(workfilePhotoCaptureContext3);
                Tracer.traceDebug("[Processing] finished for image " + uriPair3.getExternalUri(), new Object[i]);
                return Unit.INSTANCE;
            }
            long j5 = c12072.J$0;
            WorkfilePhotoMetaData workfilePhotoMetaData2 = (WorkfilePhotoMetaData) c12072.L$8;
            processPhotoResult = (ProcessPhotoResult) c12072.L$7;
            processPhotoRequest2 = (ProcessPhotoRequest) c12072.L$6;
            String str4 = (String) c12072.L$5;
            Function3<? super Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, ? super WorkFileAttachment, ? super Continuation<? super Unit>, ? extends Object> function10 = (Function3) c12072.L$4;
            Function2<? super Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, ? super Continuation<? super Unit>, ? extends Object> function11 = (Function2) c12072.L$3;
            UriPair uriPair4 = (UriPair) c12072.L$2;
            WorkfilePhotoCaptureContext workfilePhotoCaptureContext4 = (WorkfilePhotoCaptureContext) c12072.L$1;
            String str5 = (String) c12072.L$0;
            ResultKt.throwOnFailure(objAddAttachment);
            function6 = function11;
            workfilePhotoCaptureContext2 = workfilePhotoCaptureContext4;
            workfilePhotoMetaData = workfilePhotoMetaData2;
            uriPair3 = uriPair4;
            str3 = str5;
            imageGuid = str4;
            function7 = function10;
            j2 = j5;
            obj = coroutine_suspended;
            workFileAttachment = (WorkFileAttachment) objAddAttachment;
            function8 = function7;
            processPhotoResult2 = processPhotoResult;
            BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getDefault(), null, new C12082(function8, str3, processPhotoResult2, workFileAttachment, null), 2, null);
            if (workfilePhotoCaptureContext2.getIsRetake()) {
                Intrinsics.checkNotNull(imageGuid);
                c12072.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                c12072.L$1 = workfilePhotoCaptureContext2;
                c12072.L$2 = uriPair3;
                c12072.L$3 = SpillingKt.nullOutSpilledVariable(function6);
                c12072.L$4 = SpillingKt.nullOutSpilledVariable(function8);
                c12072.L$5 = SpillingKt.nullOutSpilledVariable(imageGuid);
                c12072.L$6 = SpillingKt.nullOutSpilledVariable(processPhotoRequest2);
                c12072.L$7 = SpillingKt.nullOutSpilledVariable(processPhotoResult2);
                c12072.L$8 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                c12072.L$9 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                c12072.J$0 = j2;
                c12072.label = 3;
                if (replaceAttachment(imageGuid, workFileAttachment, c12072) != obj) {
                    workfilePhotoCaptureContext3 = workfilePhotoCaptureContext2;
                    i = 0;
                    trackPhotoCapturedAnalytics(workfilePhotoCaptureContext3);
                    Tracer.traceDebug("[Processing] finished for image " + uriPair3.getExternalUri(), new Object[i]);
                    return Unit.INSTANCE;
                }
            } else {
                IWorkfilePhotoManager photosController = getPhotosController();
                c12072.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                c12072.L$1 = workfilePhotoCaptureContext2;
                c12072.L$2 = uriPair3;
                c12072.L$3 = SpillingKt.nullOutSpilledVariable(function6);
                c12072.L$4 = SpillingKt.nullOutSpilledVariable(function8);
                c12072.L$5 = SpillingKt.nullOutSpilledVariable(imageGuid);
                c12072.L$6 = SpillingKt.nullOutSpilledVariable(processPhotoRequest2);
                c12072.L$7 = SpillingKt.nullOutSpilledVariable(processPhotoResult2);
                c12072.L$8 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                c12072.L$9 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                c12072.J$0 = j2;
                c12072.label = 4;
                objAddAttachment = photosController.addAttachment(workFileAttachment, c12072);
                if (objAddAttachment != obj) {
                    workfilePhotoCaptureContext3 = workfilePhotoCaptureContext2;
                    iResult = (IResult) objAddAttachment;
                    if (iResult.getError() != null) {
                        Throwable error2 = iResult.getError();
                        Intrinsics.checkNotNull(error2);
                        internalUri = uriPair3.getInternalUri();
                        if (internalUri != null) {
                            path = internalUri.getPath();
                        } else {
                            path = null;
                        }
                        i = 0;
                        Tracer.traceError(error2, "Failed to process photo for uri " + path, new Object[0]);
                    } else {
                        i = 0;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    trackPhotoCapturedAnalytics(workfilePhotoCaptureContext3);
                    Tracer.traceDebug("[Processing] finished for image " + uriPair3.getExternalUri(), new Object[i]);
                    return Unit.INSTANCE;
                }
            }
            return obj;
        }
        long j6 = c12072.J$0;
        ProcessPhotoRequest processPhotoRequest4 = (ProcessPhotoRequest) c12072.L$6;
        String str6 = (String) c12072.L$5;
        function5 = (Function3) c12072.L$4;
        Function2<? super Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>>, ? super Continuation<? super Unit>, ? extends Object> function12 = (Function2) c12072.L$3;
        UriPair uriPair5 = (UriPair) c12072.L$2;
        workfilePhotoCaptureContext2 = (WorkfilePhotoCaptureContext) c12072.L$1;
        String str7 = (String) c12072.L$0;
        ResultKt.throwOnFailure(objAddAttachment);
        imageGuid = str6;
        uriPair2 = uriPair5;
        str2 = str7;
        obj = coroutine_suspended;
        processPhotoRequest = processPhotoRequest4;
        function4 = function12;
        j2 = j6;
        ProcessPhotoResult processPhotoResult3 = (ProcessPhotoResult) objAddAttachment;
        workfilePhotoMetaData = new WorkfilePhotoMetaData(str2, workfilePhotoCaptureContext2.getCreateDate(), workfilePhotoCaptureContext2.getClassificationType(), null, processPhotoResult3.getFullSizeItem().getImageBuffer(), processPhotoResult3.getThumbnailItem().getImageBuffer(), workfilePhotoCaptureContext2.getImageLabel(), workfilePhotoCaptureContext2.getIsPrimary(), getDefaultIsVisibleInsurance(), processPhotoResult3.getFullSizeItem().getExifData(), 8, null);
        str3 = str2;
        IWorkfilePhotoManager photosController2 = getPhotosController();
        c12072.L$0 = str3;
        c12072.L$1 = workfilePhotoCaptureContext2;
        c12072.L$2 = uriPair2;
        c12072.L$3 = SpillingKt.nullOutSpilledVariable(function4);
        c12072.L$4 = function5;
        c12072.L$5 = imageGuid;
        c12072.L$6 = SpillingKt.nullOutSpilledVariable(processPhotoRequest);
        c12072.L$7 = processPhotoResult3;
        c12072.L$8 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
        c12072.J$0 = j2;
        c12072.label = 2;
        Object objCreateAttachmentAsync = photosController2.createAttachmentAsync(workfilePhotoMetaData, c12072);
        if (objCreateAttachmentAsync != obj) {
            UriPair uriPair6 = uriPair2;
            processPhotoResult = processPhotoResult3;
            objAddAttachment = objCreateAttachmentAsync;
            function6 = function4;
            function7 = function5;
            processPhotoRequest2 = processPhotoRequest;
            uriPair3 = uriPair6;
            workFileAttachment = (WorkFileAttachment) objAddAttachment;
            function8 = function7;
            processPhotoResult2 = processPhotoResult;
            BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getDefault(), null, new C12082(function8, str3, processPhotoResult2, workFileAttachment, null), 2, null);
            if (workfilePhotoCaptureContext2.getIsRetake()) {
                Intrinsics.checkNotNull(imageGuid);
                c12072.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                c12072.L$1 = workfilePhotoCaptureContext2;
                c12072.L$2 = uriPair3;
                c12072.L$3 = SpillingKt.nullOutSpilledVariable(function6);
                c12072.L$4 = SpillingKt.nullOutSpilledVariable(function8);
                c12072.L$5 = SpillingKt.nullOutSpilledVariable(imageGuid);
                c12072.L$6 = SpillingKt.nullOutSpilledVariable(processPhotoRequest2);
                c12072.L$7 = SpillingKt.nullOutSpilledVariable(processPhotoResult2);
                c12072.L$8 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                c12072.L$9 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                c12072.J$0 = j2;
                c12072.label = 3;
                if (replaceAttachment(imageGuid, workFileAttachment, c12072) != obj) {
                    workfilePhotoCaptureContext3 = workfilePhotoCaptureContext2;
                    i = 0;
                    trackPhotoCapturedAnalytics(workfilePhotoCaptureContext3);
                    Tracer.traceDebug("[Processing] finished for image " + uriPair3.getExternalUri(), new Object[i]);
                    return Unit.INSTANCE;
                }
            } else {
                IWorkfilePhotoManager photosController3 = getPhotosController();
                c12072.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                c12072.L$1 = workfilePhotoCaptureContext2;
                c12072.L$2 = uriPair3;
                c12072.L$3 = SpillingKt.nullOutSpilledVariable(function6);
                c12072.L$4 = SpillingKt.nullOutSpilledVariable(function8);
                c12072.L$5 = SpillingKt.nullOutSpilledVariable(imageGuid);
                c12072.L$6 = SpillingKt.nullOutSpilledVariable(processPhotoRequest2);
                c12072.L$7 = SpillingKt.nullOutSpilledVariable(processPhotoResult2);
                c12072.L$8 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                c12072.L$9 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                c12072.J$0 = j2;
                c12072.label = 4;
                objAddAttachment = photosController3.addAttachment(workFileAttachment, c12072);
                if (objAddAttachment != obj) {
                    workfilePhotoCaptureContext3 = workfilePhotoCaptureContext2;
                    iResult = (IResult) objAddAttachment;
                    if (iResult.getError() != null) {
                        Throwable error3 = iResult.getError();
                        Intrinsics.checkNotNull(error3);
                        internalUri = uriPair3.getInternalUri();
                        if (internalUri != null) {
                            path = internalUri.getPath();
                        } else {
                            path = null;
                        }
                        i = 0;
                        Tracer.traceError(error3, "Failed to process photo for uri " + path, new Object[0]);
                    } else {
                        i = 0;
                    }
                    Unit unit3 = Unit.INSTANCE;
                    trackPhotoCapturedAnalytics(workfilePhotoCaptureContext3);
                    Tracer.traceDebug("[Processing] finished for image " + uriPair3.getExternalUri(), new Object[i]);
                    return Unit.INSTANCE;
                }
            }
        }
        return obj;
    }

    static final Unit processImage$lambda$0(WorkfileCameraFragment workfileCameraFragment, Function2 function2, String str, Bitmap largeImage, Bitmap thumbnailImage) {
        Intrinsics.checkNotNullParameter(largeImage, "largeImage");
        Intrinsics.checkNotNullParameter(thumbnailImage, "thumbnailImage");
        BuildersKt__Builders_commonKt.launch$default(workfileCameraFragment, Dispatchers.getDefault(), null, new WorkfileCameraFragment$processImage$result$1$1(function2, str, largeImage, thumbnailImage, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$processImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$processImage$2", f = "WorkfileCameraFragment.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, nl = {263}, s = {}, v = 2)
    static final class C12082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachment $attachment;
        final /* synthetic */ String $guid;
        final /* synthetic */ Function3<Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, WorkFileAttachment, Continuation<? super Unit>, Object> $photosReadyHandler;
        final /* synthetic */ ProcessPhotoResult $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C12082(Function3<? super Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, ? super WorkFileAttachment, ? super Continuation<? super Unit>, ? extends Object> function3, String str, ProcessPhotoResult processPhotoResult, WorkFileAttachment workFileAttachment, Continuation<? super C12082> continuation) {
            super(2, continuation);
            this.$photosReadyHandler = function3;
            this.$guid = str;
            this.$result = processPhotoResult;
            this.$attachment = workFileAttachment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12082(this.$photosReadyHandler, this.$guid, this.$result, this.$attachment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function3<Pair<TrackableObject<byte[]>, TrackableObject<byte[]>>, WorkFileAttachment, Continuation<? super Unit>, Object> function3 = this.$photosReadyHandler;
                Pair<TrackableObject<byte[]>, TrackableObject<byte[]>> pair = new Pair<>(new TrackableObject(this.$guid, this.$result.getFullSizeItem().getImageBuffer()), new TrackableObject(this.$guid, this.$result.getThumbnailItem().getImageBuffer()));
                WorkFileAttachment workFileAttachment = this.$attachment;
                this.label = 1;
                if (function3.invoke(pair, workFileAttachment, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object replaceAttachment(final String str, WorkFileAttachment workFileAttachment, Continuation<? super Boolean> continuation) {
        C12101 c12101;
        final Exception exc;
        final WorkFileAttachment workFileAttachment2;
        int i;
        if (continuation instanceof C12101) {
            c12101 = (C12101) continuation;
            if ((c12101.label & Integer.MIN_VALUE) != 0) {
                c12101.label -= Integer.MIN_VALUE;
            } else {
                c12101 = new C12101(continuation);
            }
        } else {
            c12101 = new C12101(continuation);
        }
        Object obj = c12101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12101.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                IWorkfilePhotoManager photosController = getPhotosController();
                c12101.L$0 = str;
                c12101.L$1 = workFileAttachment;
                c12101.I$0 = 0;
                c12101.label = 1;
                if (photosController.replaceAttachment(str, workFileAttachment, c12101) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                workFileAttachment2 = workFileAttachment;
                i = 0;
                Tracer.traceInfo("Replace attachment: " + str + " was successful!", new Object[0]);
                i = 1;
            } catch (Exception e) {
                exc = e;
                workFileAttachment2 = workFileAttachment;
                i = 0;
                getAppDialog().displayError(new CCCCameraException(ICameraKt.GENERAL_CAMERA_ERROR_TITLE, exc, null, 4, null), ICameraKt.GENERAL_CAMERA_ERROR_TITLE, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        WorkfileCameraFragment.replaceAttachment$lambda$0(exc, this, str, workFileAttachment2, dialogInterface);
                    }
                });
                return Boxing.boxBoolean(i != 0);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c12101.I$0;
            WorkFileAttachment workFileAttachment3 = (WorkFileAttachment) c12101.L$1;
            String str2 = (String) c12101.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                workFileAttachment2 = workFileAttachment3;
                i = i3;
                str = str2;
                try {
                    Tracer.traceInfo("Replace attachment: " + str + " was successful!", new Object[0]);
                    i = 1;
                } catch (Exception e2) {
                    exc = e2;
                    getAppDialog().displayError(new CCCCameraException(ICameraKt.GENERAL_CAMERA_ERROR_TITLE, exc, null, 4, null), ICameraKt.GENERAL_CAMERA_ERROR_TITLE, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            WorkfileCameraFragment.replaceAttachment$lambda$0(exc, this, str, workFileAttachment2, dialogInterface);
                        }
                    });
                }
            } catch (Exception e3) {
                exc = e3;
                workFileAttachment2 = workFileAttachment3;
                i = i3;
                str = str2;
                getAppDialog().displayError(new CCCCameraException(ICameraKt.GENERAL_CAMERA_ERROR_TITLE, exc, null, 4, null), ICameraKt.GENERAL_CAMERA_ERROR_TITLE, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        WorkfileCameraFragment.replaceAttachment$lambda$0(exc, this, str, workFileAttachment2, dialogInterface);
                    }
                });
                return Boxing.boxBoolean(i != 0);
            }
        }
        return Boxing.boxBoolean(i != 0);
    }

    static final void replaceAttachment$lambda$0(Exception exc, WorkfileCameraFragment workfileCameraFragment, String str, WorkFileAttachment workFileAttachment, DialogInterface dialogInterface) {
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc)) {
            BuildersKt__Builders_commonKt.launch$default(workfileCameraFragment, null, null, new WorkfileCameraFragment$replaceAttachment$2$1(workfileCameraFragment, str, workFileAttachment, null), 3, null);
        } else {
            workfileCameraFragment.onProcessImageError(str, exc);
        }
    }

    private final void trackCameraAnalytics(PhotoCaptureResultParams captureResultParams) {
        getAnalyticsService().mo11316track(new PhotoCapturedFromCameraFlash(captureResultParams.getFlashMode()));
        getAnalyticsService().mo11316track(new PhotoCapturedFromCameraZoom(captureResultParams.getZoomLevel()));
        if (captureResultParams.getExposure() != 0) {
            getAnalyticsService().mo11316track(new PhotoCapturedFromCameraBrightnessChanged());
        }
    }

    private final void trackPhotoCapturedAnalytics(WorkfilePhotoCaptureContext captureContext) {
        boolean z = this instanceof FastPhotoCameraFragment;
        getAnalyticsService().mo11316track(new PhotoCaptured(new PlaceholderLabel(captureContext.getClassificationType(), z ? false : captureContext.getIsPrimary())));
        getAnalyticsService().mo11316track(new PhotoCapturedMethod(CaptureMethodLabel.INSTANCE.create(captureContext.getUiEventOrigin())));
        if (z || !captureContext.getIsRetake()) {
            return;
        }
        getAnalyticsService().mo11316track(new PhotoRetaken(captureContext.getClassificationType().toString()));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$renderImageToThumbnailTransition$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment$renderImageToThumbnailTransition$2", f = "WorkfileCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> $images;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12092(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super C12092> continuation) {
            super(2, continuation);
            this.$images = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileCameraFragment.this.new C12092(this.$images, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (WorkfileCameraFragment.this.getContext() != null && WorkfileCameraFragment.this.getViewBinding() != null) {
                ImageView capturedImageView = WorkfileCameraFragment.this.getCapturedImageView();
                if (capturedImageView != null) {
                    Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair = this.$images;
                    capturedImageView.setVisibility(0);
                    capturedImageView.setImageBitmap(pair.getFirst().getItem());
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setInterpolator(new AccelerateDecelerateInterpolator());
                long shortAnimationDuration = AnimationUtil.getShortAnimationDuration(WorkfileCameraFragment.this.requireContext());
                int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(WorkfileCameraFragment.this.requireContext(), 50);
                int iConvertDipToPixel2 = (int) ScreenUtil.convertDipToPixel(WorkfileCameraFragment.this.requireContext(), 8);
                CameraViewBinding viewBinding = WorkfileCameraFragment.this.getViewBinding();
                Intrinsics.checkNotNull(viewBinding);
                final ConstraintLayout constraintLayout = viewBinding.constraintLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "constraintLayout");
                final ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.capturedImageView);
                constraintSet.connect(R.id.capturedImageView, 3, R.id.thumbnailsFragment, 3, 0);
                constraintSet.connect(R.id.capturedImageView, 1, R.id.thumbnailsFragment, 1, iConvertDipToPixel2);
                constraintSet.constrainHeight(R.id.capturedImageView, iConvertDipToPixel);
                constraintSet.constrainWidth(R.id.capturedImageView, iConvertDipToPixel);
                if (WorkfileCameraFragment.this.shouldExecuteAnimations()) {
                    constraintSet.applyTo(constraintLayout);
                    TransitionSet duration = new TransitionSet().addTransition(changeBounds).addTransition(new ChangeImageTransform()).addTransition(new Fade(2)).setDuration(shortAnimationDuration);
                    final WorkfileCameraFragment workfileCameraFragment = WorkfileCameraFragment.this;
                    final Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair2 = this.$images;
                    duration.addListener((Transition.TransitionListener) new BasicTransitionListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment.renderImageToThumbnailTransition.2.2
                        @Override // com.cccis.cccone.views.workFile.photoCapture.controller.BasicTransitionListener, android.transition.Transition.TransitionListener
                        public void onTransitionEnd(Transition transition) {
                            if (workfileCameraFragment.shouldExecuteAnimations()) {
                                ThumbnailViewModel thumbnailViewModel = new ThumbnailViewModel(pair2.getSecond().getGuid(), pair2.getSecond().getItem());
                                WorkfileCameraFragment workfileCameraFragment2 = workfileCameraFragment;
                                workfileCameraFragment2.getThumbnailList().addThumbnail(thumbnailViewModel);
                                workfileCameraFragment2.lastThumbnailTaken = thumbnailViewModel;
                                ImageView capturedImageView2 = workfileCameraFragment.getCapturedImageView();
                                if (capturedImageView2 != null) {
                                    capturedImageView2.setImageBitmap(null);
                                    capturedImageView2.setVisibility(4);
                                }
                                constraintSet.clear(R.id.capturedImageView);
                                constraintSet.connect(R.id.capturedImageView, 3, R.id.thumbnailsFragment, 4, 0);
                                constraintSet.connect(R.id.capturedImageView, 4, R.id.constraintLayout, 4, 0);
                                constraintSet.connect(R.id.capturedImageView, 1, R.id.constraintLayout, 1, 0);
                                constraintSet.connect(R.id.capturedImageView, 2, R.id.constraintLayout, 2, 0);
                                constraintSet.constrainHeight(R.id.capturedImageView, constraintLayout.getHeight());
                                constraintSet.constrainWidth(R.id.capturedImageView, constraintLayout.getWidth());
                                constraintSet.applyTo(constraintLayout);
                            }
                        }
                    });
                    TransitionManager.beginDelayedTransition(constraintLayout, duration);
                    ImageView capturedImageView2 = WorkfileCameraFragment.this.getCapturedImageView();
                    if (capturedImageView2 != null) {
                        capturedImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object renderImageToThumbnailTransition(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C12092(pair, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
