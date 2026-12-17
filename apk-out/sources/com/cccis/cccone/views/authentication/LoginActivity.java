package com.cccis.cccone.views.authentication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.startup.AuthenticationLayoutViewDelegate;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoginActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0014J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0019H\u0014J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/authentication/LoginActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "publishesLocationPermissionRequests", "", "getPublishesLocationPermissionRequests", "()Z", "authenticationLayoutViewController", "Lcom/cccis/cccone/views/authentication/AuthenticationLayoutViewController;", "preferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "getPermissionManager", "()Lcom/cccis/framework/core/android/security/IPermissionManager;", "setPermissionManager", "(Lcom/cccis/framework/core/android/security/IPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoginActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private AuthenticationLayoutViewController authenticationLayoutViewController;

    @Inject
    public IPermissionManager permissionManager;

    @Inject
    public IRFSharedPreferences preferences;
    private final boolean publishesLocationPermissionRequests;

    @Override // com.cccis.cccone.app.BaseRFActivity
    protected boolean getPublishesLocationPermissionRequests() {
        return this.publishesLocationPermissionRequests;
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

    public final IPermissionManager getPermissionManager() {
        IPermissionManager iPermissionManager = this.permissionManager;
        if (iPermissionManager != null) {
            return iPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionManager");
        return null;
    }

    public final void setPermissionManager(IPermissionManager iPermissionManager) {
        Intrinsics.checkNotNullParameter(iPermissionManager, "<set-?>");
        this.permissionManager = iPermissionManager;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AuthenticationLayoutViewController authenticationLayoutViewController = null;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.activity_login_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        AuthenticationLayoutViewController authenticationLayoutViewController2 = new AuthenticationLayoutViewController(this, viewInflate, new AuthenticationLayoutViewDelegate());
        this.authenticationLayoutViewController = authenticationLayoutViewController2;
        authenticationLayoutViewController2.execute();
        AuthenticationLayoutViewController authenticationLayoutViewController3 = this.authenticationLayoutViewController;
        if (authenticationLayoutViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationLayoutViewController");
            authenticationLayoutViewController3 = null;
        }
        addDisposable(authenticationLayoutViewController3);
        AuthenticationLayoutViewController authenticationLayoutViewController4 = this.authenticationLayoutViewController;
        if (authenticationLayoutViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationLayoutViewController");
        } else {
            authenticationLayoutViewController = authenticationLayoutViewController4;
        }
        setContentView(authenticationLayoutViewController.getView());
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.grey68, true);
        if (getPreferences().getNotificationPermissionAfterStartup()) {
            getPermissionManager().requestPermissions(CollectionsKt.listOf(new PermissionRequestInfo("android.permission.POST_NOTIFICATIONS", AppPermissions.Notification.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE)), 40);
            getPreferences().clearNotificationPermissionAfterStartup();
        }
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        AuthenticationLayoutViewController authenticationLayoutViewController = this.authenticationLayoutViewController;
        if (authenticationLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationLayoutViewController");
            authenticationLayoutViewController = null;
        }
        authenticationLayoutViewController.onResume();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        AuthenticationLayoutViewController authenticationLayoutViewController = this.authenticationLayoutViewController;
        if (authenticationLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationLayoutViewController");
            authenticationLayoutViewController = null;
        }
        authenticationLayoutViewController.onPause();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        AuthenticationLayoutViewController authenticationLayoutViewController = this.authenticationLayoutViewController;
        if (authenticationLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationLayoutViewController");
            authenticationLayoutViewController = null;
        }
        authenticationLayoutViewController.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        AuthenticationLayoutViewController authenticationLayoutViewController = this.authenticationLayoutViewController;
        if (authenticationLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationLayoutViewController");
            authenticationLayoutViewController = null;
        }
        authenticationLayoutViewController.onRestoreInstanceState(savedInstanceState);
    }
}
