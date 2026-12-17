package com.cccis.cccone.app.startup;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.app.net.interceptors.ApiHeadersInterceptor;
import com.cccis.cccone.app.net.interceptors.SSOApiHeadersInterceptor;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.workfile.IMruSearchTermService;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.squareup.otto.Bus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppStartupController_Factory implements Factory<AuthenticatedAppStartupController> {
    private final Provider<ApiHeadersInterceptor> apiHeadersInterceptorProvider;
    private final Provider<IAppViewModelProvider> appViewModelProvider;
    private final Provider<AppViewModel> appViewModelProvider2;
    private final Provider<AuthenticationResponseProvider> authenticationResponseProvider;
    private final Provider<Context> contextProvider;
    private final Provider<Bus> eventBusProvider;
    private final Provider<IMruSearchTermService> mruSearchTermServiceProvider;
    private final Provider<IMruWorkfilesService> mruWorkfilesServiceProvider;
    private final Provider<IOktaService> oktaServiceProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;
    private final Provider<SSOApiHeadersInterceptor> ssoApiHeadersInterceptorProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private AuthenticatedAppStartupController_Factory(Provider<IAppViewModelProvider> provider, Provider<AppViewModel> provider2, Provider<IMruSearchTermService> provider3, Provider<IMruWorkfilesService> provider4, Provider<UserSettingsService> provider5, Provider<ReferenceDataService> provider6, Provider<ApiHeadersInterceptor> provider7, Provider<SSOApiHeadersInterceptor> provider8, Provider<AuthenticationResponseProvider> provider9, Provider<Context> provider10, Provider<Bus> provider11, Provider<IOktaService> provider12) {
        this.appViewModelProvider = provider;
        this.appViewModelProvider2 = provider2;
        this.mruSearchTermServiceProvider = provider3;
        this.mruWorkfilesServiceProvider = provider4;
        this.userSettingsServiceProvider = provider5;
        this.referenceDataServiceProvider = provider6;
        this.apiHeadersInterceptorProvider = provider7;
        this.ssoApiHeadersInterceptorProvider = provider8;
        this.authenticationResponseProvider = provider9;
        this.contextProvider = provider10;
        this.eventBusProvider = provider11;
        this.oktaServiceProvider = provider12;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AuthenticatedAppStartupController get() {
        return newInstance(this.appViewModelProvider.get(), this.appViewModelProvider2.get(), this.mruSearchTermServiceProvider.get(), this.mruWorkfilesServiceProvider.get(), this.userSettingsServiceProvider.get(), this.referenceDataServiceProvider.get(), this.apiHeadersInterceptorProvider.get(), this.ssoApiHeadersInterceptorProvider.get(), this.authenticationResponseProvider.get(), this.contextProvider.get(), this.eventBusProvider.get(), this.oktaServiceProvider.get());
    }

    public static AuthenticatedAppStartupController_Factory create(Provider<IAppViewModelProvider> provider, Provider<AppViewModel> provider2, Provider<IMruSearchTermService> provider3, Provider<IMruWorkfilesService> provider4, Provider<UserSettingsService> provider5, Provider<ReferenceDataService> provider6, Provider<ApiHeadersInterceptor> provider7, Provider<SSOApiHeadersInterceptor> provider8, Provider<AuthenticationResponseProvider> provider9, Provider<Context> provider10, Provider<Bus> provider11, Provider<IOktaService> provider12) {
        return new AuthenticatedAppStartupController_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static AuthenticatedAppStartupController newInstance(IAppViewModelProvider iAppViewModelProvider, AppViewModel appViewModel, IMruSearchTermService iMruSearchTermService, IMruWorkfilesService iMruWorkfilesService, UserSettingsService userSettingsService, ReferenceDataService referenceDataService, ApiHeadersInterceptor apiHeadersInterceptor, SSOApiHeadersInterceptor sSOApiHeadersInterceptor, AuthenticationResponseProvider authenticationResponseProvider, Context context, Bus bus, IOktaService iOktaService) {
        return new AuthenticatedAppStartupController(iAppViewModelProvider, appViewModel, iMruSearchTermService, iMruWorkfilesService, userSettingsService, referenceDataService, apiHeadersInterceptor, sSOApiHeadersInterceptor, authenticationResponseProvider, context, bus, iOktaService);
    }
}
