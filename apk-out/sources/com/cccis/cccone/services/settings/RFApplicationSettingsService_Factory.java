package com.cccis.cccone.services.settings;

import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RFApplicationSettingsService_Factory implements Factory<RFApplicationSettingsService> {
    private final Provider<SecureFileSystemCache<?>> fsCacheProvider;

    private RFApplicationSettingsService_Factory(Provider<SecureFileSystemCache<?>> provider) {
        this.fsCacheProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RFApplicationSettingsService get() {
        return newInstance(this.fsCacheProvider.get());
    }

    public static RFApplicationSettingsService_Factory create(Provider<SecureFileSystemCache<?>> provider) {
        return new RFApplicationSettingsService_Factory(provider);
    }

    public static RFApplicationSettingsService newInstance(SecureFileSystemCache<?> secureFileSystemCache) {
        return new RFApplicationSettingsService(secureFileSystemCache);
    }
}
