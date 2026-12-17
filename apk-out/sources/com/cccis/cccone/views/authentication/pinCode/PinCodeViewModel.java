package com.cccis.cccone.views.authentication.pinCode;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.modules.authentication.AuthenticationError;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.sso.SSOError;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.biometrics.BiometricType;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.okta.webauthenticationui.WebAuthenticationClient;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: PinCodeViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001DBc\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u00108\u001a\u00020-J\u000e\u00109\u001a\u00020-H\u0086@¢\u0006\u0002\u0010:J\u0006\u0010;\u001a\u00020<J\u0010\u0010=\u001a\u0004\u0018\u00010\u001d2\u0006\u0010>\u001a\u00020\u001dJ\u0006\u0010?\u001a\u00020<J\b\u0010@\u001a\u00020<H\u0002J\b\u0010A\u001a\u00020<H\u0002J\u0010\u0010B\u001a\u00020<2\u0006\u0010C\u001a\u00020\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u00103\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010.\"\u0004\b5\u00100R\u0011\u00106\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b7\u0010 ¨\u0006E"}, d2 = {"Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "authenticationErrorFactory", "Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "biometrics", "Lcom/cccis/cccone/app/security/Biometrics;", "eventBus", "Lcom/squareup/otto/Bus;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "context", "Landroid/content/Context;", "authenticationRequestFactory", "Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "<init>", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/cccis/cccone/services/passcode/PasscodeService;Lcom/cccis/cccone/app/security/Biometrics;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/services/sso/IOktaService;Landroid/content/Context;Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;)V", "pinMode", "Lcom/cccis/cccone/views/authentication/pinCode/PinMode;", "pinCodeConfirm", "", "pinCode", "getPinCode", "()Ljava/lang/String;", "setPinCode", "(Ljava/lang/String;)V", "pinIndicatorText", "getPinIndicatorText", "setPinIndicatorText", "pinCodeDelegate", "Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel$Delegate;", "getPinCodeDelegate", "()Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel$Delegate;", "setPinCodeDelegate", "(Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel$Delegate;)V", "isResetPinVisible", "", "()Z", "setResetPinVisible", "(Z)V", "isBiometricLoginVisible", "setBiometricLoginVisible", "canInputPinCode", "getCanInputPinCode", "setCanInputPinCode", "loadingTitle", "getLoadingTitle", "canAuthenticateWithBiometrics", "resetPinAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timestampPinCodeLogin", "", "updatePasscode", FirebaseAnalytics.Param.CHARACTER, "clearPinCode", "initializePinIndicators", "confirmPinCode", "updatePinIndicatorText", "text", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PinCodeViewModel extends AuthenticationViewModelBase {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final Biometrics biometrics;
    private boolean canInputPinCode;
    private boolean isBiometricLoginVisible;
    private boolean isResetPinVisible;
    private final PasscodeService passcodeService;
    private String pinCode;
    private String pinCodeConfirm;
    private Delegate pinCodeDelegate;
    private String pinIndicatorText;
    private PinMode pinMode;

    /* JADX INFO: compiled from: PinCodeViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J$\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00030\u000fj\u0002`\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel$Delegate;", "", "willAuthenticateWithCachedCredentialsAsync", "", "onPinIndicatorTextChange", "onPinCreated", "onBeginPinConfirm", "onPinCreateError", "message", "", "onNonMatchingPinError", "onPinAuthenticationError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "completion", "Lkotlin/Function0;", "Lcom/cccis/cccone/app/callback/OnComplete;", "onPinAuthenticationSuccess", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onBeginPinConfirm();

        void onNonMatchingPinError();

        void onPinAuthenticationError(AuthenticationError error, Function0<Unit> completion);

        void onPinAuthenticationSuccess();

        void onPinCreateError(String message);

        void onPinCreated();

        void onPinIndicatorTextChange();

        void willAuthenticateWithCachedCredentialsAsync();
    }

    /* JADX INFO: compiled from: PinCodeViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BiometricType.values().length];
            try {
                iArr[BiometricType.TouchId.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricType.FaceId.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BiometricType.Generic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PinMode.values().length];
            try {
                iArr2[PinMode.Create.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PinMode.Authenticate.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel$resetPinAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: PinCodeViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel", f = "PinCodeViewModel.kt", i = {}, l = {79}, m = "resetPinAsync", n = {}, nl = {80}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PinCodeViewModel.this.resetPinAsync(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PinCodeViewModel(AuthenticationService authenticationService, IAuthenticationErrorFactory authenticationErrorFactory, AuthenticationResponseProvider authenticationResponseProvider, PasscodeService passcodeService, Biometrics biometrics, Bus eventBus, AppViewModel appViewModel, ClientInfo clientInfo, IOktaService oktaService, @ForActivity Context context, AuthenticationRequestFactory authenticationRequestFactory) {
        super(authenticationService, authenticationResponseProvider, authenticationErrorFactory, eventBus, clientInfo, oktaService, authenticationRequestFactory, context);
        Intrinsics.checkNotNullParameter(authenticationService, "authenticationService");
        Intrinsics.checkNotNullParameter(authenticationErrorFactory, "authenticationErrorFactory");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(passcodeService, "passcodeService");
        Intrinsics.checkNotNullParameter(biometrics, "biometrics");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationRequestFactory, "authenticationRequestFactory");
        this.passcodeService = passcodeService;
        this.biometrics = biometrics;
        this.appViewModel = appViewModel;
        this.pinMode = PinMode.Create;
        this.pinCodeConfirm = "";
        this.pinCode = "";
        this.pinIndicatorText = "Choose a 4-digit PIN";
        this.canInputPinCode = true;
        setUseCachedCredentials(true);
        initializePinIndicators();
        this.isBiometricLoginVisible = biometrics.isBiometricAuthenticationEnabled() && this.pinMode == PinMode.Authenticate;
    }

    public final String getPinCode() {
        return this.pinCode;
    }

    public final void setPinCode(String str) {
        this.pinCode = str;
    }

    public final String getPinIndicatorText() {
        return this.pinIndicatorText;
    }

    public final void setPinIndicatorText(String str) {
        this.pinIndicatorText = str;
    }

    public final Delegate getPinCodeDelegate() {
        return this.pinCodeDelegate;
    }

    public final void setPinCodeDelegate(Delegate delegate) {
        this.pinCodeDelegate = delegate;
    }

    /* JADX INFO: renamed from: isResetPinVisible, reason: from getter */
    public final boolean getIsResetPinVisible() {
        return this.isResetPinVisible;
    }

    public final void setResetPinVisible(boolean z) {
        this.isResetPinVisible = z;
    }

    /* JADX INFO: renamed from: isBiometricLoginVisible, reason: from getter */
    public final boolean getIsBiometricLoginVisible() {
        return this.isBiometricLoginVisible;
    }

    public final void setBiometricLoginVisible(boolean z) {
        this.isBiometricLoginVisible = z;
    }

    public final boolean getCanInputPinCode() {
        return this.canInputPinCode;
    }

    public final void setCanInputPinCode(boolean z) {
        this.canInputPinCode = z;
    }

    public final String getLoadingTitle() {
        return "Hello " + this.appViewModel.getUser().getFirstName();
    }

    public final boolean canAuthenticateWithBiometrics() {
        return this.passcodeService.passcodeExists() && this.biometrics.isBiometricAuthenticationAvailable() && this.biometrics.isBiometricAuthenticationEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object resetPinAsync(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                clearPinCode();
                IOktaService oktaService = getOktaService();
                Context context = getContext();
                anonymousClass1.label = 1;
                if (oktaService.signoutAsync(context, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (SSOError e) {
            if (e.getError() instanceof WebAuthenticationClient.FlowCancelledException) {
                Tracer.traceWarning("Sign out was cancelled by user", new Object[0]);
            } else {
                Tracer.traceError(e, "Failed to sign-out of Okta", new Object[0]);
            }
        } catch (Exception e2) {
            Tracer.traceError(e2, "Failed to sign-out of Okta", new Object[0]);
        }
        return Boxing.boxBoolean(this.passcodeService.clearPasscode() && getAuthenticationService().clearCachedCredentials());
    }

    public final void timestampPinCodeLogin() {
        this.passcodeService.timestampPinCodeLogin();
    }

    public final String updatePasscode(String character) {
        Delegate delegate;
        Intrinsics.checkNotNullParameter(character, "character");
        String str = this.pinCode;
        if (str != null) {
            if (str.length() < 4) {
                if (str.length() > 0 && character.length() == 0) {
                    String strSubstring = str.substring(0, str.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    this.pinCode = strSubstring;
                } else {
                    this.pinCode = this.pinCode + character;
                }
            } else {
                int length = character.length();
                String str2 = this.pinCodeConfirm;
                if (length == 0) {
                    if (str2 != null && str2.length() > 0) {
                        String strSubstring2 = str2.substring(0, str2.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        this.pinCodeConfirm = strSubstring2;
                    }
                } else {
                    this.pinCodeConfirm = str2 + character;
                }
            }
        }
        String str3 = this.pinCode;
        if (str3 != null && str3.length() == 4) {
            String str4 = this.pinCodeConfirm;
            if ((str4 == null || str4.length() == 0) && (delegate = this.pinCodeDelegate) != null) {
                delegate.onBeginPinConfirm();
            }
            confirmPinCode();
        }
        String str5 = this.pinCode;
        return (str5 == null || str5.length() != 4) ? this.pinCode : this.pinCodeConfirm;
    }

    public final void clearPinCode() {
        this.pinCode = "";
        this.pinCodeConfirm = "";
        this.canInputPinCode = true;
        initializePinIndicators();
    }

    private final void initializePinIndicators() {
        if (this.passcodeService.passcodeExists()) {
            this.pinMode = PinMode.Authenticate;
            this.isResetPinVisible = true;
            if (!this.biometrics.isBiometricAuthenticationEnabled() || !this.biometrics.isBiometricAuthenticationAvailable()) {
                updatePinIndicatorText("Enter PIN Code");
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[this.biometrics.getSupportedBiometricType().ordinal()];
            if (i == 1) {
                updatePinIndicatorText("Fingerprint or Enter PIN");
                return;
            }
            if (i == 2) {
                updatePinIndicatorText("Face recognition or Enter PIN");
            } else if (i == 3) {
                updatePinIndicatorText("Biometrics unlock or Enter PIN");
            } else {
                updatePinIndicatorText("Enter PIN Code");
            }
        }
    }

    private final void confirmPinCode() {
        int i = WhenMappings.$EnumSwitchMapping$1[this.pinMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.canInputPinCode = true;
            String str = this.pinCode;
            if (str == null || str.length() != 4) {
                return;
            }
            if (this.passcodeService.isPasscodeValid(str)) {
                this.canInputPinCode = false;
                this.passcodeService.setPasscode(str);
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new PinCodeViewModel$confirmPinCode$1$1(this, null), 3, null);
                return;
            } else {
                clearPinCode();
                Delegate delegate = this.pinCodeDelegate;
                if (delegate != null) {
                    delegate.onNonMatchingPinError();
                    return;
                }
                return;
            }
        }
        String str2 = this.pinCodeConfirm;
        if (str2 != null && str2.length() == 0) {
            updatePinIndicatorText("Confirm PIN");
            return;
        }
        if (Intrinsics.areEqual(this.pinCode, this.pinCodeConfirm)) {
            this.passcodeService.setPasscode(this.pinCode);
            Delegate delegate2 = this.pinCodeDelegate;
            if (delegate2 != null) {
                delegate2.onPinCreated();
                return;
            }
            return;
        }
        String str3 = this.pinCodeConfirm;
        if (str3 == null || str3.length() != 4) {
            return;
        }
        clearPinCode();
        updatePinIndicatorText("Choose a 4-digit PIN");
        Delegate delegate3 = this.pinCodeDelegate;
        if (delegate3 != null) {
            delegate3.onPinCreateError("PIN does not match. Please enter PIN again.");
        }
    }

    private final void updatePinIndicatorText(String text) {
        this.pinIndicatorText = text;
        Delegate delegate = this.pinCodeDelegate;
        if (delegate != null) {
            delegate.onPinIndicatorTextChange();
        }
    }
}
