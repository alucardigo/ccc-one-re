package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class FusionAICameraShutterSettingItem_Factory implements Factory<FusionAICameraShutterSettingItem> {
    private final Provider<Context> contextProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private FusionAICameraShutterSettingItem_Factory(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        this.contextProvider = provider;
        this.userSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FusionAICameraShutterSettingItem get() {
        return newInstance(this.contextProvider.get(), this.userSettingsServiceProvider.get());
    }

    public static FusionAICameraShutterSettingItem_Factory create(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        return new FusionAICameraShutterSettingItem_Factory(provider, provider2);
    }

    public static FusionAICameraShutterSettingItem newInstance(Context context, UserSettingsService userSettingsService) {
        return new FusionAICameraShutterSettingItem(context, userSettingsService);
    }
}
