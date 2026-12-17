package com.cccis.cccone.views.authentication.biometric;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.biometric.BiometricPrompt;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.biometrics.BiometricAuthenticationResult;
import com.cccis.framework.core.android.biometrics.BiometricType;
import com.cccis.framework.core.android.biometrics.ILocalAuthenticationService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import io.ktor.http.LinkHeader;
import javax.crypto.Cipher;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BiometricAuthenticationViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J\u0006\u0010-\u001a\u00020.Jj\u0010/\u001a\u00020.2\u0006\u0010&\u001a\u00020'2/\u00100\u001a+\u0012\u0013\u0012\u001102¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020.\u0018\u000101j\n\u0012\u0004\u0012\u000202\u0018\u0001`62)\u00107\u001a%\u0012\u0013\u0012\u001108¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020.\u0018\u000101j\u0004\u0018\u0001`:J\u0018\u0010;\u001a\u00020.2\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?J\b\u0010@\u001a\u00020+H\u0002J\u0006\u0010A\u001a\u00020+J\u0006\u0010B\u001a\u00020'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010$\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "biometrics", "Lcom/cccis/cccone/app/security/Biometrics;", "localAuthenticationService", "Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "authenticationErrorFactory", "Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "eventBus", "Lcom/squareup/otto/Bus;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "context", "Landroid/content/Context;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "authenticationRequestFactory", "Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "<init>", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;Lcom/cccis/cccone/app/security/Biometrics;Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;Lcom/cccis/framework/core/android/security/IPermissionManager;Lcom/cccis/cccone/services/passcode/PasscodeService;Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/services/sso/IOktaService;Landroid/content/Context;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;)V", "cancellationSignal", "Landroid/os/CancellationSignal;", "biometricNotSetupOnDeviceErrorMessage", "", "getBiometricNotSetupOnDeviceErrorMessage", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "getTitle", "subTitle", "getSubTitle", "biometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "getBiometricType", "()Lcom/cccis/framework/core/android/biometrics/BiometricType;", "isBiometricSetupRequired", "", "isBiometricsSetupOnDevice", "cancelAuthentication", "", "authenticateAsync", "onSuccess", "Lkotlin/Function1;", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "Lkotlin/ParameterName;", "name", "result", "Lcom/cccis/cccone/app/callback/OnSuccess;", "onError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/app/callback/OnError;", "authenticateXBiometrics", "biometricPrompt", "Landroidx/biometric/BiometricPrompt;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "requestFingerprintPermission", "isSamsungDevice", "getBiometricTypeForAnalytics", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BiometricAuthenticationViewModel extends AuthenticationViewModelBase {
    public static final int $stable = 8;
    private final String biometricNotSetupOnDeviceErrorMessage;
    private final BiometricType biometricType;
    private final Biometrics biometrics;
    private CancellationSignal cancellationSignal;
    private final ILocalAuthenticationService localAuthenticationService;
    private final PasscodeService passcodeService;
    private final IPermissionManager permissionManager;
    private final String subTitle;
    private final String title;

    /* JADX INFO: compiled from: BiometricAuthenticationViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricType.values().length];
            try {
                iArr[BiometricType.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricType.TouchId.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BiometricAuthenticationViewModel(AuthenticationService authenticationService, Biometrics biometrics, ILocalAuthenticationService localAuthenticationService, IPermissionManager permissionManager, PasscodeService passcodeService, IAuthenticationErrorFactory authenticationErrorFactory, AuthenticationResponseProvider authenticationResponseProvider, Bus eventBus, IOktaService oktaService, @ForActivity Context context, ClientInfo clientInfo, AuthenticationRequestFactory authenticationRequestFactory) {
        super(authenticationService, authenticationResponseProvider, authenticationErrorFactory, eventBus, clientInfo, oktaService, authenticationRequestFactory, context);
        Intrinsics.checkNotNullParameter(authenticationService, "authenticationService");
        Intrinsics.checkNotNullParameter(biometrics, "biometrics");
        Intrinsics.checkNotNullParameter(localAuthenticationService, "localAuthenticationService");
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(passcodeService, "passcodeService");
        Intrinsics.checkNotNullParameter(authenticationErrorFactory, "authenticationErrorFactory");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(authenticationRequestFactory, "authenticationRequestFactory");
        this.biometrics = biometrics;
        this.localAuthenticationService = localAuthenticationService;
        this.permissionManager = permissionManager;
        this.passcodeService = passcodeService;
        BiometricType cachedBiometryType = localAuthenticationService.getCachedBiometryType();
        this.biometricType = cachedBiometryType;
        int i = WhenMappings.$EnumSwitchMapping$0[cachedBiometryType.ordinal()];
        String str = "";
        this.title = (i == 1 || i != 2) ? "" : "Fingerprint Authentication";
        int i2 = WhenMappings.$EnumSwitchMapping$0[cachedBiometryType.ordinal()];
        if (i2 != 1 && i2 == 2) {
            str = "Touch sensor to proceed.";
        }
        this.subTitle = str;
        this.biometricNotSetupOnDeviceErrorMessage = cachedBiometryType + " is not setup on this device. Do you want to enable?";
    }

    public final String getBiometricNotSetupOnDeviceErrorMessage() {
        return this.biometricNotSetupOnDeviceErrorMessage;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final BiometricType getBiometricType() {
        return this.biometricType;
    }

    public final boolean isBiometricSetupRequired() {
        return !isBiometricsSetupOnDevice() && this.passcodeService.passcodeExists() && this.biometrics.isBiometricAuthenticationEnabled();
    }

    public final boolean isBiometricsSetupOnDevice() {
        return this.localAuthenticationService.isBiometricSetupOnDevice();
    }

    public final void cancelAuthentication() {
        CancellationSignal cancellationSignal = this.cancellationSignal;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
            this.cancellationSignal = null;
        }
    }

    public final void authenticateAsync(BiometricType biometricType, Function1<? super BiometricAuthenticationResult, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(biometricType, "biometricType");
        if (WhenMappings.$EnumSwitchMapping$0[biometricType.ordinal()] == 2) {
            boolean zHasPermission = this.permissionManager.hasPermission("android.permission.USE_FINGERPRINT");
            if (!zHasPermission) {
                zHasPermission = requestFingerprintPermission();
            }
            if (zHasPermission) {
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.cancellationSignal = cancellationSignal;
                this.localAuthenticationService.authenticateBiometricsAsync(cancellationSignal, onSuccess, onError);
            }
        }
    }

    public final void authenticateXBiometrics(BiometricPrompt biometricPrompt, BiometricPrompt.PromptInfo promptInfo) {
        Intrinsics.checkNotNullParameter(promptInfo, "promptInfo");
        if (biometricPrompt != null) {
            if (this.localAuthenticationService.getCipher() == null) {
                this.localAuthenticationService.tryInitializeCryptography();
            }
            if (this.localAuthenticationService.getCipher() == null) {
                biometricPrompt.authenticate(promptInfo);
                return;
            }
            Cipher cipher = this.localAuthenticationService.getCipher();
            if (cipher != null) {
                biometricPrompt.authenticate(promptInfo, new BiometricPrompt.CryptoObject(cipher));
            }
        }
    }

    private final boolean requestFingerprintPermission() {
        return this.permissionManager.requestPermission("android.permission.USE_FINGERPRINT", 30, AppPermissions.Fingerprint.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE);
    }

    public final boolean isSamsungDevice() {
        return StringsKt.contains((CharSequence) getClientInfo().getDevice(), (CharSequence) "samsung", true);
    }

    public final BiometricType getBiometricTypeForAnalytics() {
        return this.localAuthenticationService.getCachedBiometryType();
    }
}
