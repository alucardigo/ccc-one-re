package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ErrorReportSettingItem_Factory implements Factory<ErrorReportSettingItem> {
    private final Provider<ApplicationSettingsService> appSettingsServiceProvider;
    private final Provider<Context> contextProvider;

    private ErrorReportSettingItem_Factory(Provider<Context> provider, Provider<ApplicationSettingsService> provider2) {
        this.contextProvider = provider;
        this.appSettingsServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ErrorReportSettingItem get() {
        return newInstance(this.contextProvider.get(), this.appSettingsServiceProvider.get());
    }

    public static ErrorReportSettingItem_Factory create(Provider<Context> provider, Provider<ApplicationSettingsService> provider2) {
        return new ErrorReportSettingItem_Factory(provider, provider2);
    }

    public static ErrorReportSettingItem newInstance(Context context, ApplicationSettingsService applicationSettingsService) {
        return new ErrorReportSettingItem(context, applicationSettingsService);
    }
}
