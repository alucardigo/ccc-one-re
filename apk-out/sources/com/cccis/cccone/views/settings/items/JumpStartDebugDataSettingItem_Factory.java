package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class JumpStartDebugDataSettingItem_Factory implements Factory<JumpStartDebugDataSettingItem> {
    private final Provider<Context> contextProvider;
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private JumpStartDebugDataSettingItem_Factory(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        this.contextProvider = provider;
        this.userSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public JumpStartDebugDataSettingItem get() {
        return newInstance(this.contextProvider.get(), this.userSettingsServiceProvider.get());
    }

    public static JumpStartDebugDataSettingItem_Factory create(Provider<Context> provider, Provider<UserSettingsService> provider2) {
        return new JumpStartDebugDataSettingItem_Factory(provider, provider2);
    }

    public static JumpStartDebugDataSettingItem newInstance(Context context, UserSettingsService userSettingsService) {
        return new JumpStartDebugDataSettingItem(context, userSettingsService);
    }
}
