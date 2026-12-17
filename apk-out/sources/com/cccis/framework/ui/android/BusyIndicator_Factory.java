package com.cccis.framework.ui.android;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BusyIndicator_Factory implements Factory<BusyIndicator> {
    private final Provider<Context> contextProvider;

    private BusyIndicator_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BusyIndicator get() {
        return newInstance(this.contextProvider.get());
    }

    public static BusyIndicator_Factory create(Provider<Context> provider) {
        return new BusyIndicator_Factory(provider);
    }

    public static BusyIndicator newInstance(Context context) {
        return new BusyIndicator(context);
    }
}
