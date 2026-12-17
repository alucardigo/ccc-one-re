package com.cccis.cccone.views.fastId;

import android.view.View;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.constants.SharedStateKeys;
import com.cccis.cccone.views.fastId.intro.FastIdIntroActivity;
import com.cccis.cccone.views.fastId.scanner.FastIdScannerActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.UINavigator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/fastId/FastIdViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "run", "", "navToScanner", "navToIntro", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdViewController extends ActivityViewController<BaseActivity, View> {
    public static final int $stable = 8;

    @Inject
    public SharedStateManager sharedStateManager;

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public UserSettingsService userSettingsService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastIdViewController(BaseActivity activity) {
        super(activity, new View(activity));
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final UINavigator getUiNavigator() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
    }

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    public final SharedStateManager getSharedStateManager() {
        SharedStateManager sharedStateManager = this.sharedStateManager;
        if (sharedStateManager != null) {
            return sharedStateManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStateManager");
        return null;
    }

    public final void setSharedStateManager(SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(sharedStateManager, "<set-?>");
        this.sharedStateManager = sharedStateManager;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        Object setting = getUserSettingsService().getSetting(SettingKeys.User.DidShowFastIdIntro, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        if (!((Boolean) setting).booleanValue()) {
            navToIntro();
        } else {
            navToScanner();
        }
    }

    private final void navToScanner() {
        getUiNavigator().setNextUI(FastIdScannerActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_bottom).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom).showNextUI();
    }

    private final void navToIntro() {
        getSharedStateManager().setItem(SharedStateKeys.FastIdIntroIsFirstTimeStateKey, true);
        getUiNavigator().setNextUI(FastIdIntroActivity.class).setExitTransitionResourceId(R.anim.hold).setEnterTransitionResourceId(R.anim.slide_in_bottom).setSubsequentTransitions(R.anim.hold, R.anim.slide_out_bottom).showNextUI();
    }
}
