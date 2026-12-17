package com.cccis.cccone.views.home.home_main.quickNav;

import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class QuickNavNewViewModel_Factory implements Factory<QuickNavNewViewModel> {
    private final Provider<QuickNavItemModelFactory> itemModelFactoryProvider;
    private final Provider<IKPIPermissionsHelper> kpiPermissionsHelperProvider;
    private final Provider<PermissionUtil> permissionUtilProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private QuickNavNewViewModel_Factory(Provider<QuickNavItemModelFactory> provider, Provider<IKPIPermissionsHelper> provider2, Provider<UserSettingsService> provider3, Provider<PermissionUtil> provider4) {
        this.itemModelFactoryProvider = provider;
        this.kpiPermissionsHelperProvider = provider2;
        this.userSettingsServiceProvider = provider3;
        this.permissionUtilProvider = provider4;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public QuickNavNewViewModel get() {
        return newInstance(this.itemModelFactoryProvider.get(), this.kpiPermissionsHelperProvider.get(), this.userSettingsServiceProvider.get(), this.permissionUtilProvider.get());
    }

    public static QuickNavNewViewModel_Factory create(Provider<QuickNavItemModelFactory> provider, Provider<IKPIPermissionsHelper> provider2, Provider<UserSettingsService> provider3, Provider<PermissionUtil> provider4) {
        return new QuickNavNewViewModel_Factory(provider, provider2, provider3, provider4);
    }

    public static QuickNavNewViewModel newInstance(QuickNavItemModelFactory quickNavItemModelFactory, IKPIPermissionsHelper iKPIPermissionsHelper, UserSettingsService userSettingsService, PermissionUtil permissionUtil) {
        return new QuickNavNewViewModel(quickNavItemModelFactory, iKPIPermissionsHelper, userSettingsService, permissionUtil);
    }
}
