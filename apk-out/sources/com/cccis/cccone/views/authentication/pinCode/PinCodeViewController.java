package com.cccis.cccone.views.authentication.pinCode;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.biometric.BiometricPrompt;
import androidx.compose.runtime.ComposerKt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.gridlayout.widget.GridLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.PinLoginViewBinding;
import com.cccis.cccone.modules.authentication.AuthenticationError;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationViewModel;
import com.cccis.cccone.views.authentication.sso.AuthenticationResultInfo;
import com.cccis.cccone.views.main.IApplicationLoader;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.biometrics.BiometricAuthenticationException;
import com.cccis.framework.core.android.biometrics.BiometricAuthenticationResult;
import com.cccis.framework.core.android.biometrics.BiometricType;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.UINavigator;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.okta.authfoundation.credential.Token;
import com.squareup.otto.Bus;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: PinCodeViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u0083\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0083\u0001B!\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010S\u001a\u00020TH\u0014J\b\u0010U\u001a\u00020TH\u0016J\b\u0010V\u001a\u00020TH\u0016J\u000e\u0010W\u001a\u00020T2\u0006\u0010X\u001a\u00020\u001dJ\u0010\u0010Y\u001a\u00020T2\u0006\u0010X\u001a\u00020\u001dH\u0007J\u000e\u0010Z\u001a\u00020T2\u0006\u0010X\u001a\u00020-J\b\u0010[\u001a\u00020TH\u0016J\u0010\u0010\\\u001a\u00020T2\u0006\u0010]\u001a\u00020^H\u0016J\u0010\u0010_\u001a\u00020T2\u0006\u0010`\u001a\u00020aH\u0017J\u001a\u0010b\u001a\u00020T2\u0006\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010fH\u0016J\b\u0010g\u001a\u00020TH\u0016J\b\u0010h\u001a\u00020TH\u0016J\b\u0010i\u001a\u00020TH\u0016J\u0010\u0010j\u001a\u00020T2\u0006\u0010k\u001a\u000201H\u0016J\b\u0010l\u001a\u00020TH\u0016J$\u0010m\u001a\u00020T2\b\u0010n\u001a\u0004\u0018\u00010o2\u0010\u0010p\u001a\f\u0012\u0004\u0012\u00020T0qj\u0002`rH\u0016J\b\u0010s\u001a\u00020TH\u0016J\b\u0010t\u001a\u00020TH\u0016J\b\u0010u\u001a\u00020TH\u0014J\b\u0010v\u001a\u00020TH\u0002J\b\u0010w\u001a\u00020\u0010H\u0002J\b\u0010x\u001a\u00020yH\u0002J\b\u0010|\u001a\u00020TH\u0003J\b\u0010}\u001a\u00020TH\u0002J\b\u0010~\u001a\u00020TH\u0002J\b\u0010\u007f\u001a\u00020TH\u0002J\u0019\u0010\u0080\u0001\u001a\u00020T2\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010qH\u0002J\u0011\u0010\u0081\u0001\u001a\u00020T2\u0006\u0010e\u001a\u00020fH\u0002J\t\u0010\u0082\u0001\u001a\u00020TH\u0002R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00103\"\u0004\b8\u00105R\u001a\u00109\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00103\"\u0004\b;\u00105R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020\u00028\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001e\u0010M\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0010\u0010z\u001a\u0004\u0018\u00010{X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0084\u0001"}, d2 = {"Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewController;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewControllerBase;", "Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel;", "Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel$Delegate;", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController$Delegate;", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Delegate;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "Landroid/view/View;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/framework/ui/android/INavigationController;)V", "biometricPrompt", "Landroidx/biometric/BiometricPrompt;", "biometricAuthenticationUI", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController;", "biometricAuthenticationSetupVC", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController;", "job", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "binding", "Lcom/cccis/cccone/databinding/PinLoginViewBinding;", "biometricButton", "Landroid/widget/ImageButton;", "getBiometricButton", "()Landroid/widget/ImageButton;", "gridLayout", "Landroidx/gridlayout/widget/GridLayout;", "getGridLayout", "()Landroidx/gridlayout/widget/GridLayout;", "lblTitle", "Landroid/widget/TextView;", "getLblTitle", "()Landroid/widget/TextView;", "passcodeDisplayView", "Lcom/cccis/cccone/views/authentication/pinCode/PasscodeDisplayView;", "getPasscodeDisplayView", "()Lcom/cccis/cccone/views/authentication/pinCode/PasscodeDisplayView;", "resetButton", "Landroid/widget/Button;", "getResetButton", "()Landroid/widget/Button;", "biometricTitle", "", "getBiometricTitle", "()Ljava/lang/String;", "setBiometricTitle", "(Ljava/lang/String;)V", "biometricSubTitle", "getBiometricSubTitle", "setBiometricSubTitle", "cancel", "getCancel", "setCancel", "activityNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getActivityNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setActivityNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "applicationLoader", "Lcom/cccis/cccone/views/main/IApplicationLoader;", "getApplicationLoader", "()Lcom/cccis/cccone/views/main/IApplicationLoader;", "setApplicationLoader", "(Lcom/cccis/cccone/views/main/IApplicationLoader;)V", "viewModel", "getViewModel", "()Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewModel;)V", "biometricViewModel", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;", "getBiometricViewModel", "()Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;", "setBiometricViewModel", "(Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;)V", "run", "", "onResume", "onPause", "onDeletePressed", "sender", "onBiometricButtonPressed", "onResetPinPressed", "onBiometricSetupCompleted", "onBiometricAuthenticationSuccess", "result", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "onBiometricAuthenticationFailure", "ex", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationException;", "onLoginAsyncSuccess", "authenticationResult", "Lcom/cccis/cccone/views/authentication/sso/AuthenticationResultInfo;", "biometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "onPinIndicatorTextChange", "onBeginPinConfirm", "onPinCreated", "onPinCreateError", "message", "onNonMatchingPinError", "onPinAuthenticationError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "completion", "Lkotlin/Function0;", "Lcom/cccis/cccone/app/callback/OnComplete;", "onPinAuthenticationSuccess", "willAuthenticateWithCachedCredentialsAsync", "onDispose", "loadAppDataInternal", "createBiometricPrompt", "createPromptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "biometricSetupDialog", "Landroidx/appcompat/app/AlertDialog;", "beginBiometricPrompt", "beginBiometricAuthentication", "loadMainScreen", "resetPasscodeDisplay", "loadAppDataAsync", "trackAnalytics", "attachOnClickListener", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PinCodeViewController extends AuthenticationViewControllerBase<PinCodeViewModel> implements PinCodeViewModel.Delegate, BiometricAuthenticationUIViewController.Delegate, BiometricAuthenticationSetupViewController.Delegate, CoroutineScope {

    @Inject
    public UINavigator activityNavigator;

    @Inject
    public IApplicationLoader applicationLoader;
    private final PinLoginViewBinding binding;
    private BiometricAuthenticationSetupViewController biometricAuthenticationSetupVC;
    private BiometricAuthenticationUIViewController biometricAuthenticationUI;
    private BiometricPrompt biometricPrompt;
    private AlertDialog biometricSetupDialog;
    public String biometricSubTitle;
    public String biometricTitle;

    @Inject
    public BiometricAuthenticationViewModel biometricViewModel;
    public String cancel;
    private final CoroutineContext job;

    @Inject
    public PinCodeViewModel viewModel;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PinCodeViewController.kt */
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
                iArr[BiometricType.FaceId.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BiometricType.TouchId.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BiometricType.Iris.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BiometricType.Generic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinCodeViewController(BaseActivity activity, View view, INavigationController iNavigationController) {
        super(activity, view, iNavigationController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.biometricAuthenticationSetupVC = BiometricAuthenticationSetupViewController.INSTANCE.createInstance(activity, this);
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        PinLoginViewBinding pinLoginViewBindingBind = PinLoginViewBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(pinLoginViewBindingBind, "bind(...)");
        this.binding = pinLoginViewBindingBind;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PinCodeViewController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/authentication/pinCode/PinCodeViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PinCodeViewController createInstance(BaseActivity activity, INavigationController navigator) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.pin_login_view, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new PinCodeViewController(activity, viewInflate, navigator);
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job;
    }

    private final ImageButton getBiometricButton() {
        ImageButton biometricPinButton = this.binding.biometricPinButton;
        Intrinsics.checkNotNullExpressionValue(biometricPinButton, "biometricPinButton");
        return biometricPinButton;
    }

    private final GridLayout getGridLayout() {
        GridLayout gridlayout = this.binding.gridlayout;
        Intrinsics.checkNotNullExpressionValue(gridlayout, "gridlayout");
        return gridlayout;
    }

    private final TextView getLblTitle() {
        TextView lblPasscodeTitle = this.binding.lblPasscodeTitle;
        Intrinsics.checkNotNullExpressionValue(lblPasscodeTitle, "lblPasscodeTitle");
        return lblPasscodeTitle;
    }

    private final PasscodeDisplayView getPasscodeDisplayView() {
        PasscodeDisplayView passcodeDisplay = this.binding.passcodeDisplay;
        Intrinsics.checkNotNullExpressionValue(passcodeDisplay, "passcodeDisplay");
        return passcodeDisplay;
    }

    private final Button getResetButton() {
        Button resetButton = this.binding.resetButton;
        Intrinsics.checkNotNullExpressionValue(resetButton, "resetButton");
        return resetButton;
    }

    public final String getBiometricTitle() {
        String str = this.biometricTitle;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometricTitle");
        return null;
    }

    public final void setBiometricTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.biometricTitle = str;
    }

    public final String getBiometricSubTitle() {
        String str = this.biometricSubTitle;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometricSubTitle");
        return null;
    }

    public final void setBiometricSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.biometricSubTitle = str;
    }

    public final String getCancel() {
        String str = this.cancel;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancel");
        return null;
    }

    public final void setCancel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancel = str;
    }

    public final UINavigator getActivityNavigator() {
        UINavigator uINavigator = this.activityNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityNavigator");
        return null;
    }

    public final void setActivityNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.activityNavigator = uINavigator;
    }

    public final IApplicationLoader getApplicationLoader() {
        IApplicationLoader iApplicationLoader = this.applicationLoader;
        if (iApplicationLoader != null) {
            return iApplicationLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationLoader");
        return null;
    }

    public final void setApplicationLoader(IApplicationLoader iApplicationLoader) {
        Intrinsics.checkNotNullParameter(iApplicationLoader, "<set-?>");
        this.applicationLoader = iApplicationLoader;
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase
    public PinCodeViewModel getViewModel() {
        PinCodeViewModel pinCodeViewModel = this.viewModel;
        if (pinCodeViewModel != null) {
            return pinCodeViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase
    public void setViewModel(PinCodeViewModel pinCodeViewModel) {
        Intrinsics.checkNotNullParameter(pinCodeViewModel, "<set-?>");
        this.viewModel = pinCodeViewModel;
    }

    public final BiometricAuthenticationViewModel getBiometricViewModel() {
        BiometricAuthenticationViewModel biometricAuthenticationViewModel = this.biometricViewModel;
        if (biometricAuthenticationViewModel != null) {
            return biometricAuthenticationViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometricViewModel");
        return null;
    }

    public final void setBiometricViewModel(BiometricAuthenticationViewModel biometricAuthenticationViewModel) {
        Intrinsics.checkNotNullParameter(biometricAuthenticationViewModel, "<set-?>");
        this.biometricViewModel = biometricAuthenticationViewModel;
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase, com.cccis.framework.ui.android.ViewController
    protected void run() {
        getViewModel().setDelegate(this);
        getViewModel().setPinCodeDelegate(this);
        getLblTitle().setText(getViewModel().getPinIndicatorText());
        getResetButton().setVisibility(getViewModel().getIsResetPinVisible() ? 0 : 4);
        String string = this.context.getResources().getString(R.string.cancel_all_caps);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setCancel(string);
        String string2 = this.context.getResources().getString(com.cccis.framework.ui.R.string.login);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setBiometricTitle(string2);
        String string3 = this.context.getResources().getString(com.cccis.framework.ui.R.string.verify_biometric);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        setBiometricSubTitle(string3);
        addViewController(this.biometricAuthenticationSetupVC);
        this.biometricAuthenticationSetupVC.execute();
        attachOnClickListener();
        if (Build.VERSION.SDK_INT >= 29) {
            this.biometricPrompt = createBiometricPrompt();
        }
        this.binding.btnDelete.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinCodeViewController.run$lambda$0(this.f$0, view);
            }
        });
        this.binding.resetButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinCodeViewController.run$lambda$1(this.f$0, view);
            }
        });
        this.binding.biometricPinButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinCodeViewController.run$lambda$2(this.f$0, view);
            }
        });
    }

    static final void run$lambda$0(PinCodeViewController pinCodeViewController, View view) {
        ImageButton btnDelete = pinCodeViewController.binding.btnDelete;
        Intrinsics.checkNotNullExpressionValue(btnDelete, "btnDelete");
        pinCodeViewController.onDeletePressed(btnDelete);
    }

    static final void run$lambda$1(PinCodeViewController pinCodeViewController, View view) {
        Button resetButton = pinCodeViewController.binding.resetButton;
        Intrinsics.checkNotNullExpressionValue(resetButton, "resetButton");
        pinCodeViewController.onResetPinPressed(resetButton);
    }

    static final void run$lambda$2(PinCodeViewController pinCodeViewController, View view) {
        ImageButton biometricPinButton = pinCodeViewController.binding.biometricPinButton;
        Intrinsics.checkNotNullExpressionValue(biometricPinButton, "biometricPinButton");
        pinCodeViewController.onBiometricButtonPressed(biometricPinButton);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        super.onResume();
        TActivity tactivity = this.activity;
        Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type com.cccis.cccone.views.authentication.pinCode.PinLoginActivity");
        if (((PinLoginActivity) tactivity).getIsShowingBiometricSetup()) {
            onPinCreated();
            return;
        }
        getBiometricButton().setVisibility(getViewModel().getIsBiometricLoginVisible() ? 0 : 8);
        if (getBiometricViewModel().isBiometricsSetupOnDevice()) {
            if (Build.VERSION.SDK_INT >= 29) {
                beginBiometricPrompt();
            } else {
                beginBiometricAuthentication();
            }
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onPause() {
        BiometricPrompt biometricPrompt = this.biometricPrompt;
        if (biometricPrompt != null) {
            biometricPrompt.cancelAuthentication();
        }
        getBiometricViewModel().cancelAuthentication();
        super.onPause();
    }

    public final void onDeletePressed(ImageButton sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        getPasscodeDisplayView().setDisplayPasscode(getViewModel().updatePasscode(""));
    }

    public final void onBiometricButtonPressed(ImageButton sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (Build.VERSION.SDK_INT >= 29) {
            beginBiometricPrompt();
        } else {
            beginBiometricAuthentication();
        }
    }

    public final void onResetPinPressed(Button sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new PinCodeViewController$onResetPinPressed$1$1(this, (BaseActivity) this.activity, null), 3, null);
    }

    @Override // com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController.Delegate
    public void onBiometricSetupCompleted() {
        loadAppDataInternal();
    }

    @Override // com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController.Delegate
    public void onBiometricAuthenticationSuccess(BiometricAuthenticationResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        getViewModel().timestampPinCodeLogin();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C10491(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$onBiometricAuthenticationSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PinCodeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$onBiometricAuthenticationSuccess$1", f = "PinCodeViewController.kt", i = {1}, l = {ComposerKt.reuseKey, 211}, m = "invokeSuspend", n = {"token"}, nl = {209, 212}, s = {"L$0"}, v = 2)
    static final class C10491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C10491(Continuation<? super C10491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinCodeViewController.this.new C10491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Token token;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    token = (Token) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                PinCodeViewController.this.onLoginAsyncSuccess(new AuthenticationResultInfo(token, (AuthenticationResponse) obj), PinCodeViewController.this.getBiometricViewModel().getBiometricType());
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = PinCodeViewController.this.getViewModel().refreshTokenIfNecessaryAsync(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            Token token2 = (Token) obj;
            if (token2 != null) {
                PinCodeViewController.this.willAuthenticateWithCachedCredentialsAsync();
                this.L$0 = token2;
                this.label = 2;
                Object objAuthenticateAsync = PinCodeViewController.this.getViewModel().authenticateAsync(this);
                if (objAuthenticateAsync != coroutine_suspended) {
                    token = token2;
                    obj = objAuthenticateAsync;
                    PinCodeViewController.this.onLoginAsyncSuccess(new AuthenticationResultInfo(token, (AuthenticationResponse) obj), PinCodeViewController.this.getBiometricViewModel().getBiometricType());
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController.Delegate
    public void onBiometricAuthenticationFailure(BiometricAuthenticationException ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        BiometricAuthenticationUIViewController biometricAuthenticationUIViewController = this.biometricAuthenticationUI;
        if (biometricAuthenticationUIViewController != null) {
            biometricAuthenticationUIViewController.hide();
        }
        String localizedMessage = ex.getLocalizedMessage();
        if (localizedMessage != null) {
            AuthenticationViewModelBase.Delegate.displayLoginError$default(this, localizedMessage, null, null, 6, null);
        }
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase
    public void onLoginAsyncSuccess(AuthenticationResultInfo authenticationResult, BiometricType biometricType) {
        Intrinsics.checkNotNullParameter(authenticationResult, "authenticationResult");
        if (biometricType != null) {
            trackAnalytics(biometricType);
        }
        loadAppDataInternal();
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onPinIndicatorTextChange() {
        getLblTitle().setText(getViewModel().getPinIndicatorText());
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onBeginPinConfirm() {
        getPasscodeDisplayView().setDisplayPasscode("");
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onPinCreated() {
        if (this.biometricAuthenticationSetupVC.getViewModel().shouldRun()) {
            addViewController(this.biometricAuthenticationSetupVC);
            INavigationController navigator = getNavigator();
            if (navigator != null) {
                navigator.pushViewController(this.biometricAuthenticationSetupVC);
            }
            TActivity tactivity = this.activity;
            Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type com.cccis.cccone.views.authentication.pinCode.PinLoginActivity");
            ((PinLoginActivity) tactivity).setShowingBiometricSetup(true);
            return;
        }
        loadAppDataInternal();
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onPinCreateError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getPasscodeDisplayView().shakeAndVibrate();
        getPasscodeDisplayView().setDisplayPasscode("");
        displayLoginError(message, null, "Unable to Create PIN");
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onNonMatchingPinError() {
        getPasscodeDisplayView().shakeAndVibrate();
        getPasscodeDisplayView().setDisplayPasscode("");
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onPinAuthenticationError(AuthenticationError error, final Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (error != null) {
            this.appDialog.displayError(error, error.getLocalizedMessage(), "Unable to Pin Login");
        }
        getLblTitle().setText(getViewModel().getPinIndicatorText());
        getLoadingViewController().hide(new Action() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda3
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                completion.invoke();
            }
        });
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void onPinAuthenticationSuccess() {
        trackAnalytics(BiometricType.None);
        loadAppDataInternal();
    }

    @Override // com.cccis.cccone.views.authentication.pinCode.PinCodeViewModel.Delegate
    public void willAuthenticateWithCachedCredentialsAsync() {
        getLoadingViewController().setTitle("Connecting to CCC ONE");
        getLoadingViewController().show();
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getViewModel().dispose();
        getBiometricViewModel().dispose();
        super.onDispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAppDataInternal() {
        TActivity tactivity = this.activity;
        Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type com.cccis.cccone.views.authentication.pinCode.PinLoginActivity");
        ((PinLoginActivity) tactivity).setShowingBiometricSetup(false);
        loadAppDataAsync(new Function0() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PinCodeViewController.loadAppDataInternal$lambda$0(this.f$0);
            }
        });
    }

    static final Unit loadAppDataInternal$lambda$0(PinCodeViewController pinCodeViewController) {
        pinCodeViewController.loadMainScreen();
        return Unit.INSTANCE;
    }

    private final BiometricPrompt createBiometricPrompt() {
        Executor mainExecutor = ContextCompat.getMainExecutor(this.context);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        return new BiometricPrompt((FragmentActivity) this.activity, mainExecutor, new BiometricPrompt.AuthenticationCallback() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$createBiometricPrompt$callback$1
            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int errorCode, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                if (errorCode == 13 || errorCode == 10) {
                    return;
                }
                this.this$0.onBiometricAuthenticationFailure(BiometricAuthenticationException.INSTANCE.createInstance(errorCode, errString, true));
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onAuthenticationSucceeded(result);
                this.this$0.onBiometricAuthenticationSuccess(BiometricAuthenticationResult.BiometricsSuccess);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BiometricPrompt.PromptInfo createPromptInfo() {
        if (getBiometricViewModel().isSamsungDevice()) {
            BiometricPrompt.PromptInfo promptInfoBuild = new BiometricPrompt.PromptInfo.Builder().setTitle(getBiometricTitle()).setNegativeButtonText(getCancel()).setConfirmationRequired(false).build();
            Intrinsics.checkNotNull(promptInfoBuild);
            return promptInfoBuild;
        }
        BiometricPrompt.PromptInfo promptInfoBuild2 = new BiometricPrompt.PromptInfo.Builder().setTitle(getBiometricTitle()).setSubtitle(getBiometricSubTitle()).setNegativeButtonText(getCancel()).setConfirmationRequired(false).build();
        Intrinsics.checkNotNull(promptInfoBuild2);
        return promptInfoBuild2;
    }

    private final void beginBiometricPrompt() {
        if (getBiometricViewModel().getBiometricType() == BiometricType.None) {
            return;
        }
        if (getViewModel().canAuthenticateWithBiometrics()) {
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) activity, null, null, new AnonymousClass1(null), 3, null);
        } else if (getBiometricViewModel().isBiometricSetupRequired()) {
            this.biometricSetupDialog = this.appDialog.displayNegativePositivePickerDialog(com.cccis.framework.ui.R.string.setup_required, getBiometricViewModel().getBiometricNotSetupOnDeviceErrorMessage(), R.string.cancel_all_caps, com.cccis.framework.ui.R.string.enable_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PinCodeViewController.beginBiometricPrompt$lambda$0(this.f$0, dialogInterface, i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$beginBiometricPrompt$1, reason: invalid class name */
    /* JADX INFO: compiled from: PinCodeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$beginBiometricPrompt$1", f = "PinCodeViewController.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, nl = {351}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinCodeViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AlertDialog alertDialog = PinCodeViewController.this.biometricSetupDialog;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                this.label = 1;
                if (DelayKt.delay(450L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PinCodeViewController.this.getBiometricViewModel().authenticateXBiometrics(PinCodeViewController.this.biometricPrompt, PinCodeViewController.this.createPromptInfo());
            return Unit.INSTANCE;
        }
    }

    static final void beginBiometricPrompt$lambda$0(PinCodeViewController pinCodeViewController, DialogInterface dialogInterface, int i) {
        if (i == -1) {
            pinCodeViewController.context.startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
        }
    }

    private final void beginBiometricAuthentication() {
        if (getBiometricViewModel().getBiometricType() == BiometricType.None) {
            return;
        }
        BaseActivity baseActivity = (BaseActivity) this.activity;
        if (getViewModel().canAuthenticateWithBiometrics()) {
            BiometricAuthenticationUIViewController.Companion factory = BiometricAuthenticationUIViewController.INSTANCE;
            Intrinsics.checkNotNull(baseActivity);
            BiometricAuthenticationUIViewController biometricAuthenticationUIViewControllerCreateInstance = factory.createInstance(baseActivity, getNavigator(), this);
            addViewController(biometricAuthenticationUIViewControllerCreateInstance);
            biometricAuthenticationUIViewControllerCreateInstance.execute();
            biometricAuthenticationUIViewControllerCreateInstance.show();
            this.biometricAuthenticationUI = biometricAuthenticationUIViewControllerCreateInstance;
            return;
        }
        if (getBiometricViewModel().isBiometricSetupRequired()) {
            BiometricAuthenticationUIViewController biometricAuthenticationUIViewController = this.biometricAuthenticationUI;
            if (biometricAuthenticationUIViewController != null) {
                biometricAuthenticationUIViewController.hide();
            }
            this.appDialog.displayNegativePositivePickerDialog(com.cccis.framework.ui.R.string.setup_required, getBiometricViewModel().getBiometricNotSetupOnDeviceErrorMessage(), R.string.cancel_all_caps, com.cccis.framework.ui.R.string.enable_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    PinCodeViewController.beginBiometricAuthentication$lambda$0$1(this.f$0, dialogInterface, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginBiometricAuthentication$lambda$0$1(PinCodeViewController pinCodeViewController, DialogInterface dialogInterface, int i) {
        if (i == -1) {
            pinCodeViewController.context.startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
        }
    }

    private final void loadMainScreen() {
        TActivity tactivity = this.activity;
        UINavigator activityNavigator = getActivityNavigator();
        if (tactivity == 0 || activityNavigator == null) {
            return;
        }
        activityNavigator.setNextUI(MainActivity.class);
        activityNavigator.showNextUI();
        ((BaseActivity) tactivity).finishAfterTransition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetPasscodeDisplay() {
        getViewModel().clearPinCode();
        getPasscodeDisplayView().shakeAndVibrate();
        getPasscodeDisplayView().setDisplayPasscode("");
    }

    private final void loadAppDataAsync(Function0<Unit> completion) {
        getLoadingViewController().setTitle(getViewModel().getLoadingTitle());
        try {
            getLoadingViewController().show();
            CoroutineScope uiThreadScope = CoroutineApplicationScope.INSTANCE.getUiThreadScope();
            Bus eventBus = this.eventBus;
            Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
            CoroutineScope_ReauthKt.launchWithRetryOnReauth(uiThreadScope, eventBus, new C10481(completion, null), new AnonymousClass2(null));
        } catch (Exception e) {
            this.appDialog.displayError(new Exception("Unable to show the loading view controller. LoadingViewController isDisposed=" + getLoadingViewController().getDisposed() + ", Activity=" + getLoadingViewController().getActivity(), e), "Failed to load application data.  Please re-login and try again.");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$loadAppDataAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PinCodeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$loadAppDataAsync$1", f = "PinCodeViewController.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, nl = {436}, s = {}, v = 2)
    static final class C10481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $completion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10481(Function0<Unit> function0, Continuation<? super C10481> continuation) {
            super(2, continuation);
            this.$completion = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinCodeViewController.this.new C10481(this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (PinCodeViewController.this.getApplicationLoader().loadDataAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LoadingViewController loadingViewController = PinCodeViewController.this.getLoadingViewController();
                final Function0<Unit> function0 = this.$completion;
                loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$loadAppDataAsync$1$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        PinCodeViewController.C10481.invokeSuspend$lambda$0(function0);
                    }
                });
                return Unit.INSTANCE;
            } catch (Exception e) {
                LoadingViewController loadingViewController2 = PinCodeViewController.this.getLoadingViewController();
                final PinCodeViewController pinCodeViewController = PinCodeViewController.this;
                loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$loadAppDataAsync$1$$ExternalSyntheticLambda1
                    @Override // com.cccis.framework.core.common.objectmodel.Action
                    public final void invoke() {
                        PinCodeViewController.C10481.invokeSuspend$lambda$1(pinCodeViewController, e);
                    }
                });
                throw e;
            }
        }

        static final void invokeSuspend$lambda$0(Function0 function0) {
            if (function0 != null) {
                function0.invoke();
            }
        }

        static final void invokeSuspend$lambda$1(PinCodeViewController pinCodeViewController, Exception exc) {
            pinCodeViewController.appDialog.displayError(exc, "Failed to load application data.");
            pinCodeViewController.resetPasscodeDisplay();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$loadAppDataAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: PinCodeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$loadAppDataAsync$2", f = "PinCodeViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinCodeViewController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PinCodeViewController.this.loadAppDataInternal();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void trackAnalytics(BiometricType biometricType) {
        String str;
        if (biometricType == BiometricType.Generic) {
            biometricType = getBiometricViewModel().getBiometricTypeForAnalytics();
        }
        IAnalyticsService iAnalyticsService = this.analyticsService;
        int i = WhenMappings.$EnumSwitchMapping$0[biometricType.ordinal()];
        if (i == 1) {
            str = "PIN Code";
        } else if (i == 2) {
            str = "Face ID";
        } else if (i == 3) {
            str = "Touch ID";
        } else if (i == 4) {
            str = "Iris Scan";
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Biometrics";
        }
        iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_APPLICATION, EventNames.EVENT_NAME_LOCAL_LOGIN, str);
    }

    private final void attachOnClickListener() {
        int childCount = getGridLayout().getChildCount();
        for (int i = 0; i < childCount; i++) {
            final View childAt = getGridLayout().getChildAt(i);
            if (childAt instanceof Button) {
                Button button = (Button) childAt;
                CharSequence text = button.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$$ExternalSyntheticLambda7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PinCodeViewController.attachOnClickListener$lambda$0(this.f$0, childAt, view);
                        }
                    });
                }
            }
        }
    }

    static final void attachOnClickListener$lambda$0(PinCodeViewController pinCodeViewController, View view, View view2) {
        if (pinCodeViewController.getViewModel().getCanInputPinCode()) {
            pinCodeViewController.getPasscodeDisplayView().setDisplayPasscode(pinCodeViewController.getViewModel().updatePasscode(((Button) view).getText().toString()));
        }
    }
}
