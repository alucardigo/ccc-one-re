package com.cccis.framework.core.android.configuration;

import com.cccis.framework.core.common.caching.ISecureFileSystemCache;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ApplicationSettingsServiceImpl_Factory implements Factory<ApplicationSettingsServiceImpl> {
    private final Provider<ISecureFileSystemCache<?>> secureFileSystemCacheProvider;

    private ApplicationSettingsServiceImpl_Factory(Provider<ISecureFileSystemCache<?>> provider) {
        this.secureFileSystemCacheProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ApplicationSettingsServiceImpl get() {
        return newInstance(this.secureFileSystemCacheProvider.get());
    }

    public static ApplicationSettingsServiceImpl_Factory create(Provider<ISecureFileSystemCache<?>> provider) {
        return new ApplicationSettingsServiceImpl_Factory(provider);
    }

    public static ApplicationSettingsServiceImpl newInstance(ISecureFileSystemCache<?> iSecureFileSystemCache) {
        return new ApplicationSettingsServiceImpl(iSecureFileSystemCache);
    }
}
