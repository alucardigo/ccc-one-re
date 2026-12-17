package com.cccis.cccone.views.workFile.photoViewer.controller;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleObserver;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.common.SharedWorkfileViewModelUpdaterKt;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.common.WorkfileKoinFallbackModuleStore;
import com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivityKt;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: PhotoViewerLauncher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006B+\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010=\u001a\u00020>H\u0014J\b\u0010?\u001a\u00020>H\u0014J(\u0010@\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010DJ(\u0010E\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010DJ(\u0010F\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010DJ\u0010\u0010G\u001a\u00020>2\u0006\u0010H\u001a\u00020IH\u0016J\u0012\u0010J\u001a\u00020>2\b\u0010K\u001a\u0004\u0018\u00010IH\u0016J\"\u0010L\u001a\u00020>2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010R\u001a\u00020>H\u0002J \u0010S\u001a\u00020>2\b\u0010P\u001a\u0004\u0018\u00010Q2\u0006\u0010T\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010UR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\n0\n0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006V"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerLauncher;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/LifecycleObserver;", "Lorg/koin/core/component/KoinComponent;", "parent", "activity", "delegate", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IPhotoViewerDelegate;", "<init>", "(Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/photoViewer/controller/IPhotoViewerDelegate;)V", "isPhotoViewerShowing", "", "workfileId", "", "Ljava/lang/Long;", "launchedFusionAIPhotoViewer", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "photoViewerContinuation", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerDialogResult;", "delegateRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkfileRepository", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkfileViewModel", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "run", "", "onDispose", "launchPhotoViewer", "selectedPhotoGuid", "", "isSinglePhoto", "(JLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchLegacyPhotoViewer", "launchFusionAIPhotoViewer", "onSaveInstanceState", "outBundle", "Landroid/os/Bundle;", "onRestoreInstanceState", "savedInstanceState", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onPhotoViewerCancelled", "onPhotoViewerDismissed", "isFusionAIResult", "(Landroid/content/Intent;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoViewerLauncher extends ActivityViewController<BaseActivity, View> implements CoroutineScope, LifecycleObserver, KoinComponent {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public IClientFeatureService clientFeatureService;
    private final WeakReference<IPhotoViewerDelegate> delegateRef;
    private boolean isPhotoViewerShowing;
    private final CompletableJob job;
    private boolean launchedFusionAIPhotoViewer;
    private Continuation<? super PhotoViewerDialogResult> photoViewerContinuation;

    @Inject
    public IWorkfileBusinessLogic workfileBusinessLogic;
    private Long workfileId;

    @Inject
    public IWorkfileRepository workfileRepository;

    @Inject
    public WorkfileViewModel workfileViewModel;

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoViewerLauncher(ActivityViewController<BaseActivity, View> parent, BaseActivity activity, IPhotoViewerDelegate delegate) {
        super(activity, new View(activity), parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.delegateRef = new WeakReference<>(delegate);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getMain());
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

    public final IWorkfileRepository getWorkfileRepository() {
        IWorkfileRepository iWorkfileRepository = this.workfileRepository;
        if (iWorkfileRepository != null) {
            return iWorkfileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileRepository");
        return null;
    }

    public final void setWorkfileRepository(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workfileRepository = iWorkfileRepository;
    }

    public final WorkfileViewModel getWorkfileViewModel() {
        WorkfileViewModel workfileViewModel = this.workfileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        return null;
    }

    public final void setWorkfileViewModel(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workfileViewModel = workfileViewModel;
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

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        Tracer.traceDebug("Running PhotoViewerLauncher " + this, new Object[0]);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        this.photoViewerContinuation = null;
        super.onDispose();
        Tracer.traceDebug("Disposed PhotoViewerLauncher " + this, new Object[0]);
    }

    public static /* synthetic */ Object launchPhotoViewer$default(PhotoViewerLauncher photoViewerLauncher, long j, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return photoViewerLauncher.launchPhotoViewer(j, str, z, continuation);
    }

    public final Object launchPhotoViewer(long j, String str, boolean z, Continuation<? super PhotoViewerDialogResult> continuation) {
        if (FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService())) {
            return launchFusionAIPhotoViewer(j, str, z, continuation);
        }
        return launchLegacyPhotoViewer(j, str, z, continuation);
    }

    public static /* synthetic */ Object launchLegacyPhotoViewer$default(PhotoViewerLauncher photoViewerLauncher, long j, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return photoViewerLauncher.launchLegacyPhotoViewer(j, str, z, continuation);
    }

    public final Object launchLegacyPhotoViewer(long j, String str, boolean z, Continuation<? super PhotoViewerDialogResult> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation safeContinuation2 = safeContinuation;
        this.workfileId = Boxing.boxLong(j);
        if (!this.isPhotoViewerShowing) {
            this.isPhotoViewerShowing = true;
            this.launchedFusionAIPhotoViewer = false;
            Intent intent = new Intent(this.context, (Class<?>) WorkfilePhotoViewerActivity.class);
            intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, j);
            intent.putExtra("selectedPhotoGuid", str);
            Intent intentPutExtra = intent.putExtra("isSinglePhoto", z);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "with(...)");
            ((BaseActivity) this.activity).startActivityForResult(intentPutExtra, PhotoViewerLauncherKt.REQUEST_PHOTO_VIEWER);
            ((BaseActivity) this.activity).overridePendingTransition(R.anim.slide_in_right, R.anim.hold);
            this.photoViewerContinuation = safeContinuation2;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchFusionAIPhotoViewer(long j, String str, boolean z, Continuation<? super PhotoViewerDialogResult> continuation) throws Throwable {
        Object next;
        String guid;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation safeContinuation2 = safeContinuation;
        this.workfileId = Boxing.boxLong(j);
        if (!this.isPhotoViewerShowing) {
            this.isPhotoViewerShowing = true;
            this.launchedFusionAIPhotoViewer = true;
            Iterator<T> it = SharedWorkfileViewModelUpdaterKt.updateSharedWorkfileViewModel(this, getWorkfileViewModel(), getAppViewModel(), getWorkfileBusinessLogic()).getModel().getValue().getAttachments().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AttachmentHeader) next).getGuid(), str));
            AttachmentHeader attachmentHeader = (AttachmentHeader) next;
            if (attachmentHeader != null && (guid = attachmentHeader.getGuid()) != null) {
                str = guid;
            }
            Context activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            ((BaseActivity) this.activity).startActivityForResult(WorkfileFusionAIPhotoViewerActivityKt.createWorkfileFusionAIPhotoViewerIntent(activity, j, str), PhotoViewerLauncherKt.REQUEST_PHOTO_VIEWER);
            ((BaseActivity) this.activity).overridePendingTransition(R.anim.slide_in_right, R.anim.hold);
            this.photoViewerContinuation = safeContinuation2;
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    static /* synthetic */ Object launchFusionAIPhotoViewer$default(PhotoViewerLauncher photoViewerLauncher, long j, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return photoViewerLauncher.launchFusionAIPhotoViewer(j, str, z, continuation);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        Long l = this.workfileId;
        if (l != null) {
            outBundle.putLong(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, l.longValue());
        }
        outBundle.putBoolean("EXTRA_IS_FUSION_AI_PHOTO_VIEWER_LAUNCH", this.launchedFusionAIPhotoViewer);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) throws Exception {
        super.onRestoreInstanceState(savedInstanceState);
        this.workfileId = savedInstanceState != null ? Long.valueOf(savedInstanceState.getLong(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, -1L)) : null;
        boolean z = false;
        if (savedInstanceState != null && savedInstanceState.getBoolean("EXTRA_IS_FUSION_AI_PHOTO_VIEWER_LAUNCH", false)) {
            z = true;
        }
        this.launchedFusionAIPhotoViewer = z;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        boolean booleanExtra;
        if (requestCode == 8001) {
            this.isPhotoViewerShowing = false;
            if (data != null) {
                booleanExtra = data.getBooleanExtra(WorkfileFusionAIPhotoViewerActivityKt.EXTRA_IS_FUSION_AI_PHOTO_VIEWER_RESULT, false);
            } else {
                booleanExtra = this.launchedFusionAIPhotoViewer;
            }
            if (resultCode == -1) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(data, booleanExtra, null), 3, null);
                return;
            } else {
                if (resultCode != 0) {
                    return;
                }
                onPhotoViewerCancelled();
                return;
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher$onActivityResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoViewerLauncher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher$onActivityResult$1", f = "PhotoViewerLauncher.kt", i = {}, l = {Token.DEBUGGER}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $data;
        final /* synthetic */ boolean $isFusionAIResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Intent intent, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = intent;
            this.$isFusionAIResult = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoViewerLauncher.this.new AnonymousClass1(this.$data, this.$isFusionAIResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PhotoViewerLauncher.this.onPhotoViewerDismissed(this.$data, this.$isFusionAIResult, this) == coroutine_suspended) {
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

    private final void onPhotoViewerCancelled() {
        if (this.launchedFusionAIPhotoViewer) {
            WorkfileKoinFallbackModuleStore.INSTANCE.unloadAndClear();
        }
        this.launchedFusionAIPhotoViewer = false;
        Continuation<? super PhotoViewerDialogResult> continuation = this.photoViewerContinuation;
        if (continuation != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl(PhotoViewerCancelled.INSTANCE));
        }
        this.photoViewerContinuation = null;
        this.launchedFusionAIPhotoViewer = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onPhotoViewerDismissed(Intent intent, boolean z, Continuation<? super Unit> continuation) {
        try {
            Tracer.traceDebug("PhotoViewerLauncher Dismissed", new Object[0]);
            Long l = this.workfileId;
            if (l == null || (l != null && l.longValue() == -1)) {
                this.workfileId = intent != null ? Boxing.boxLong(intent.getLongExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, -1L)) : null;
            }
            Long l2 = this.workfileId;
            ContractUtils.require(l2 != null && (l2 == null || l2.longValue() != -1), "WorkfileId is missing or invalid");
            IWorkfileRepository workfileRepository = getWorkfileRepository();
            Long l3 = this.workfileId;
            Intrinsics.checkNotNull(l3);
            WorkFile workfile$default = IWorkfileRepository.getWorkfile$default(workfileRepository, l3.longValue(), false, 2, null);
            if (workfile$default != null) {
                Tracer.traceDebug("Syncing State to WorkfileBusinessLogic", new Object[0]);
                PhotoViewerResultHelper.INSTANCE.syncPhotoViewerStateToCurrent(workfile$default, getWorkfileBusinessLogic());
            } else {
                workfile$default = null;
            }
            Tracer.traceDebug("Resuming Continuation...", new Object[0]);
            this.launchedFusionAIPhotoViewer = false;
            if (workfile$default != null) {
                PhotoViewerResult photoViewerResult = new PhotoViewerResult(workfile$default);
                Continuation<? super PhotoViewerDialogResult> continuation2 = this.photoViewerContinuation;
                if (continuation2 != null) {
                    Intrinsics.checkNotNull(continuation2);
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m12054constructorimpl(photoViewerResult));
                    this.photoViewerContinuation = null;
                } else {
                    IPhotoViewerDelegate iPhotoViewerDelegate = this.delegateRef.get();
                    if (iPhotoViewerDelegate != null) {
                        iPhotoViewerDelegate.onPhotoViewerDismissed(photoViewerResult);
                    }
                }
            }
            return Unit.INSTANCE;
        } finally {
            if (z) {
                WorkfileKoinFallbackModuleStore.INSTANCE.unloadAndClear();
            }
        }
    }
}
