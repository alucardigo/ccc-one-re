package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TimeCardMockDataSettingItem_Factory implements Factory<TimeCardMockDataSettingItem> {
    private final Provider<Context> contextProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private TimeCardMockDataSettingItem_Factory(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        this.contextProvider = provider;
        this.userSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TimeCardMockDataSettingItem get() {
        return newInstance(this.contextProvider.get(), this.userSettingsServiceProvider.get());
    }

    public static TimeCardMockDataSettingItem_Factory create(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        return new TimeCardMockDataSettingItem_Factory(provider, provider2);
    }

    public static TimeCardMockDataSettingItem newInstance(Context context, UserSettingsService userSettingsService) {
        return new TimeCardMockDataSettingItem(context, userSettingsService);
    }
}
