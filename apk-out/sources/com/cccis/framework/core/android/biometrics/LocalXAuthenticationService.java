package com.cccis.framework.core.android.biometrics;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.biometric.BiometricManager;
import com.cccis.framework.core.android.base.ForApplication;
import com.google.firebase.messaging.Constants;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalXAuthenticationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u000bH\u0016Jl\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2/\u0010#\u001a+\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u001e\u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`)2)\u0010*\u001a%\u0012\u0013\u0012\u00110+¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u001e\u0018\u00010$j\u0004\u0018\u0001`-H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f8V@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006."}, d2 = {"Lcom/cccis/framework/core/android/biometrics/LocalXAuthenticationService;", "Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "cipherService", "Lcom/cccis/framework/core/android/biometrics/LocalAuthenticationService;", "biometricManager", "Landroidx/biometric/BiometricManager;", "hasFingerprint", "", "hasFace", "hasIris", "cachedBiometryType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "cachedCipher", "Ljavax/crypto/Cipher;", "cipher", "getCipher", "()Ljavax/crypto/Cipher;", "setCipher", "(Ljavax/crypto/Cipher;)V", "value", "biometricType", "getBiometricType", "()Lcom/cccis/framework/core/android/biometrics/BiometricType;", "determineBiometricType", "determineBiometricTypeForAnalytics", "tryInitializeCryptography", "", "isBiometricSetupOnDevice", "authenticateBiometricsAsync", "cancellationSignal", "Landroid/os/CancellationSignal;", "onSuccess", "Lkotlin/Function1;", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "Lkotlin/ParameterName;", "name", "result", "Lcom/cccis/framework/core/common/callbacks/OnSuccess;", "onError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalXAuthenticationService implements ILocalAuthenticationService {
    private final BiometricManager biometricManager;
    private BiometricType biometricType;
    private BiometricType cachedBiometryType;
    private Cipher cachedCipher;
    private Cipher cipher;
    private final LocalAuthenticationService cipherService;
    private final boolean hasFace;
    private final boolean hasFingerprint;
    private final boolean hasIris;

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public void authenticateBiometricsAsync(CancellationSignal cancellationSignal, Function1<? super BiometricAuthenticationResult, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
    }

    public LocalXAuthenticationService(@ForApplication Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.cipherService = new LocalAuthenticationService(context);
        BiometricManager biometricManagerFrom = BiometricManager.from(context);
        Intrinsics.checkNotNullExpressionValue(biometricManagerFrom, "from(...)");
        this.biometricManager = biometricManagerFrom;
        this.hasFingerprint = context.getPackageManager().hasSystemFeature("android.hardware.fingerprint");
        this.hasFace = context.getPackageManager().hasSystemFeature("android.hardware.biometrics.face");
        this.hasIris = context.getPackageManager().hasSystemFeature("android.hardware.biometrics.iris");
        BiometricType biometricType = BiometricType.None;
        this.cachedBiometryType = biometricType;
        this.cipher = this.cachedCipher;
        this.biometricType = biometricType;
        this.cachedBiometryType = determineBiometricType();
        tryInitializeCryptography();
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public Cipher getCipher() {
        return this.cipher;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public void setCipher(Cipher cipher) {
        this.cipher = cipher;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    /* JADX INFO: renamed from: getBiometricType, reason: from getter */
    public BiometricType getCachedBiometryType() {
        return this.cachedBiometryType;
    }

    private final BiometricType determineBiometricType() {
        if (this.hasFace || this.hasFingerprint || this.hasIris) {
            return BiometricType.Generic;
        }
        return BiometricType.None;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    /* JADX INFO: renamed from: determineBiometricTypeForAnalytics */
    public BiometricType getCachedBiometryType() {
        boolean z = this.hasFace;
        if (z && this.hasFingerprint) {
            return BiometricType.Generic;
        }
        if (z) {
            return BiometricType.FaceId;
        }
        return BiometricType.TouchId;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public void tryInitializeCryptography() {
        try {
            if (this.cipherService.initializeCryptography$FrameworkCore()) {
                this.cachedCipher = this.cipherService.getCipher();
            }
        } catch (Exception unused) {
            this.cachedCipher = null;
        }
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public boolean isBiometricSetupOnDevice() {
        return this.biometricManager.canAuthenticate() == 0;
    }
}
