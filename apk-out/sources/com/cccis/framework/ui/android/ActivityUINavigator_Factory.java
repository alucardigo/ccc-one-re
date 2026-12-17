package com.cccis.framework.ui.android;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ActivityUINavigator_Factory implements Factory<ActivityUINavigator> {
    private final Provider<Context> contextProvider;

    private ActivityUINavigator_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ActivityUINavigator get() {
        return newInstance(this.contextProvider.get());
    }

    public static ActivityUINavigator_Factory create(Provider<Context> provider) {
        return new ActivityUINavigator_Factory(provider);
    }

    public static ActivityUINavigator newInstance(Context context) {
        return new ActivityUINavigator(context);
    }
}
