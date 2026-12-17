package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro;

import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FastPhotoIntroActivity_MembersInjector implements MembersInjector<FastPhotoIntroActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private FastPhotoIntroActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<UserSettingsService> provider5) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.userSettingsServiceProvider = provider5;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(FastPhotoIntroActivity fastPhotoIntroActivity) {
        BaseActivity_MembersInjector.injectAppDialog(fastPhotoIntroActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(fastPhotoIntroActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(fastPhotoIntroActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(fastPhotoIntroActivity, this.analyticsServiceProvider.get());
        injectUserSettingsService(fastPhotoIntroActivity, this.userSettingsServiceProvider.get());
    }

    public static MembersInjector<FastPhotoIntroActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<UserSettingsService> provider5) {
        return new FastPhotoIntroActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectUserSettingsService(FastPhotoIntroActivity fastPhotoIntroActivity, UserSettingsService userSettingsService) {
        fastPhotoIntroActivity.userSettingsService = userSettingsService;
    }
}
