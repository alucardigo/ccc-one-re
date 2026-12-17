package com.cccis.cccone.app;

import com.cccis.cccone.services.calendar.CalendarRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticatedAppModule_Companion_ProvideCalendarRestApiFactory implements Factory<CalendarRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private AuthenticatedAppModule_Companion_ProvideCalendarRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CalendarRestApi get() {
        return provideCalendarRestApi(this.retrofitProvider.get());
    }

    public static AuthenticatedAppModule_Companion_ProvideCalendarRestApiFactory create(Provider<Retrofit> provider) {
        return new AuthenticatedAppModule_Companion_ProvideCalendarRestApiFactory(provider);
    }

    public static CalendarRestApi provideCalendarRestApi(Retrofit retrofit) {
        return (CalendarRestApi) Preconditions.checkNotNullFromProvides(AuthenticatedAppModule.INSTANCE.provideCalendarRestApi(retrofit));
    }
}
