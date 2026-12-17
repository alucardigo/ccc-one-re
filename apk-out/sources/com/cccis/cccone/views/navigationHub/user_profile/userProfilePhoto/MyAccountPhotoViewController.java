package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import android.app.Activity;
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
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoDeleted;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.common.api.Tracer;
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

/* JADX INFO: compiled from: MyAccountPhotoViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\b*\u0001\u001f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010!\u001a\u00020\u001aH\u0002J\b\u0010\"\u001a\u00020\u001aH\u0002J\b\u0010#\u001a\u00020\u001aH\u0002J\b\u0010$\u001a\u00020\u001aH\u0002J\b\u0010%\u001a\u00020\u001aH\u0002R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "viewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "run", "", "onActivated", "setupStatusBar", "onActivityResumed", "myAccountPhotoDelegate", "com/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoViewController$myAccountPhotoDelegate$1", "Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoViewController$myAccountPhotoDelegate$1;", "removeProfileImage", "retakeProfileImage", "endForCancel", "endForDelete", "endForRetake", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoViewController extends ActivityViewController<Activity, View> implements CoroutineScope {
    public static final int $stable = 8;

    @Inject
    public AttachmentService attachmentService;
    private final CoroutineContext coroutineContext;
    private final MyAccountPhotoViewController$myAccountPhotoDelegate$1 myAccountPhotoDelegate;

    @Inject
    public UserProfileViewModel viewModel;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAccountPhotoViewController(BaseActivity activity, CoroutineContext coroutineContext) {
        super(activity, R.layout.base_compose);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
        this.myAccountPhotoDelegate = new MyAccountPhotoViewController$myAccountPhotoDelegate$1(this);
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

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        String profileGuid = getViewModel().getProfileGuid();
        if (profileGuid == null) {
            endForCancel();
            return;
        }
        final MyAccountPhotoViewModel myAccountPhotoViewModel = new MyAccountPhotoViewModel(getViewModel().getDisplayName(), profileGuid, getAttachmentService());
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11111(myAccountPhotoViewModel, null), 3, null);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_WORKER_PHOTO_VIEWED, "");
        setupStatusBar();
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(594867520, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyAccountPhotoViewController.run$lambda$0(myAccountPhotoViewModel, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyAccountPhotoViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$run$1", f = "MyAccountPhotoViewController.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, nl = {55}, s = {}, v = 2)
    static final class C11111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MyAccountPhotoViewModel $myAccountPhotoViewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11111(MyAccountPhotoViewModel myAccountPhotoViewModel, Continuation<? super C11111> continuation) {
            super(2, continuation);
            this.$myAccountPhotoViewModel = myAccountPhotoViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11111(this.$myAccountPhotoViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$myAccountPhotoViewModel.loadUserProfilePhoto(this) == coroutine_suspended) {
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

    static final Unit run$lambda$0(final MyAccountPhotoViewModel myAccountPhotoViewModel, final MyAccountPhotoViewController myAccountPhotoViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2747L895,60@2735L907:MyAccountPhotoViewController.kt#34fl9f");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(594867520, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController.run.<anonymous> (MyAccountPhotoViewController.kt:60)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(513720678, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoViewController.run$lambda$0$0(myAccountPhotoViewModel, myAccountPhotoViewController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0(final MyAccountPhotoViewModel myAccountPhotoViewModel, final MyAccountPhotoViewController myAccountPhotoViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2789L23,64@2930L224,64@2902L252,72@3192L436,72@3172L456:MyAccountPhotoViewController.kt#34fl9f");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(513720678, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController.run.<anonymous>.<anonymous> (MyAccountPhotoViewController.kt:61)");
            }
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, -235661402, "CC(remember):MyAccountPhotoViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPhotoViewController.run$lambda$0$0$0$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-813799616, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoViewController.run$lambda$0$0$1(navHostControllerRememberNavController, myAccountPhotoViewModel, myAccountPhotoViewController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult run$lambda$0$0$0$0(NavHostController navHostController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$run$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1(NavHostController navHostController, final MyAccountPhotoViewModel myAccountPhotoViewModel, final MyAccountPhotoViewController myAccountPhotoViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@3249L10,73@3260L17,75@3389L221,75@3321L289:MyAccountPhotoViewController.kt#34fl9f");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-813799616, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController.run.<anonymous>.<anonymous>.<anonymous> (MyAccountPhotoViewController.kt:73)");
            }
            final float top = androidx.compose.foundation.layout.WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composer, 6), composer, 0).getTop();
            ComposerKt.sourceInformationMarkerStart(composer, -377376579, "CC(remember):MyAccountPhotoViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(myAccountPhotoViewModel) | composer.changedInstance(myAccountPhotoViewController) | composer.changed(top);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPhotoViewController.run$lambda$0$0$1$0$0(myAccountPhotoViewModel, myAccountPhotoViewController, top, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, "MyAccountPhotoView", null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0(final MyAccountPhotoViewModel myAccountPhotoViewModel, final MyAccountPhotoViewController myAccountPhotoViewController, final float f, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, "MyAccountPhotoView", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-16435715, true, new Function4() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyAccountPhotoViewController.run$lambda$0$0$1$0$0$0(myAccountPhotoViewModel, myAccountPhotoViewController, f, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0(MyAccountPhotoViewModel myAccountPhotoViewModel, MyAccountPhotoViewController myAccountPhotoViewController, float f, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)77@3478L84:MyAccountPhotoViewController.kt#34fl9f");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-16435715, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyAccountPhotoViewController.kt:77)");
        }
        MyAccountPhotoViewKt.m11194MyAccountPhotoViewTDGSqEk(myAccountPhotoViewModel, myAccountPhotoViewController.myAccountPhotoDelegate, f, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeProfileImage() {
        Tracer.traceDebug("remove profile image...", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$removeProfileImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyAccountPhotoViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$removeProfileImage$1", f = "MyAccountPhotoViewController.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, nl = {134}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyAccountPhotoViewController.this.new AnonymousClass1(continuation);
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
                    this.label = 1;
                    if (MyAccountPhotoViewController.this.getViewModel().removeImageAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MyAccountPhotoViewController.this.analyticsService.mo11316track(PhotoDeleted.INSTANCE);
                MyAccountPhotoViewController.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_WORKER_PHOTO_DELETED, null);
                Tracer.traceInfo("profile image removed successfully", new Object[0]);
                MyAccountPhotoViewController.this.endForDelete();
            } catch (Exception e) {
                Exception exc = e;
                Tracer.traceError(exc, "Failed removing profile image", new Object[0]);
                MyAccountPhotoViewController.this.appDialog.displayError(exc, "Failed removing profile image");
                MyAccountPhotoViewController.this.endForCancel();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retakeProfileImage() {
        Tracer.traceDebug("retake profile image...", new Object[0]);
        endForRetake();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endForCancel() {
        this.activity.setResult(0);
        this.activity.finishAfterTransition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endForDelete() {
        this.activity.setResult(UserProfileViewModel.DELETE_RESULT);
        this.activity.finishAfterTransition();
    }

    private final void endForRetake() {
        this.activity.setResult(UserProfileViewModel.RETAKE_RESULT);
        this.activity.finishAfterTransition();
    }
}
