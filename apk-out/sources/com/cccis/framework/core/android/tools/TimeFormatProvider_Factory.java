package com.cccis.framework.core.android.tools;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TimeFormatProvider_Factory implements Factory<TimeFormatProvider> {
    private final Provider<Context> ctxProvider;

    private TimeFormatProvider_Factory(Provider<Context> provider) {
        this.ctxProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TimeFormatProvider get() {
        return newInstance(this.ctxProvider.get());
    }

    public static TimeFormatProvider_Factory create(Provider<Context> provider) {
        return new TimeFormatProvider_Factory(provider);
    }

    public static TimeFormatProvider newInstance(Context context) {
        return new TimeFormatProvider(context);
    }
}
