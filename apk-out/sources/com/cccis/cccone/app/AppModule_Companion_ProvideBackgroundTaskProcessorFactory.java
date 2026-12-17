package com.cccis.cccone.app;

import android.app.Application;
import com.cccis.core.android.tasks.IBackgroundTaskProcessorFactory;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppModule_Companion_ProvideBackgroundTaskProcessorFactory implements Factory<IBackgroundTaskProcessorFactory> {
    private final Provider<Application> appProvider;

    private AppModule_Companion_ProvideBackgroundTaskProcessorFactory(Provider<Application> provider) {
        this.appProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IBackgroundTaskProcessorFactory get() {
        return provideBackgroundTaskProcessor(this.appProvider.get());
    }

    public static AppModule_Companion_ProvideBackgroundTaskProcessorFactory create(Provider<Application> provider) {
        return new AppModule_Companion_ProvideBackgroundTaskProcessorFactory(provider);
    }

    public static IBackgroundTaskProcessorFactory provideBackgroundTaskProcessor(Application application) {
        return (IBackgroundTaskProcessorFactory) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideBackgroundTaskProcessor(application));
    }
}
