package com.cccis.framework.core.android.biometrics;

import android.os.CancellationSignal;
import com.google.firebase.messaging.Constants;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ILocalAuthenticationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&Jl\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122/\u0010\u0013\u001a+\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00192)\u0010\u001a\u001a%\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014j\u0004\u0018\u0001`\u001dH&J\b\u0010\u001e\u001a\u00020\tH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;", "", "cipher", "Ljavax/crypto/Cipher;", "getCipher", "()Ljavax/crypto/Cipher;", "setCipher", "(Ljavax/crypto/Cipher;)V", "biometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "getBiometricType", "()Lcom/cccis/framework/core/android/biometrics/BiometricType;", "tryInitializeCryptography", "", "isBiometricSetupOnDevice", "", "authenticateBiometricsAsync", "cancellationSignal", "Landroid/os/CancellationSignal;", "onSuccess", "Lkotlin/Function1;", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "Lkotlin/ParameterName;", "name", "result", "Lcom/cccis/framework/core/common/callbacks/OnSuccess;", "onError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "determineBiometricTypeForAnalytics", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ILocalAuthenticationService {
    void authenticateBiometricsAsync(CancellationSignal cancellationSignal, Function1<? super BiometricAuthenticationResult, Unit> onSuccess, Function1<? super Throwable, Unit> onError);

    BiometricType determineBiometricTypeForAnalytics();

    BiometricType getBiometricType();

    Cipher getCipher();

    boolean isBiometricSetupOnDevice();

    void setCipher(Cipher cipher);

    void tryInitializeCryptography();
}
