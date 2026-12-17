package com.cccis.cccone.views.home.home_main.quickNav;

import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class QuickNavItemModelFactory_Factory implements Factory<QuickNavItemModelFactory> {
    private final Provider<PermissionUtil> permissionUtilProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private QuickNavItemModelFactory_Factory(Provider<PermissionUtil> provider, Provider<UserSettingsService> provider2) {
        this.permissionUtilProvider = provider;
        this.userSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public QuickNavItemModelFactory get() {
        return newInstance(this.permissionUtilProvider.get(), this.userSettingsServiceProvider.get());
    }

    public static QuickNavItemModelFactory_Factory create(Provider<PermissionUtil> provider, Provider<UserSettingsService> provider2) {
        return new QuickNavItemModelFactory_Factory(provider, provider2);
    }

    public static QuickNavItemModelFactory newInstance(PermissionUtil permissionUtil, UserSettingsService userSettingsService) {
        return new QuickNavItemModelFactory(permissionUtil, userSettingsService);
    }
}
