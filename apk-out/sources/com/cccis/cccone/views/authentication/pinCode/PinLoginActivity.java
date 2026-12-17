package com.cccis.cccone.views.authentication.pinCode;

import android.os.Build;
import android.os.Bundle;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinLoginActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020 H\u0014J\b\u0010$\u001a\u00020 H\u0014J\b\u0010%\u001a\u00020 H\u0014J\u0010\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\"H\u0014J\u0010\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0014J\u0010\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/authentication/pinCode/PinLoginActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "publishesLocationPermissionRequests", "", "getPublishesLocationPermissionRequests", "()Z", "pinCodeNavigationViewController", "Lcom/cccis/cccone/views/authentication/pinCode/PinCodeNavigationViewController;", "isShowingBiometricSetup", "setShowingBiometricSetup", "(Z)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "preferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "getPermissionManager", "()Lcom/cccis/framework/core/android/security/IPermissionManager;", "setPermissionManager", "(Lcom/cccis/framework/core/android/security/IPermissionManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", "onSaveInstanceState", "outState", "onRestoreInstanceState", "applyDisplayCutoutFix", "rootView", "Landroid/view/View;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PinLoginActivity extends BaseRFActivity {
    public static final int $stable = 8;

    @Inject
    public Bus eventBus;
    private boolean isShowingBiometricSetup;

    @Inject
    public IPermissionManager permissionManager;
    private PinCodeNavigationViewController pinCodeNavigationViewController;

    @Inject
    public IRFSharedPreferences preferences;
    private final boolean publishesLocationPermissionRequests;

    @Override // com.cccis.cccone.app.BaseRFActivity
    protected boolean getPublishesLocationPermissionRequests() {
        return this.publishesLocationPermissionRequests;
    }

    /* JADX INFO: renamed from: isShowingBiometricSetup, reason: from getter */
    public final boolean getIsShowingBiometricSetup() {
        return this.isShowingBiometricSetup;
    }

    public final void setShowingBiometricSetup(boolean z) {
        this.isShowingBiometricSetup = z;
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
        PinLoginActivity pinLoginActivity = this;
        PinCodeNavigationViewController pinCodeNavigationViewController = null;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.activity_pin_login, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        PinCodeNavigationViewController pinCodeNavigationViewController2 = new PinCodeNavigationViewController(pinLoginActivity, viewInflate);
        this.pinCodeNavigationViewController = pinCodeNavigationViewController2;
        pinCodeNavigationViewController2.execute();
        PinCodeNavigationViewController pinCodeNavigationViewController3 = this.pinCodeNavigationViewController;
        if (pinCodeNavigationViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeNavigationViewController");
            pinCodeNavigationViewController3 = null;
        }
        PinCodeViewController.Companion factory = PinCodeViewController.INSTANCE;
        PinCodeNavigationViewController pinCodeNavigationViewController4 = this.pinCodeNavigationViewController;
        if (pinCodeNavigationViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeNavigationViewController");
            pinCodeNavigationViewController4 = null;
        }
        pinCodeNavigationViewController3.pushViewController(factory.createInstance(pinLoginActivity, pinCodeNavigationViewController4));
        PinCodeNavigationViewController pinCodeNavigationViewController5 = this.pinCodeNavigationViewController;
        if (pinCodeNavigationViewController5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeNavigationViewController");
        } else {
            pinCodeNavigationViewController = pinCodeNavigationViewController5;
        }
        View view = pinCodeNavigationViewController.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        applyDisplayCutoutFix(view);
        setContentView(view);
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.grey68, true);
        if (getPreferences().getNotificationPermissionAfterStartup()) {
            getPermissionManager().requestPermissions(CollectionsKt.listOf(new PermissionRequestInfo("android.permission.POST_NOTIFICATIONS", AppPermissions.Notification.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE)), 40);
            getPreferences().clearNotificationPermissionAfterStartup();
        }
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        getEventBus().post(PinLoginShown.INSTANCE);
        PinCodeNavigationViewController pinCodeNavigationViewController = this.pinCodeNavigationViewController;
        if (pinCodeNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeNavigationViewController");
            pinCodeNavigationViewController = null;
        }
        pinCodeNavigationViewController.onResume();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        PinCodeNavigationViewController pinCodeNavigationViewController = this.pinCodeNavigationViewController;
        if (pinCodeNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinCodeNavigationViewController");
            pinCodeNavigationViewController = null;
        }
        pinCodeNavigationViewController.onPause();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        PinCodeNavigationViewController pinCodeNavigationViewController = this.pinCodeNavigationViewController;
        if (pinCodeNavigationViewController != null) {
            if (pinCodeNavigationViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeNavigationViewController");
                pinCodeNavigationViewController = null;
            }
            pinCodeNavigationViewController.dispose();
        }
        super.onDestroy();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("IS_SHOWING_SETUP", this.isShowingBiometricSetup);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        this.isShowingBiometricSetup = savedInstanceState.getBoolean("IS_SHOWING_SETUP", false);
    }

    private final void applyDisplayCutoutFix(View rootView) {
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinLoginActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return PinLoginActivity.applyDisplayCutoutFix$lambda$0(this.f$0, view, windowInsets);
                }
            });
        }
    }

    static final WindowInsets applyDisplayCutoutFix$lambda$0(PinLoginActivity pinLoginActivity, View view, WindowInsets insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        FrameLayout frameLayout = (FrameLayout) pinLoginActivity.findViewById(R.id.pinLoginRoot);
        DisplayCutout displayCutout = insets.getDisplayCutout();
        if (displayCutout != null && displayCutout.getSafeInsetTop() > 0 && frameLayout != null) {
            frameLayout.setPadding(frameLayout.getPaddingLeft(), displayCutout.getSafeInsetTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        }
        return insets;
    }
}
