package com.cccis.cccone.app.startup;

import android.app.Activity;
import android.view.View;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.databinding.ActivityAppStartupLayoutBinding;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationService;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.views.authentication.LoginActivity;
import com.cccis.cccone.views.authentication.pinCode.PinLoginActivity;
import com.cccis.cccone.views.intro.IntroView;
import com.cccis.cccone.views.intro.IntroductionViewController;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.UINavigator;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppStartupViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010C\u001a\u00020D2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010E\u001a\u00020DH\u0014J\b\u0010F\u001a\u00020\u000eH\u0002J\b\u0010G\u001a\u00020DH\u0002J\b\u0010H\u001a\u00020DH\u0002J\b\u0010I\u001a\u00020\u000eH\u0002J\b\u0010J\u001a\u00020DH\u0002J\b\u0010K\u001a\u00020DH\u0002J\b\u0010L\u001a\u00020DH\u0002J\b\u0010M\u001a\u00020DH\u0002J\b\u0010N\u001a\u00020DH\u0002J\b\u0010O\u001a\u00020DH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006P"}, d2 = {"Lcom/cccis/cccone/app/startup/AppStartupViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/cccone/app/startup/AppStartupActivity;", "Landroid/view/View;", "Lcom/cccis/cccone/views/intro/IntroductionViewController$IIntroductionDelegate;", "activity", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/cccone/app/startup/AppStartupActivity;Landroid/view/View;)V", "binding", "Lcom/cccis/cccone/databinding/ActivityAppStartupLayoutBinding;", "introductionViewController", "Lcom/cccis/cccone/views/intro/IntroductionViewController;", "isFromLogout", "", "introView", "Lcom/cccis/cccone/views/intro/IntroView;", "getIntroView", "()Lcom/cccis/cccone/views/intro/IntroView;", "navigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "applicationMigrationService", "Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;", "getApplicationMigrationService", "()Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;", "setApplicationMigrationService", "(Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "getAuthenticationService", "()Lcom/cccis/cccone/services/authentication/AuthenticationService;", "setAuthenticationService", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;)V", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "getPasscodeService", "()Lcom/cccis/cccone/services/passcode/PasscodeService;", "setPasscodeService", "(Lcom/cccis/cccone/services/passcode/PasscodeService;)V", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "getApplicationSettingsService", "()Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "setApplicationSettingsService", "(Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "appStartupUtil", "Lcom/cccis/cccone/app/startup/AppStartupUtil;", "getAppStartupUtil", "()Lcom/cccis/cccone/app/startup/AppStartupUtil;", "setAppStartupUtil", "(Lcom/cccis/cccone/app/startup/AppStartupUtil;)V", "preferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "setLogoutExtra", "", "run", "shouldAskNotificationPermission", "acquireNotificationPermissions", "runApplicationMigration", "needToShowIntroScreen", "loadIntroScreens", "loadNextScreen", "loadMainScreen", "loadPinLoginScreen", "loadLoginScreen", "onLoginSelected", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppStartupViewController extends ActivityViewController<AppStartupActivity, View> implements IntroductionViewController.IIntroductionDelegate {
    public static final int $stable = 8;

    @Inject
    public AppStartupUtil appStartupUtil;

    @Inject
    public ApplicationMigrationService applicationMigrationService;

    @Inject
    public ApplicationSettingsService applicationSettingsService;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public AuthenticationService authenticationService;
    private final ActivityAppStartupLayoutBinding binding;
    private IntroductionViewController introductionViewController;
    private boolean isFromLogout;

    @Inject
    public UINavigator navigator;

    @Inject
    public PasscodeService passcodeService;

    @Inject
    public IRFSharedPreferences preferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppStartupViewController(AppStartupActivity activity, View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        ActivityAppStartupLayoutBinding activityAppStartupLayoutBindingBind = ActivityAppStartupLayoutBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(activityAppStartupLayoutBindingBind, "bind(...)");
        this.binding = activityAppStartupLayoutBindingBind;
        view.setVisibility(4);
    }

    public final IntroView getIntroView() {
        IntroView introView = this.binding.introView;
        Intrinsics.checkNotNullExpressionValue(introView, "introView");
        return introView;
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

    public final ApplicationMigrationService getApplicationMigrationService() {
        ApplicationMigrationService applicationMigrationService = this.applicationMigrationService;
        if (applicationMigrationService != null) {
            return applicationMigrationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationMigrationService");
        return null;
    }

    public final void setApplicationMigrationService(ApplicationMigrationService applicationMigrationService) {
        Intrinsics.checkNotNullParameter(applicationMigrationService, "<set-?>");
        this.applicationMigrationService = applicationMigrationService;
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

    public final ApplicationSettingsService getApplicationSettingsService() {
        ApplicationSettingsService applicationSettingsService = this.applicationSettingsService;
        if (applicationSettingsService != null) {
            return applicationSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationSettingsService");
        return null;
    }

    public final void setApplicationSettingsService(ApplicationSettingsService applicationSettingsService) {
        Intrinsics.checkNotNullParameter(applicationSettingsService, "<set-?>");
        this.applicationSettingsService = applicationSettingsService;
    }

    public final AppStartupUtil getAppStartupUtil() {
        AppStartupUtil appStartupUtil = this.appStartupUtil;
        if (appStartupUtil != null) {
            return appStartupUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appStartupUtil");
        return null;
    }

    public final void setAppStartupUtil(AppStartupUtil appStartupUtil) {
        Intrinsics.checkNotNullParameter(appStartupUtil, "<set-?>");
        this.appStartupUtil = appStartupUtil;
    }

    public final IRFSharedPreferences getPreferences() {
        IRFSharedPreferences iRFSharedPreferences = this.preferences;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferences");
        return null;
    }

    public final void setPreferences(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.preferences = iRFSharedPreferences;
    }

    public final void setLogoutExtra(boolean isFromLogout) {
        this.isFromLogout = isFromLogout;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        runApplicationMigration();
        if (needToShowIntroScreen()) {
            loadIntroScreens();
            if (shouldAskNotificationPermission()) {
                acquireNotificationPermissions();
                return;
            }
            return;
        }
        if (shouldAskNotificationPermission()) {
            getPreferences().storeNotificationPermissionAfterStartup(true);
        }
        loadNextScreen();
    }

    private final boolean shouldAskNotificationPermission() {
        boolean zHasPermission = this.permissionManager.hasPermission("android.permission.POST_NOTIFICATIONS");
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        return (zHasPermission || iPermissionManager.isNeverAskAgainPermission("android.permission.POST_NOTIFICATIONS", activity)) ? false : true;
    }

    private final void acquireNotificationPermissions() {
        this.permissionManager.requestPermissions(CollectionsKt.listOf(new PermissionRequestInfo("android.permission.POST_NOTIFICATIONS", AppPermissions.Notification.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE)), 40);
    }

    private final void runApplicationMigration() {
        try {
            getApplicationMigrationService().execute();
        } catch (Exception e) {
            Tracer.traceError(e, "failed to migrate existing credentials", new Object[0]);
        }
    }

    private final boolean needToShowIntroScreen() {
        return (getPasscodeService().passcodeExists() || this.isFromLogout) ? false : true;
    }

    private final void loadIntroScreens() {
        this.view.setVisibility(0);
        getIntroView().setVisibility(0);
        IntroductionViewController introductionViewController = new IntroductionViewController((BaseActivity) this.activity, getIntroView(), this, this);
        this.introductionViewController = introductionViewController;
        Intrinsics.checkNotNull(introductionViewController);
        introductionViewController.execute();
        IntroductionViewController introductionViewController2 = this.introductionViewController;
        Intrinsics.checkNotNull(introductionViewController2);
        addViewController(introductionViewController2);
    }

    private final void loadNextScreen() {
        if (getAppStartupUtil().isLoginRequired()) {
            loadLoginScreen();
        } else if (getAppStartupUtil().isPinLoginRequired()) {
            loadPinLoginScreen();
        } else {
            loadMainScreen();
        }
    }

    private final void loadMainScreen() {
        getNavigator().setNextUI(MainActivity.class).setEnterTransitionResourceId(0).setExitTransitionResourceId(0).showNextUI();
        ((AppStartupActivity) this.activity).finishAfterTransition();
    }

    private final void loadPinLoginScreen() {
        getNavigator().setNextUI(PinLoginActivity.class).setEnterTransitionResourceId(0).setExitTransitionResourceId(0).showNextUI();
        ((AppStartupActivity) this.activity).finishAfterTransition();
        Tracer.traceInfo("Published PinLoginShown event", new Object[0]);
    }

    private final void loadLoginScreen() {
        getNavigator().setNextUI(LoginActivity.class).setEnterTransitionResourceId(0).setExitTransitionResourceId(0).showNextUI();
        ((AppStartupActivity) this.activity).finishAfterTransition();
    }

    @Override // com.cccis.cccone.views.intro.IntroductionViewController.IIntroductionDelegate
    public void onLoginSelected() {
        IntroductionViewController introductionViewController = this.introductionViewController;
        if (introductionViewController != null) {
            introductionViewController.deactivate();
        }
        IntroductionViewController introductionViewController2 = this.introductionViewController;
        if (introductionViewController2 != null) {
            introductionViewController2.dispose();
        }
        this.introductionViewController = null;
        loadNextScreen();
    }
}
