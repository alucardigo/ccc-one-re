package com.cccis.cccone.views.authentication.biometric;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.databinding.BiometricAuthenticationSetupViewBinding;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricAuthenticationSetupViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0018\u0019B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;)V", "binding", "Lcom/cccis/cccone/databinding/BiometricAuthenticationSetupViewBinding;", "viewModel", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewModel;)V", "delegate", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Delegate;)V", "run", "", "Factory", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BiometricAuthenticationSetupViewController extends ActivityViewController<BaseActivity, View> {
    private final BiometricAuthenticationSetupViewBinding binding;
    private Delegate delegate;

    @Inject
    public BiometricAuthenticationSetupViewModel viewModel;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BiometricAuthenticationSetupViewController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Delegate;", "", "onBiometricSetupCompleted", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onBiometricSetupCompleted();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthenticationSetupViewController(BaseActivity activity, View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        BiometricAuthenticationSetupViewBinding biometricAuthenticationSetupViewBindingBind = BiometricAuthenticationSetupViewBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(biometricAuthenticationSetupViewBindingBind, "bind(...)");
        this.binding = biometricAuthenticationSetupViewBindingBind;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BiometricAuthenticationSetupViewController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "delegate", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewController$Delegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BiometricAuthenticationSetupViewController createInstance(BaseActivity activity, Delegate delegate) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.biometric_authentication_setup_view, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            BiometricAuthenticationSetupViewController biometricAuthenticationSetupViewController = new BiometricAuthenticationSetupViewController(activity, viewInflate);
            biometricAuthenticationSetupViewController.setDelegate(delegate);
            return biometricAuthenticationSetupViewController;
        }
    }

    public final BiometricAuthenticationSetupViewModel getViewModel() {
        BiometricAuthenticationSetupViewModel biometricAuthenticationSetupViewModel = this.viewModel;
        if (biometricAuthenticationSetupViewModel != null) {
            return biometricAuthenticationSetupViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(BiometricAuthenticationSetupViewModel biometricAuthenticationSetupViewModel) {
        Intrinsics.checkNotNullParameter(biometricAuthenticationSetupViewModel, "<set-?>");
        this.viewModel = biometricAuthenticationSetupViewModel;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        String title = getViewModel().getTitle();
        Integer imageResourceId = getViewModel().getImageResourceId();
        String enableButtonText = getViewModel().getEnableButtonText();
        if (title != null && imageResourceId != null && enableButtonText != null) {
            int iIntValue = imageResourceId.intValue();
            this.binding.textView.setText(title);
            this.binding.imageView.setImageDrawable(ContextCompat.getDrawable(this.context, iIntValue));
            this.binding.btnEnable.setText(enableButtonText);
        }
        this.binding.btnEnable.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiometricAuthenticationSetupViewController.run$lambda$1(this.f$0, view);
            }
        });
        this.binding.btnDisable.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BiometricAuthenticationSetupViewController.run$lambda$2(this.f$0, view);
            }
        });
    }

    static final void run$lambda$1(BiometricAuthenticationSetupViewController biometricAuthenticationSetupViewController, View view) {
        biometricAuthenticationSetupViewController.getViewModel().setBiometricAuthenticationEnabled(true);
        Delegate delegate = biometricAuthenticationSetupViewController.delegate;
        if (delegate != null) {
            delegate.onBiometricSetupCompleted();
        }
    }

    static final void run$lambda$2(BiometricAuthenticationSetupViewController biometricAuthenticationSetupViewController, View view) {
        biometricAuthenticationSetupViewController.getViewModel().setBiometricAuthenticationEnabled(false);
        Delegate delegate = biometricAuthenticationSetupViewController.delegate;
        if (delegate != null) {
            delegate.onBiometricSetupCompleted();
        }
    }
}
