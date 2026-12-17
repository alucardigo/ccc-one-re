package com.cccis.cccone.views.workFile.photoViewer.presenter;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import androidx.compose.runtime.ComposerKt;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.async.IResult;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromPhotoDetailRetake;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoDeleted;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.SelectPhoto;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactoryKt;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelKt;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.camera.CameraParameters;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004Be\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u0002022\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u0002022\u0006\u00103\u001a\u000204H\u0016J\u0010\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020\u0010H\u0016J\u0010\u0010;\u001a\u0002022\u0006\u0010:\u001a\u00020\u0010H\u0016J\u0016\u0010<\u001a\u0002022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>H\u0016J\u0018\u0010@\u001a\u0002022\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>H\u0016J\u0016\u0010A\u001a\u0002022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>H\u0016J\u0018\u0010B\u001a\u0002022\u000e\u0010C\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010DH\u0016J\b\u0010E\u001a\u000202H\u0002J\u001e\u0010F\u001a\u0002022\u000e\u0010C\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010DH\u0082@¢\u0006\u0002\u0010GJ\u0016\u0010H\u001a\u0002022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>H\u0002J\u0010\u0010I\u001a\u0002022\u0006\u0010J\u001a\u00020KH\u0002J\u0018\u0010L\u001a\u000202*\u00020M2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010OH\u0002J\u0016\u0010P\u001a\u0002022\f\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>H\u0016J\u001e\u0010Q\u001a\u0002022\f\u0010R\u001a\b\u0012\u0004\u0012\u00020?0>2\u0006\u00106\u001a\u000207H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*R\u001b\u0010-\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b.\u0010/¨\u0006S"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/presenter/WorkfilePhotoViewerPresenter;", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "photosController", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "photoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "viewControllerContext", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "viewModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "cameraParameterCache", "Lcom/cccis/framework/camera/CameraParameterCache;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "<init>", "(Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Landroidx/lifecycle/Lifecycle;Lcom/cccis/framework/camera/CameraParameterCache;Lcom/cccis/framework/core/android/security/IPermissionManager;)V", "photoCaptureController", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "getPhotoCaptureController", "()Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "setPhotoCaptureController", "(Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "job", "Lkotlinx/coroutines/CompletableJob;", "getJob", "()Lkotlinx/coroutines/CompletableJob;", "job$delegate", "Lkotlin/Lazy;", "mainScope", "getMainScope", "()Lkotlinx/coroutines/CoroutineScope;", "mainScope$delegate", "onCreate", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onPhotoCaptureSessionEnded", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "onDestroy", "onPreviousPhotoPressed", "viewer", "onNextPhotoPressed", "onDeletePhotoPressed", "photo", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "updateCameraParamsVisibility", "onShowCameraParamsPressed", "onBackPressed", "completion", "Lkotlin/Function0;", "trackAnalytics", "saveChanges", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAttachment", "onAttachmentRemovedSuccess", "result", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/WorkfileAttachmentRemovedResult;", "attachmentRemovalCompletion", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onRetakePhotoPressed", "onRetakePhotoCompleted", "photoViewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerPresenter implements IWorkfilePhotoViewerPresenter, CoroutineScope, DefaultLifecycleObserver, IPhotoCaptureDelegate {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final CameraParameterCache cameraParameterCache;

    /* JADX INFO: renamed from: job$delegate, reason: from kotlin metadata */
    private final Lazy job;
    private final Lifecycle lifecycle;

    /* JADX INFO: renamed from: mainScope$delegate, reason: from kotlin metadata */
    private final Lazy mainScope;
    private final IPermissionManager permissionManager;
    public WorkfilePhotoCaptureController photoCaptureController;
    private final IPhotoCaptureControllerFactory photoCaptureControllerFactory;
    private final IWorkfilePhotoManager photosController;
    private final ActivityViewController<Activity, View> viewControllerContext;
    private final WorkfilePhotoViewerViewModel viewModel;
    private final IWorkfileBusinessLogic workfileBusinessLogic;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$saveChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter", f = "WorkfilePhotoViewerPresenter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {ComposerKt.providerValuesKey}, m = "saveChanges", n = {"completion", "attachments", "dirtyPhotoDetails", "$this$applyUsing$iv", "disposable$iv$iv", "$this$saveChanges_u24lambda_u242", "$this$forEach$iv", "element$iv", "photoDetailVM", "model", "$i$f$applyUsing", "$i$f$usingThis", "$i$a$-applyUsing-WorkfilePhotoViewerPresenter$saveChanges$3", "$i$f$forEach", "$i$a$-forEach-WorkfilePhotoViewerPresenter$saveChanges$3$1"}, nl = {204}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    static final class C12201 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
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

        C12201(Continuation<? super C12201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotoViewerPresenter.this.saveChanges(null, this);
        }
    }

    @Inject
    public WorkfilePhotoViewerPresenter(IWorkfilePhotoManager photosController, IPhotoCaptureControllerFactory photoCaptureControllerFactory, ApplicationDialog appDialog, ActivityViewController<Activity, View> viewControllerContext, WorkfilePhotoViewerViewModel viewModel, IWorkfileBusinessLogic workfileBusinessLogic, IAnalyticsService analyticsService, Lifecycle lifecycle, CameraParameterCache cameraParameterCache, IPermissionManager permissionManager) {
        Intrinsics.checkNotNullParameter(photosController, "photosController");
        Intrinsics.checkNotNullParameter(photoCaptureControllerFactory, "photoCaptureControllerFactory");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(viewControllerContext, "viewControllerContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(cameraParameterCache, "cameraParameterCache");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        this.photosController = photosController;
        this.photoCaptureControllerFactory = photoCaptureControllerFactory;
        this.appDialog = appDialog;
        this.viewControllerContext = viewControllerContext;
        this.viewModel = viewModel;
        this.workfileBusinessLogic = workfileBusinessLogic;
        this.analyticsService = analyticsService;
        this.lifecycle = lifecycle;
        this.cameraParameterCache = cameraParameterCache;
        this.permissionManager = permissionManager;
        lifecycle.addObserver(this);
        this.job = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            }
        });
        this.mainScope = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
            }
        });
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final WorkfilePhotoCaptureController getPhotoCaptureController() {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
        if (workfilePhotoCaptureController != null) {
            return workfilePhotoCaptureController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
        return null;
    }

    public final void setPhotoCaptureController(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
        Intrinsics.checkNotNullParameter(workfilePhotoCaptureController, "<set-?>");
        this.photoCaptureController = workfilePhotoCaptureController;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(getJob());
    }

    private final CompletableJob getJob() {
        return (CompletableJob) this.job.getValue();
    }

    private final CoroutineScope getMainScope() {
        return (CoroutineScope) this.mainScope.getValue();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        setPhotoCaptureController(this.photoCaptureControllerFactory.createInstance(this.viewControllerContext, this));
        getPhotoCaptureController().execute();
        this.viewControllerContext.addViewController(getPhotoCaptureController());
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate
    public void onPhotoCaptureSessionEnded(PhotoCaptureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        try {
            WorkfilePhotoCaptureContext photoCaptureContext = getPhotoCaptureController().getPhotoCaptureContext();
            if (photoCaptureContext.getIsRetake()) {
                List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value = this.viewModel.getAttachmentsLiveData().getValue();
                Intrinsics.checkNotNull(value);
                for (Object obj : value) {
                    if (Intrinsics.areEqual(((WorkfilePhotoDetailViewModel) obj).getAttachmentGuid().getValue(), photoCaptureContext.getImageGuid())) {
                        onRetakePhotoCompleted((WorkfilePhotoDetailViewModel) obj, status);
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        } catch (Exception e) {
            Tracer.traceError(e, "An error occurred while ending photo capture", new Object[0]);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        this.lifecycle.removeObserver(this);
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void onPreviousPhotoPressed(WorkfilePhotoViewerViewModel viewer) {
        Intrinsics.checkNotNullParameter(viewer, "viewer");
        viewer.getSelectPhotoCommand().postValue(new SelectPhoto(viewer.getSelectedIndex() - 1, false, 2, null));
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void onNextPhotoPressed(WorkfilePhotoViewerViewModel viewer) {
        Intrinsics.checkNotNullParameter(viewer, "viewer");
        viewer.getSelectPhotoCommand().postValue(new SelectPhoto(viewer.getSelectedIndex() + 1, false, 2, null));
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void onDeletePhotoPressed(final WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        try {
            this.appDialog.displayNegativePositivePickerDialog(R.string.delete_photo, (CharSequence) null, R.string.cancel_all_caps, R.string.delete_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WorkfilePhotoViewerPresenter.onDeletePhotoPressed$lambda$0(this.f$0, photo, dialogInterface, i);
                }
            });
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to delete photo");
        }
    }

    static final void onDeletePhotoPressed$lambda$0(WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter, WorkfilePhotoDetailViewModel workfilePhotoDetailViewModel, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        workfilePhotoViewerPresenter.removeAttachment(workfilePhotoDetailViewModel);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$updateCameraParamsVisibility$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$updateCameraParamsVisibility$1", f = "WorkfilePhotoViewerPresenter.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, nl = {147}, s = {}, v = 2)
    static final class C12211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> $photo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12211(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel, Continuation<? super C12211> continuation) {
            super(2, continuation);
            this.$photo = workfilePhotoDetailViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoViewerPresenter.this.new C12211(this.$photo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String guid;
            WorkfileAttachmentViewModel attachment;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CameraParameterCache cameraParameterCache = WorkfilePhotoViewerPresenter.this.cameraParameterCache;
                WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel = this.$photo;
                if (workfilePhotoDetailViewModel == null || (attachment = workfilePhotoDetailViewModel.getAttachment()) == null || (guid = attachment.getGuid()) == null) {
                    guid = "";
                }
                this.label = 1;
                if (cameraParameterCache.getAsync(guid).await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkfilePhotoViewerPresenter.this.viewModel.isShowCameraParamsVisible().postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void updateCameraParamsVisibility(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo) {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getDefault(), null, new C12211(photo, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$onShowCameraParamsPressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$onShowCameraParamsPressed$1", f = "WorkfilePhotoViewerPresenter.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, nl = {157}, s = {}, v = 2)
    static final class C12181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> $photo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12181(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel, Continuation<? super C12181> continuation) {
            super(2, continuation);
            this.$photo = workfilePhotoDetailViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoViewerPresenter.this.new C12181(this.$photo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = WorkfilePhotoViewerPresenter.this.cameraParameterCache.getAsync(this.$photo.getAttachment().getGuid()).await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CameraParameters cameraParameters = (CameraParameters) obj;
                if (cameraParameters != null) {
                    WorkfilePhotoViewerPresenter.this.appDialog.displayOkAlert(StringExtensionsKt.joinByNewline(StringsKt.split$default((CharSequence) cameraParameters.getCameraParams(), new String[]{";"}, false, 0, 6, (Object) null)), "Camera Parameters", (DialogInterface.OnClickListener) null);
                }
            } catch (Exception e) {
                WorkfilePhotoViewerPresenter.this.appDialog.displayError(e, "Failed to load Camera Parameters for photo guid: " + this.$photo.getAttachment().getGuid());
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void onShowCameraParamsPressed(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12181(photo, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$onBackPressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$onBackPressed$1", f = "WorkfilePhotoViewerPresenter.kt", i = {}, l = {Token.ARROW}, m = "invokeSuspend", n = {}, nl = {Token.YIELD_STAR}, s = {}, v = 2)
    static final class C12171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12171(Function0<Unit> function0, Continuation<? super C12171> continuation) {
            super(2, continuation);
            this.$completion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoViewerPresenter.this.new C12171(this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (WorkfilePhotoViewerPresenter.this.saveChanges(this.$completion, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkfilePhotoViewerPresenter.this.trackAnalytics();
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to save changes from photo viewer", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void onBackPressed(Function0<Unit> completion) {
        BuildersKt__Builders_commonKt.launch$default(getMainScope(), null, null, new C12171(completion, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackAnalytics() {
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value = this.viewModel.getAttachmentsLiveData().getValue();
        if (value == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((WorkfilePhotoDetailViewModel) obj).isDirty()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((WorkfilePhotoDetailViewModel) it.next()).trackDirtyStateAnalytics();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x010b A[Catch: all -> 0x0068, Exception -> 0x0174, TryCatch #1 {all -> 0x0068, blocks: (B:12:0x005e, B:40:0x0105, B:42:0x010b, B:47:0x016b, B:54:0x0181, B:53:0x0179, B:37:0x00e8, B:38:0x00eb), top: B:66:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0166  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0166 -> B:46:0x0168). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object saveChanges(kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter.saveChanges(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveChanges$lambda$2$1(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveChanges$lambda$2$2(WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter, Exception exc, Function0 function0) {
        workfilePhotoViewerPresenter.appDialog.displayError(exc, "Failed to save attachment info changes for one or more attachments");
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$removeAttachment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$removeAttachment$1", f = "WorkfilePhotoViewerPresenter.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {233}, m = "invokeSuspend", n = {"$this$applyUsing$iv", "disposable$iv$iv", "$this$invokeSuspend_u24lambda_u240", "attachment", "$i$f$applyUsing", "$i$f$usingThis", "$i$a$-applyUsing-WorkfilePhotoViewerPresenter$removeAttachment$1$1"}, nl = {234}, s = {"L$0", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2"}, v = 2)
    static final class C12191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> $photo;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12191(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel, Continuation<? super C12191> continuation) {
            super(2, continuation);
            this.$photo = workfilePhotoDetailViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoViewerPresenter.this.new C12191(this.$photo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IDisposable iDisposable;
            final WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter;
            LoadingViewController loadingViewController;
            ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                    Activity activity = WorkfilePhotoViewerPresenter.this.viewControllerContext.getActivity();
                    Intrinsics.checkNotNullExpressionValue(activity, "<get-activity>(...)");
                    LoadingViewController loadingViewControllerCreate = companion.create(activity, "");
                    WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel = this.$photo;
                    WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter2 = WorkfilePhotoViewerPresenter.this;
                    try {
                        LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                        try {
                            LoadingViewController.show$default(loadingViewController2, "Deleting photo...", null, 2, null);
                            workfilePhotoDetailViewModel.syncViewStateToWorkfile(workfilePhotoViewerPresenter2.workfileBusinessLogic);
                            WorkFileAttachment workFileAttachmentConvertToModel = workfilePhotoDetailViewModel.convertToModel();
                            Tracer.traceDebug("Deleting photo " + workFileAttachmentConvertToModel.guid + " isPrimary=" + workFileAttachmentConvertToModel.isPrimaryPhoto() + "...", new Object[0]);
                            IWorkfilePhotoManager iWorkfilePhotoManager = workfilePhotoViewerPresenter2.photosController;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                            this.L$1 = workfilePhotoViewerPresenter2;
                            this.L$2 = loadingViewControllerCreate;
                            this.L$3 = loadingViewController2;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(workFileAttachmentConvertToModel);
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.label = 1;
                            Object objRemoveAttachment = iWorkfilePhotoManager.removeAttachment(workFileAttachmentConvertToModel, this);
                            if (objRemoveAttachment == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            iDisposable = loadingViewControllerCreate;
                            workfilePhotoViewerPresenter = workfilePhotoViewerPresenter2;
                            loadingViewController = loadingViewController2;
                            obj = objRemoveAttachment;
                        } catch (Exception e) {
                            e = e;
                            iDisposable = loadingViewControllerCreate;
                            workfilePhotoViewerPresenter = workfilePhotoViewerPresenter2;
                            loadingViewController = loadingViewController2;
                            workfilePhotoViewerPresenter.attachmentRemovalCompletion(loadingViewController, e);
                            coroutine_suspended = iDisposable;
                        }
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = loadingViewControllerCreate;
                        coroutine_suspended.dispose();
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loadingViewController = (LoadingViewController) this.L$3;
                    iDisposable = (IDisposable) this.L$2;
                    workfilePhotoViewerPresenter = (WorkfilePhotoViewerPresenter) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        iDisposable = iDisposable;
                    } catch (Exception e2) {
                        e = e2;
                        workfilePhotoViewerPresenter.attachmentRemovalCompletion(loadingViewController, e);
                        coroutine_suspended = iDisposable;
                    }
                }
                final IResult iResult = (IResult) obj;
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$removeAttachment$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        WorkfilePhotoViewerPresenter.C12191.invokeSuspend$lambda$0$0(iResult, workfilePhotoViewerPresenter);
                    }
                });
                coroutine_suspended = iDisposable;
                Unit unit = Unit.INSTANCE;
                coroutine_suspended.dispose();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$0(IResult iResult, WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter) {
            WorkfileAttachmentRemovedResult workfileAttachmentRemovedResult = (WorkfileAttachmentRemovedResult) iResult.getResult();
            if (workfileAttachmentRemovedResult != null) {
                workfilePhotoViewerPresenter.onAttachmentRemovedSuccess(workfileAttachmentRemovedResult);
                workfilePhotoViewerPresenter.analyticsService.mo11316track(PhotoDeleted.INSTANCE);
            }
        }
    }

    private final void removeAttachment(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo) {
        BuildersKt__Builders_commonKt.launch$default(getMainScope(), null, null, new C12191(photo, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAttachmentRemovedSuccess(WorkfileAttachmentRemovedResult result) {
        WorkfilePhotoViewerViewModelKt.onAttachmentRemoved(this.viewModel, WorkfilePhotoViewerViewModelFactoryKt.toModel$default(result.getRemovedAttachment(), null, 1, null));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(result, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$onAttachmentRemovedSuccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotoViewerPresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$onAttachmentRemovedSuccess$1", f = "WorkfilePhotoViewerPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkfileAttachmentRemovedResult $result;
        int label;
        final /* synthetic */ WorkfilePhotoViewerPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WorkfileAttachmentRemovedResult workfileAttachmentRemovedResult, WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = workfileAttachmentRemovedResult;
            this.this$0 = workfilePhotoViewerPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.this$0, continuation);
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
            Tracer.traceDebug("OnAttachmentRemovedSuccess: removedAttachment " + this.$result.getRemovedAttachment().guid + " isPrimaryPhoto " + this.$result.getRemovedAttachment().isPrimaryPhoto(), new Object[0]);
            if (this.$result.getRemovedAttachment().isPrimaryPhoto()) {
                this.this$0.viewModel.updatePrimaryPhoto(this.$result.getPrimaryAttachment());
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ void attachmentRemovalCompletion$default(WorkfilePhotoViewerPresenter workfilePhotoViewerPresenter, LoadingViewController loadingViewController, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        workfilePhotoViewerPresenter.attachmentRemovalCompletion(loadingViewController, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attachmentRemovalCompletion(LoadingViewController loadingViewController, final Throwable th) {
        if (th != null) {
            loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$$ExternalSyntheticLambda3
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    this.f$0.appDialog.displayError(th, "Failed to remove attachment");
                }
            });
        } else {
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter
    public void onRetakePhotoPressed(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photo) {
        String label;
        WorkfileLabelPhotoDetailViewModel.Analytics analytics;
        Intrinsics.checkNotNullParameter(photo, "photo");
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.viewControllerContext.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "<get-activity>(...)");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        try {
            AttachmentClassificationType classification = photo.getAttachment().getClassification();
            if (classification == null) {
                classification = AttachmentClassificationType.Undefined;
            }
            AttachmentClassificationType attachmentClassificationType = classification;
            WorkfilePhotoDetailViewState workfilePhotoDetailViewState = (WorkfilePhotoDetailViewState) photo.getState().getValue();
            Date createDateTime = photo.getAttachment().getCreateDateTime();
            String attachmentGuid = workfilePhotoDetailViewState != null ? workfilePhotoDetailViewState.getAttachmentGuid() : null;
            WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState = workfilePhotoDetailViewState instanceof WorkfileLabelPhotoDetailViewState ? (WorkfileLabelPhotoDetailViewState) workfilePhotoDetailViewState : null;
            if (workfileLabelPhotoDetailViewState == null || (label = workfileLabelPhotoDetailViewState.getLabel()) == null) {
                label = photo.getAttachment().getLabel();
            }
            WorkfilePhotoCaptureContext workfilePhotoCaptureContext = new WorkfilePhotoCaptureContext(null, createDateTime, attachmentClassificationType, null, null, false, false, false, true, attachmentGuid, label, workfilePhotoDetailViewState != null ? workfilePhotoDetailViewState.isPrimaryPhoto() : null, null, null, false, false, false, 127225, null);
            WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel = photo instanceof WorkfileLabelPhotoDetailViewModel ? (WorkfileLabelPhotoDetailViewModel) photo : null;
            if (workfileLabelPhotoDetailViewModel != null && (analytics = workfileLabelPhotoDetailViewModel.getAnalytics()) != null) {
                analytics.setDidRetake(true);
            }
            getPhotoCaptureController().startSession(workfilePhotoCaptureContext);
            this.analyticsService.mo11316track(LaunchedFromPhotoDetailRetake.INSTANCE);
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to retake photo", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfilePhotoViewerPresenter$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f$0.trackAnalytics();
                }
            });
        }
    }

    private final void onRetakePhotoCompleted(WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> photoViewModel, PhotoCaptureStatus status) {
        if (status instanceof PhotoCaptureStatus.RetakePhoto) {
            photoViewModel.updateAttachment(WorkfilePhotoViewerViewModelFactoryKt.toModel$default(((PhotoCaptureStatus.RetakePhoto) status).getAttachments().get(0), null, 1, null));
        }
    }
}
