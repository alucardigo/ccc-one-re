package com.cccis.cccone.views.kpi;

import android.widget.ProgressBar;
import com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.framework.core.android.anim.CustomLayoutTransition;
import com.cccis.framework.core.android.anim.LayoutTransitionType;
import com.cccis.framework.core.android.net.CCCNetworkException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.Overlay;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: KPIDashboardViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 -2\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u00042\u00020\u0005:\u0001-B)\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0010\u0010\b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\nJ\b\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020,H\u0016R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006."}, d2 = {"Lcom/cccis/cccone/views/kpi/KPIDashboardViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/kpi/KPIDashboardView;", "Lcom/cccis/framework/core/android/anim/CustomLayoutTransition;", "Lkotlinx/coroutines/CoroutineScope;", "activity", Promotion.ACTION_VIEW, "parent", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/kpi/KPIDashboardView;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "viewModel", "Lcom/cccis/cccone/views/kpi/KPIDashboardViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/kpi/KPIDashboardViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/kpi/KPIDashboardViewModel;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "getAuthenticationService", "()Lcom/cccis/cccone/services/authentication/AuthenticationService;", "setAuthenticationService", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "job", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "run", "", "renderUI", "getLayoutTransitionType", "Lcom/cccis/framework/core/android/anim/LayoutTransitionType;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KPIDashboardViewController extends ActivityViewController<BaseActivity, KPIDashboardView> implements CustomLayoutTransition, CoroutineScope {
    private static final String ERROR_MESSAGE = "Unable to load the KPI Dashboard.";

    @Inject
    public AuthenticationService authenticationService;

    @Inject
    public Bus eventBus;
    private final CoroutineContext job;

    @Inject
    public NetworkConnectivityService networkConnectivityService;

    @Inject
    public KPIDashboardViewModel viewModel;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPIDashboardViewController(BaseActivity activity, KPIDashboardView view, ActivityViewController<?, ?> activityViewController) {
        super(activity, view, activityViewController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }

    public final KPIDashboardViewModel getViewModel() {
        KPIDashboardViewModel kPIDashboardViewModel = this.viewModel;
        if (kPIDashboardViewModel != null) {
            return kPIDashboardViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(KPIDashboardViewModel kPIDashboardViewModel) {
        Intrinsics.checkNotNullParameter(kPIDashboardViewModel, "<set-?>");
        this.viewModel = kPIDashboardViewModel;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.networkConnectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkConnectivityService");
        return null;
    }

    public final void setNetworkConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkConnectivityService = networkConnectivityService;
    }

    public final AuthenticationService getAuthenticationService() {
        AuthenticationService authenticationService = this.authenticationService;
        if (authenticationService != null) {
            return authenticationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationService");
        return null;
    }

    public final void setAuthenticationService(AuthenticationService authenticationService) {
        Intrinsics.checkNotNullParameter(authenticationService, "<set-?>");
        this.authenticationService = authenticationService;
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

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public CoroutineContext getJob() {
        return this.job;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setScreenName(ScreenNames.SCREEN_NAME_KPI_DASHBOARD);
        setTitle(getViewModel().getTitle());
        if (!getNetworkConnectivityService().isDeviceOnline()) {
            this.appDialog.displayError(CCCNetworkException.INSTANCE.createDeviceOfflineException(), Strings.GENERAL_NETWORK_ERROR_MESSAGE);
        } else {
            CoroutineScope_ReauthKt.launchWithRetryOnReauth(this, getEventBus(), new AnonymousClass1(new Ref.ObjectRef(), this, null), new AnonymousClass2(null));
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.kpi.KPIDashboardViewController$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: KPIDashboardViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.kpi.KPIDashboardViewController$run$1", f = "KPIDashboardViewController.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, nl = {57}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Overlay> $overlay;
        int label;
        final /* synthetic */ KPIDashboardViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.ObjectRef<Overlay> objectRef, KPIDashboardViewController kPIDashboardViewController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$overlay = objectRef;
            this.this$0 = kPIDashboardViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$overlay, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v8, types: [T, com.cccis.framework.ui.android.Overlay] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$overlay.element = this.this$0.appDialog.displayBusyIndicator("Loading KPI Dashboard...");
                        this.label = 1;
                        if (this.this$0.getViewModel().tryConnectToRFCloudAsync(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Overlay overlay = this.$overlay.element;
                    if (overlay != null) {
                        overlay.hide();
                    }
                    this.this$0.renderUI();
                    this.$overlay.element = null;
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    boolean zIsUnauthorizedError = ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(e);
                    Ref.ObjectRef<Overlay> objectRef = this.$overlay;
                    if (zIsUnauthorizedError) {
                        Overlay overlay2 = objectRef.element;
                        if (overlay2 != null) {
                            overlay2.hide();
                        }
                        this.this$0.appDialog.displayError(e, "User is not authorized to access the KPI Dashboard");
                    } else {
                        Overlay overlay3 = objectRef.element;
                        if (overlay3 != null) {
                            overlay3.hide();
                        }
                    }
                    throw e;
                }
            } catch (Throwable th) {
                this.$overlay.element = null;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.kpi.KPIDashboardViewController$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: KPIDashboardViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.kpi.KPIDashboardViewController$run$2", f = "KPIDashboardViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KPIDashboardViewController.this.new AnonymousClass2(continuation);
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
                KPIDashboardViewController.this.renderUI();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderUI() {
        KPIDashboardView kPIDashboardView = (KPIDashboardView) this.view;
        if (kPIDashboardView != null) {
            kPIDashboardView.getWebView().setWebViewClient(new KPIWebViewClient(new Function0() { // from class: com.cccis.cccone.views.kpi.KPIDashboardViewController$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return KPIDashboardViewController.renderUI$lambda$0$0(this.f$0);
                }
            }, new Function1() { // from class: com.cccis.cccone.views.kpi.KPIDashboardViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return KPIDashboardViewController.renderUI$lambda$0$1(this.f$0, (Exception) obj);
                }
            }));
            kPIDashboardView.getWebView().getSettings().setDomStorageEnabled(true);
            kPIDashboardView.getProgressBar().setVisibility(0);
            kPIDashboardView.bindData(getViewModel());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderUI$lambda$0$0(KPIDashboardViewController kPIDashboardViewController) {
        ProgressBar progressBar;
        KPIDashboardView kPIDashboardView = (KPIDashboardView) kPIDashboardViewController.view;
        if (kPIDashboardView != null && (progressBar = kPIDashboardView.getProgressBar()) != null) {
            progressBar.setVisibility(4);
        }
        kPIDashboardViewController.keyboardManager.hideKeyboard();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderUI$lambda$0$1(KPIDashboardViewController kPIDashboardViewController, Exception error) {
        ProgressBar progressBar;
        Intrinsics.checkNotNullParameter(error, "error");
        KPIDashboardView kPIDashboardView = (KPIDashboardView) kPIDashboardViewController.view;
        if (kPIDashboardView != null && (progressBar = kPIDashboardView.getProgressBar()) != null) {
            progressBar.setVisibility(4);
        }
        kPIDashboardViewController.appDialog.displayError(error, ERROR_MESSAGE);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.core.android.anim.CustomLayoutTransition
    public LayoutTransitionType getLayoutTransitionType() {
        return LayoutTransitionType.SLIDE_OUT_BOTTOM;
    }
}
