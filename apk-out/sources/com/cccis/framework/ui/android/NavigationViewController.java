package com.cccis.framework.ui.android;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.ComposerKt;
import com.cccis.framework.core.android.anim.CustomLayoutTransition;
import com.cccis.framework.core.android.anim.LayoutTransitionType;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.tools.AnimatorUtil;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.R;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: NavigationViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00052\u00020\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\fB/\b\u0017\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u000fJ\b\u0010/\u001a\u00020\u0011H\u0004J\b\u00100\u001a\u00020\u0006H\u0016J\b\u00101\u001a\u000202H\u0014J\u0014\u00103\u001a\u0002022\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\u001c\u00103\u001a\u0002022\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u00105\u001a\u00020\u0011H\u0016J$\u00106\u001a\u0002022\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0011H\u0002J\u0010\u00107\u001a\u0002022\u0006\u00105\u001a\u00020\u0011H\u0016J\u001a\u00107\u001a\u0002022\u0006\u00105\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0014\u0010:\u001a\u00020\u00112\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\u001c\u0010:\u001a\u00020\u00112\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u00105\u001a\u00020\u0011H\u0016J\u001e\u0010:\u001a\u00020\u00112\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J&\u0010:\u001a\u00020\u00112\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u00105\u001a\u00020\u0011H\u0016J\b\u0010=\u001a\u000202H\u0016J\u0010\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020\u0011H\u0016J\u0018\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0011H\u0016J(\u0010?\u001a\u0002022\u0006\u0010>\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u000109H\u0082@¢\u0006\u0002\u0010@J\u001e\u0010A\u001a\u0002022\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u00108\u001a\u0004\u0018\u000109H\u0002J\b\u0010B\u001a\u00020\u0011H\u0004J\b\u0010C\u001a\u00020\u0011H\u0016J\f\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\u0010\u0010E\u001a\u0002022\u0006\u0010F\u001a\u00020\u001cH\u0016J\u0010\u0010G\u001a\u0002022\u0006\u0010F\u001a\u00020\u001cH\u0016J\b\u0010H\u001a\u000202H\u0016J\b\u0010I\u001a\u000202H\u0016J\u0010\u0010J\u001a\u00020\u00112\u0006\u0010K\u001a\u00020LH\u0016J\u0010\u0010M\u001a\u00020\u00112\u0006\u0010K\u001a\u00020LH\u0016J\u0010\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020PH\u0016J\u0010\u0010Q\u001a\u0002022\u0006\u0010R\u001a\u00020<H\u0016J\u0012\u0010S\u001a\u0002022\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\"\u0010T\u001a\u0002022\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000e2\b\u0010W\u001a\u0004\u0018\u00010XH\u0016J+\u0010Y\u001a\u0002022\u0006\u0010U\u001a\u00020\u000e2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010]\u001a\u00020^H\u0016¢\u0006\u0002\u0010_J\b\u0010`\u001a\u000202H\u0014J\b\u0010a\u001a\u000202H\u0004J\u0014\u0010b\u001a\u0002022\n\u00104\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002J\b\u0010c\u001a\u000202H\u0004J\u0010\u0010d\u001a\u0002022\u0006\u0010e\u001a\u00020\u0011H\u0005J(\u0010f\u001a\u00020\u00112\n\u0010g\u001a\u0006\u0012\u0002\b\u00030\u00132\f\u0010h\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0082@¢\u0006\u0002\u0010iR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b0\u001aX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130 X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006j"}, d2 = {"Lcom/cccis/framework/ui/android/NavigationViewController;", "TActivity", "Landroid/app/Activity;", "TView", "Landroid/view/View;", "Lcom/cccis/framework/ui/android/ActivityViewController;", "Lcom/cccis/framework/ui/android/INavigationController;", "activity", Promotion.ACTION_VIEW, "<init>", "(Landroid/app/Activity;Landroid/view/View;)V", "parent", "(Landroid/app/Activity;Landroid/view/View;Lcom/cccis/framework/ui/android/ActivityViewController;)V", "layoutResourceID", "", "(Landroid/app/Activity;ILcom/cccis/framework/ui/android/ActivityViewController;)V", "isModal", "", "rootViewController", "Lcom/cccis/framework/ui/android/ViewController;", "topViewController", "getTopViewController", "()Lcom/cccis/framework/ui/android/ViewController;", "setTopViewController", "(Lcom/cccis/framework/ui/android/ViewController;)V", "navigationListeners", "", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;", "getNavigationListeners", "()Ljava/util/List;", "navigationStack", "Ljava/util/Stack;", "getNavigationStack", "()Ljava/util/Stack;", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "setContentFrame", "(Landroid/widget/FrameLayout;)V", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "setToolbar", "(Landroidx/appcompat/widget/Toolbar;)V", "shouldDisposePoppedViewController", "getNavigator", "run", "", "showViewController", "viewController", "animated", "showViewControllerInternal", "dismissViewController", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "pushViewController", "savedInstanceState", "Landroid/os/Bundle;", "popViewController", "force", "popViewControllerInternalAsync", "(ZZLcom/cccis/framework/core/common/objectmodel/Action;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disposeViewControllerAfterAnimation", "shouldFinishActivityAfterPopToRoot", "canGoBack", "requireTopViewController", "addListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "removeListener", "onResumed", "onPaused", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "onPrepareOptionsMenu", "onOptionsMenuItemSelected", "menuItem", "Landroid/view/MenuItem;", "onSaveInstanceState", "outBundle", "onRestoreInstanceState", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onDispose", "resetTopViewController", "configureCurrentViewController", "configureToolbar", "configureLayoutTransition", "isHierarchical", "fireOnNavigatingAsync", "fromViewController", "toViewController", "(Lcom/cccis/framework/ui/android/ViewController;Lcom/cccis/framework/ui/android/ViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NavigationViewController<TActivity extends Activity, TView extends View> extends ActivityViewController<TActivity, TView> implements INavigationController {
    protected FrameLayout contentFrame;
    private boolean isModal;
    private final List<SoftReference<IViewControllerNavigatationListener>> navigationListeners;
    private final Stack<ViewController<?>> navigationStack;
    private ViewController<?> rootViewController;
    private Toolbar toolbar;
    private ViewController<?> topViewController;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationViewController(TActivity activity, int i) {
        this(activity, i, null, 4, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    protected final boolean shouldDisposePoppedViewController() {
        return false;
    }

    protected final boolean shouldFinishActivityAfterPopToRoot() {
        return true;
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public ViewController<?> getTopViewController() {
        return this.topViewController;
    }

    public void setTopViewController(ViewController<?> viewController) {
        this.topViewController = viewController;
    }

    protected final List<SoftReference<IViewControllerNavigatationListener>> getNavigationListeners() {
        return this.navigationListeners;
    }

    protected final Stack<ViewController<?>> getNavigationStack() {
        return this.navigationStack;
    }

    protected final FrameLayout getContentFrame() {
        FrameLayout frameLayout = this.contentFrame;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentFrame");
        return null;
    }

    protected final void setContentFrame(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.contentFrame = frameLayout;
    }

    protected final Toolbar getToolbar() {
        return this.toolbar;
    }

    protected final void setToolbar(Toolbar toolbar) {
        this.toolbar = toolbar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationViewController(TActivity activity, TView view) {
        super(activity, view, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.navigationListeners = new ArrayList();
        this.navigationStack = new Stack<>();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationViewController(TActivity activity, TView view, ActivityViewController<?, ?> activityViewController) {
        super(activity, view, null, null, activityViewController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.navigationListeners = new ArrayList();
        this.navigationStack = new Stack<>();
    }

    public /* synthetic */ NavigationViewController(Activity activity, int i, ActivityViewController activityViewController, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, i, (ActivityViewController<?, ?>) ((i2 & 4) != 0 ? null : activityViewController));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationViewController(TActivity activity, int i, ActivityViewController<?, ?> activityViewController) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TActivity tactivity = activity;
        View viewInflate = LayoutInflater.from(tactivity).inflate(i, new FrameLayout(tactivity));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type TView of com.cccis.framework.ui.android.NavigationViewController");
        this(activity, viewInflate, activityViewController);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    public INavigationController getNavigator() {
        return this;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        View viewFindViewById = getActivity().findViewById(R.id.toolbar);
        this.toolbar = viewFindViewById instanceof Toolbar ? (Toolbar) viewFindViewById : null;
        View viewFindViewById2 = getActivity().findViewById(R.id.content_frame);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        setContentFrame((FrameLayout) viewFindViewById2);
        configureToolbar();
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void showViewController(ViewController<?> viewController) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        showViewController(viewController, false);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void showViewController(ViewController<?> viewController, boolean animated) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        if (viewController.execute(this.savedInstanceState)) {
            showViewControllerInternal(viewController, true, animated);
        }
    }

    private final void showViewControllerInternal(ViewController<?> viewController, boolean isModal, boolean animated) {
        this.isModal = isModal;
        if (animated) {
            configureLayoutTransition(!isModal);
        } else {
            getContentFrame().setLayoutTransition(null);
        }
        View view = viewController.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        if (ViewUtil.containsView(getContentFrame(), view)) {
            getContentFrame().removeView(view);
        }
        if (getTopViewController() != null) {
            ViewController<?> topViewController = getTopViewController();
            Intrinsics.checkNotNull(topViewController);
            topViewController.deactivate();
        }
        getContentFrame().addView(view, 0);
        this.navigationStack.push(viewController);
        view.bringToFront();
        setTopViewController(viewController);
        if (this.rootViewController == null) {
            this.rootViewController = viewController;
        }
        configureCurrentViewController(viewController);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void dismissViewController(boolean animated) {
        popViewController(false, animated);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.android.NavigationViewController$dismissViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigationViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.android.NavigationViewController$dismissViewController$1", f = "NavigationViewController.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, nl = {132}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ Action $completion;
        int label;
        final /* synthetic */ NavigationViewController<TActivity, TView> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NavigationViewController<TActivity, TView> navigationViewController, boolean z, Action action, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = navigationViewController;
            this.$animated = z;
            this.$completion = action;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$animated, this.$completion, continuation);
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
                if (this.this$0.popViewControllerInternalAsync(false, this.$animated, this.$completion, this) == coroutine_suspended) {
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

    @Override // com.cccis.framework.ui.android.INavigationController
    public void dismissViewController(boolean animated, Action completion) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(this, animated, completion, null), 3, null);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public boolean pushViewController(ViewController<?> viewController) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        return pushViewController(viewController, this.savedInstanceState, true);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public boolean pushViewController(ViewController<?> viewController, boolean animated) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        return pushViewController(viewController, this.savedInstanceState, animated);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public boolean pushViewController(ViewController<?> viewController, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        return pushViewController(viewController, savedInstanceState, true);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public boolean pushViewController(ViewController<?> viewController, Bundle savedInstanceState, boolean animated) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        if (!viewController.execute(savedInstanceState)) {
            return false;
        }
        showViewControllerInternal(viewController, false, animated);
        return true;
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void popViewController() {
        popViewController(false);
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void popViewController(boolean force) {
        popViewController(force, true);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.android.NavigationViewController$popViewController$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigationViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.android.NavigationViewController$popViewController$1", f = "NavigationViewController.kt", i = {}, l = {Token.TAGGED_TEMPLATE_LITERAL}, m = "invokeSuspend", n = {}, nl = {174}, s = {}, v = 2)
    static final class C12651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ boolean $force;
        int label;
        final /* synthetic */ NavigationViewController<TActivity, TView> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12651(NavigationViewController<TActivity, TView> navigationViewController, boolean z, boolean z2, Continuation<? super C12651> continuation) {
            super(2, continuation);
            this.this$0 = navigationViewController;
            this.$force = z;
            this.$animated = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12651(this.this$0, this.$force, this.$animated, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.this$0.popViewControllerInternalAsync(this.$force, this.$animated, null, this) == coroutine_suspended) {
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

    @Override // com.cccis.framework.ui.android.INavigationController
    public void popViewController(boolean force, boolean animated) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C12651(this, force, animated, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.android.NavigationViewController$popViewControllerInternalAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigationViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.android.NavigationViewController$popViewControllerInternalAsync$2", f = "NavigationViewController.kt", i = {0, 0, 0, 0}, l = {ComposerKt.compositionLocalMapKey}, m = "invokeSuspend", n = {"viewController", "toViewController", "viewControllerIndex", "toViewControllerIndex"}, nl = {ComposerKt.providerValuesKey}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
    static final class C12662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ Action $completion;
        final /* synthetic */ boolean $force;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ NavigationViewController<TActivity, TView> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12662(NavigationViewController<TActivity, TView> navigationViewController, boolean z, boolean z2, Action action, Continuation<? super C12662> continuation) {
            super(2, continuation);
            this.this$0 = navigationViewController;
            this.$animated = z;
            this.$force = z2;
            this.$completion = action;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12662(this.this$0, this.$animated, this.$force, this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LayoutTransition transitionForType;
            LayoutTransitionType layoutTransitionType;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.canGoBack()) {
                    ViewController viewController = (ViewController) this.this$0.getNavigationStack().peek();
                    int iIndexOf = this.this$0.getNavigationStack().indexOf(viewController);
                    if (this.$animated) {
                        if (!(viewController instanceof CustomLayoutTransition) || (layoutTransitionType = ((CustomLayoutTransition) viewController).getLayoutTransitionType()) == null) {
                            transitionForType = null;
                        } else {
                            TActivity activity = this.this$0.getActivity();
                            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                            transitionForType = AnimatorUtil.getTransitionForType(layoutTransitionType, activity);
                        }
                        NavigationViewController<TActivity, TView> navigationViewController = this.this$0;
                        if (transitionForType == null) {
                            navigationViewController.configureLayoutTransition(!((NavigationViewController) navigationViewController).isModal);
                        } else {
                            navigationViewController.getContentFrame().setLayoutTransition(transitionForType);
                        }
                    } else {
                        this.this$0.getContentFrame().setLayoutTransition(null);
                    }
                    ((NavigationViewController) this.this$0).isModal = false;
                    int i2 = iIndexOf - 1;
                    ViewController<?> viewControllerElementAt = i2 >= 0 ? this.this$0.getNavigationStack().elementAt(i2) : null;
                    NavigationViewController<TActivity, TView> navigationViewController2 = this.this$0;
                    Intrinsics.checkNotNull(viewController);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(viewController);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(viewControllerElementAt);
                    this.I$0 = iIndexOf;
                    this.I$1 = i2;
                    this.label = 1;
                    obj = navigationViewController2.fireOnNavigatingAsync(viewController, viewControllerElementAt, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Tracer.traceDebug("cannot removeViewController since there is no topViewController in the stack.", new Object[0]);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!this.$force && zBooleanValue) {
                return Unit.INSTANCE;
            }
            ViewController<?> viewControllerPop = this.this$0.getNavigationStack().pop();
            if (viewControllerPop != null) {
                viewControllerPop.deactivate();
                ViewController<?> viewController2 = ((NavigationViewController) this.this$0).rootViewController;
                NavigationViewController<TActivity, TView> navigationViewController3 = this.this$0;
                if (viewControllerPop == viewController2) {
                    if (navigationViewController3.shouldFinishActivityAfterPopToRoot()) {
                        this.this$0.getActivity().finishAfterTransition();
                    }
                } else {
                    navigationViewController3.getContentFrame().removeView(viewControllerPop.getView());
                    final NavigationViewController<TActivity, TView> navigationViewController4 = this.this$0;
                    final Action action = this.$completion;
                    navigationViewController4.disposeViewControllerAfterAnimation(viewControllerPop, new Action() { // from class: com.cccis.framework.ui.android.NavigationViewController$popViewControllerInternalAsync$2$$ExternalSyntheticLambda0
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            NavigationViewController.C12662.invokeSuspend$lambda$0(navigationViewController4, action);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(NavigationViewController navigationViewController, Action action) {
            navigationViewController.resetTopViewController();
            if (navigationViewController.getTopViewController() != null) {
                ViewController<?> topViewController = navigationViewController.getTopViewController();
                Intrinsics.checkNotNull(topViewController);
                navigationViewController.configureCurrentViewController(topViewController);
            }
            if (action != null) {
                action.invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object popViewControllerInternalAsync(boolean z, boolean z2, Action action, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C12662(this, z2, z, action, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disposeViewControllerAfterAnimation(final ViewController<?> viewController, final Action completion) {
        LayoutTransition layoutTransition = getContentFrame().getLayoutTransition();
        if (layoutTransition != null) {
            layoutTransition.addTransitionListener(new LayoutTransition.TransitionListener() { // from class: com.cccis.framework.ui.android.NavigationViewController$disposeViewControllerAfterAnimation$transitionListener$1
                @Override // android.animation.LayoutTransition.TransitionListener
                public void startTransition(LayoutTransition transition, ViewGroup container, View view, int transitionType) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // android.animation.LayoutTransition.TransitionListener
                public void endTransition(LayoutTransition transition, ViewGroup container, View view, int transitionType) {
                    Intrinsics.checkNotNullParameter(transition, "transition");
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Action action = completion;
                    if (action != null) {
                        action.invoke();
                    }
                    if (this.shouldDisposePoppedViewController()) {
                        Tracer.traceInfo("Disposing popped VC: " + viewController.simpleClassName, new Object[0]);
                        viewController.dispose();
                    }
                }
            });
            return;
        }
        if (completion != null) {
            completion.invoke();
        }
        if (shouldDisposePoppedViewController()) {
            Tracer.traceInfo("Disposing popped VC: " + viewController.simpleClassName, new Object[0]);
            viewController.dispose();
        }
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public boolean canGoBack() {
        return this.navigationStack.size() > 1;
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public ViewController<?> requireTopViewController() {
        ViewController<?> topViewController = getTopViewController();
        Intrinsics.checkNotNull(topViewController);
        return topViewController;
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void addListener(IViewControllerNavigatationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.navigationListeners.add(new SoftReference<>(listener));
    }

    @Override // com.cccis.framework.ui.android.INavigationController
    public void removeListener(final IViewControllerNavigatationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SoftReference softReference = (SoftReference) CollectionUtil.single(this.navigationListeners, new Predicate() { // from class: com.cccis.framework.ui.android.NavigationViewController$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return NavigationViewController.removeListener$lambda$0(listener, (SoftReference) obj);
            }
        });
        if (softReference != null) {
            this.navigationListeners.remove(softReference);
        }
    }

    static final boolean removeListener$lambda$0(IViewControllerNavigatationListener iViewControllerNavigatationListener, SoftReference item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.get() != null && item.get() == iViewControllerNavigatationListener;
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public void onResumed() {
        super.onResumed();
        ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
        if (activityViewController != null) {
            activityViewController.onResumed();
        }
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public void onPaused() {
        super.onPaused();
        ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
        if (activityViewController != null) {
            activityViewController.onPaused();
        }
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (this.navigationStack.size() >= 1) {
            ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
            if (activityViewController != null) {
                activityViewController.onCreateOptionsMenu(menu);
            }
            return true;
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (this.navigationStack.size() >= 1) {
            ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
            if (activityViewController != null) {
                activityViewController.onPrepareOptionsMenu(menu);
            }
            return true;
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public boolean onOptionsMenuItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        Stack<ViewController<?>> stack = this.navigationStack;
        if (itemId == 16908332) {
            if (stack.size() >= 1) {
                popViewController();
                return true;
            }
            return super.onOptionsMenuItemSelected(menuItem);
        }
        if (stack.size() >= 1) {
            ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
            if (activityViewController != null) {
                activityViewController.onOptionsMenuItemSelected(menuItem);
            }
            return true;
        }
        return super.onOptionsMenuItemSelected(menuItem);
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Tracer.traceWarning(getSimpleClassName() + "::onSaveInstanceState", new Object[0]);
        super.onSaveInstanceState(outBundle);
        if (this.navigationStack.size() > 0) {
            try {
                ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
                if (activityViewController != null) {
                    activityViewController.onSaveInstanceState(outBundle);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "onSaveInstanceState", new Object[0]);
            }
        }
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Tracer.traceWarning(getSimpleClassName() + "::onRestoreInstanceState", new Object[0]);
        super.onRestoreInstanceState(savedInstanceState);
        if (this.navigationStack.size() > 0) {
            try {
                ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
                if (activityViewController != null) {
                    activityViewController.onRestoreInstanceState(savedInstanceState);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "onRestoreInstanceState", new Object[0]);
            }
        }
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Exception {
        if (this.navigationStack.size() >= 1) {
            try {
                ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
                if (activityViewController != null) {
                    activityViewController.onActivityResult(requestCode, resultCode, data);
                    return;
                }
                return;
            } catch (Exception e) {
                Tracer.traceError(e, "onActivityResult", new Object[0]);
                throw e;
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) throws Exception {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (this.navigationStack.size() >= 1) {
            try {
                ActivityViewController activityViewController = (ActivityViewController) getTopViewController();
                if (activityViewController != null) {
                    activityViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
                    return;
                }
                return;
            } catch (Exception e) {
                Tracer.traceError(e, "onRequestPermissionsResult", new Object[0]);
                throw e;
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        while (!this.navigationStack.isEmpty()) {
            this.navigationStack.pop().dispose();
        }
        super.onDispose();
    }

    protected final void resetTopViewController() {
        ViewController<?> viewControllerLastElement = null;
        try {
            if (!this.navigationStack.empty()) {
                viewControllerLastElement = this.navigationStack.lastElement();
            }
        } catch (NoSuchElementException unused) {
        }
        setTopViewController(viewControllerLastElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureCurrentViewController(ViewController<?> viewController) {
        if (getActivity() instanceof BaseActionBarActivity) {
            TActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.framework.ui.android.BaseActionBarActivity");
            BaseActionBarActivity baseActionBarActivity = (BaseActionBarActivity) activity;
            ActionBar supportActionBar = baseActionBarActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setTitle(viewController.getTitle());
                supportActionBar.setHomeButtonEnabled(true);
            }
            baseActionBarActivity.supportInvalidateOptionsMenu();
        } else {
            getActivity().invalidateOptionsMenu();
        }
        viewController.activate();
    }

    protected final void configureToolbar() {
        if (this.toolbar == null) {
            return;
        }
        Integer menuResourceId = getMenuResourceId();
        if (menuResourceId != null) {
            Toolbar toolbar = this.toolbar;
            Intrinsics.checkNotNull(toolbar);
            toolbar.inflateMenu(menuResourceId.intValue());
        }
        if (getActivity() instanceof BaseActionBarActivity) {
            TActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.framework.ui.android.BaseActionBarActivity");
            BaseActionBarActivity baseActionBarActivity = (BaseActionBarActivity) activity;
            baseActionBarActivity.setSupportActionBar(this.toolbar);
            ActionBar supportActionBar = baseActionBarActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setHomeButtonEnabled(true);
                return;
            }
            return;
        }
        android.app.ActionBar actionBar = getActivity().getActionBar();
        if (actionBar != null) {
            actionBar.setHomeButtonEnabled(true);
        }
    }

    protected final void configureLayoutTransition(boolean isHierarchical) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int integer = getContext().getResources().getInteger(android.R.integer.config_shortAnimTime);
        LayoutTransition layoutTransition = new LayoutTransition();
        if (isHierarchical) {
            float f = i;
            long j = integer;
            ObjectAnimator duration = ObjectAnimator.ofFloat((Object) null, "translationX", f, 0.0f).setDuration(j);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            layoutTransition.enableTransitionType(2);
            layoutTransition.setAnimator(2, duration);
            layoutTransition.setDuration(2, j);
            layoutTransition.setInterpolator(2, new DecelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, "translationX", 0.0f, f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            layoutTransition.enableTransitionType(3);
            layoutTransition.setAnimator(3, objectAnimatorOfFloat);
            layoutTransition.setDuration(3, j);
            layoutTransition.setInterpolator(3, new DecelerateInterpolator());
        } else {
            float f2 = i2;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "translationY", f2, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            layoutTransition.enableTransitionType(2);
            layoutTransition.setInterpolator(2, new DecelerateInterpolator());
            layoutTransition.setAnimator(2, objectAnimatorOfFloat2);
            long j2 = integer;
            layoutTransition.setDuration(2, j2);
            layoutTransition.setStartDelay(2, 0L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat((Object) null, "translationY", 0.0f, f2);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
            layoutTransition.enableTransitionType(3);
            layoutTransition.setAnimator(3, objectAnimatorOfFloat3);
            layoutTransition.setDuration(3, j2);
            layoutTransition.setInterpolator(3, new AccelerateDecelerateInterpolator());
        }
        getContentFrame().setLayoutTransition(layoutTransition);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.android.NavigationViewController$fireOnNavigatingAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigationViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.android.NavigationViewController$fireOnNavigatingAsync$2", f = "NavigationViewController.kt", i = {0, 0, 0, 0}, l = {516}, m = "invokeSuspend", n = {"removables", "ref", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "shouldCancelNavigation"}, nl = {515}, s = {"L$0", "L$2", "L$3", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ ViewController<?> $fromViewController;
        final /* synthetic */ ViewController<?> $toViewController;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ NavigationViewController<TActivity, TView> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(NavigationViewController<TActivity, TView> navigationViewController, ViewController<?> viewController, ViewController<?> viewController2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = navigationViewController;
            this.$fromViewController = viewController;
            this.$toViewController = viewController2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$fromViewController, this.$toViewController, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004c A[PHI: r1 r3 r11
  0x004c: PHI (r1v5 java.util.Iterator<java.lang.ref.SoftReference<com.cccis.framework.ui.android.IViewControllerNavigatationListener>>) = 
  (r1v2 java.util.Iterator<java.lang.ref.SoftReference<com.cccis.framework.ui.android.IViewControllerNavigatationListener>>)
  (r1v6 java.util.Iterator<java.lang.ref.SoftReference<com.cccis.framework.ui.android.IViewControllerNavigatationListener>>)
 binds: [B:10:0x0037, B:20:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r3v5 java.util.List) = (r3v3 java.util.List), (r3v6 java.util.List) binds: [B:10:0x0037, B:20:0x0090] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r11v9 boolean) = (r11v6 boolean), (r11v11 boolean) binds: [B:10:0x0037, B:20:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x0052  */
        /* JADX WARN: Code duplicated, block: B:15:0x0060  */
        /* JADX WARN: Code duplicated, block: B:17:0x0081 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0089  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007f -> B:18:0x0082). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0089 -> B:20:0x0090). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L27
                if (r1 != r2) goto L1f
                java.lang.Object r1 = r10.L$3
                com.cccis.framework.ui.android.IViewControllerNavigatationListener r1 = (com.cccis.framework.ui.android.IViewControllerNavigatationListener) r1
                java.lang.Object r1 = r10.L$2
                java.lang.ref.SoftReference r1 = (java.lang.ref.SoftReference) r1
                java.lang.Object r1 = r10.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r10.L$0
                java.util.List r3 = (java.util.List) r3
                kotlin.ResultKt.throwOnFailure(r11)
                goto L82
            L1f:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L27:
                kotlin.ResultKt.throwOnFailure(r11)
                com.cccis.framework.ui.android.NavigationViewController<TActivity extends android.app.Activity, TView extends android.view.View> r11 = r10.this$0
                java.util.List r11 = r11.getNavigationListeners()
                int r11 = r11.size()
                r1 = 0
                if (r11 <= 0) goto Lad
                java.util.ArrayList r11 = new java.util.ArrayList
                r11.<init>()
                java.util.List r11 = (java.util.List) r11
                com.cccis.framework.ui.android.NavigationViewController<TActivity extends android.app.Activity, TView extends android.view.View> r3 = r10.this$0
                java.util.List r3 = r3.getNavigationListeners()
                java.util.Iterator r3 = r3.iterator()
                r9 = r3
                r3 = r11
                r11 = r1
                r1 = r9
            L4c:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto L92
                java.lang.Object r4 = r1.next()
                java.lang.ref.SoftReference r4 = (java.lang.ref.SoftReference) r4
                java.lang.Object r5 = r4.get()
                com.cccis.framework.ui.android.IViewControllerNavigatationListener r5 = (com.cccis.framework.ui.android.IViewControllerNavigatationListener) r5
                if (r5 == 0) goto L89
                com.cccis.framework.ui.android.ViewController<?> r6 = r10.$fromViewController
                com.cccis.framework.ui.android.ViewController<?> r7 = r10.$toViewController
                r8 = r10
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r10.L$0 = r3
                r10.L$1 = r1
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r10.L$2 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r10.L$3 = r4
                r10.I$0 = r11
                r10.label = r2
                java.lang.Object r11 = r5.onNavigatingAsync(r6, r7, r8)
                if (r11 != r0) goto L82
                return r0
            L82:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                goto L90
            L89:
                boolean r4 = r3.add(r4)
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            L90:
                if (r11 == 0) goto L4c
            L92:
                r1 = r11
                java.util.Iterator r11 = r3.iterator()
            L97:
                boolean r0 = r11.hasNext()
                if (r0 == 0) goto Lad
                java.lang.Object r0 = r11.next()
                java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0
                com.cccis.framework.ui.android.NavigationViewController<TActivity extends android.app.Activity, TView extends android.view.View> r2 = r10.this$0
                java.util.List r2 = r2.getNavigationListeners()
                r2.remove(r0)
                goto L97
            Lad:
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.framework.ui.android.NavigationViewController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fireOnNavigatingAsync(ViewController<?> viewController, ViewController<?> viewController2, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(this, viewController, viewController2, null), continuation);
    }
}
