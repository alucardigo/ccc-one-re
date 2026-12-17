package com.cccis.cccone.modules.authentication;

import com.cccis.framework.core.android.objectModel.IdmErrorCodes;
import com.cccis.framework.core.android.objectModel.OamErrorCodes;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticationErrorFactory_Factory implements Factory<AuthenticationErrorFactory> {
    private final Provider<IdmErrorCodes> idmErrorCodesProvider;
    private final Provider<OamErrorCodes> oamErrorCodesProvider;

    private AuthenticationErrorFactory_Factory(Provider<IdmErrorCodes> provider, Provider<OamErrorCodes> provider2) {
        this.idmErrorCodesProvider = provider;
        this.oamErrorCodesProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AuthenticationErrorFactory get() {
        AuthenticationErrorFactory authenticationErrorFactoryNewInstance = newInstance();
        AuthenticationErrorFactory_MembersInjector.injectIdmErrorCodes(authenticationErrorFactoryNewInstance, this.idmErrorCodesProvider.get());
        AuthenticationErrorFactory_MembersInjector.injectOamErrorCodes(authenticationErrorFactoryNewInstance, this.oamErrorCodesProvider.get());
        return authenticationErrorFactoryNewInstance;
    }

    public static AuthenticationErrorFactory_Factory create(Provider<IdmErrorCodes> provider, Provider<OamErrorCodes> provider2) {
        return new AuthenticationErrorFactory_Factory(provider, provider2);
    }

    public static AuthenticationErrorFactory newInstance() {
        return new AuthenticationErrorFactory();
    }
}
