package com.cccis.framework.core.android.biometrics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricAuthenticationException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \f2\u00060\u0001j\u0002`\u0002:\u0001\fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "biometricAuthenticationResult", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "innerException", "<init>", "(Ljava/lang/String;Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;Ljava/lang/Exception;)V", "getBiometricAuthenticationResult", "()Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "Factory", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BiometricAuthenticationException extends Exception {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BiometricAuthenticationResult biometricAuthenticationResult;

    public /* synthetic */ BiometricAuthenticationException(String str, BiometricAuthenticationResult biometricAuthenticationResult, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, biometricAuthenticationResult, (i & 4) != 0 ? null : exc);
    }

    public final BiometricAuthenticationResult getBiometricAuthenticationResult() {
        return this.biometricAuthenticationResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthenticationException(String message, BiometricAuthenticationResult biometricAuthenticationResult, Exception exc) {
        super(message, exc);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(biometricAuthenticationResult, "biometricAuthenticationResult");
        this.biometricAuthenticationResult = biometricAuthenticationResult;
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.android.biometrics.BiometricAuthenticationException$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BiometricAuthenticationException.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationException$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationException;", "errorCode", "", "errString", "", "isAndroidX", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ BiometricAuthenticationException createInstance$default(Companion companion, int i, CharSequence charSequence, boolean z, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            return companion.createInstance(i, charSequence, z);
        }

        public final BiometricAuthenticationException createInstance(int errorCode, CharSequence errString, boolean isAndroidX) {
            String string;
            if (errString == null || (string = errString.toString()) == null) {
                string = "Biometric Authentication Error";
            }
            String str = string;
            if (isAndroidX) {
                if (errorCode == 5) {
                    return new BiometricAuthenticationException("Biometric unlock cancelled. Please try again.", BiometricAuthenticationResult.Unknown, null, 4, null);
                }
                return new BiometricAuthenticationException(str, BiometricAuthenticationResult.BiometricsError, null, 4, null);
            }
            if (errorCode == 5) {
                return new BiometricAuthenticationException(str, BiometricAuthenticationResult.Cancelled, null, 4, null);
            }
            if (errorCode == 7) {
                return new BiometricAuthenticationException("Fingerprint ID authentication is locked out. Try again later.", BiometricAuthenticationResult.TooManyAttempts, null, 4, null);
            }
            return new BiometricAuthenticationException(str, BiometricAuthenticationResult.FingerprintUnrecognized, null, 4, null);
        }
    }
}
