package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class MockContractorPayStatementSettingItem_Factory implements Factory<MockContractorPayStatementSettingItem> {
    private final Provider<Context> contextProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private MockContractorPayStatementSettingItem_Factory(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        this.contextProvider = provider;
        this.userSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MockContractorPayStatementSettingItem get() {
        return newInstance(this.contextProvider.get(), this.userSettingsServiceProvider.get());
    }

    public static MockContractorPayStatementSettingItem_Factory create(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        return new MockContractorPayStatementSettingItem_Factory(provider, provider2);
    }

    public static MockContractorPayStatementSettingItem newInstance(Context context, UserSettingsService userSettingsService) {
        return new MockContractorPayStatementSettingItem(context, userSettingsService);
    }
}
