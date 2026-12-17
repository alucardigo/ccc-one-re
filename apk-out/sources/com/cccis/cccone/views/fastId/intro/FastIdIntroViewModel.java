package com.cccis.cccone.views.fastId.intro;

import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.constants.SharedStateKeys;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ViewController;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdIntroViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewModel;", "", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "<init>", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "didRun", "", "isFirstTime", "()Z", "setFirstTime", "(Z)V", "viewControllers", "", "Lcom/cccis/framework/ui/android/ViewController;", "getViewControllers", "()Ljava/util/List;", "setViewControllers", "(Ljava/util/List;)V", "onFastIdIntroWasShown", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdIntroViewModel {
    public static final int $stable = 8;
    private boolean didRun;
    private boolean isFirstTime;
    private final UserSettingsService userSettingsService;
    private List<? extends ViewController<?>> viewControllers;

    @Inject
    public FastIdIntroViewModel(UserSettingsService userSettingsService, SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(sharedStateManager, "sharedStateManager");
        this.userSettingsService = userSettingsService;
        this.isFirstTime = true;
        Object setting = userSettingsService.getSetting(SettingKeys.User.DidShowFastIdIntro, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        this.didRun = ((Boolean) setting).booleanValue();
        Object item = sharedStateManager.getItem(SharedStateKeys.FastIdIntroIsFirstTimeStateKey, true);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        this.isFirstTime = ((Boolean) item).booleanValue();
    }

    /* JADX INFO: renamed from: isFirstTime, reason: from getter */
    public final boolean getIsFirstTime() {
        return this.isFirstTime;
    }

    public final void setFirstTime(boolean z) {
        this.isFirstTime = z;
    }

    public final List<ViewController<?>> getViewControllers() {
        return this.viewControllers;
    }

    public final void setViewControllers(List<? extends ViewController<?>> list) {
        this.viewControllers = list;
    }

    public final void onFastIdIntroWasShown() {
        this.didRun = true;
        this.userSettingsService.setSetting(SettingKeys.User.DidShowFastIdIntro, true);
    }
}
