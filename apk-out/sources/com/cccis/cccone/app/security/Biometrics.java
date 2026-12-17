package com.cccis.cccone.app.security;

import com.cccis.cccone.constants.SettingKeys;
import com.cccis.framework.core.android.biometrics.BiometricType;
import com.cccis.framework.core.android.biometrics.ILocalAuthenticationService;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Biometrics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/security/Biometrics;", "", "localAuthenticationService", "Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "<init>", "(Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "isBiometricAuthenticationAvailable", "", "()Z", "supportedBiometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "getSupportedBiometricType", "()Lcom/cccis/framework/core/android/biometrics/BiometricType;", "isBiometricAuthenticationEnabled", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Biometrics {
    public static final int $stable = 8;
    private final ApplicationSettingsService applicationSettingsService;
    private final ILocalAuthenticationService localAuthenticationService;

    @Inject
    public Biometrics(ILocalAuthenticationService localAuthenticationService, ApplicationSettingsService applicationSettingsService) {
        Intrinsics.checkNotNullParameter(localAuthenticationService, "localAuthenticationService");
        Intrinsics.checkNotNullParameter(applicationSettingsService, "applicationSettingsService");
        this.localAuthenticationService = localAuthenticationService;
        this.applicationSettingsService = applicationSettingsService;
    }

    public final boolean isBiometricAuthenticationAvailable() {
        return getSupportedBiometricType() != BiometricType.None && this.localAuthenticationService.isBiometricSetupOnDevice();
    }

    public final BiometricType getSupportedBiometricType() {
        return this.localAuthenticationService.getBiometricType();
    }

    public final boolean isBiometricAuthenticationEnabled() {
        Object setting = this.applicationSettingsService.getSetting(SettingKeys.Application.IsBiometricAuthenticationEnabled, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Boolean) setting).booleanValue();
    }
}
