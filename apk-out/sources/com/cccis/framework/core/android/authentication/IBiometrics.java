package com.cccis.framework.core.android.authentication;

import com.cccis.framework.core.android.biometrics.BiometricType;
import kotlin.Metadata;

/* JADX INFO: compiled from: IBiometrics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/authentication/IBiometrics;", "", "isBiometricAuthenticationAvailable", "", "()Z", "supportedBiometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "getSupportedBiometricType", "()Lcom/cccis/framework/core/android/biometrics/BiometricType;", "isBiometricAuthenticationEnabled", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IBiometrics {
    BiometricType getSupportedBiometricType();

    boolean isBiometricAuthenticationAvailable();

    boolean isBiometricAuthenticationEnabled();
}
