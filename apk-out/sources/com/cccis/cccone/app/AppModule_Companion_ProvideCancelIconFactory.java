package com.cccis.cccone.app;

import android.app.Application;
import android.graphics.Bitmap;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideCancelIconFactory implements Factory<Bitmap> {
    private final Provider<Application> appProvider;

    private AppModule_Companion_ProvideCancelIconFactory(Provider<Application> provider) {
        this.appProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Bitmap get() {
        return provideCancelIcon(this.appProvider.get());
    }

    public static AppModule_Companion_ProvideCancelIconFactory create(Provider<Application> provider) {
        return new AppModule_Companion_ProvideCancelIconFactory(provider);
    }

    public static Bitmap provideCancelIcon(Application application) {
        return (Bitmap) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCancelIcon(application));
    }
}
