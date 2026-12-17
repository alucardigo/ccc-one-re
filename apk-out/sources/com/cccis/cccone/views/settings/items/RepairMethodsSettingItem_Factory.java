package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RepairMethodsSettingItem_Factory implements Factory<RepairMethodsSettingItem> {
    private final Provider<Context> contextProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private RepairMethodsSettingItem_Factory(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        this.contextProvider = provider;
        this.userSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RepairMethodsSettingItem get() {
        return newInstance(this.contextProvider.get(), this.userSettingsServiceProvider.get());
    }

    public static RepairMethodsSettingItem_Factory create(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        return new RepairMethodsSettingItem_Factory(provider, provider2);
    }

    public static RepairMethodsSettingItem newInstance(Context context, UserSettingsService userSettingsService) {
        return new RepairMethodsSettingItem(context, userSettingsService);
    }
}
