package com.cccis.cccone.permissions;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PermissionUtil_Factory implements Factory<PermissionUtil> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<AuthorizationService> authorizationServiceProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<IKPIPermissionsHelper> kpiPermissionsHelperProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;

    private PermissionUtil_Factory(Provider<AuthorizationService> provider, Provider<IClientFeatureService> provider2, Provider<IKPIPermissionsHelper> provider3, Provider<ReferenceDataService> provider4, Provider<AppViewModel> provider5) {
        this.authorizationServiceProvider = provider;
        this.clientFeatureServiceProvider = provider2;
        this.kpiPermissionsHelperProvider = provider3;
        this.referenceDataServiceProvider = provider4;
        this.appViewModelProvider = provider5;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PermissionUtil get() {
        return newInstance(this.authorizationServiceProvider.get(), this.clientFeatureServiceProvider.get(), this.kpiPermissionsHelperProvider.get(), this.referenceDataServiceProvider.get(), this.appViewModelProvider.get());
    }

    public static PermissionUtil_Factory create(Provider<AuthorizationService> provider, Provider<IClientFeatureService> provider2, Provider<IKPIPermissionsHelper> provider3, Provider<ReferenceDataService> provider4, Provider<AppViewModel> provider5) {
        return new PermissionUtil_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static PermissionUtil newInstance(AuthorizationService authorizationService, IClientFeatureService iClientFeatureService, IKPIPermissionsHelper iKPIPermissionsHelper, ReferenceDataService referenceDataService, AppViewModel appViewModel) {
        return new PermissionUtil(authorizationService, iClientFeatureService, iKPIPermissionsHelper, referenceDataService, appViewModel);
    }
}
