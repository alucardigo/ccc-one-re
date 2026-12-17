package com.cccis.cccone.app.ui.views.alerts.loading;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.ContextUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.LoadingCloudView;
import com.cccis.framework.ui.android.Overlay;
import com.cccis.framework.ui.android.appDialog.DialogKt;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 &2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u000fH\u0015J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0014J\u0010\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017J\u001c\u0010\u001b\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001b\u001a\u00020\u0014J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\u000e\u0010\u001d\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!J\u001e\u0010\u001f\u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\u000f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u0006\u0010%\u001a\u00020\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingView;", "activity", Promotion.ACTION_VIEW, "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingView;)V", "minimumVisiblityDurationMs", "", "getMinimumVisiblityDurationMs", "()J", "setMinimumVisiblityDurationMs", "(J)V", "allowBackPress", "", "_overlay", "Lcom/cccis/framework/ui/android/Overlay;", "onPreExecute", "run", "", "setTitle", LinkHeader.Parameters.Title, "", "hideLoadingCloud", "setMessage", "message", "show", "createOverlay", "hideAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hide", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "animated", "isShowing", "()Z", "disallowBackPress", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoadingViewController extends ActivityViewController<Activity, LoadingView> {
    private Overlay _overlay;
    private boolean allowBackPress;
    private long minimumVisiblityDurationMs;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final void coverStatusBar(Overlay overlay) {
        INSTANCE.coverStatusBar(overlay);
    }

    public final void hide() {
        hide$default(this, false, null, 3, null);
    }

    public final void hide(boolean z) {
        hide$default(this, z, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingViewController(Activity activity, LoadingView view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.allowBackPress = true;
    }

    public final long getMinimumVisiblityDurationMs() {
        return this.minimumVisiblityDurationMs;
    }

    public final void setMinimumVisiblityDurationMs(long j) {
        this.minimumVisiblityDurationMs = j;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        buildObjectGraph();
        if (this.eventBus != null) {
            this.eventBus.register(this);
            this.isPreExecuted = true;
            return true;
        }
        throw new RuntimeException("Cannot register eventBus in Loading-VC: dependencies have not been injected.");
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        LoadingCloudView loadingCloudView = ((LoadingView) tview).getLoadingCloudView();
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        loadingCloudView.setLoadingCirclesColor(companion.getOrResolve(context, R.color.white));
        TView tview2 = this.view;
        Intrinsics.checkNotNull(tview2);
        ((LoadingView) tview2).getLoadingCloudView().getCloudImage().setColorFilter(-1);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    public void setTitle(String title) {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((LoadingView) tview).setTitle(title);
    }

    public final void hideLoadingCloud() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((LoadingView) tview).getLoadingCloudViewContainer().setVisibility(8);
    }

    public final void setMessage(String message) {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((LoadingView) tview).setMessage(message);
    }

    public static /* synthetic */ void show$default(LoadingViewController loadingViewController, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        loadingViewController.show(str, str2);
    }

    public final void show(String title, String message) {
        setTitle(title);
        setMessage(message);
        show();
    }

    public final void show() {
        if (!isShowing() && ContextUtil.isContextValid(this.context)) {
            if (this.isDisposed) {
                Tracer.traceInfo("cannot show loading-view, VC already disposed", new Object[0]);
                return;
            }
            execute();
            Overlay overlayCreateOverlay = this._overlay;
            if (overlayCreateOverlay == null) {
                overlayCreateOverlay = createOverlay();
                this._overlay = overlayCreateOverlay;
            }
            if (overlayCreateOverlay.isShowing()) {
                return;
            }
            try {
                overlayCreateOverlay.show();
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to show Overlay", new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final Overlay createOverlay() {
        Overlay overlay = new Overlay(this.activity, this.allowBackPress);
        overlay.setContentView((View) getViewContent());
        INSTANCE.coverStatusBar(overlay);
        overlay.setMinimumVisiblityDurationMs(this.minimumVisiblityDurationMs);
        DialogKt.dismissOnDestroy(overlay);
        return overlay;
    }

    public final Object hideAsync(Continuation<? super Unit> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        hide(new Action() { // from class: com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController$hideAsync$2$1
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                Continuation<Unit> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m12054constructorimpl(Unit.INSTANCE));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    public final void hide(Action completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        hide(true, completion);
    }

    public static /* synthetic */ void hide$default(LoadingViewController loadingViewController, boolean z, Action action, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            action = null;
        }
        loadingViewController.hide(z, action);
    }

    public final void hide(boolean animated, Action completion) {
        Overlay overlay = this._overlay;
        if (overlay != null && overlay.isShowing()) {
            overlay.dismiss(animated, completion);
        } else if (completion != null) {
            completion.invoke();
        }
    }

    public final boolean isShowing() {
        Overlay overlay = this._overlay;
        if (overlay != null) {
            return overlay.isShowing();
        }
        return false;
    }

    public final void disallowBackPress() {
        this.allowBackPress = false;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoadingViewController.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController$Factory;", "", "<init>", "()V", "coverStatusBar", "", "overlay", "Lcom/cccis/framework/ui/android/Overlay;", "create", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "activity", "Landroid/app/Activity;", LinkHeader.Parameters.Title, "", "message", "displayLoadingCloud", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void coverStatusBar(Overlay overlay) {
            Window window;
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            overlay.setFullScreen(true);
            if (Build.VERSION.SDK_INT < 35 || (window = overlay.getWindow()) == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 3;
            window.setAttributes(attributes);
        }

        public final LoadingViewController create(Activity activity, String title) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            LoadingViewController loadingViewController = new LoadingViewController(activity, new LoadingView(activity));
            loadingViewController.setTitle(title);
            return loadingViewController;
        }

        public static /* synthetic */ LoadingViewController create$default(Companion companion, Activity activity, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.create(activity, str, str2, z);
        }

        public final LoadingViewController create(Activity activity, String title, String message, boolean displayLoadingCloud) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            LoadingViewController loadingViewController = new LoadingViewController(activity, new LoadingView(activity));
            loadingViewController.setTitle(title);
            loadingViewController.setMessage(message);
            if (!displayLoadingCloud) {
                loadingViewController.hideLoadingCloud();
            }
            return loadingViewController;
        }
    }
}
