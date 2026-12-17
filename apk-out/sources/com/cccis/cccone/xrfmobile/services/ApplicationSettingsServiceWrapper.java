package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationSettingsServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u0002H\bH\u0016¢\u0006\u0002\u0010\fJ'\u0010\r\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u0002H\bH\u0016¢\u0006\u0002\u0010\u0010J!\u0010\r\u001a\u0004\u0018\u0001H\b\"\b\b\u0000\u0010\b*\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/ApplicationSettingsServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "appSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "<init>", "(Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "setSetting", "", "T", "key", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "getSetting", "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "removeSetting", "saveSettings", "initialize", "reloadSettings", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ApplicationSettingsServiceWrapper implements IApplicationSettingsService {
    public static final int $stable = 8;
    private final ApplicationSettingsService appSettingsService;

    public ApplicationSettingsServiceWrapper(ApplicationSettingsService appSettingsService) {
        Intrinsics.checkNotNullParameter(appSettingsService, "appSettingsService");
        this.appSettingsService = appSettingsService;
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public <T> void setSetting(String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.appSettingsService.setSetting(key, value);
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public <T> T getSetting(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t = (T) this.appSettingsService.getSetting(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(t, "getSetting(...)");
        return t;
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public <T> T getSetting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.appSettingsService.getSetting(key);
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public void removeSetting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.appSettingsService.removeSetting(key);
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public void saveSettings() {
        this.appSettingsService.saveSettings();
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public void initialize() {
        this.appSettingsService.initialize();
    }

    @Override // com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService
    public void reloadSettings() {
        this.appSettingsService.reloadSettings();
    }
}
