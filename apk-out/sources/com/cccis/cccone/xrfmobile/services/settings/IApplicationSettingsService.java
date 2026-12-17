package com.cccis.cccone.xrfmobile.services.settings;

import kotlin.Metadata;

/* JADX INFO: compiled from: IApplicationSettingsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u0004H&¢\u0006\u0002\u0010\bJ'\u0010\t\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u0002H\u0004H&¢\u0006\u0002\u0010\u000bJ!\u0010\t\u001a\u0004\u0018\u0001H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "", "setSetting", "", "T", "key", "", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "getSetting", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "removeSetting", "saveSettings", "initialize", "reloadSettings", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IApplicationSettingsService {
    <T> T getSetting(String key);

    <T> T getSetting(String key, T defaultValue);

    void initialize();

    void reloadSettings();

    void removeSetting(String key);

    void saveSettings();

    <T> void setSetting(String key, T value);
}
