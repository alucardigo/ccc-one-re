package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.views.settings.items.base.BooleanSettingItem;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricAuthenticationSettingItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0014¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/settings/items/BiometricAuthenticationSettingItem;", "Lcom/cccis/cccone/views/settings/items/base/BooleanSettingItem;", "context", "Landroid/content/Context;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "biometrics", "Lcom/cccis/cccone/app/security/Biometrics;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;Lcom/cccis/cccone/app/security/Biometrics;)V", "getSettingKey", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BiometricAuthenticationSettingItem extends BooleanSettingItem {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BiometricAuthenticationSettingItem(@ForActivity Context context, ApplicationSettingsService applicationSettingsService, Biometrics biometrics) {
        super(context, applicationSettingsService, biometrics.getSupportedBiometricType().toString(), "Use " + biometrics.getSupportedBiometricType() + " for login");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(applicationSettingsService, "applicationSettingsService");
        Intrinsics.checkNotNullParameter(biometrics, "biometrics");
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected String getSettingKey() {
        return SettingKeys.Application.IsBiometricAuthenticationEnabled;
    }
}
