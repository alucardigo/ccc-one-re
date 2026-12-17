package com.cccis.cccone.app;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.rfmobilex.error.ApplicationClientInfo;
import com.cccis.cccone.rfmobilex.error.ApplicationPermissionSet;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideApplicationClientInfoFactory implements Factory<ApplicationClientInfo> {
    private final Provider<ClientInfo> clientInfoProvider;
    private final Provider<ApplicationPermissionSet> permissionSetProvider;

    private AppModule_Companion_ProvideApplicationClientInfoFactory(Provider<ClientInfo> provider, Provider<ApplicationPermissionSet> provider2) {
        this.clientInfoProvider = provider;
        this.permissionSetProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ApplicationClientInfo get() {
        return provideApplicationClientInfo(this.clientInfoProvider.get(), this.permissionSetProvider.get());
    }

    public static AppModule_Companion_ProvideApplicationClientInfoFactory create(Provider<ClientInfo> provider, Provider<ApplicationPermissionSet> provider2) {
        return new AppModule_Companion_ProvideApplicationClientInfoFactory(provider, provider2);
    }

    public static ApplicationClientInfo provideApplicationClientInfo(ClientInfo clientInfo, ApplicationPermissionSet applicationPermissionSet) {
        return (ApplicationClientInfo) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideApplicationClientInfo(clientInfo, applicationPermissionSet));
    }
}
