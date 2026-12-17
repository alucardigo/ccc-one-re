package com.cccis.cccone.xrfmobile;

import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AuthenticatedAppComponentFactory_Factory implements Factory<AuthenticatedAppComponentFactory> {
    private final Provider<BitmapCache> bitmapCacheProvider;
    private final Provider<PermissionUtil> permissionsUtilProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;
    private final Provider<SecureBitmapCache> secureBitmapCacheProvider;
    private final Provider<IWorkfileSearchService> workfileSearchServiceProvider;

    private AuthenticatedAppComponentFactory_Factory(Provider<IWorkfileSearchService> provider, Provider<ReferenceDataService> provider2, Provider<PermissionUtil> provider3, Provider<BitmapCache> provider4, Provider<SecureBitmapCache> provider5) {
        this.workfileSearchServiceProvider = provider;
        this.referenceDataServiceProvider = provider2;
        this.permissionsUtilProvider = provider3;
        this.bitmapCacheProvider = provider4;
        this.secureBitmapCacheProvider = provider5;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AuthenticatedAppComponentFactory get() {
        return newInstance(this.workfileSearchServiceProvider.get(), this.referenceDataServiceProvider.get(), this.permissionsUtilProvider.get(), this.bitmapCacheProvider.get(), this.secureBitmapCacheProvider.get());
    }

    public static AuthenticatedAppComponentFactory_Factory create(Provider<IWorkfileSearchService> provider, Provider<ReferenceDataService> provider2, Provider<PermissionUtil> provider3, Provider<BitmapCache> provider4, Provider<SecureBitmapCache> provider5) {
        return new AuthenticatedAppComponentFactory_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static AuthenticatedAppComponentFactory newInstance(IWorkfileSearchService iWorkfileSearchService, ReferenceDataService referenceDataService, PermissionUtil permissionUtil, BitmapCache bitmapCache, SecureBitmapCache secureBitmapCache) {
        return new AuthenticatedAppComponentFactory(iWorkfileSearchService, referenceDataService, permissionUtil, bitmapCache, secureBitmapCache);
    }
}
