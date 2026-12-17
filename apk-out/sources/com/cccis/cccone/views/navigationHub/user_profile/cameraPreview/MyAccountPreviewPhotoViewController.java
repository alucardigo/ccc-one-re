package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.NavController_ExtKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.IViewController;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: MyAccountPreviewPhotoViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\b*\u000236\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u00020.H\u0002J\b\u00100\u001a\u00020.H\u0002J\b\u00101\u001a\u00020.H\u0002J\b\u00108\u001a\u00020.H\u0002J\b\u00109\u001a\u00020.H\u0002J\b\u0010:\u001a\u00020.H\u0014J\b\u0010;\u001a\u00020.H\u0002J\u0010\u0010<\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0010\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u0010\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0004\n\u0002\u00107¨\u0006="}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "previewPhotoGuid", "", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Ljava/lang/String;Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "viewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "previewPhotoViewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewModel;", "getPreviewPhotoViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewModel;", "setPreviewPhotoViewModel", "(Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewModel;)V", "navHostController", "Landroidx/navigation/NavHostController;", "getNavHostController", "()Landroidx/navigation/NavHostController;", "setNavHostController", "(Landroidx/navigation/NavHostController;)V", "run", "", "viewAgreement", "navBackToPreviewPhoto", "trySaveAndFinish", "previewPhotoDelegate", "com/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewController$previewPhotoDelegate$1", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewController$previewPhotoDelegate$1;", "photoAgreementDelegate", "com/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewController$photoAgreementDelegate$1", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewController$photoAgreementDelegate$1;", "endForCancel", "finishSuccessfully", "onActivated", "setupStatusBar", "onActivityResumed", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPreviewPhotoViewController extends ActivityViewController<Activity, View> implements CoroutineScope {
    public static final int $stable = 8;

    @Inject
    public AttachmentService attachmentService;
    private final CoroutineContext coroutineContext;
    public NavHostController navHostController;

    @Inject
    public NetworkConnectivityService networkConnectivityService;
    private final MyAccountPreviewPhotoViewController$photoAgreementDelegate$1 photoAgreementDelegate;
    private final MyAccountPreviewPhotoViewController$previewPhotoDelegate$1 previewPhotoDelegate;
    private final String previewPhotoGuid;
    public MyAccountPreviewPhotoViewModel previewPhotoViewModel;

    @Inject
    public UserProfileViewModel viewModel;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$previewPhotoDelegate$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$photoAgreementDelegate$1] */
    public MyAccountPreviewPhotoViewController(BaseActivity activity, String previewPhotoGuid, CoroutineContext coroutineContext) {
        super(activity, R.layout.base_compose);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previewPhotoGuid, "previewPhotoGuid");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.previewPhotoGuid = previewPhotoGuid;
        this.coroutineContext = coroutineContext;
        this.previewPhotoDelegate = new MyAccountPreviewPhotoDelegate() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$previewPhotoDelegate$1
            @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
            public void onCheckChanged() {
                this.this$0.getPreviewPhotoViewModel().toggleCheckAccepted();
            }

            @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
            public void onAccept() {
                boolean checkAccepted = this.this$0.getPreviewPhotoViewModel().getCheckAccepted();
                MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController = this.this$0;
                if (checkAccepted) {
                    myAccountPreviewPhotoViewController.trySaveAndFinish();
                } else {
                    myAccountPreviewPhotoViewController.appDialog.displayOkAlert((String) null, "Please check agreement box", (DialogInterface.OnClickListener) null);
                }
            }

            @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
            public void onViewReleaseTerms() {
                this.this$0.viewAgreement();
            }

            @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
            public void onCancel() {
                this.this$0.endForCancel();
            }
        };
        this.photoAgreementDelegate = new PhotoAgreementDelegate() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$photoAgreementDelegate$1
            @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.PhotoAgreementDelegate
            public void onNavBack() {
                this.this$0.navBackToPreviewPhoto();
            }
        };
    }

    public final UserProfileViewModel getViewModel() {
        UserProfileViewModel userProfileViewModel = this.viewModel;
        if (userProfileViewModel != null) {
            return userProfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(UserProfileViewModel userProfileViewModel) {
        Intrinsics.checkNotNullParameter(userProfileViewModel, "<set-?>");
        this.viewModel = userProfileViewModel;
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

    public final MyAccountPreviewPhotoViewModel getPreviewPhotoViewModel() {
        MyAccountPreviewPhotoViewModel myAccountPreviewPhotoViewModel = this.previewPhotoViewModel;
        if (myAccountPreviewPhotoViewModel != null) {
            return myAccountPreviewPhotoViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("previewPhotoViewModel");
        return null;
    }

    public final void setPreviewPhotoViewModel(MyAccountPreviewPhotoViewModel myAccountPreviewPhotoViewModel) {
        Intrinsics.checkNotNullParameter(myAccountPreviewPhotoViewModel, "<set-?>");
        this.previewPhotoViewModel = myAccountPreviewPhotoViewModel;
    }

    public final NavHostController getNavHostController() {
        NavHostController navHostController = this.navHostController;
        if (navHostController != null) {
            return navHostController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navHostController");
        return null;
    }

    public final void setNavHostController(NavHostController navHostController) {
        Intrinsics.checkNotNullParameter(navHostController, "<set-?>");
        this.navHostController = navHostController;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyAccountPreviewPhotoViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$run$1", f = "MyAccountPreviewPhotoViewController.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, nl = {53}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyAccountPreviewPhotoViewController.this.new AnonymousClass1(continuation);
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
                if (MyAccountPreviewPhotoViewController.this.getPreviewPhotoViewModel().loadPreviewPhoto(this) == coroutine_suspended) {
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

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setPreviewPhotoViewModel(new MyAccountPreviewPhotoViewModel(this.previewPhotoGuid, getAttachmentService()));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
        setupStatusBar();
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(325896031, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyAccountPreviewPhotoViewController.run$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit run$lambda$0(final MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2748L1081,56@2736L1093:MyAccountPreviewPhotoViewController.kt#31ghbg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(325896031, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController.run.<anonymous> (MyAccountPreviewPhotoViewController.kt:56)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1758070649, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPreviewPhotoViewController.run$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0(final MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2786L23,60@2927L224,60@2899L252,68@3189L626,68@3169L646:MyAccountPreviewPhotoViewController.kt#31ghbg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1758070649, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController.run.<anonymous>.<anonymous> (MyAccountPreviewPhotoViewController.kt:57)");
            }
            myAccountPreviewPhotoViewController.setNavHostController(NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0));
            Pendo.setComposeNavigationController(myAccountPreviewPhotoViewController.getNavHostController());
            ComposerKt.sourceInformationMarkerStart(composer, 1583752313, "CC(remember):MyAccountPreviewPhotoViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myAccountPreviewPhotoViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPreviewPhotoViewController.run$lambda$0$0$0$0(this.f$0, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-748153505, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPreviewPhotoViewController.run$lambda$0$0$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult run$lambda$0$0$0$0(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(myAccountPreviewPhotoViewController.getNavHostController());
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$run$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1(final MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@3246L10,69@3257L17,71@3378L419,71@3318L479:MyAccountPreviewPhotoViewController.kt#31ghbg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-748153505, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController.run.<anonymous>.<anonymous>.<anonymous> (MyAccountPreviewPhotoViewController.kt:69)");
            }
            final float top = androidx.compose.foundation.layout.WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composer, 6), composer, 0).getTop();
            NavHostController navHostController = myAccountPreviewPhotoViewController.getNavHostController();
            ComposerKt.sourceInformationMarkerStart(composer, -1715973406, "CC(remember):MyAccountPreviewPhotoViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myAccountPreviewPhotoViewController) | composer.changed(top);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPreviewPhotoViewController.run$lambda$0$0$1$0$0(this.f$0, top, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, MyAccountPreviewPhotoNavPathKt.PreviewPhoto, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0(final MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, final float f, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, MyAccountPreviewPhotoNavPathKt.PreviewPhoto, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1968938626, true, new Function4() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyAccountPreviewPhotoViewController.run$lambda$0$0$1$0$0$0(this.f$0, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default(NavHost, MyAccountPreviewPhotoNavPathKt.ViewAgreement, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-574185991, true, new Function4() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyAccountPreviewPhotoViewController.run$lambda$0$0$1$0$0$1(this.f$0, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, float f, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)73@3459L87:MyAccountPreviewPhotoViewController.kt#31ghbg");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1968938626, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyAccountPreviewPhotoViewController.kt:73)");
        }
        MyAccountPreviewPhotoViewKt.m11191MyAccountPreviewPhotoView6a0pyJM(myAccountPreviewPhotoViewController.getPreviewPhotoViewModel(), myAccountPreviewPhotoViewController.previewPhotoDelegate, f, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$1(MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController, float f, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)77@3654L95:MyAccountPreviewPhotoViewController.kt#31ghbg");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-574185991, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyAccountPreviewPhotoViewController.kt:77)");
        }
        MyAccountPhotoAgreementViewKt.m11186MyAccountPhotoAgreementView6a0pyJM(new PhotoAgreementViewModel(), myAccountPreviewPhotoViewController.photoAgreementDelegate, f, composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void viewAgreement() {
        NavController_ExtKt.navigateOnce(getNavHostController(), MyAccountPreviewPhotoNavPathKt.ViewAgreement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navBackToPreviewPhoto() {
        NavController_ExtKt.navigateOnce(getNavHostController(), MyAccountPreviewPhotoNavPathKt.PreviewPhoto);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$trySaveAndFinish$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyAccountPreviewPhotoViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewController$trySaveAndFinish$1", f = "MyAccountPreviewPhotoViewController.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, nl = {98}, s = {}, v = 2)
    static final class C11091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11091(Continuation<? super C11091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyAccountPreviewPhotoViewController.this.new C11091(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (MyAccountPreviewPhotoViewController.this.getViewModel().saveImageAsync(MyAccountPreviewPhotoViewController.this.previewPhotoGuid, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                boolean isRetake = MyAccountPreviewPhotoViewController.this.getViewModel().getIsRetake();
                IAnalyticsService iAnalyticsService = MyAccountPreviewPhotoViewController.this.analyticsService;
                if (isRetake) {
                    str = EventNames.EVENT_NAME_WORKER_PHOTO_RETAKEN;
                } else {
                    str = EventNames.EVENT_NAME_WORKER_PHOTO_CAPTURED;
                }
                iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, str, "");
                MyAccountPreviewPhotoViewController.this.getViewModel().setRetake(false);
                MyAccountPreviewPhotoViewController.this.finishSuccessfully();
            } catch (Exception e) {
                MyAccountPreviewPhotoViewController.this.getViewModel().setRetake(false);
                boolean zIsDeviceOnline = MyAccountPreviewPhotoViewController.this.getNetworkConnectivityService().isDeviceOnline();
                MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController = MyAccountPreviewPhotoViewController.this;
                if (zIsDeviceOnline) {
                    myAccountPreviewPhotoViewController.appDialog.displayError(e, e.getMessage());
                } else {
                    myAccountPreviewPhotoViewController.appDialog.displayAlertBar("Cannot perform photo import while offline", ErrorAlertType.Generic.toString());
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trySaveAndFinish() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C11091(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endForCancel() {
        this.activity.setResult(0);
        this.activity.finishAfterTransition();
        this.activity.setResult(0, MyAccountPreviewPhotoActivity.INSTANCE.createGuidIntent(this.previewPhotoGuid));
        this.activity.finishAfterTransition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishSuccessfully() {
        this.activity.setResult(-1, MyAccountPreviewPhotoActivity.INSTANCE.createGuidIntent(this.previewPhotoGuid));
        this.activity.finishAfterTransition();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.view.setVisibility(0);
        setupStatusBar();
    }

    private final void setupStatusBar() {
        EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        EdgeToEdgeUtil.configureSystemBarsColor$default(edgeToEdgeUtil, activity, R.color.white, false, 4, null);
        AndroidUtilKt androidUtilKt = AndroidUtilKt.INSTANCE;
        Activity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        androidUtilKt.setSystemBarTheme(activity2, false);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            IViewController iViewController = this.parentViewController;
            MainLayoutViewController mainLayoutViewController = iViewController instanceof MainLayoutViewController ? (MainLayoutViewController) iViewController : null;
            if (mainLayoutViewController == null || !mainLayoutViewController.isActiveAsCenter(this)) {
                return;
            }
            this.view.setVisibility(0);
            setupStatusBar();
        }
    }
}
