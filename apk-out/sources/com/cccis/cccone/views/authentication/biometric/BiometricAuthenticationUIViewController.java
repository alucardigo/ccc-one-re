package com.cccis.cccone.views.authentication.biometric;

import android.R;
import android.content.DialogInterface;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.BiometricAuthenticationViewBinding;
import com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.cccone.views.authentication.sso.AuthenticationResultInfo;
import com.cccis.framework.core.android.biometrics.BiometricAuthenticationException;
import com.cccis.framework.core.android.biometrics.BiometricAuthenticationResult;
import com.cccis.framework.core.android.biometrics.BiometricType;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.Overlay;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricAuthenticationUIViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0006\u0010 \u001a\u00020\u001dJ\u0006\u0010!\u001a\u00020\u001dJ\u001a\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u001dH\u0014J\b\u0010(\u001a\u00020\u001dH\u0002J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\u001dH\u0002J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00028\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewControllerBase;", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "Landroid/view/View;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/framework/ui/android/INavigationController;)V", "binding", "Lcom/cccis/cccone/databinding/BiometricAuthenticationViewBinding;", "delegate", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController$Delegate;", "overlay", "Lcom/cccis/framework/ui/android/Overlay;", "getOverlay", "()Lcom/cccis/framework/ui/android/Overlay;", "overlay$delegate", "Lkotlin/Lazy;", "failedAttemptsCount", "", "viewModel", "getViewModel", "()Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationViewModel;)V", "run", "", "onEnterPasscodePressed", "onCancelPressed", "show", "hide", "onLoginAsyncSuccess", "authenticationResult", "Lcom/cccis/cccone/views/authentication/sso/AuthenticationResultInfo;", "biometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "onDispose", "beginBiometricAuthentication", "onBiometricAuthenticationFailure", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationException;", "reset", "shakeAndVibrate", "Factory", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BiometricAuthenticationUIViewController extends AuthenticationViewControllerBase<BiometricAuthenticationViewModel> {
    private BiometricAuthenticationViewBinding binding;
    private Delegate delegate;
    private int failedAttemptsCount;

    /* JADX INFO: renamed from: overlay$delegate, reason: from kotlin metadata */
    private final Lazy overlay;

    @Inject
    public BiometricAuthenticationViewModel viewModel;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BiometricAuthenticationUIViewController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController$Delegate;", "", "onBiometricAuthenticationSuccess", "", "result", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationResult;", "onBiometricAuthenticationFailure", "ex", "Lcom/cccis/framework/core/android/biometrics/BiometricAuthenticationException;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onBiometricAuthenticationFailure(BiometricAuthenticationException ex);

        void onBiometricAuthenticationSuccess(BiometricAuthenticationResult result);
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase
    public void onLoginAsyncSuccess(AuthenticationResultInfo authenticationResult, BiometricType biometricType) {
        Intrinsics.checkNotNullParameter(authenticationResult, "authenticationResult");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthenticationUIViewController(BaseActivity activity, View view, INavigationController iNavigationController) {
        super(activity, view, iNavigationController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.overlay = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BiometricAuthenticationUIViewController.overlay_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BiometricAuthenticationUIViewController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "delegate", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController$Delegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BiometricAuthenticationUIViewController createInstance(BaseActivity activity, INavigationController navigator, Delegate delegate) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            BiometricAuthenticationViewBinding biometricAuthenticationViewBindingInflate = BiometricAuthenticationViewBinding.inflate(LayoutInflater.from(activity));
            Intrinsics.checkNotNullExpressionValue(biometricAuthenticationViewBindingInflate, "inflate(...)");
            FrameLayout root = biometricAuthenticationViewBindingInflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            BiometricAuthenticationUIViewController biometricAuthenticationUIViewController = new BiometricAuthenticationUIViewController(activity, root, navigator);
            biometricAuthenticationUIViewController.binding = biometricAuthenticationViewBindingInflate;
            biometricAuthenticationUIViewController.delegate = delegate;
            return biometricAuthenticationUIViewController;
        }
    }

    private final Overlay getOverlay() {
        return (Overlay) this.overlay.getValue();
    }

    static final Overlay overlay_delegate$lambda$0(BiometricAuthenticationUIViewController biometricAuthenticationUIViewController) {
        return new Overlay(biometricAuthenticationUIViewController.context);
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase
    public BiometricAuthenticationViewModel getViewModel() {
        BiometricAuthenticationViewModel biometricAuthenticationViewModel = this.viewModel;
        if (biometricAuthenticationViewModel != null) {
            return biometricAuthenticationViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase
    public void setViewModel(BiometricAuthenticationViewModel biometricAuthenticationViewModel) {
        Intrinsics.checkNotNullParameter(biometricAuthenticationViewModel, "<set-?>");
        this.viewModel = biometricAuthenticationViewModel;
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase, com.cccis.framework.ui.android.ViewController
    protected void run() {
        Overlay overlay = getOverlay();
        overlay.setTapToDismiss(false);
        overlay.setContentView(this.view);
        overlay.setEntranceAnimation(0);
        overlay.setExitAnimation(0);
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding = this.binding;
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding2 = null;
        if (biometricAuthenticationViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            biometricAuthenticationViewBinding = null;
        }
        biometricAuthenticationViewBinding.textView.setText(getViewModel().getTitle());
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding3 = this.binding;
        if (biometricAuthenticationViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            biometricAuthenticationViewBinding3 = null;
        }
        biometricAuthenticationViewBinding3.textView2.setText(getViewModel().getSubTitle());
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding4 = this.binding;
        if (biometricAuthenticationViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            biometricAuthenticationViewBinding4 = null;
        }
        View viewFindViewById = biometricAuthenticationViewBinding4.getRoot().findViewById(R.id.button1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onEnterPasscodePressed();
                }
            });
        }
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding5 = this.binding;
        if (biometricAuthenticationViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            biometricAuthenticationViewBinding2 = biometricAuthenticationViewBinding5;
        }
        View viewFindViewById2 = biometricAuthenticationViewBinding2.getRoot().findViewById(R.id.button2);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onCancelPressed();
                }
            });
        }
        if (getViewModel().isBiometricsSetupOnDevice()) {
            beginBiometricAuthentication();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEnterPasscodePressed() {
        reset();
        hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancelPressed() {
        reset();
        hide();
    }

    public final void show() {
        getOverlay().show();
    }

    public final void hide() {
        getOverlay().hide();
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getViewModel().dispose();
        super.onDispose();
    }

    private final void beginBiometricAuthentication() {
        reset();
        final WeakReference weakReference = new WeakReference(this);
        getViewModel().authenticateAsync(getViewModel().getBiometricType(), new Function1<BiometricAuthenticationResult, Unit>() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController.beginBiometricAuthentication.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BiometricAuthenticationResult biometricAuthenticationResult) {
                invoke2(biometricAuthenticationResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public void invoke2(BiometricAuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BiometricAuthenticationUIViewController biometricAuthenticationUIViewController = weakReference.get();
                if (biometricAuthenticationUIViewController != null) {
                    biometricAuthenticationUIViewController.hide();
                    Delegate delegate = biometricAuthenticationUIViewController.delegate;
                    if (delegate != null) {
                        delegate.onBiometricAuthenticationSuccess(result);
                    }
                }
            }
        }, new AnonymousClass2(weakReference));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$beginBiometricAuthentication$2, reason: invalid class name */
    /* JADX INFO: compiled from: BiometricAuthenticationUIViewController.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002!\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u0007J\u0012\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0096\u0082\u0004¨\u0006\t"}, d2 = {"com/cccis/cccone/views/authentication/biometric/BiometricAuthenticationUIViewController$beginBiometricAuthentication$2", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "Lcom/cccis/cccone/app/callback/OnError;", "invoke", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass2 implements Function1<Throwable, Unit> {
        final /* synthetic */ WeakReference<BiometricAuthenticationUIViewController> $weakSelf;

        /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$beginBiometricAuthentication$2$WhenMappings */
        /* JADX INFO: compiled from: BiometricAuthenticationUIViewController.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BiometricAuthenticationResult.values().length];
                try {
                    iArr[BiometricAuthenticationResult.Cancelled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BiometricAuthenticationResult.Help.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BiometricAuthenticationResult.TooManyAttempts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass2(WeakReference<BiometricAuthenticationUIViewController> weakReference) {
            this.$weakSelf = weakReference;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public void invoke2(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            final BiometricAuthenticationUIViewController biometricAuthenticationUIViewController = this.$weakSelf.get();
            if (biometricAuthenticationUIViewController == null || biometricAuthenticationUIViewController.isDisposed) {
                return;
            }
            String localizedMessage = error.getLocalizedMessage();
            if (error instanceof BiometricAuthenticationException) {
                BiometricAuthenticationException biometricAuthenticationException = (BiometricAuthenticationException) error;
                int i = WhenMappings.$EnumSwitchMapping$0[biometricAuthenticationException.getBiometricAuthenticationResult().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        biometricAuthenticationUIViewController.hide();
                        if (localizedMessage != null) {
                            AuthenticationViewModelBase.Delegate.displayLoginError$default(biometricAuthenticationUIViewController, localizedMessage, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationUIViewController$beginBiometricAuthentication$2$$ExternalSyntheticLambda0
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    biometricAuthenticationUIViewController.show();
                                }
                            }, null, 4, null);
                            return;
                        }
                        return;
                    }
                    if (i != 3) {
                        biometricAuthenticationUIViewController.onBiometricAuthenticationFailure(biometricAuthenticationException);
                        return;
                    }
                    biometricAuthenticationUIViewController.hide();
                    if (localizedMessage != null) {
                        AuthenticationViewModelBase.Delegate.displayLoginError$default(biometricAuthenticationUIViewController, localizedMessage, null, null, 6, null);
                        return;
                    }
                    return;
                }
                return;
            }
            biometricAuthenticationUIViewController.hide();
            if (localizedMessage != null) {
                AuthenticationViewModelBase.Delegate.displayLoginError$default(biometricAuthenticationUIViewController, localizedMessage, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBiometricAuthenticationFailure(BiometricAuthenticationException error) {
        int i = this.failedAttemptsCount + 1;
        this.failedAttemptsCount = i;
        if (i < 6) {
            BiometricAuthenticationViewBinding biometricAuthenticationViewBinding = this.binding;
            BiometricAuthenticationViewBinding biometricAuthenticationViewBinding2 = null;
            if (biometricAuthenticationViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                biometricAuthenticationViewBinding = null;
            }
            biometricAuthenticationViewBinding.enterPasswordContainerView.setVisibility(0);
            BiometricAuthenticationViewBinding biometricAuthenticationViewBinding3 = this.binding;
            if (biometricAuthenticationViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                biometricAuthenticationViewBinding3 = null;
            }
            biometricAuthenticationViewBinding3.textView.setText(com.cccis.cccone.R.string.action_try_again);
            BiometricAuthenticationViewBinding biometricAuthenticationViewBinding4 = this.binding;
            if (biometricAuthenticationViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                biometricAuthenticationViewBinding2 = biometricAuthenticationViewBinding4;
            }
            TextView textView = biometricAuthenticationViewBinding2.textView;
            Intrinsics.checkNotNullExpressionValue(textView, "textView");
            shakeAndVibrate(textView);
            return;
        }
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onBiometricAuthenticationFailure(error);
        }
    }

    private final void reset() {
        getViewModel().cancelAuthentication();
        this.failedAttemptsCount = 0;
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding = this.binding;
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding2 = null;
        if (biometricAuthenticationViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            biometricAuthenticationViewBinding = null;
        }
        biometricAuthenticationViewBinding.textView.setText(getViewModel().getTitle());
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding3 = this.binding;
        if (biometricAuthenticationViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            biometricAuthenticationViewBinding3 = null;
        }
        biometricAuthenticationViewBinding3.textView2.setText(getViewModel().getSubTitle());
        BiometricAuthenticationViewBinding biometricAuthenticationViewBinding4 = this.binding;
        if (biometricAuthenticationViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            biometricAuthenticationViewBinding2 = biometricAuthenticationViewBinding4;
        }
        biometricAuthenticationViewBinding2.enterPasswordContainerView.setVisibility(8);
    }

    private final void shakeAndVibrate(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this.context, com.cccis.framework.ui.R.anim.shake));
        Object systemService = this.context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(500L);
    }
}
