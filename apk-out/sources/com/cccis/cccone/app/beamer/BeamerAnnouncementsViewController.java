package com.cccis.cccone.app.beamer;

import android.app.Activity;
import android.content.res.AssetManager;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B/\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0014\u0010 \u001a\u00020\u001d2\n\u0010!\u001a\u00060\"j\u0002`#H\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/cccis/cccone/app/beamer/BeamerAnnouncementsViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "beamerFeedVM", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "getBeamerFeedVM", "()Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "setBeamerFeedVM", "(Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "run", "", "onDeactivated", "loadWebView", "handleWebError", "exc", "Ljava/lang/Exception;", "Lkotlin/Exception;", "clearComposeView", "closeIconHandler", "reloadPageHandler", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BeamerAnnouncementsViewController extends ActivityViewController<Activity, View> implements CoroutineScope {
    public static final int $stable = 8;

    @Inject
    public AssetManager assetManager;

    @Inject
    public BeamerFeedViewModel beamerFeedVM;
    private final CoroutineContext coroutineContext;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeamerAnnouncementsViewController(BaseActivity activity, INavigationController navigator, ActivityViewController<?, ?> parent, CoroutineContext coroutineContext) {
        super(activity, R.layout.base_compose, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
    }

    public final BeamerFeedViewModel getBeamerFeedVM() {
        BeamerFeedViewModel beamerFeedViewModel = this.beamerFeedVM;
        if (beamerFeedViewModel != null) {
            return beamerFeedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("beamerFeedVM");
        return null;
    }

    public final void setBeamerFeedVM(BeamerFeedViewModel beamerFeedViewModel) {
        Intrinsics.checkNotNullParameter(beamerFeedViewModel, "<set-?>");
        this.beamerFeedVM = beamerFeedViewModel;
    }

    public final AssetManager getAssetManager() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public final void setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C08361 extends FunctionReferenceImpl implements Function0<Unit> {
        C08361(Object obj) {
            super(0, obj, BeamerAnnouncementsViewController.class, "closeIconHandler", "closeIconHandler()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((BeamerAnnouncementsViewController) this.receiver).closeIconHandler();
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        getBeamerFeedVM().setAssetManager(getAssetManager());
        getBeamerFeedVM().setOnCloseAction(new C08361(this));
        getBeamerFeedVM().setOnReloadPage(new AnonymousClass2(this));
        loadWebView();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, BeamerAnnouncementsViewController.class, "reloadPageHandler", "reloadPageHandler()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((BeamerAnnouncementsViewController) this.receiver).reloadPageHandler();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        View viewFindFocus = this.view.findFocus();
        if (viewFindFocus != null) {
            viewFindFocus.clearFocus();
        }
        super.onDeactivated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadWebView() {
        getBeamerFeedVM().setup();
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(-1215178471, true, new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BeamerAnnouncementsViewController.loadWebView$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit loadWebView$lambda$0(final BeamerAnnouncementsViewController beamerAnnouncementsViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@1901L264,50@1889L276:BeamerAnnouncementsViewController.kt#jnfo9y");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1215178471, i, -1, "com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController.loadWebView.<anonymous> (BeamerAnnouncementsViewController.kt:50)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-542768845, true, new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BeamerAnnouncementsViewController.loadWebView$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadWebView$lambda$0$0(BeamerAnnouncementsViewController beamerAnnouncementsViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2007L18,55@2117L16,51@1919L232:BeamerAnnouncementsViewController.kt#jnfo9y");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-542768845, i, -1, "com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController.loadWebView.<anonymous>.<anonymous> (BeamerAnnouncementsViewController.kt:51)");
            }
            BeamerFeedViewModel beamerFeedVM = beamerAnnouncementsViewController.getBeamerFeedVM();
            ComposerKt.sourceInformationMarkerStart(composer, -1909813819, "CC(remember):BeamerAnnouncementsViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(beamerAnnouncementsViewController);
            BeamerAnnouncementsViewController$loadWebView$1$1$1$1 beamerAnnouncementsViewController$loadWebView$1$1$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || beamerAnnouncementsViewController$loadWebView$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                beamerAnnouncementsViewController$loadWebView$1$1$1$1RememberedValue = new BeamerAnnouncementsViewController$loadWebView$1$1$1$1(beamerAnnouncementsViewController);
                composer.updateRememberedValue(beamerAnnouncementsViewController$loadWebView$1$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function0 = (Function0) ((KFunction) beamerAnnouncementsViewController$loadWebView$1$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -1909810301, "CC(remember):BeamerAnnouncementsViewController.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(beamerAnnouncementsViewController);
            BeamerAnnouncementsViewController$loadWebView$1$1$2$1 beamerAnnouncementsViewController$loadWebView$1$1$2$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || beamerAnnouncementsViewController$loadWebView$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                beamerAnnouncementsViewController$loadWebView$1$1$2$1RememberedValue = new BeamerAnnouncementsViewController$loadWebView$1$1$2$1(beamerAnnouncementsViewController);
                composer.updateRememberedValue(beamerAnnouncementsViewController$loadWebView$1$1$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BeamerFeedViewKt.BeamerFeedView(beamerFeedVM, function0, "setupOnCloseButton();", (Function1) ((KFunction) beamerAnnouncementsViewController$loadWebView$1$1$2$1RememberedValue), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$handleWebError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$handleWebError$1", f = "BeamerAnnouncementsViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C08341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $exc;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08341(Exception exc, Continuation<? super C08341> continuation) {
            super(2, continuation);
            this.$exc = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BeamerAnnouncementsViewController.this.new C08341(this.$exc, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BeamerAnnouncementsViewController.this.getBeamerFeedVM().onWebError(this.$exc);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleWebError(Exception exc) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C08341(exc, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearComposeView() {
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableSingletons$BeamerAnnouncementsViewControllerKt.INSTANCE.m10596getLambda$1904578908$androidApp());
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$closeIconHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$closeIconHandler$1", f = "BeamerAnnouncementsViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BeamerAnnouncementsViewController.this.new AnonymousClass1(continuation);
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
            BeamerAnnouncementsViewController.this.getBeamerFeedVM().onAnnouncementsFeedClosed();
            INavigationController navigator = BeamerAnnouncementsViewController.this.getNavigator();
            if (navigator != null) {
                navigator.popViewController();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeIconHandler() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$reloadPageHandler$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController$reloadPageHandler$1", f = "BeamerAnnouncementsViewController.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, nl = {88}, s = {}, v = 2)
    static final class C08351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08351(Continuation<? super C08351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BeamerAnnouncementsViewController.this.new C08351(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BeamerAnnouncementsViewController.this.clearComposeView();
                this.label = 1;
                if (DelayKt.delay(50L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BeamerAnnouncementsViewController.this.loadWebView();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadPageHandler() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C08351(null), 2, null);
    }
}
