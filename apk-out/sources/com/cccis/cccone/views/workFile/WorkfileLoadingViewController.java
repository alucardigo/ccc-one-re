package com.cccis.cccone.views.workFile;

import android.text.TextUtils;
import android.view.View;
import com.cccis.cccone.app.async.WaitUntilAction;
import com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.services.workfile.WorkfileMetaData;
import com.cccis.cccone.views.workFile.viewModels.WorkfileDisplayInfo;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u0000 =2\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001=BA\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010,\u001a\u00020-H\u0014J\b\u0010.\u001a\u00020-H\u0014J\b\u0010/\u001a\u00020-H\u0002J\u000e\u00100\u001a\u00020-H\u0082@¢\u0006\u0002\u00101J\u0016\u00102\u001a\u00020-2\u0006\u00103\u001a\u00020#H\u0082@¢\u0006\u0002\u00104J\u001e\u00105\u001a\u00020-2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\fH\u0082@¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u0004\u0018\u00010-H\u0082@¢\u0006\u0002\u00101J\b\u0010;\u001a\u00020-H\u0002J\b\u0010<\u001a\u00020-H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006>"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileLoadingViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/workFile/WorkfileLoadingView;", "activity", Promotion.ACTION_VIEW, "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileDisplayInfo;", "hidePII", "", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/WorkfileLoadingView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileDisplayInfo;Z)V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "getWorkfileService", "()Lcom/cccis/cccone/services/workfile/IWorkfileService;", "setWorkfileService", "(Lcom/cccis/cccone/services/workfile/IWorkfileService;)V", "workfileLauncher", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "getWorkfileLauncher", "()Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "setWorkfileLauncher", "(Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;)V", "workfileLaunchedCallback", "Lcom/cccis/framework/core/common/objectmodel/Action1;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfileLaunchedCallback", "()Lcom/cccis/framework/core/common/objectmodel/Action1;", "setWorkfileLaunchedCallback", "(Lcom/cccis/framework/core/common/objectmodel/Action1;)V", "isShouldDisposeUponHide", "()Z", "setShouldDisposeUponHide", "(Z)V", "run", "", "onDeactivated", "bindData", "downloadWorkfileAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWorkfileDownloadSuccess", "workFile", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWorkfileDownloadError", "throwable", "", "shouldDismiss", "(Ljava/lang/Throwable;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hideAsync", "fixInputMode", "resetInputMode", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLoadingViewController extends ActivityViewController<BaseActivity, WorkfileLoadingView> {
    private static final int MINIMUM_WAIT_TIME_MS = 2000;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;
    private final boolean hidePII;
    private boolean isShouldDisposeUponHide;
    private final WorkfileDisplayInfo viewModel;
    private Action1<WorkFile> workfileLaunchedCallback;

    @Inject
    public IWorkfileLauncher workfileLauncher;

    @Inject
    public IWorkfileService workfileService;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$downloadWorkfileAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController", f = "WorkfileLoadingViewController.kt", i = {0}, l = {122}, m = "downloadWorkfileAsync", n = {"waitOnSuccessAction"}, nl = {121}, s = {"L$0"}, v = 2)
    static final class C11381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11381(Continuation<? super C11381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileLoadingViewController.this.downloadWorkfileAsync(this);
        }
    }

    public /* synthetic */ WorkfileLoadingViewController(BaseActivity baseActivity, WorkfileLoadingView workfileLoadingView, INavigationController iNavigationController, ActivityViewController activityViewController, WorkfileDisplayInfo workfileDisplayInfo, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, workfileLoadingView, iNavigationController, activityViewController, workfileDisplayInfo, z);
    }

    private WorkfileLoadingViewController(BaseActivity baseActivity, WorkfileLoadingView workfileLoadingView, INavigationController iNavigationController, ActivityViewController<?, ?> activityViewController, WorkfileDisplayInfo workfileDisplayInfo, boolean z) {
        super(baseActivity, workfileLoadingView, iNavigationController, activityViewController);
        this.viewModel = workfileDisplayInfo;
        this.hidePII = z;
    }

    public final BitmapProviderFactory getBitmapProviderFactory() {
        BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
        if (bitmapProviderFactory != null) {
            return bitmapProviderFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapProviderFactory");
        return null;
    }

    public final void setBitmapProviderFactory(BitmapProviderFactory bitmapProviderFactory) {
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "<set-?>");
        this.bitmapProviderFactory = bitmapProviderFactory;
    }

    public final IWorkfileService getWorkfileService() {
        IWorkfileService iWorkfileService = this.workfileService;
        if (iWorkfileService != null) {
            return iWorkfileService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileService");
        return null;
    }

    public final void setWorkfileService(IWorkfileService iWorkfileService) {
        Intrinsics.checkNotNullParameter(iWorkfileService, "<set-?>");
        this.workfileService = iWorkfileService;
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

    public final Action1<WorkFile> getWorkfileLaunchedCallback() {
        return this.workfileLaunchedCallback;
    }

    public final void setWorkfileLaunchedCallback(Action1<WorkFile> action1) {
        this.workfileLaunchedCallback = action1;
    }

    /* JADX INFO: renamed from: isShouldDisposeUponHide, reason: from getter */
    public final boolean getIsShouldDisposeUponHide() {
        return this.isShouldDisposeUponHide;
    }

    public final void setShouldDisposeUponHide(boolean z) {
        this.isShouldDisposeUponHide = z;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        bindData();
        fixInputMode();
        CoroutineScope defaultThreadScope = CoroutineApplicationScope.INSTANCE.getDefaultThreadScope();
        Bus eventBus = this.eventBus;
        Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
        CoroutineScope_ReauthKt.launchWithRetryOnReauth(defaultThreadScope, eventBus, new C11421(null), new C11432(null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$run$1", f = "WorkfileLoadingViewController.kt", i = {1}, l = {64, 66}, m = "invokeSuspend", n = {"ex"}, nl = {65, 67}, s = {"L$0"}, v = 2)
    static final class C11421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C11421(Continuation<? super C11421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLoadingViewController.this.new C11421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        
            if (r6.this$0.downloadWorkfileAsync(r6) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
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
                goto L53
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L22
                goto L35
            L22:
                r7 = move-exception
                goto L38
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r7 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this     // Catch: java.lang.Exception -> L22
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L22
                r6.label = r3     // Catch: java.lang.Exception -> L22
                java.lang.Object r6 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.access$downloadWorkfileAsync(r7, r1)     // Catch: java.lang.Exception -> L22
                if (r6 != r0) goto L35
                goto L51
            L35:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L38:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r1 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                r4 = r7
                java.lang.Throwable r4 = (java.lang.Throwable) r4
                com.cccis.framework.core.common.tools.ExceptionUtilExtensions r5 = com.cccis.framework.core.common.tools.ExceptionUtilExtensions.INSTANCE
                boolean r5 = r5.isUnauthorizedError(r4)
                r3 = r3 ^ r5
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r6.L$0 = r7
                r6.label = r2
                java.lang.Object r6 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.access$onWorkfileDownloadError(r1, r4, r3, r5)
                if (r6 != r0) goto L52
            L51:
                return r0
            L52:
                r6 = r7
            L53:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.WorkfileLoadingViewController.C11421.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$run$2", f = "WorkfileLoadingViewController.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, nl = {71}, s = {}, v = 2)
    static final class C11432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11432(Continuation<? super C11432> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLoadingViewController.this.new C11432(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WorkfileLoadingViewController.this.downloadWorkfileAsync(this) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        resetInputMode();
        super.onDeactivated();
    }

    private final void bindData() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((WorkfileLoadingView) tview).getVehicleOwnerNameTextView().setText(this.viewModel.getOwnerDisplayName());
        TView tview2 = this.view;
        Intrinsics.checkNotNull(tview2);
        ((WorkfileLoadingView) tview2).getVehicleDetailsTextView().setText(this.viewModel.getVehicleDescription());
        TView tview3 = this.view;
        Intrinsics.checkNotNull(tview3);
        ((WorkfileLoadingView) tview3).getJobNumberTextView().setText(this.viewModel.getJobNumber());
        String primaryPhotoGuid = this.viewModel.getPrimaryPhotoGuid();
        if (TextUtils.isEmpty(primaryPhotoGuid)) {
            return;
        }
        TView tview4 = this.view;
        Intrinsics.checkNotNull(tview4);
        CloudImageView workfilePrimaryImage = ((WorkfileLoadingView) tview4).getWorkfilePrimaryImage();
        BitmapProviderFactory bitmapProviderFactory = getBitmapProviderFactory();
        Intrinsics.checkNotNull(primaryPhotoGuid);
        workfilePrimaryImage.setImageProvider(bitmapProviderFactory.create(primaryPhotoGuid, true));
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(primaryPhotoGuid, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$bindData$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$bindData$1", f = "WorkfileLoadingViewController.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, nl = {95}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $primaryPhotoGuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$primaryPhotoGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLoadingViewController.this.new AnonymousClass1(this.$primaryPhotoGuid, continuation);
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
                    View view = WorkfileLoadingViewController.this.view;
                    Intrinsics.checkNotNull(view);
                    this.label = 1;
                    if (((WorkfileLoadingView) view).getWorkfilePrimaryImage().beginDownloadAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Tracer.traceInfo("successfully downloaded primary photo for guid " + this.$primaryPhotoGuid, new Object[0]);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to download primary photo thumbnail for workfile loading view.  Guid='%s'", this.$primaryPhotoGuid);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$downloadWorkfileAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$downloadWorkfileAsync$2", f = "WorkfileLoadingViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLoadingViewController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WorkfileLoadingViewController.this.keyboardManager.hideKeyboard();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadWorkfileAsync(Continuation<? super Unit> continuation) throws CCCException {
        C11381 c11381;
        WaitUntilAction waitUntilAction;
        if (continuation instanceof C11381) {
            c11381 = (C11381) continuation;
            if ((c11381.label & Integer.MIN_VALUE) != 0) {
                c11381.label -= Integer.MIN_VALUE;
            } else {
                c11381 = new C11381(continuation);
            }
        } else {
            c11381 = new C11381(continuation);
        }
        Object obj = c11381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass2(null), 3, null);
            WaitUntilAction waitUntilAction2 = new WaitUntilAction(new Action1() { // from class: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.objectmodel.Action1
                public final void invoke(Object obj2) {
                    WorkfileLoadingViewController.downloadWorkfileAsync$lambda$0(this.f$0, (WorkFile) obj2);
                }
            }, 2000L);
            IWorkfileService workfileService = getWorkfileService();
            long workfileId = this.viewModel.getWorkfileId();
            Function1<WorkFile, WorkfileMetaData> function1 = new Function1() { // from class: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$$ExternalSyntheticLambda1
                @Override // com.cccis.framework.core.common.objectmodel.Function1
                public final Object invoke(Object obj2) {
                    return WorkfileLoadingViewController.downloadWorkfileAsync$lambda$1(this.f$0, (WorkFile) obj2);
                }
            };
            c11381.L$0 = waitUntilAction2;
            c11381.label = 1;
            Object objDownloadWorkfileAsync = workfileService.downloadWorkfileAsync(workfileId, function1, c11381);
            if (objDownloadWorkfileAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objDownloadWorkfileAsync;
            waitUntilAction = waitUntilAction2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            waitUntilAction = (WaitUntilAction) c11381.L$0;
            ResultKt.throwOnFailure(obj);
        }
        WorkFile workFile = (WorkFile) obj;
        if (workFile != null) {
            waitUntilAction.invoke(workFile);
            return Unit.INSTANCE;
        }
        throw new CCCException("Workile could not be downloaded", null, 2, null);
    }

    static final void downloadWorkfileAsync$lambda$0(WorkfileLoadingViewController workfileLoadingViewController, WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "workFile");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new WorkfileLoadingViewController$downloadWorkfileAsync$waitOnSuccessAction$1$1(workfileLoadingViewController, workFile, null), 3, null);
    }

    static final WorkfileMetaData downloadWorkfileAsync$lambda$1(WorkfileLoadingViewController workfileLoadingViewController, WorkFile workFile) {
        Intrinsics.checkNotNull(workFile);
        WorkfileMetaData workfileMetaData = new WorkfileMetaData(workFile, workfileLoadingViewController.hidePII);
        workfileMetaData.setServiceWriterDisplayName(workfileLoadingViewController.viewModel.getServiceWriterDisplayName());
        return workfileMetaData;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$onWorkfileDownloadSuccess$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$onWorkfileDownloadSuccess$2", f = "WorkfileLoadingViewController.kt", i = {}, l = {135, 142}, m = "invokeSuspend", n = {}, nl = {137, 143}, s = {}, v = 2)
    static final class C11412 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFile $workFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11412(WorkFile workFile, Continuation<? super C11412> continuation) {
            super(2, continuation);
            this.$workFile = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLoadingViewController.this.new C11412(this.$workFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11412) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
        
            if (r4.this$0.getWorkfileLauncher().launchWorkfileAsync(r4.$workFile, r4) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                goto L53
            L12:
                r5 = move-exception
                goto L92
            L15:
                r5 = move-exception
                goto L77
            L17:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1f:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L34
            L23:
                kotlin.ResultKt.throwOnFailure(r5)
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                r1 = r4
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r4.label = r3
                java.lang.Object r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.access$hideAsync(r5, r1)
                if (r5 != r0) goto L34
                goto L52
            L34:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                boolean r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.m11305access$isDisposed$p$s981470640(r5)
                if (r5 == 0) goto L3f
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L3f:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                com.cccis.cccone.views.workFile.IWorkfileLauncher r5 = r5.getWorkfileLauncher()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                com.cccis.cccone.domainobjects.WorkFile r1 = r4.$workFile     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                r3 = r4
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                r4.label = r2     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                java.lang.Object r5 = r5.launchWorkfileAsync(r1, r3)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                if (r5 != r0) goto L53
            L52:
                return r0
            L53:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                com.cccis.framework.core.common.objectmodel.Action1 r5 = r5.getWorkfileLaunchedCallback()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                if (r5 == 0) goto L69
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                com.cccis.framework.core.common.objectmodel.Action1 r5 = r5.getWorkfileLaunchedCallback()     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                com.cccis.cccone.domainobjects.WorkFile r0 = r4.$workFile     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
                r5.invoke(r0)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L15
            L69:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                boolean r5 = r5.getIsShouldDisposeUponHide()
                if (r5 == 0) goto L8f
            L71:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r4 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                r4.dispose()
                goto L8f
            L77:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r0 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this     // Catch: java.lang.Throwable -> L12
                com.cccis.framework.ui.android.ApplicationDialog r0 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.m11302access$getAppDialog$p$s981470640(r0)     // Catch: java.lang.Throwable -> L12
                java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch: java.lang.Throwable -> L12
                java.lang.String r1 = ""
                java.lang.String r2 = "Unable to Open Workfile"
                r0.displayError(r5, r1, r2)     // Catch: java.lang.Throwable -> L12
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r5 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                boolean r5 = r5.getIsShouldDisposeUponHide()
                if (r5 == 0) goto L8f
                goto L71
            L8f:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L92:
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r0 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                boolean r0 = r0.getIsShouldDisposeUponHide()
                if (r0 == 0) goto L9f
                com.cccis.cccone.views.workFile.WorkfileLoadingViewController r4 = com.cccis.cccone.views.workFile.WorkfileLoadingViewController.this
                r4.dispose()
            L9f:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.WorkfileLoadingViewController.C11412.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onWorkfileDownloadSuccess(WorkFile workFile, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C11412(workFile, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$onWorkfileDownloadError$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$onWorkfileDownloadError$2", f = "WorkfileLoadingViewController.kt", i = {0}, l = {156}, m = "invokeSuspend", n = {AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE}, nl = {158}, s = {"L$0"}, v = 2)
    static final class C11402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldDismiss;
        final /* synthetic */ Throwable $throwable;
        Object L$0;
        int label;
        final /* synthetic */ WorkfileLoadingViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11402(Throwable th, boolean z, WorkfileLoadingViewController workfileLoadingViewController, Continuation<? super C11402> continuation) {
            super(2, continuation);
            this.$throwable = th;
            this.$shouldDismiss = z;
            this.this$0 = workfileLoadingViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11402(this.$throwable, this.$shouldDismiss, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11402) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String message;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$throwable.getMessage() != null) {
                    message = this.$throwable.getMessage();
                    Intrinsics.checkNotNull(message);
                } else {
                    message = "";
                }
                boolean z = this.$shouldDismiss;
                WorkfileLoadingViewController workfileLoadingViewController = this.this$0;
                if (z) {
                    this.L$0 = message;
                    this.label = 1;
                    if (workfileLoadingViewController.hideAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = message;
                } else {
                    workfileLoadingViewController.appDialog.displayError(this.$throwable, message, WorkfileErrorKt.WORKFILE_LAUNCH_ERROR_TITLE);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isDisposed) {
                return Unit.INSTANCE;
            }
            boolean zContains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) WorkfileErrorKt.WORKFILE_CENTRAL_REVIEW_ACTION_REQUIRED_MESSAGE, false, 2, (Object) null);
            WorkfileLoadingViewController workfileLoadingViewController2 = this.this$0;
            if (zContains$default) {
                workfileLoadingViewController2.appDialog.displayAlertBar(str, WorkfileErrorKt.WORKFILE_LAUNCH_ERROR_TITLE);
            } else {
                workfileLoadingViewController2.appDialog.displayError(this.$throwable, str, WorkfileErrorKt.WORKFILE_LAUNCH_ERROR_TITLE);
            }
            if (this.this$0.getIsShouldDisposeUponHide()) {
                this.this$0.dispose();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onWorkfileDownloadError(Throwable th, boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C11402(th, z, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$hideAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLoadingViewController$hideAsync$2", f = "WorkfileLoadingViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11392(Continuation<? super C11392> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLoadingViewController.this.new C11392(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            INavigationController navigator = WorkfileLoadingViewController.this.getNavigator();
            if (navigator == null) {
                return null;
            }
            navigator.dismissViewController(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object hideAsync(Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C11392(null), continuation);
    }

    private final void fixInputMode() {
        if (((BaseActivity) this.activity).getWindow().getAttributes().softInputMode != 32) {
            ((BaseActivity) this.activity).getWindow().setSoftInputMode(32);
        }
    }

    private final void resetInputMode() {
        if (((BaseActivity) this.activity).getWindow().getAttributes().softInputMode != ((BaseActivity) this.activity).getDefaultInputMode()) {
            ((BaseActivity) this.activity).getWindow().setSoftInputMode(((BaseActivity) this.activity).getDefaultInputMode());
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLoadingViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkfileLoadingViewController.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileLoadingViewController$Factory;", "", "<init>", "()V", "MINIMUM_WAIT_TIME_MS", "", "create", "Lcom/cccis/cccone/views/workFile/WorkfileLoadingViewController;", "workfileDisplayInfo", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileDisplayInfo;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "hidePII", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkfileLoadingViewController create(WorkfileDisplayInfo workfileDisplayInfo, BaseActivity activity, INavigationController navigationController, ActivityViewController<?, ?> parent, boolean hidePII) {
            Intrinsics.checkNotNullParameter(workfileDisplayInfo, "workfileDisplayInfo");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(navigationController, "navigationController");
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new WorkfileLoadingViewController(activity, new WorkfileLoadingView(activity), navigationController, parent, workfileDisplayInfo, hidePII, null);
        }
    }
}
