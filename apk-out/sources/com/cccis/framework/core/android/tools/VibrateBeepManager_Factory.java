package com.cccis.framework.core.android.tools;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class VibrateBeepManager_Factory implements Factory<VibrateBeepManager> {
    private final Provider<Context> contextProvider;

    private VibrateBeepManager_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VibrateBeepManager get() {
        return newInstance(this.contextProvider.get());
    }

    public static VibrateBeepManager_Factory create(Provider<Context> provider) {
        return new VibrateBeepManager_Factory(provider);
    }

    public static VibrateBeepManager newInstance(Context context) {
        return new VibrateBeepManager(context);
    }
}
