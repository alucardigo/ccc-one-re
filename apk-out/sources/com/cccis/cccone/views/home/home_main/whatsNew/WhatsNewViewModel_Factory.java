package com.cccis.cccone.views.home.home_main.whatsNew;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WhatsNewViewModel_Factory implements Factory<WhatsNewViewModel> {
    private final Provider<AppViewModel> appVMProvider;
    private final Provider<BuildSheetUtil> buildSheetUtilProvider;
    private final Provider<PermissionUtil> permissionUtilProvider;

    private WhatsNewViewModel_Factory(Provider<AppViewModel> provider, Provider<BuildSheetUtil> provider2, Provider<PermissionUtil> provider3) {
        this.appVMProvider = provider;
        this.buildSheetUtilProvider = provider2;
        this.permissionUtilProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WhatsNewViewModel get() {
        return newInstance(this.appVMProvider.get(), this.buildSheetUtilProvider.get(), this.permissionUtilProvider.get());
    }

    public static WhatsNewViewModel_Factory create(Provider<AppViewModel> provider, Provider<BuildSheetUtil> provider2, Provider<PermissionUtil> provider3) {
        return new WhatsNewViewModel_Factory(provider, provider2, provider3);
    }

    public static WhatsNewViewModel newInstance(AppViewModel appViewModel, BuildSheetUtil buildSheetUtil, PermissionUtil permissionUtil) {
        return new WhatsNewViewModel(appViewModel, buildSheetUtil, permissionUtil);
    }
}
