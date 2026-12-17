package com.cccis.cccone.views.authentication.base;

import android.content.DialogInterface;
import android.view.View;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewFactory;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.cccone.views.authentication.sso.AuthenticationResultInfo;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.biometrics.BiometricType;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.okta.authfoundation.credential.Token;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: AuthenticationViewControllerBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u00020\u0006B!\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010%\u001a\u00020&H\u0014J\"\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\u000eH\u0016J\u0010\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020.H\u0016J\u001a\u0010/\u001a\u00020&2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H&J\u0012\u00104\u001a\u00020&2\b\u00102\u001a\u0004\u0018\u000103H\u0004J\b\u00105\u001a\u00020&H\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u0017X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u00028\u0000X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/cccis/cccone/views/authentication/base/AuthenticationViewControllerBase;", "T", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase$Delegate;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/framework/ui/android/INavigationController;)V", "resetPwNew", "", "getResetPwNew", "()Ljava/lang/String;", "setResetPwNew", "(Ljava/lang/String;)V", "resetPwConfirm", "getResetPwConfirm", "setResetPwConfirm", "loadingViewController", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "getLoadingViewController", "()Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "getOktaService", "()Lcom/cccis/cccone/services/sso/IOktaService;", "setOktaService", "(Lcom/cccis/cccone/services/sso/IOktaService;)V", "viewModel", "getViewModel", "()Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;", "setViewModel", "(Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;)V", "run", "", "displayLoginError", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "customTitle", "displayError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onLoginAsyncSuccess", "authenticationResult", "Lcom/cccis/cccone/views/authentication/sso/AuthenticationResultInfo;", "biometricType", "Lcom/cccis/framework/core/android/biometrics/BiometricType;", "onLogin", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AuthenticationViewControllerBase<T extends AuthenticationViewModelBase> extends ActivityViewController<BaseActivity, View> implements AuthenticationViewModelBase.Delegate {
    public static final int $stable = 8;
    private final LoadingViewController loadingViewController;

    @Inject
    public IOktaService oktaService;
    private String resetPwConfirm;
    private String resetPwNew;

    public abstract T getViewModel();

    public abstract void onLoginAsyncSuccess(AuthenticationResultInfo authenticationResult, BiometricType biometricType);

    public abstract void setViewModel(T t);

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthenticationViewControllerBase(BaseActivity activity, View view, INavigationController iNavigationController) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        BaseActivity baseActivity = activity;
        super(baseActivity, view, iNavigationController);
        this.loadingViewController = LoadingViewController.INSTANCE.create(baseActivity, "Connecting to CCC ONE");
    }

    protected final String getResetPwNew() {
        return this.resetPwNew;
    }

    protected final void setResetPwNew(String str) {
        this.resetPwNew = str;
    }

    protected final String getResetPwConfirm() {
        return this.resetPwConfirm;
    }

    protected final void setResetPwConfirm(String str) {
        this.resetPwConfirm = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final LoadingViewController getLoadingViewController() {
        return this.loadingViewController;
    }

    public final IOktaService getOktaService() {
        IOktaService iOktaService = this.oktaService;
        if (iOktaService != null) {
            return iOktaService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oktaService");
        return null;
    }

    public final void setOktaService(IOktaService iOktaService) {
        Intrinsics.checkNotNullParameter(iOktaService, "<set-?>");
        this.oktaService = iOktaService;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        getViewModel().setDelegate(this);
        this.loadingViewController.setMinimumVisiblityDurationMs(2000L);
        addViewController(this.loadingViewController);
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.Delegate
    public void displayLoginError(String errorMessage, DialogInterface.OnDismissListener dismissListener, String customTitle) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(customTitle, "customTitle");
        this.appDialog.displayAlertViewController(ErrorAlertViewFactory.create(this.activity, ErrorAlertType.Login, customTitle, errorMessage, this.appDialog), dismissListener);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_UNABLE_TO_LOGIN, null);
        if (StringsKt.contains((CharSequence) errorMessage, (CharSequence) "Invalid user name or password", true)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_INVALID_USER_NAME_PASSWORD, null);
        }
    }

    @Override // com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.Delegate
    public void displayError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.appDialog.displayError(error, error.getLocalizedMessage());
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(error)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_AUTHENTICATION, EventNames.EVENT_NAME_ERROR_UNABLE_TO_LOGIN, "401");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase$onLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationViewControllerBase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.base.AuthenticationViewControllerBase$onLogin$1", f = "AuthenticationViewControllerBase.kt", i = {1, 2, 2, 3}, l = {83, 86, 87, 102}, m = "invokeSuspend", n = {"token", "token", "authResponse", "ex"}, nl = {84, 87, 89, 103}, s = {"L$0", "L$0", "L$1", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BiometricType $biometricType;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AuthenticationViewControllerBase<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AuthenticationViewControllerBase<T> authenticationViewControllerBase, BiometricType biometricType, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = authenticationViewControllerBase;
            this.$biometricType = biometricType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$biometricType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0092  */
        /* JADX WARN: Code duplicated, block: B:33:0x0093  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Exception exc;
            Token token;
            AuthenticationResponse authenticationResponse;
            Token token2;
            AuthenticationResponse authenticationResponse2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.this$0.getViewModel().startSSOSignInAsync(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    token = (Token) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    authenticationResponse = (AuthenticationResponse) obj;
                    this.L$0 = token;
                    this.L$1 = authenticationResponse;
                    this.label = 3;
                    if (this.this$0.getLoadingViewController().hideAsync(this) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    token2 = token;
                    authenticationResponse2 = authenticationResponse;
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        exc = (Exception) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        this.this$0.displayError(new CCCException("Error occurred while logging in", exc));
                        return Unit.INSTANCE;
                    }
                    authenticationResponse2 = (AuthenticationResponse) this.L$1;
                    token2 = (Token) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                ((AuthenticationViewControllerBase) this.this$0).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_AUTHENTICATION, EventNames.EVENT_NAME_USER_AUTHENTICATED_EVENT, null);
                this.this$0.onLoginAsyncSuccess(new AuthenticationResultInfo(token2, authenticationResponse2), this.$biometricType);
                return Unit.INSTANCE;
                Token token3 = (Token) obj;
                if (token3 != null) {
                    this.this$0.getLoadingViewController().show();
                    this.L$0 = token3;
                    this.label = 2;
                    Object objAuthenticateAsync = this.this$0.getViewModel().authenticateAsync(this);
                    if (objAuthenticateAsync != coroutine_suspended) {
                        token = token3;
                        obj = objAuthenticateAsync;
                        authenticationResponse = (AuthenticationResponse) obj;
                        this.L$0 = token;
                        this.L$1 = authenticationResponse;
                        this.label = 3;
                        if (this.this$0.getLoadingViewController().hideAsync(this) != coroutine_suspended) {
                            token2 = token;
                            authenticationResponse2 = authenticationResponse;
                            ((AuthenticationViewControllerBase) this.this$0).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_AUTHENTICATION, EventNames.EVENT_NAME_USER_AUTHENTICATED_EVENT, null);
                            this.this$0.onLoginAsyncSuccess(new AuthenticationResultInfo(token2, authenticationResponse2), this.$biometricType);
                        }
                    }
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                this.L$0 = e;
                this.L$1 = null;
                this.label = 4;
                if (this.this$0.getLoadingViewController().hideAsync(this) != coroutine_suspended) {
                    exc = e;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    protected final void onLogin(BiometricType biometricType) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(this, biometricType, null), 3, null);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        this.loadingViewController.dispose();
        super.onDispose();
    }
}
