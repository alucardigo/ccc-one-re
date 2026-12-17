package com.cccis.cccone.services.settings;

import com.cccis.framework.core.android.configuration.Setting;
import kotlin.Metadata;

/* JADX INFO: compiled from: RFApplicationSettingsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0004H\u0002¨\u0006\u0005"}, d2 = {"toNewTemplate", "Lcom/cccis/framework/core/android/configuration/Setting;", "", "kotlin.jvm.PlatformType", "Lcom/cccis/core/android/configuration/Setting;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RFApplicationSettingsServiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Setting<Object> toNewTemplate(com.cccis.core.android.configuration.Setting<?> setting) {
        return new Setting<>(setting.name, setting.value);
    }
}
