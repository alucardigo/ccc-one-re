package com.cccis.cccone.views.authentication;

import android.content.DialogInterface;
import android.view.View;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.ComposeView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.cccis.cccone.app.startup.AuthenticationLayoutViewDelegate;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewFactory;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.ActivityLoginLayoutBinding;
import com.cccis.cccone.events.CloseDrawerEvent;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.cccone.views.authentication.pinCode.PinLoginActivity;
import com.cccis.cccone.views.authentication.sso.AuthenticationResultInfo;
import com.cccis.cccone.views.authentication.sso.SSOViewKt;
import com.cccis.cccone.views.authentication.sso.SSOViewModel;
import com.cccis.cccone.views.authentication.sso.ui.theme.ThemeKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.ActivityUINavigator;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.UINavigator;
import com.google.accompanist.systemuicontroller.SystemUiController;
import com.google.accompanist.systemuicontroller.SystemUiControllerKt;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: AuthenticationLayoutViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001NB!\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010=\u001a\u00020>H\u0014J\u0010\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020AH\u0007J\u0010\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020DH\u0002J\"\u0010E\u001a\u00020>2\u0006\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010I2\u0006\u0010J\u001a\u00020GH\u0016J\u0010\u0010K\u001a\u00020>2\u0006\u0010L\u001a\u00020MH\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006O"}, d2 = {"Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase$Delegate;", "activity", Promotion.ACTION_VIEW, "delegate", "Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController$Delegate;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController$Delegate;)V", "getDelegate", "()Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController$Delegate;", "binding", "Lcom/cccis/cccone/databinding/ActivityLoginLayoutBinding;", "drawerLayout", "Landroidx/drawerlayout/widget/DrawerLayout;", "getDrawerLayout", "()Landroidx/drawerlayout/widget/DrawerLayout;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "leftDrawerComposeContainer", "getLeftDrawerComposeContainer", "ssoViewModel", "Lcom/cccis/cccone/views/authentication/sso/SSOViewModel;", "getSsoViewModel", "()Lcom/cccis/cccone/views/authentication/sso/SSOViewModel;", "setSsoViewModel", "(Lcom/cccis/cccone/views/authentication/sso/SSOViewModel;)V", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "getPasscodeService", "()Lcom/cccis/cccone/services/passcode/PasscodeService;", "setPasscodeService", "(Lcom/cccis/cccone/services/passcode/PasscodeService;)V", "navigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "getAuthenticationService", "()Lcom/cccis/cccone/services/authentication/AuthenticationService;", "setAuthenticationService", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;)V", "activityNavigator", "Lcom/cccis/framework/ui/android/ActivityUINavigator;", "getActivityNavigator", "()Lcom/cccis/framework/ui/android/ActivityUINavigator;", "setActivityNavigator", "(Lcom/cccis/framework/ui/android/ActivityUINavigator;)V", "run", "", "onCloseDrawerEvent", "event", "Lcom/cccis/cccone/events/CloseDrawerEvent;", "navigateToPinLogin", "authResponse", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "displayLoginError", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "customTitle", "displayError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationLayoutViewController extends ActivityViewController<BaseActivity, View> implements AuthenticationViewModelBase.Delegate {
    public static final int $stable = 8;

    @Inject
    public ActivityUINavigator activityNavigator;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public AuthenticationService authenticationService;
    private final ActivityLoginLayoutBinding binding;
    private final Delegate delegate;

    @Inject
    public UINavigator navigator;

    @Inject
    public PasscodeService passcodeService;

    @Inject
    public SSOViewModel ssoViewModel;

    /* JADX INFO: compiled from: AuthenticationLayoutViewController.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController$Delegate;", "", "onConfigureAuthenticationLayoutView", "", "authenticationLayoutViewController", "Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onConfigureAuthenticationLayoutView(AuthenticationLayoutViewController authenticationLayoutViewController);
    }

    public /* synthetic */ AuthenticationLayoutViewController(BaseActivity baseActivity, View view, AuthenticationLayoutViewDelegate authenticationLayoutViewDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, view, (i & 4) != 0 ? new AuthenticationLayoutViewDelegate() : authenticationLayoutViewDelegate);
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationLayoutViewController(BaseActivity activity, View view, Delegate delegate) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        ActivityLoginLayoutBinding activityLoginLayoutBindingBind = ActivityLoginLayoutBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(activityLoginLayoutBindingBind, "bind(...)");
        this.binding = activityLoginLayoutBindingBind;
    }

    public final DrawerLayout getDrawerLayout() {
        DrawerLayout drawer = this.binding.drawer;
        Intrinsics.checkNotNullExpressionValue(drawer, "drawer");
        return drawer;
    }

    private final ComposeView getComposeView() {
        ComposeView composeView = this.binding.composeView;
        Intrinsics.checkNotNullExpressionValue(composeView, "composeView");
        return composeView;
    }

    private final ComposeView getLeftDrawerComposeContainer() {
        ComposeView leftDrawerComposeContainer = this.binding.leftDrawerComposeContainer;
        Intrinsics.checkNotNullExpressionValue(leftDrawerComposeContainer, "leftDrawerComposeContainer");
        return leftDrawerComposeContainer;
    }

    public final SSOViewModel getSsoViewModel() {
        SSOViewModel sSOViewModel = this.ssoViewModel;
        if (sSOViewModel != null) {
            return sSOViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ssoViewModel");
        return null;
    }

    public final void setSsoViewModel(SSOViewModel sSOViewModel) {
        Intrinsics.checkNotNullParameter(sSOViewModel, "<set-?>");
        this.ssoViewModel = sSOViewModel;
    }

    public final PasscodeService getPasscodeService() {
        PasscodeService passcodeService = this.passcodeService;
        if (passcodeService != null) {
            return passcodeService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("passcodeService");
        return null;
    }

    public final void setPasscodeService(PasscodeService passcodeService) {
        Intrinsics.checkNotNullParameter(passcodeService, "<set-?>");
        this.passcodeService = passcodeService;
    }

    public final UINavigator getNavigator() {
        UINavigator uINavigator = this.navigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    public final void setNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.navigator = uINavigator;
    }

    public final AuthenticationResponseProvider getAuthenticationResponseProvider() {
        AuthenticationResponseProvider authenticationResponseProvider = this.authenticationResponseProvider;
        if (authenticationResponseProvider != null) {
            return authenticationResponseProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationResponseProvider");
        return null;
    }

    public final void setAuthenticationResponseProvider(AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "<set-?>");
        this.authenticationResponseProvider = authenticationResponseProvider;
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

    public final ActivityUINavigator getActivityNavigator() {
        ActivityUINavigator activityUINavigator = this.activityNavigator;
        if (activityUINavigator != null) {
            return activityUINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityNavigator");
        return null;
    }

    public final void setActivityNavigator(ActivityUINavigator activityUINavigator) {
        Intrinsics.checkNotNullParameter(activityUINavigator, "<set-?>");
        this.activityNavigator = activityUINavigator;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.delegate.onConfigureAuthenticationLayoutView(this);
        getSsoViewModel().setDelegate(this);
        getLeftDrawerComposeContainer().setContent(ComposableSingletons$AuthenticationLayoutViewControllerKt.INSTANCE.getLambda$906273772$androidApp());
        getComposeView().setContent(ComposableLambdaKt.composableLambdaInstance(265551843, true, new Function2() { // from class: com.cccis.cccone.views.authentication.AuthenticationLayoutViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticationLayoutViewController.run$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit run$lambda$0(final AuthenticationLayoutViewController authenticationLayoutViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3481L1618,70@3470L1629:AuthenticationLayoutViewController.kt#wuofqj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(265551843, i, -1, "com.cccis.cccone.views.authentication.AuthenticationLayoutViewController.run.<anonymous> (AuthenticationLayoutViewController.kt:70)");
            }
            ThemeKt.RFAppTheme(false, false, ComposableLambdaKt.rememberComposableLambda(799988494, true, new Function2() { // from class: com.cccis.cccone.views.authentication.AuthenticationLayoutViewController$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthenticationLayoutViewController.run$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0(final AuthenticationLayoutViewController authenticationLayoutViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3524L28,76@3760L11,77@3801L1284,74@3654L1431:AuthenticationLayoutViewController.kt#wuofqj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(799988494, i, -1, "com.cccis.cccone.views.authentication.AuthenticationLayoutViewController.run.<anonymous>.<anonymous> (AuthenticationLayoutViewController.kt:71)");
            }
            SystemUiController.m11583setStatusBarColorek8zF_U$default(SystemUiControllerKt.rememberSystemUiController(composer, 0), Color.INSTANCE.m6624getWhite0d7_KjU(), true, null, 4, null);
            SurfaceKt.m4154SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getBackground(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1253170263, true, new Function2() { // from class: com.cccis.cccone.views.authentication.AuthenticationLayoutViewController$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthenticationLayoutViewController.run$lambda$0$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$0(final AuthenticationLayoutViewController authenticationLayoutViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3924L498,90@4466L600,78@3823L1244:AuthenticationLayoutViewController.kt#wuofqj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1253170263, i, -1, "com.cccis.cccone.views.authentication.AuthenticationLayoutViewController.run.<anonymous>.<anonymous>.<anonymous> (AuthenticationLayoutViewController.kt:78)");
            }
            SSOViewModel ssoViewModel = authenticationLayoutViewController.getSsoViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -1705775429, "CC(remember):AuthenticationLayoutViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(authenticationLayoutViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.authentication.AuthenticationLayoutViewController$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AuthenticationLayoutViewController.run$lambda$0$0$0$0$0(this.f$0, (AuthenticationResultInfo) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1705757983, "CC(remember):AuthenticationLayoutViewController.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(authenticationLayoutViewController);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.authentication.AuthenticationLayoutViewController$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AuthenticationLayoutViewController.run$lambda$0$0$0$1$0(this.f$0, (Exception) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SSOViewKt.SSOView(ssoViewModel, function1, (Function1) objRememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$0$0$0(AuthenticationLayoutViewController authenticationLayoutViewController, AuthenticationResultInfo authResultInfo) {
        Intrinsics.checkNotNullParameter(authResultInfo, "authResultInfo");
        Tracer.traceInfo("logged in successfully.", new Object[0]);
        authenticationLayoutViewController.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_AUTHENTICATION, EventNames.EVENT_NAME_USER_AUTHENTICATED_EVENT, null);
        authenticationLayoutViewController.navigateToPinLogin(authResultInfo.getAuthenticationResponse());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$0$1$0(AuthenticationLayoutViewController authenticationLayoutViewController, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AuthenticationLayoutViewController$run$1$1$1$2$1$1(authenticationLayoutViewController, error, null), 3, null);
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(error)) {
            authenticationLayoutViewController.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_UNABLE_TO_LOGIN, "401");
        }
        return Unit.INSTANCE;
    }

    @Subscribe
    public final void onCloseDrawerEvent(CloseDrawerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            int drawerGravity = event.getDrawerGravity();
            if (getDrawerLayout().isDrawerOpen(drawerGravity)) {
                getDrawerLayout().closeDrawer(drawerGravity);
            }
        } catch (Exception e) {
            Tracer.traceError(e, "failed to closeDrawer", new Object[0]);
        }
    }

    private final void navigateToPinLogin(AuthenticationResponse authResponse) {
        Tracer.traceDebug("login success!", new Object[0]);
        Tracer.traceDebug("sessionKey = " + authResponse.sessionKey, new Object[0]);
        getActivityNavigator().setNextUI(PinLoginActivity.class).setEnterTransitionResourceId(R.anim.slide_in_bottom).setExitTransitionResourceId(R.anim.hold).showNextUI();
        ((BaseActivity) this.activity).finishAfterTransition();
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_APPLICATION, "login", null);
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.Delegate
    public void displayLoginError(String errorMessage, DialogInterface.OnDismissListener dismissListener, String customTitle) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(customTitle, "customTitle");
        this.appDialog.displayAlertViewController(ErrorAlertViewFactory.create(this.activity, ErrorAlertType.Login, customTitle, errorMessage, this.appDialog), dismissListener);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_UNABLE_TO_LOGIN, null);
        if (StringsKt.contains((CharSequence) errorMessage, (CharSequence) "Invalid user name or password", true)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_INVALID_USER_NAME_PASSWORD, null);
        }
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.Delegate
    public void displayError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.appDialog.displayError(error, error.getLocalizedMessage());
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(error)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_UNABLE_TO_LOGIN, "401");
        }
    }
}
