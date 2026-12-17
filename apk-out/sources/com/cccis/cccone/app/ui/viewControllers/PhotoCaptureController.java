package com.cccis.cccone.app.ui.viewControllers;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.camera.CameraFactory;
import com.cccis.cccone.app.camera.CameraLaunchParameters;
import com.cccis.cccone.app.camera.IPhotoCaptureContext;
import com.cccis.cccone.app.camera.RFCameraActivityKt;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivityKt;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedMethod;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.photoCapture.API.IAttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.CaptureMethodLabel;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureSession;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.camera.CameraStorageUtil;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.ui.android.Overlay;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: PhotoCaptureController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B'\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010B\u001a\u00020CH\u0014J\u0018\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020F2\b\b\u0002\u0010<\u001a\u00020=J\u0006\u0010G\u001a\u00020CJ \u0010H\u001a\u00020C2\u0006\u0010I\u001a\u00020)2\u0006\u0010E\u001a\u00020F2\u0006\u0010<\u001a\u00020=H\u0002J\b\u0010J\u001a\u00020CH\u0002J\u000e\u0010K\u001a\u00020C2\u0006\u0010L\u001a\u00020/J\u0010\u0010M\u001a\u00020C2\b\u0010N\u001a\u0004\u0018\u00010OJ\"\u0010P\u001a\b\u0012\u0004\u0012\u00020R0Q2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T0QH\u0082@¢\u0006\u0002\u0010UJ\u0018\u0010V\u001a\u00020C2\u0006\u0010L\u001a\u00020/2\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020C2\u0006\u0010Z\u001a\u00020RH\u0002J\u0006\u0010[\u001a\u00020CJ\b\u0010\\\u001a\u00020CH\u0002J\b\u0010a\u001a\u00020/H\u0002J+\u0010b\u001a\u00020C2\u0006\u0010c\u001a\u00020=2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020R0e2\u0006\u0010f\u001a\u00020gH\u0016¢\u0006\u0002\u0010hJ\"\u0010i\u001a\u00020C2\u0006\u0010c\u001a\u00020=2\u0006\u0010j\u001a\u00020=2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0010\u0010k\u001a\u00020C2\u0006\u0010l\u001a\u00020mH\u0016J\u0012\u0010n\u001a\u00020C2\b\u0010o\u001a\u0004\u0018\u00010mH\u0016J\u001e\u0010p\u001a\u00020C2\u0006\u0010q\u001a\u00020T2\u0006\u0010r\u001a\u00020RH\u0082@¢\u0006\u0002\u0010sR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0010\n\u0002\u00109\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010:\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\u001a\u0010<\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020^0QX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010_\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020C0`X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "parent", "delegate", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureDelegate;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureDelegate;)V", "job", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "attachmentProcessor", "Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;", "getAttachmentProcessor", "()Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;", "setAttachmentProcessor", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "cameraFactory", "Lcom/cccis/cccone/app/camera/CameraFactory;", "getCameraFactory", "()Lcom/cccis/cccone/app/camera/CameraFactory;", "setCameraFactory", "(Lcom/cccis/cccone/app/camera/CameraFactory;)V", "cameraParamCache", "Lcom/cccis/framework/camera/CameraParameterCache;", "getCameraParamCache", "()Lcom/cccis/framework/camera/CameraParameterCache;", "setCameraParamCache", "(Lcom/cccis/framework/camera/CameraParameterCache;)V", HeaderNames.SESSION, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureSession;", "getSession", "()Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureSession;", "setSession", "(Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureSession;)V", "allowMultiPhotoImport", "", "getAllowMultiPhotoImport", "()Z", "setAllowMultiPhotoImport", "(Z)V", "shouldTimeStampPhoto", "getShouldTimeStampPhoto", "()Ljava/lang/Boolean;", "setShouldTimeStampPhoto", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isMultiShotCamera", "setMultiShotCamera", "maxPhotos", "", "getMaxPhotos", "()I", "setMaxPhotos", "(I)V", "run", "", "showImagePickerForCamera", "captureContext", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "showImagePickerForLibrary", "launchPhotoCapture", "captureSession", "launchPhotoPicker", "onPhotoCaptured", "isCustomCamera", "onGalleryPhotosSelected", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "importPhotos", "", "", "externalImageUris", "Landroid/net/Uri;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onNewPhotoCaptured", "timeStampSeconds", "", "onFusionAICapturedPhoto", "guid", "onPhotoCaptureCancelled", "onRetakePhotoCaptured", "requiredRuntimePermissions", "Lcom/cccis/framework/core/android/security/PermissionRequestInfo;", "cameraPermissionGrantedAction", "Lkotlin/Function1;", "hasPhotoCapturePermission", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onRestoreInstanceState", "savedInstanceState", "saveCameraParameters", "photoUri", "photoGuid", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCaptureController extends ActivityViewController<Activity, View> implements CoroutineScope {
    public static final int $stable = 8;
    private boolean allowMultiPhotoImport;

    @Inject
    public IAttachmentProcessor attachmentProcessor;

    @Inject
    public AttachmentService attachmentService;

    @Inject
    public CameraFactory cameraFactory;

    @Inject
    public CameraParameterCache cameraParamCache;
    private Function1<? super PhotoCaptureSession, Unit> cameraPermissionGrantedAction;
    private final PhotoCaptureDelegate delegate;
    private boolean isMultiShotCamera;
    private final CoroutineContext job;
    private int maxPhotos;
    private final List<PermissionRequestInfo> requiredRuntimePermissions;
    private PhotoCaptureSession session;
    private Boolean shouldTimeStampPhoto;

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$saveCameraParameters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController", f = "PhotoCaptureController.kt", i = {0, 0, 0, 0}, l = {TypedValues.CycleType.TYPE_WAVE_PERIOD}, m = "saveCameraParameters", n = {"photoUri", "photoGuid", "key", "$i$a$-let-PhotoCaptureController$saveCameraParameters$2"}, nl = {TypedValues.CycleType.TYPE_WAVE_OFFSET}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C08481 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08481(Continuation<? super C08481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoCaptureController.this.saveCameraParameters(null, null, this);
        }
    }

    private final void onRetakePhotoCaptured() {
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoCaptureController(Activity activity, ActivityViewController<?, ?> parent, PhotoCaptureDelegate delegate) {
        super(activity, new View(activity), parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.allowMultiPhotoImport = true;
        this.maxPhotos = 300;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PermissionRequestInfo("android.permission.CAMERA", AppPermissions.Camera.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE));
        this.requiredRuntimePermissions = arrayList;
        this.cameraPermissionGrantedAction = new Function1() { // from class: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotoCaptureController.cameraPermissionGrantedAction$lambda$0(this.f$0, (PhotoCaptureSession) obj);
            }
        };
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job;
    }

    public final IAttachmentProcessor getAttachmentProcessor() {
        IAttachmentProcessor iAttachmentProcessor = this.attachmentProcessor;
        if (iAttachmentProcessor != null) {
            return iAttachmentProcessor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentProcessor");
        return null;
    }

    public final void setAttachmentProcessor(IAttachmentProcessor iAttachmentProcessor) {
        Intrinsics.checkNotNullParameter(iAttachmentProcessor, "<set-?>");
        this.attachmentProcessor = iAttachmentProcessor;
    }

    public final AttachmentService getAttachmentService() {
        AttachmentService attachmentService = this.attachmentService;
        if (attachmentService != null) {
            return attachmentService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentService");
        return null;
    }

    public final void setAttachmentService(AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(attachmentService, "<set-?>");
        this.attachmentService = attachmentService;
    }

    public final CameraFactory getCameraFactory() {
        CameraFactory cameraFactory = this.cameraFactory;
        if (cameraFactory != null) {
            return cameraFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraFactory");
        return null;
    }

    public final void setCameraFactory(CameraFactory cameraFactory) {
        Intrinsics.checkNotNullParameter(cameraFactory, "<set-?>");
        this.cameraFactory = cameraFactory;
    }

    public final CameraParameterCache getCameraParamCache() {
        CameraParameterCache cameraParameterCache = this.cameraParamCache;
        if (cameraParameterCache != null) {
            return cameraParameterCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraParamCache");
        return null;
    }

    public final void setCameraParamCache(CameraParameterCache cameraParameterCache) {
        Intrinsics.checkNotNullParameter(cameraParameterCache, "<set-?>");
        this.cameraParamCache = cameraParameterCache;
    }

    public final PhotoCaptureSession getSession() {
        return this.session;
    }

    public final void setSession(PhotoCaptureSession photoCaptureSession) {
        this.session = photoCaptureSession;
    }

    public final boolean getAllowMultiPhotoImport() {
        return this.allowMultiPhotoImport;
    }

    public final void setAllowMultiPhotoImport(boolean z) {
        this.allowMultiPhotoImport = z;
    }

    public final Boolean getShouldTimeStampPhoto() {
        return this.shouldTimeStampPhoto;
    }

    public final void setShouldTimeStampPhoto(Boolean bool) {
        this.shouldTimeStampPhoto = bool;
    }

    /* JADX INFO: renamed from: isMultiShotCamera, reason: from getter */
    public final boolean getIsMultiShotCamera() {
        return this.isMultiShotCamera;
    }

    public final void setMultiShotCamera(boolean z) {
        this.isMultiShotCamera = z;
    }

    public final int getMaxPhotos() {
        return this.maxPhotos;
    }

    public final void setMaxPhotos(int i) {
        this.maxPhotos = i;
    }

    public static /* synthetic */ void showImagePickerForCamera$default(PhotoCaptureController photoCaptureController, IPhotoCaptureContext iPhotoCaptureContext, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        photoCaptureController.showImagePickerForCamera(iPhotoCaptureContext, i);
    }

    public final void showImagePickerForCamera(final IPhotoCaptureContext captureContext, final int maxPhotos) {
        Intrinsics.checkNotNullParameter(captureContext, "captureContext");
        this.cameraPermissionGrantedAction = new Function1() { // from class: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotoCaptureController.showImagePickerForCamera$lambda$0(this.f$0, captureContext, maxPhotos, (PhotoCaptureSession) obj);
            }
        };
        launchPhotoCapture(new PhotoCaptureSession(), captureContext, maxPhotos);
    }

    static final Unit showImagePickerForCamera$lambda$0(PhotoCaptureController photoCaptureController, IPhotoCaptureContext iPhotoCaptureContext, int i, PhotoCaptureSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        photoCaptureController.launchPhotoCapture(it, iPhotoCaptureContext, i);
        return Unit.INSTANCE;
    }

    public final void showImagePickerForLibrary() {
        launchPhotoPicker();
    }

    private final void launchPhotoCapture(PhotoCaptureSession captureSession, IPhotoCaptureContext captureContext, int maxPhotos) {
        File fileCreateOutputImageFile;
        captureSession.setRetake(captureContext.getIsRetake());
        this.session = captureSession;
        this.maxPhotos = maxPhotos;
        if (!hasPhotoCapturePermission()) {
            Tracer.traceWarning("One or more Photo Capture required runtime permissions are missing.", new Object[0]);
            return;
        }
        boolean z = this.isMultiShotCamera;
        Intent intent = this.activity.getIntent();
        CameraLaunchParameters cameraLaunchParameters = new CameraLaunchParameters(z, maxPhotos, z, null, intent != null ? intent.getLongExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, 0L) : 0L, captureContext);
        boolean zIsWorkfileFusionAICamera = getCameraFactory().isWorkfileFusionAICamera(cameraLaunchParameters);
        CameraFactory cameraFactory = getCameraFactory();
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Intent intentCreateCameraIntent = cameraFactory.createCameraIntent(activity, cameraLaunchParameters);
        if (intentCreateCameraIntent.resolveActivity(this.activity.getPackageManager()) == null) {
            this.appDialog.displayAlertBar("This device doesn't support native image capture.", null);
            return;
        }
        if (zIsWorkfileFusionAICamera) {
            TActivity activity2 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity2, "activity");
            WorkfileFusionAICameraActivityKt.startWorkfileFusionAICameraActivity$default(activity2, cameraLaunchParameters, cameraLaunchParameters.getWorkfileId(), null, 3001, 4, null);
            return;
        }
        try {
            CameraStorageUtil.Companion companion = CameraStorageUtil.INSTANCE;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            fileCreateOutputImageFile = companion.createOutputImageFile(context);
        } catch (IOException e) {
            Tracer.traceError(e, "createFullSizeImageFile", new Object[0]);
            fileCreateOutputImageFile = null;
        }
        if (fileCreateOutputImageFile != null) {
            captureSession.setFileUris(fileCreateOutputImageFile, this.activity);
            intentCreateCameraIntent.putExtra("output", captureSession.getSafeOutputImageUriPair().getExternalUri());
            this.activity.startActivityForResult(intentCreateCameraIntent, 3001);
            Unit unit = Unit.INSTANCE;
            return;
        }
        this.appDialog.displayAlertBar("Failed to create destination file for captured image.", null);
    }

    private final void launchPhotoPicker() {
        TActivity tactivity = this.activity;
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", this.allowMultiPhotoImport);
        intent.setAction("android.intent.action.PICK");
        tactivity.startActivityForResult(Intent.createChooser(intent, "Select Picture"), 3002);
    }

    public final void onPhotoCaptured(boolean isCustomCamera) {
        boolean zIsRetake;
        PhotoCaptureSession photoCaptureSession = this.session;
        if (photoCaptureSession != null) {
            Intrinsics.checkNotNull(photoCaptureSession);
            zIsRetake = photoCaptureSession.isRetake();
        } else {
            zIsRetake = false;
        }
        if (!zIsRetake) {
            onNewPhotoCaptured(isCustomCamera, new Date().getTime() / 1000);
        } else {
            onRetakePhotoCaptured();
        }
    }

    public final void onGalleryPhotosSelected(Intent data) {
        ArrayList arrayList;
        if (data == null) {
            this.appDialog.displayOkAlert("Cannot import selected images because they are invalid", "Import photo failed", (DialogInterface.OnClickListener) null);
            return;
        }
        ClipData clipData = data.getClipData();
        if (clipData == null) {
            ArrayList arrayList2 = new ArrayList(1);
            Uri data2 = data.getData();
            if (data2 != null) {
                arrayList2.add(data2);
            }
            arrayList = arrayList2;
        } else {
            ArrayList arrayList3 = new ArrayList(clipData.getItemCount());
            int itemCount = clipData.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                arrayList3.add(clipData.getItemAt(i).getUri());
            }
            arrayList = arrayList3;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C08471(arrayList, this.appDialog.displayBusyIndicator("importing photos..."), null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onGalleryPhotosSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onGalleryPhotosSelected$1", f = "PhotoCaptureController.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, nl = {194}, s = {}, v = 2)
    static final class C08471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Uri> $externalImageUris;
        final /* synthetic */ Overlay $overlay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C08471(List<? extends Uri> list, Overlay overlay, Continuation<? super C08471> continuation) {
            super(2, continuation);
            this.$externalImageUris = list;
            this.$overlay = overlay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoCaptureController.this.new C08471(this.$externalImageUris, this.$overlay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = PhotoCaptureController.this.importPhotos(this.$externalImageUris, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                String str = (String) ((List) obj).get(0);
                Bitmap cachedBitmap = PhotoCaptureController.this.getAttachmentService().getCachedBitmap(str, false, null);
                Bitmap cachedBitmap2 = PhotoCaptureController.this.getAttachmentService().getCachedBitmap(str, true, null);
                Overlay overlay = this.$overlay;
                if (overlay != null) {
                    overlay.hide();
                }
                if (cachedBitmap == null || cachedBitmap2 == null) {
                    PhotoCaptureController.this.delegate.onPhotoError(new IllegalStateException("bitmaps missing from attachment-service: fullsize=" + cachedBitmap + " thumbnail=" + cachedBitmap2));
                } else {
                    PhotoCaptureController.this.delegate.onPhotoProcessed(str, cachedBitmap, cachedBitmap2);
                    PhotoCaptureController.this.analyticsService.mo11316track(new PhotoCapturedMethod(CaptureMethodLabel.Library.INSTANCE));
                }
            } catch (Exception e) {
                Exception exc = e;
                PhotoCaptureController.this.delegate.onPhotoError(exc);
                Overlay overlay2 = this.$overlay;
                if (overlay2 != null) {
                    overlay2.hide();
                }
                PhotoCaptureController.this.appDialog.displayError(exc, WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_ERROR_MESSAGE);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$importPhotos$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\r\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$importPhotos$2", f = "PhotoCaptureController.kt", i = {0, 0, 0, 0}, l = {235}, m = "invokeSuspend", n = {"attachmentsMap", "externalUri", "attachmentHeader", "request"}, nl = {236}, s = {"L$0", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ List<Uri> $externalImageUris;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ PhotoCaptureController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Uri> list, PhotoCaptureController photoCaptureController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$externalImageUris = list;
            this.this$0 = photoCaptureController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$externalImageUris, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x008c  */
        /* JADX WARN: Code duplicated, block: B:22:0x00f2 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00f0 -> B:23:0x00f3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 351
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object importPhotos(List<? extends Uri> list, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(list, this, null), continuation);
    }

    private final void onNewPhotoCaptured(boolean isCustomCamera, long timeStampSeconds) {
        PhotoCaptureSession photoCaptureSession = this.session;
        if (photoCaptureSession != null) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new PhotoCaptureController$onNewPhotoCaptured$1$1(photoCaptureSession, timeStampSeconds, this, isCustomCamera, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1", f = "PhotoCaptureController.kt", i = {1, 1}, l = {296, 304}, m = "invokeSuspend", n = {"fullSize", "thumbnail"}, nl = {304, 313}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guid;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoCaptureController.this.new AnonymousClass1(this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x008d, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.AnonymousClass1.AnonymousClass2(r4, r5, r9.this$0, r9.$guid, null), r9) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r0 = r9.L$1
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
                java.lang.Object r0 = r9.L$0
                android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L27
                goto L9b
            L1b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L23:
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L27
                goto L56
            L27:
                r0 = move-exception
                r10 = r0
                goto L90
            L2a:
                kotlin.ResultKt.throwOnFailure(r10)
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r10 = com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.this     // Catch: java.lang.Exception -> L27
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate r10 = com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.access$getDelegate$p(r10)     // Catch: java.lang.Exception -> L27
                java.lang.String r1 = r9.$guid     // Catch: java.lang.Exception -> L27
                r10.onPhotoProcessing(r1)     // Catch: java.lang.Exception -> L27
                kotlinx.coroutines.CoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L27
                kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10     // Catch: java.lang.Exception -> L27
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$1 r1 = new com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$1     // Catch: java.lang.Exception -> L27
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r4 = com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.this     // Catch: java.lang.Exception -> L27
                java.lang.String r5 = r9.$guid     // Catch: java.lang.Exception -> L27
                r6 = 0
                r1.<init>(r4, r5, r6)     // Catch: java.lang.Exception -> L27
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Exception -> L27
                r4 = r9
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L27
                r9.label = r3     // Catch: java.lang.Exception -> L27
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r1, r4)     // Catch: java.lang.Exception -> L27
                if (r10 != r0) goto L56
                goto L8f
            L56:
                kotlin.Pair r10 = (kotlin.Pair) r10     // Catch: java.lang.Exception -> L27
                java.lang.Object r1 = r10.component1()     // Catch: java.lang.Exception -> L27
                r4 = r1
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4     // Catch: java.lang.Exception -> L27
                java.lang.Object r10 = r10.component2()     // Catch: java.lang.Exception -> L27
                r5 = r10
                android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5     // Catch: java.lang.Exception -> L27
                kotlinx.coroutines.MainCoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L27
                kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10     // Catch: java.lang.Exception -> L27
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$2 r3 = new com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$2     // Catch: java.lang.Exception -> L27
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r6 = com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.this     // Catch: java.lang.Exception -> L27
                java.lang.String r7 = r9.$guid     // Catch: java.lang.Exception -> L27
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L27
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3     // Catch: java.lang.Exception -> L27
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L27
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Exception -> L27
                r9.L$0 = r4     // Catch: java.lang.Exception -> L27
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L27
                r9.L$1 = r4     // Catch: java.lang.Exception -> L27
                r9.label = r2     // Catch: java.lang.Exception -> L27
                java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r10, r3, r1)     // Catch: java.lang.Exception -> L27
                if (r9 != r0) goto L9b
            L8f:
                return r0
            L90:
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r9 = com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.this
                com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate r9 = com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.access$getDelegate$p(r9)
                java.lang.Throwable r10 = (java.lang.Throwable) r10
                r9.onPhotoError(r10)
            L9b:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PhotoCaptureController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$1", f = "PhotoCaptureController.kt", i = {2, 3}, l = {298, 298, 300, 300}, m = "invokeSuspend", n = {"fullSizeBitmap", "fullSizeBitmap"}, nl = {298, 297, 300, 299}, s = {"L$0", "L$0"}, v = 2)
        static final class C01111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Bitmap, ? extends Bitmap>>, Object> {
            final /* synthetic */ String $guid;
            Object L$0;
            int label;
            final /* synthetic */ PhotoCaptureController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01111(PhotoCaptureController photoCaptureController, String str, Continuation<? super C01111> continuation) {
                super(2, continuation);
                this.this$0 = photoCaptureController;
                this.$guid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01111(this.this$0, this.$guid, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Bitmap, ? extends Bitmap>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<Bitmap, Bitmap>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Bitmap, Bitmap>> continuation) {
                return ((C01111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x007d  */
            /* JADX WARN: Code duplicated, block: B:28:0x0093 A[PHI: r1 r10
  0x0093: PHI (r1v11 java.lang.Object) = (r1v10 java.lang.Object), (r1v18 java.lang.Object) binds: [B:26:0x0090, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r10v13 android.graphics.Bitmap) = (r10v10 android.graphics.Bitmap), (r10v18 android.graphics.Bitmap) binds: [B:26:0x0090, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
            
                if (r10 == r0) goto L30;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r9.label
                    r2 = 0
                    r3 = 4
                    r4 = 3
                    r5 = 2
                    r6 = 1
                    if (r1 == 0) goto L39
                    if (r1 == r6) goto L35
                    if (r1 == r5) goto L31
                    if (r1 == r4) goto L26
                    if (r1 != r3) goto L1e
                    java.lang.Object r9 = r9.L$0
                    android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto La6
                L1e:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L26:
                    java.lang.Object r1 = r9.L$0
                    android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                    kotlin.ResultKt.throwOnFailure(r10)
                    r8 = r1
                    r1 = r10
                    r10 = r8
                    goto L93
                L31:
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L6d
                L35:
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L5f
                L39:
                    kotlin.ResultKt.throwOnFailure(r10)
                    com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r10 = r9.this$0
                    com.cccis.cccone.services.attachment.AttachmentService r10 = r10.getAttachmentService()
                    java.lang.String r1 = r9.$guid
                    r7 = 0
                    android.graphics.Bitmap r10 = r10.getCachedBitmap(r1, r7, r2)
                    if (r10 != 0) goto L6f
                    com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r10 = r9.this$0
                    com.cccis.cccone.services.attachment.AttachmentService r10 = r10.getAttachmentService()
                    java.lang.String r1 = r9.$guid
                    r7 = r9
                    kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                    r9.label = r6
                    java.lang.Object r10 = r10.downloadBitmapAsync(r1, r7)
                    if (r10 != r0) goto L5f
                    goto La2
                L5f:
                    kotlinx.coroutines.Deferred r10 = (kotlinx.coroutines.Deferred) r10
                    r1 = r9
                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                    r9.label = r5
                    java.lang.Object r10 = r10.await(r1)
                    if (r10 != r0) goto L6d
                    goto La2
                L6d:
                    android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
                L6f:
                    com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r1 = r9.this$0
                    com.cccis.cccone.services.attachment.AttachmentService r1 = r1.getAttachmentService()
                    java.lang.String r5 = r9.$guid
                    android.graphics.Bitmap r1 = r1.getCachedBitmap(r5, r6, r2)
                    if (r1 != 0) goto Laa
                    com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController r1 = r9.this$0
                    com.cccis.cccone.services.attachment.AttachmentService r1 = r1.getAttachmentService()
                    java.lang.String r2 = r9.$guid
                    r5 = r9
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r9.L$0 = r10
                    r9.label = r4
                    java.lang.Object r1 = r1.downloadThumbnailBitmapAsync(r2, r5)
                    if (r1 != r0) goto L93
                    goto La2
                L93:
                    kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
                    r2 = r9
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    r9.L$0 = r10
                    r9.label = r3
                    java.lang.Object r9 = r1.await(r2)
                    if (r9 != r0) goto La3
                La2:
                    return r0
                La3:
                    r8 = r10
                    r10 = r9
                    r9 = r8
                La6:
                    r1 = r10
                    android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                    r10 = r9
                Laa:
                    kotlin.Pair r9 = kotlin.TuplesKt.to(r10, r1)
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController.AnonymousClass1.C01111.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: PhotoCaptureController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onFusionAICapturedPhoto$1$2", f = "PhotoCaptureController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bitmap $fullSize;
            final /* synthetic */ String $guid;
            final /* synthetic */ Bitmap $thumbnail;
            int label;
            final /* synthetic */ PhotoCaptureController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Bitmap bitmap, Bitmap bitmap2, PhotoCaptureController photoCaptureController, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$fullSize = bitmap;
                this.$thumbnail = bitmap2;
                this.this$0 = photoCaptureController;
                this.$guid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$fullSize, this.$thumbnail, this.this$0, this.$guid, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$fullSize == null || this.$thumbnail == null) {
                    this.this$0.delegate.onPhotoError(new IllegalStateException("FusionAI captured photo bitmaps missing: guid=" + this.$guid + " fullsize=" + this.$fullSize + " thumbnail=" + this.$thumbnail));
                } else {
                    this.this$0.delegate.onPhotoProcessed(this.$guid, this.$fullSize, this.$thumbnail);
                }
                return Unit.INSTANCE;
            }
        }
    }

    private final void onFusionAICapturedPhoto(String guid) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(guid, null), 3, null);
    }

    public final void onPhotoCaptureCancelled() {
        UriPair outputImageUriPair;
        Uri internalUri;
        PhotoCaptureSession photoCaptureSession = this.session;
        if (photoCaptureSession != null && (outputImageUriPair = photoCaptureSession.getOutputImageUriPair()) != null && (internalUri = outputImageUriPair.getInternalUri()) != null) {
            FileUtil.deleteFile(internalUri);
        }
        PhotoCaptureDelegate photoCaptureDelegate = this.delegate;
        if (photoCaptureDelegate != null) {
            photoCaptureDelegate.onPhotoCaptureDismissed();
        }
    }

    static final Unit cameraPermissionGrantedAction$lambda$0(PhotoCaptureController photoCaptureController, PhotoCaptureSession captureSession) {
        Intrinsics.checkNotNullParameter(captureSession, "captureSession");
        photoCaptureController.showImagePickerForCamera(photoCaptureController.delegate.createDefaultPhotoCaptureContext(Boolean.valueOf(captureSession.isRetake())), photoCaptureController.maxPhotos);
        return Unit.INSTANCE;
    }

    private final boolean hasPhotoCapturePermission() {
        return this.permissionManager.requestPermissions(this.requiredRuntimePermissions, 10);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 10) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                Tracer.traceDebug("Permissions granted", new Object[0]);
                PhotoCaptureSession photoCaptureSession = this.session;
                if (photoCaptureSession != null) {
                    this.cameraPermissionGrantedAction.invoke(photoCaptureSession);
                    return;
                }
                return;
            }
            this.permissionManager.setRejectedPermissions(permissions);
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        String stringExtra;
        if (requestCode != 3001) {
            if (requestCode != 3002) {
                super.onActivityResult(requestCode, resultCode, data);
                return;
            } else {
                if (resultCode == -1) {
                    onGalleryPhotosSelected(data);
                    return;
                }
                return;
            }
        }
        if (resultCode != -1) {
            if (resultCode != 0) {
                return;
            }
            onPhotoCaptureCancelled();
            return;
        }
        if (data != null && (stringExtra = data.getStringExtra(WorkfileFusionAICameraActivityKt.EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID)) != null) {
            onFusionAICapturedPhoto(stringExtra);
            return;
        }
        String stringExtra2 = data != null ? data.getStringExtra(RFCameraActivityKt.RF_CAMERA_MULTI_SHOT_ACTIVITY_RESULT) : null;
        if (stringExtra2 != null) {
            List<String> list = (List) new JsonSerializer().deserialize(stringExtra2, (Type) List.class);
            PhotoCaptureDelegate photoCaptureDelegate = this.delegate;
            Intrinsics.checkNotNull(list);
            photoCaptureDelegate.onPhotosCaptured(list);
            return;
        }
        boolean z = false;
        if (data != null && (extras = data.getExtras()) != null && extras.getBoolean(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG)) {
            z = true;
        }
        onPhotoCaptured(z);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        PhotoCaptureSession photoCaptureSession = this.session;
        if (photoCaptureSession != null) {
            outState.putString(WorkfilePhotoCaptureControllerKt.PHOTO_CAPTURE_SESSION_SAVED_STATE_KEY, new JsonSerializer().serialize(photoCaptureSession.getSaveState()));
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) throws Exception {
        String string;
        PhotoCaptureSession.SavedState savedState;
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState == null || (string = savedInstanceState.getString(WorkfilePhotoCaptureControllerKt.PHOTO_CAPTURE_SESSION_SAVED_STATE_KEY)) == null || string.length() <= 0 || (savedState = (PhotoCaptureSession.SavedState) new JsonSerializer().deserialize(string, PhotoCaptureSession.SavedState.class)) == null) {
            return;
        }
        PhotoCaptureSession photoCaptureSession = new PhotoCaptureSession(savedState);
        photoCaptureSession.restoreUriSavedState(savedState, this.activity);
        this.session = photoCaptureSession;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object saveCameraParameters(Uri uri, String str, Continuation<? super Unit> continuation) {
        C08481 c08481;
        String str2;
        if (continuation instanceof C08481) {
            c08481 = (C08481) continuation;
            if ((c08481.label & Integer.MIN_VALUE) != 0) {
                c08481.label -= Integer.MIN_VALUE;
            } else {
                c08481 = new C08481(continuation);
            }
        } else {
            c08481 = new C08481(continuation);
        }
        Object obj = c08481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08481.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String path = uri.getPath();
            if (path != null) {
                try {
                    CameraParameterCache cameraParamCache = getCameraParamCache();
                    c08481.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                    c08481.L$1 = str;
                    c08481.L$2 = path;
                    c08481.I$0 = 0;
                    c08481.label = 1;
                    Object objPersistToDisk = cameraParamCache.persistToDisk(path, str, c08481);
                    if (objPersistToDisk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objPersistToDisk;
                    str2 = path;
                } catch (Exception e) {
                    e = e;
                    str2 = path;
                    Tracer.traceError(e, "Failed to save camera parameters for guid: " + str + ", keuy: " + str2, new Object[0]);
                    Unit unit = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = c08481.I$0;
        str2 = (String) c08481.L$2;
        str = (String) c08481.L$1;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Exception e2) {
            e = e2;
            Tracer.traceError(e, "Failed to save camera parameters for guid: " + str + ", keuy: " + str2, new Object[0]);
            Unit unit2 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
