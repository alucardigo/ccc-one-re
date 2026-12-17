package com.cccis.framework.core.android.tools;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class KeyboardManager_Factory implements Factory<KeyboardManager> {
    private final Provider<Context> contextProvider;

    private KeyboardManager_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public KeyboardManager get() {
        return newInstance(this.contextProvider.get());
    }

    public static KeyboardManager_Factory create(Provider<Context> provider) {
        return new KeyboardManager_Factory(provider);
    }

    public static KeyboardManager newInstance(Context context) {
        return new KeyboardManager(context);
    }
}
