package com.cccis.cccone.views;

import androidx.lifecycle.Lifecycle;
import com.cccis.framework.ui.android.BaseActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityCoreModule_Companion_ProvideActivityLifecycleFactory implements Factory<Lifecycle> {
    private final Provider<BaseActivity> activityProvider;

    private ActivityCoreModule_Companion_ProvideActivityLifecycleFactory(Provider<BaseActivity> provider) {
        this.activityProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Lifecycle get() {
        return provideActivityLifecycle(this.activityProvider.get());
    }

    public static ActivityCoreModule_Companion_ProvideActivityLifecycleFactory create(Provider<BaseActivity> provider) {
        return new ActivityCoreModule_Companion_ProvideActivityLifecycleFactory(provider);
    }

    public static Lifecycle provideActivityLifecycle(BaseActivity baseActivity) {
        return (Lifecycle) Preconditions.checkNotNullFromProvides(ActivityCoreModule.INSTANCE.provideActivityLifecycle(baseActivity));
    }
}
