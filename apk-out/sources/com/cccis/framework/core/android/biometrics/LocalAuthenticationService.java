package com.cccis.framework.core.android.biometrics;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import com.cccis.framework.core.android.async.AsyncFuncExecutor;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.async.AsyncFunction;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalAuthenticationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 :2\u00020\u0001:\u0001:B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Jl\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2/\u0010#\u001a+\u0012\u0013\u0012\u00110%¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020 \u0018\u00010$j\n\u0012\u0004\u0012\u00020%\u0018\u0001`)2)\u0010*\u001a%\u0012\u0013\u0012\u00110+¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020 \u0018\u00010$j\u0004\u0018\u0001`-H\u0016J\\\u0010.\u001a\u00020 2+\u0010/\u001a'\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020 0$j\b\u0012\u0004\u0012\u00020\u0015`)2%\u00100\u001a!\u0012\u0013\u0012\u00110+¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020 0$j\u0002`-H\u0002J\r\u00101\u001a\u00020\u0015H\u0000¢\u0006\u0002\b2J\b\u00103\u001a\u00020 H\u0016J\b\u00104\u001a\u00020\u0013H\u0016J\b\u00105\u001a\u00020\u0015H\u0016J\b\u00106\u001a\u00020 H\u0002J\b\u00107\u001a\u00020\u0015H\u0002J\b\u00108\u001a\u00020 H\u0002J\b\u00109\u001a\u00020 H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00138V@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006;"}, d2 = {"Lcom/cccis/framework/core/android/biometrics/LocalAuthenticationService;", "Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "fingerprintManager", "Landroid/hardware/fingerprint/FingerprintManager;", "keyguardManager", "Landroid/app/KeyguardManager;", "cryptoObject", "Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;", "keyStore", "Ljava/security/KeyStore;", "keyGenerator", "Ljavax/crypto/KeyGenerator;", "cachedCipher", "Ljavax/crypto/Cipher;", "cachedBiometryType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "isCryptographyInitialized", "", "cipher", "getCipher", "()Ljavax/crypto/Cipher;", "setCipher", "(Ljavax/crypto/Cipher;)V", "value", "biometricType", "getBiometricType", "()Lcom/cccis/framework/core/android/biometrics/BiometricType;", "authenticateBiometricsAsync", "", "cancellationSignal", "Landroid/os/CancellationSignal;", "onSuccess", "Lkotlin/Function1;", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "Lkotlin/ParameterName;", "name", "result", "Lcom/cccis/framework/core/common/callbacks/OnSuccess;", "onError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "initializeCryptographyAsync", "successBlock", "errorBlock", "initializeCryptography", "initializeCryptography$FrameworkCore", "tryInitializeCryptography", "determineBiometricTypeForAnalytics", "isBiometricSetupOnDevice", "generateKey", "tryInitializeCipher", "initializeKeyGenerator", "initializeKeyStore", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalAuthenticationService implements ILocalAuthenticationService {
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final String CIPHER_STRING = "AES/CBC/PKCS7Padding";
    private static final String KEY_NAME = "local_authentication_key";
    private BiometricType biometricType;
    private BiometricType cachedBiometryType;
    private Cipher cachedCipher;
    private Cipher cipher;
    private FingerprintManager.CryptoObject cryptoObject;
    private FingerprintManager fingerprintManager;
    private boolean isCryptographyInitialized;
    private KeyGenerator keyGenerator;
    private KeyStore keyStore;
    private KeyguardManager keyguardManager;

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public void tryInitializeCryptography() {
    }

    public LocalAuthenticationService(@ForApplication Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BiometricType biometricType = BiometricType.None;
        this.cachedBiometryType = biometricType;
        this.cipher = this.cachedCipher;
        this.biometricType = biometricType;
        Object systemService = context.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        this.keyguardManager = (KeyguardManager) systemService;
        Object systemService2 = context.getSystemService("fingerprint");
        FingerprintManager fingerprintManager = systemService2 instanceof FingerprintManager ? (FingerprintManager) systemService2 : null;
        this.fingerprintManager = fingerprintManager;
        if (fingerprintManager != null) {
            this.cachedBiometryType = fingerprintManager.isHardwareDetected() ? BiometricType.TouchId : BiometricType.None;
        }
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
    /* JADX INFO: renamed from: getBiometricType */
    public BiometricType getCachedBiometryType() {
        return this.cachedBiometryType;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public void authenticateBiometricsAsync(final CancellationSignal cancellationSignal, final Function1<? super BiometricAuthenticationResult, Unit> onSuccess, final Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        if (isBiometricSetupOnDevice()) {
            initializeCryptographyAsync(new Function1() { // from class: com.cccis.framework.core.android.biometrics.LocalAuthenticationService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocalAuthenticationService.authenticateBiometricsAsync$lambda$0(this.f$0, cancellationSignal, onError, onSuccess, ((Boolean) obj).booleanValue());
                }
            }, new Function1() { // from class: com.cccis.framework.core.android.biometrics.LocalAuthenticationService$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LocalAuthenticationService.authenticateBiometricsAsync$lambda$1(onError, (Throwable) obj);
                }
            });
        } else if (onError != null) {
            onError.invoke(new BiometricAuthenticationException("Biometrics is not setup on this device.", BiometricAuthenticationResult.NoFingerprintsEnrolled, null, 4, null));
        }
    }

    static final Unit authenticateBiometricsAsync$lambda$0(LocalAuthenticationService localAuthenticationService, CancellationSignal cancellationSignal, final Function1 function1, final Function1 function2, boolean z) {
        try {
            FingerprintManager fingerprintManager = localAuthenticationService.fingerprintManager;
            if (fingerprintManager != null) {
                fingerprintManager.authenticate(localAuthenticationService.cryptoObject, cancellationSignal, 0, new FingerprintManager.AuthenticationCallback() { // from class: com.cccis.framework.core.android.biometrics.LocalAuthenticationService$authenticateBiometricsAsync$1$1
                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                    public void onAuthenticationError(int errorCode, CharSequence errString) {
                        Function1<Throwable, Unit> function3 = function1;
                        if (function3 != null) {
                            function3.invoke(BiometricAuthenticationException.Companion.createInstance$default(BiometricAuthenticationException.INSTANCE, errorCode, errString, false, 4, null));
                        }
                    }

                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                    public void onAuthenticationFailed() {
                        Function1<Throwable, Unit> function3 = function1;
                        if (function3 != null) {
                            function3.invoke(new BiometricAuthenticationException("Fingerprint Authentication failed.", BiometricAuthenticationResult.FingerprintUnrecognized, null, 4, null));
                        }
                    }

                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                    public void onAuthenticationHelp(int helpCode, CharSequence helpString) {
                        Function1<Throwable, Unit> function3 = function1;
                        if (function3 != null) {
                            function3.invoke(new BiometricAuthenticationException(String.valueOf(helpString), BiometricAuthenticationResult.Help, null, 4, null));
                        }
                    }

                    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
                    public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult result) {
                        Function1<BiometricAuthenticationResult, Unit> function3 = function2;
                        if (function3 != null) {
                            function3.invoke(BiometricAuthenticationResult.FingerprintSuccess);
                        }
                    }
                }, null);
            }
        } catch (Exception e) {
            if (function1 != null) {
                function1.invoke(new BiometricAuthenticationException("Fingerprint Authentication failed.", BiometricAuthenticationResult.Unknown, e));
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit authenticateBiometricsAsync$lambda$1(Function1 function1, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    private final void initializeCryptographyAsync(final Function1<? super Boolean, Unit> successBlock, final Function1<? super Throwable, Unit> errorBlock) {
        AsyncFuncExecutor.invoke(null, new AsyncFunction<Void, Boolean>() { // from class: com.cccis.framework.core.android.biometrics.LocalAuthenticationService.initializeCryptographyAsync.1
            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                onSuccess(bool.booleanValue());
            }

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public Boolean onExecute(Void input) throws BiometricAuthenticationException {
                try {
                    if (!LocalAuthenticationService.this.isCryptographyInitialized && LocalAuthenticationService.this.cachedBiometryType != BiometricType.None) {
                        LocalAuthenticationService localAuthenticationService = LocalAuthenticationService.this;
                        localAuthenticationService.isCryptographyInitialized = localAuthenticationService.initializeCryptography$FrameworkCore();
                    }
                    return Boolean.valueOf(LocalAuthenticationService.this.isCryptographyInitialized);
                } catch (Exception e) {
                    throw new BiometricAuthenticationException("Failed to initialize cryptography in order to authenticate using biometrics", BiometricAuthenticationResult.CryptographyNotInitialized, e);
                }
            }

            public void onSuccess(boolean output) {
                successBlock.invoke(Boolean.valueOf(output));
            }

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                errorBlock.invoke(error);
            }
        });
    }

    public final boolean initializeCryptography$FrameworkCore() throws Exception {
        Cipher cipher;
        generateKey();
        if (!tryInitializeCipher() || (cipher = this.cachedCipher) == null) {
            return false;
        }
        this.cryptoObject = new FingerprintManager.CryptoObject(cipher);
        return true;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    /* JADX INFO: renamed from: determineBiometricTypeForAnalytics, reason: from getter */
    public BiometricType getCachedBiometryType() {
        return this.cachedBiometryType;
    }

    @Override // com.cccis.framework.core.android.biometrics.ILocalAuthenticationService
    public boolean isBiometricSetupOnDevice() {
        try {
            KeyguardManager keyguardManager = this.keyguardManager;
            Boolean boolValueOf = keyguardManager != null ? Boolean.valueOf(keyguardManager.isKeyguardSecure()) : null;
            FingerprintManager fingerprintManager = this.fingerprintManager;
            return Intrinsics.areEqual((Object) boolValueOf, (Object) true) && Intrinsics.areEqual((Object) (fingerprintManager != null ? Boolean.valueOf(fingerprintManager.hasEnrolledFingerprints()) : null), (Object) true);
        } catch (Exception e) {
            Tracer.traceError(e, "Unable to to determine if biometric is setup on device.", new Object[0]);
        }
    }

    private final void generateKey() throws Exception {
        initializeKeyStore();
        initializeKeyGenerator();
        try {
            KeyStore keyStore = this.keyStore;
            KeyGenerator keyGenerator = this.keyGenerator;
            if (keyStore == null || keyGenerator == null) {
                return;
            }
            keyStore.load(null);
            keyGenerator.init(new KeyGenParameterSpec.Builder(KEY_NAME, 3).setBlockModes("CBC").setUserAuthenticationRequired(true).setEncryptionPaddings("PKCS7Padding").build());
            keyGenerator.generateKey();
        } catch (Exception e) {
            if ((e instanceof NoSuchAlgorithmException) || (e instanceof InvalidAlgorithmParameterException) || (e instanceof CertificateException) || (e instanceof IOException)) {
                throw new RuntimeException(e);
            }
            throw e;
        }
    }

    private final boolean tryInitializeCipher() throws Exception {
        try {
            Cipher cipher = Cipher.getInstance(CIPHER_STRING);
            this.cachedCipher = cipher;
            try {
                KeyStore keyStore = this.keyStore;
                if (keyStore != null && cipher != null) {
                    keyStore.load(null);
                    KeyStore keyStore2 = this.keyStore;
                    Key key = keyStore2 != null ? keyStore2.getKey(KEY_NAME, null) : null;
                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
                    cipher.init(1, (SecretKey) key);
                }
                return true;
            } catch (Exception e) {
                if (e instanceof KeyPermanentlyInvalidatedException) {
                    return false;
                }
                if ((e instanceof KeyStoreException) || (e instanceof CertificateException) || (e instanceof UnrecoverableKeyException) || (e instanceof IOException) || (e instanceof NoSuchAlgorithmException) || (e instanceof InvalidKeyException)) {
                    throw new RuntimeException("Failed to init Cipher", e);
                }
                throw e;
            }
        } catch (Exception e2) {
            if ((e2 instanceof NoSuchAlgorithmException) || (e2 instanceof NoSuchPaddingException)) {
                throw new RuntimeException("Failed to get an instance of Cipher", e2);
            }
            throw e2;
        }
    }

    private final void initializeKeyGenerator() throws Exception {
        try {
            this.keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEY_STORE);
        } catch (Exception e) {
            if ((e instanceof NoSuchAlgorithmException) || (e instanceof NoSuchProviderException)) {
                throw new RuntimeException("Failed to get an instance of KeyGenerator", e);
            }
            throw e;
        }
    }

    private final void initializeKeyStore() {
        try {
            this.keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
        } catch (KeyStoreException e) {
            throw new RuntimeException("Failed to get an instance of KeyStore", e);
        }
    }
}
