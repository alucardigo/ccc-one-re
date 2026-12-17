package com.cccis.cccone.views.authentication.pinCode;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.sso.IOktaService;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PinCodeViewModel_Factory implements Factory<PinCodeViewModel> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<IAuthenticationErrorFactory> authenticationErrorFactoryProvider;
    private final Provider<AuthenticationRequestFactory> authenticationRequestFactoryProvider;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<AuthenticationService> authenticationServiceProvider;
    private final Provider<Biometrics> biometricsProvider;
    private final Provider<ClientInfo> clientInfoProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IOktaService> oktaServiceProvider;
    private final Provider<PasscodeService> passcodeServiceProvider;

    private PinCodeViewModel_Factory(Provider<AuthenticationService> provider, Provider<IAuthenticationErrorFactory> provider2, Provider<AuthenticationResponseProvider> provider3, Provider<PasscodeService> provider4, Provider<Biometrics> provider5, Provider<Bus> provider6, Provider<AppViewModel> provider7, Provider<ClientInfo> provider8, Provider<IOktaService> provider9, Provider<Context> provider10, Provider<AuthenticationRequestFactory> provider11) {
        this.authenticationServiceProvider = provider;
        this.authenticationErrorFactoryProvider = provider2;
        this.authenticationResponseProvider = provider3;
        this.passcodeServiceProvider = provider4;
        this.biometricsProvider = provider5;
        this.eventBusProvider = provider6;
        this.appViewModelProvider = provider7;
        this.clientInfoProvider = provider8;
        this.oktaServiceProvider = provider9;
        this.contextProvider = provider10;
        this.authenticationRequestFactoryProvider = provider11;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public PinCodeViewModel get() {
        return newInstance(this.authenticationServiceProvider.get(), this.authenticationErrorFactoryProvider.get(), this.authenticationResponseProvider.get(), this.passcodeServiceProvider.get(), this.biometricsProvider.get(), this.eventBusProvider.get(), this.appViewModelProvider.get(), this.clientInfoProvider.get(), this.oktaServiceProvider.get(), this.contextProvider.get(), this.authenticationRequestFactoryProvider.get());
    }

    public static PinCodeViewModel_Factory create(Provider<AuthenticationService> provider, Provider<IAuthenticationErrorFactory> provider2, Provider<AuthenticationResponseProvider> provider3, Provider<PasscodeService> provider4, Provider<Biometrics> provider5, Provider<Bus> provider6, Provider<AppViewModel> provider7, Provider<ClientInfo> provider8, Provider<IOktaService> provider9, Provider<Context> provider10, Provider<AuthenticationRequestFactory> provider11) {
        return new PinCodeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static PinCodeViewModel newInstance(AuthenticationService authenticationService, IAuthenticationErrorFactory iAuthenticationErrorFactory, AuthenticationResponseProvider authenticationResponseProvider, PasscodeService passcodeService, Biometrics biometrics, Bus bus, AppViewModel appViewModel, ClientInfo clientInfo, IOktaService iOktaService, Context context, AuthenticationRequestFactory authenticationRequestFactory) {
        return new PinCodeViewModel(authenticationService, iAuthenticationErrorFactory, authenticationResponseProvider, passcodeService, biometrics, bus, appViewModel, clientInfo, iOktaService, context, authenticationRequestFactory);
    }
}
