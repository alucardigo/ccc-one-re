package com.cccis.cccone.app;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvidesDefaultCredentialSharedPrefsFactory implements Factory<SharedPreferences> {
    private final Provider<Context> contextProvider;

    private AppModule_Companion_ProvidesDefaultCredentialSharedPrefsFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SharedPreferences get() {
        return providesDefaultCredentialSharedPrefs(this.contextProvider.get());
    }

    public static AppModule_Companion_ProvidesDefaultCredentialSharedPrefsFactory create(Provider<Context> provider) {
        return new AppModule_Companion_ProvidesDefaultCredentialSharedPrefsFactory(provider);
    }

    public static SharedPreferences providesDefaultCredentialSharedPrefs(Context context) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providesDefaultCredentialSharedPrefs(context));
    }
}
