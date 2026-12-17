package com.cccis.cccone.app.ui.views.alerts.session;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.async.WaitUntilFunction;
import com.cccis.cccone.app.startup.AppStartupActivity;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertView;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.authentication.pinCode.PinCodeViewModelKt;
import com.cccis.cccone.xrfmobile.common.exceptions.Exception_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.InvalidSessionException;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.LoadingCloudView;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.UINavigator;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.okta.authfoundation.credential.Token;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: SessionErrorAlertViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010#\u001a\u00020$H\u0014J\u000e\u0010%\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020$H\u0016J\b\u0010(\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020$H\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/cccis/cccone/app/ui/views/alerts/session/SessionErrorAlertViewController;", "Lcom/cccis/cccone/app/ui/views/alerts/error/ErrorAlertViewController;", "activity", "Landroid/app/Activity;", Promotion.ACTION_VIEW, "Lcom/cccis/cccone/app/ui/views/alerts/error/ErrorAlertView;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/views/alerts/error/ErrorAlertView;Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "invalidSessionReasons", "", "", "_shouldNavigateToAuthentication", "", "_loadingCloudView", "Lcom/cccis/framework/ui/LoadingCloudView;", "invalidSessionError", "", "getInvalidSessionError", "()Ljava/lang/Throwable;", "setInvalidSessionError", "(Ljava/lang/Throwable;)V", "viewModel", "Lcom/cccis/cccone/app/ui/views/alerts/session/SessionErrorAlertViewModel;", "getViewModel", "()Lcom/cccis/cccone/app/ui/views/alerts/session/SessionErrorAlertViewModel;", "setViewModel", "(Lcom/cccis/cccone/app/ui/views/alerts/session/SessionErrorAlertViewModel;)V", "navigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "run", "", "tryAuthenticateAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismiss", "navigateToLogin", "showSessionExpired", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SessionErrorAlertViewController extends ErrorAlertViewController {
    public static final int $stable = 8;
    private LoadingCloudView _loadingCloudView;
    private boolean _shouldNavigateToAuthentication;
    private Throwable invalidSessionError;
    private final Set<String> invalidSessionReasons;

    @Inject
    public UINavigator navigator;

    @Inject
    public SessionErrorAlertViewModel viewModel;

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$tryAuthenticateAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionErrorAlertViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController", f = "SessionErrorAlertViewController.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {93, 108, 110, 111, 120, 123}, m = "tryAuthenticateAsync", n = {"waitDismissAction", "waitDismissAction", "token", "reasonFromInvalidSessionException", "reasonFromUnauthorizedMessage", "invalidSessionReason", "shouldForceTokenRefresh", "waitDismissAction", "token", "reasonFromInvalidSessionException", "reasonFromUnauthorizedMessage", "invalidSessionReason", "shouldForceTokenRefresh", "waitDismissAction", "token", "reasonFromInvalidSessionException", "reasonFromUnauthorizedMessage", "invalidSessionReason", "shouldForceTokenRefresh", "waitDismissAction", "token", "reasonFromInvalidSessionException", "reasonFromUnauthorizedMessage", "invalidSessionReason", "authResponse", "it", "shouldForceTokenRefresh", "$i$a$-let-SessionErrorAlertViewController$tryAuthenticateAsync$2", "waitDismissAction", "token", "reasonFromInvalidSessionException", "reasonFromUnauthorizedMessage", "invalidSessionReason", "authResponse", "shouldForceTokenRefresh"}, nl = {95, 110, 111, 116, 121, 124}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 2)
    static final class C08501 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C08501(Continuation<? super C08501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionErrorAlertViewController.this.tryAuthenticateAsync(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionErrorAlertViewController(Activity activity, ErrorAlertView view, ApplicationDialog appDialog) {
        super(activity, view, appDialog);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        this.invalidSessionReasons = SetsKt.setOf((Object[]) new String[]{InvalidSessionException.REASON_GENERIC_UNAUTHORIZED, InvalidSessionException.REASON_OKTA_TOKEN_EXPIRED, InvalidSessionException.REASON_OKTA_TOKEN_INVALID});
        this.shouldAutoDismiss = false;
    }

    public final Throwable getInvalidSessionError() {
        return this.invalidSessionError;
    }

    public final void setInvalidSessionError(Throwable th) {
        this.invalidSessionError = th;
    }

    public final SessionErrorAlertViewModel getViewModel() {
        SessionErrorAlertViewModel sessionErrorAlertViewModel = this.viewModel;
        if (sessionErrorAlertViewModel != null) {
            return sessionErrorAlertViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(SessionErrorAlertViewModel sessionErrorAlertViewModel) {
        Intrinsics.checkNotNullParameter(sessionErrorAlertViewModel, "<set-?>");
        this.viewModel = sessionErrorAlertViewModel;
    }

    public final UINavigator getNavigator() {
        UINavigator uINavigator = this.navigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    public final void setNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.navigator = uINavigator;
    }

    @Override // com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController, com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        super.run();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        LoadingCloudView loadingCloudView = new LoadingCloudView(context, null, 0, null, 14, null);
        this._loadingCloudView = loadingCloudView;
        Intrinsics.checkNotNull(loadingCloudView);
        loadingCloudView.setLoadingCirclesColor(ContextCompat.getColor(this.context, R.color.white));
        ((ErrorAlertView) this.view).getLoadingImageContainer().addView(this._loadingCloudView);
        ((ErrorAlertView) this.view).getLoadingImageContainer().setVisibility(0);
        ((ErrorAlertView) this.view).getImageView().setVisibility(8);
        ((ErrorAlertView) this.view).getTitleTextView().setText("Reconnecting to CCC ONE");
        ((ErrorAlertView) this.view).getSubTitleTextView().setText("");
        ((ErrorAlertView) this.view).getDropDownImage().setVisibility(8);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getIoThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionErrorAlertViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$run$1", f = "SessionErrorAlertViewController.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, nl = {69}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionErrorAlertViewController.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                if (SessionErrorAlertViewController.this.tryAuthenticateAsync(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[Catch: Exception -> 0x0278, TryCatch #0 {Exception -> 0x0278, blocks: (B:13:0x0049, B:16:0x0071, B:87:0x0233, B:88:0x0236, B:19:0x008c, B:80:0x01f2, B:81:0x01f5, B:83:0x01fc, B:22:0x00a7, B:71:0x01b5, B:76:0x01c6, B:25:0x00c2, B:65:0x017a, B:28:0x00cb, B:35:0x00f5, B:37:0x00fb, B:39:0x0109, B:41:0x0110, B:43:0x0114, B:45:0x0122, B:47:0x0128, B:54:0x0138, B:56:0x0140, B:61:0x014c, B:67:0x0183, B:31:0x00df), top: B:95:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:67:0x0183 A[Catch: Exception -> 0x0278, TryCatch #0 {Exception -> 0x0278, blocks: (B:13:0x0049, B:16:0x0071, B:87:0x0233, B:88:0x0236, B:19:0x008c, B:80:0x01f2, B:81:0x01f5, B:83:0x01fc, B:22:0x00a7, B:71:0x01b5, B:76:0x01c6, B:25:0x00c2, B:65:0x017a, B:28:0x00cb, B:35:0x00f5, B:37:0x00fb, B:39:0x0109, B:41:0x0110, B:43:0x0114, B:45:0x0122, B:47:0x0128, B:54:0x0138, B:56:0x0140, B:61:0x014c, B:67:0x0183, B:31:0x00df), top: B:95:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fc A[Catch: Exception -> 0x0278, TryCatch #0 {Exception -> 0x0278, blocks: (B:13:0x0049, B:16:0x0071, B:87:0x0233, B:88:0x0236, B:19:0x008c, B:80:0x01f2, B:81:0x01f5, B:83:0x01fc, B:22:0x00a7, B:71:0x01b5, B:76:0x01c6, B:25:0x00c2, B:65:0x017a, B:28:0x00cb, B:35:0x00f5, B:37:0x00fb, B:39:0x0109, B:41:0x0110, B:43:0x0114, B:45:0x0122, B:47:0x0128, B:54:0x0138, B:56:0x0140, B:61:0x014c, B:67:0x0183, B:31:0x00df), top: B:95:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0231  */
    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:88:0x0236 A[Catch: Exception -> 0x0278, PHI: r2 r3 r7 r8 r9 r10 r11
  0x0236: PHI (r2v28 int) = (r2v24 int), (r2v30 int) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r3v16 kotlin.jvm.internal.Ref$ObjectRef) = (r3v11 kotlin.jvm.internal.Ref$ObjectRef), (r3v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r7v16 java.lang.String) = (r7v10 java.lang.String), (r7v18 java.lang.String) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r8v27 java.lang.String) = (r8v19 java.lang.String), (r8v29 java.lang.String) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r9v15 java.lang.String) = (r9v13 java.lang.String), (r9v17 java.lang.String) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r10v7 com.okta.authfoundation.credential.Token) = (r10v5 com.okta.authfoundation.credential.Token), (r10v9 com.okta.authfoundation.credential.Token) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE]
  0x0236: PHI (r11v3 com.cccis.cccone.app.async.WaitUntilFunction) = (r11v1 com.cccis.cccone.app.async.WaitUntilFunction), (r11v5 com.cccis.cccone.app.async.WaitUntilFunction) binds: [B:82:0x01fa, B:87:0x0233] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x0278, blocks: (B:13:0x0049, B:16:0x0071, B:87:0x0233, B:88:0x0236, B:19:0x008c, B:80:0x01f2, B:81:0x01f5, B:83:0x01fc, B:22:0x00a7, B:71:0x01b5, B:76:0x01c6, B:25:0x00c2, B:65:0x017a, B:28:0x00cb, B:35:0x00f5, B:37:0x00fb, B:39:0x0109, B:41:0x0110, B:43:0x0114, B:45:0x0122, B:47:0x0128, B:54:0x0138, B:56:0x0140, B:61:0x014c, B:67:0x0183, B:31:0x00df), top: B:95:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0277 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object tryAuthenticateAsync(Continuation<? super Boolean> continuation) {
        C08501 c08501;
        WaitUntilFunction waitUntilFunction;
        Object obj;
        Token token;
        Throwable th;
        String reason;
        Throwable th2;
        String str;
        String str2;
        Object objIsTokenExpiredAsync;
        Token token2;
        Object obj2;
        WaitUntilFunction waitUntilFunction2;
        String str3;
        int i;
        Object objAttemptSigninAsync;
        CCCUnauthorizedException cCCUnauthorizedException;
        String message;
        InvalidSessionException invalidSessionException;
        Object obj3;
        Token token3;
        Object objRefreshTokenAsync;
        Token token4;
        WaitUntilFunction waitUntilFunction3;
        String str4;
        String str5;
        String str6;
        Ref.ObjectRef objectRef;
        Object objAuthenticateUserAsync;
        Ref.ObjectRef objectRef2;
        Object obj4;
        Object objWithContext;
        T t;
        if (continuation instanceof C08501) {
            c08501 = (C08501) continuation;
            if ((c08501.label & Integer.MIN_VALUE) != 0) {
                c08501.label -= Integer.MIN_VALUE;
            } else {
                c08501 = new C08501(continuation);
            }
        } else {
            c08501 = new C08501(continuation);
        }
        Object obj5 = c08501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = 1;
        try {
            switch (c08501.label) {
                case 0:
                    ResultKt.throwOnFailure(obj5);
                    WaitUntilFunction waitUntilFunction4 = new WaitUntilFunction(new Function1() { // from class: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return SessionErrorAlertViewController.tryAuthenticateAsync$lambda$0(this.f$0, (AuthenticationResponse) obj6);
                        }
                    }, 2000L);
                    IOktaService oktaService = getViewModel().getOktaService();
                    c08501.L$0 = waitUntilFunction4;
                    c08501.label = 1;
                    Object cachedTokenAsync = oktaService.getCachedTokenAsync(c08501);
                    if (cachedTokenAsync != coroutine_suspended) {
                        waitUntilFunction = waitUntilFunction4;
                        obj = cachedTokenAsync;
                        token = (Token) obj;
                        th = this.invalidSessionError;
                        if (th != null || (invalidSessionException = (InvalidSessionException) Exception_ExtKt.getFirstExceptionOfType(th, Reflection.getOrCreateKotlinClass(InvalidSessionException.class))) == null) {
                            reason = null;
                        } else {
                            reason = invalidSessionException.getReason();
                        }
                        th2 = this.invalidSessionError;
                        if (th2 != null || (cCCUnauthorizedException = (CCCUnauthorizedException) Exception_ExtKt.getFirstExceptionOfType(th2, Reflection.getOrCreateKotlinClass(CCCUnauthorizedException.class))) == null || (message = cCCUnauthorizedException.getMessage()) == null || !this.invalidSessionReasons.contains(message)) {
                            str = null;
                        } else {
                            str = message;
                        }
                        if (reason == null) {
                            str2 = str;
                        } else {
                            str2 = reason;
                        }
                        if (!Intrinsics.areEqual(str2, InvalidSessionException.REASON_OKTA_TOKEN_EXPIRED) && !Intrinsics.areEqual(str2, InvalidSessionException.REASON_OKTA_TOKEN_INVALID)) {
                            i2 = 0;
                        }
                        if (token == null) {
                            SessionErrorAlertViewModel viewModel = getViewModel();
                            c08501.L$0 = waitUntilFunction;
                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token);
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            c08501.I$0 = i2;
                            c08501.label = 2;
                            objAttemptSigninAsync = viewModel.attemptSigninAsync(c08501);
                            if (objAttemptSigninAsync == coroutine_suspended) {
                                int i3 = i2;
                                str3 = str2;
                                i = i3;
                                obj3 = objAttemptSigninAsync;
                                token3 = (Token) obj3;
                                token4 = token3;
                                str5 = reason;
                                waitUntilFunction3 = waitUntilFunction;
                                str6 = str3;
                                str4 = str;
                                objectRef = new Ref.ObjectRef();
                                if (token4 != null) {
                                    SessionErrorAlertViewModel viewModel2 = getViewModel();
                                    c08501.L$0 = waitUntilFunction3;
                                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    c08501.L$5 = objectRef;
                                    c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$7 = objectRef;
                                    c08501.I$0 = i;
                                    c08501.I$1 = 0;
                                    c08501.label = 5;
                                    objAuthenticateUserAsync = viewModel2.authenticateUserAsync(token4, c08501);
                                    if (objAuthenticateUserAsync == coroutine_suspended) {
                                        objectRef2 = objectRef;
                                        t = objAuthenticateUserAsync;
                                        objectRef.element = t;
                                        objectRef = objectRef2;
                                        MainCoroutineDispatcher main = Dispatchers.getMain();
                                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                        c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                        c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                        c08501.L$6 = null;
                                        c08501.L$7 = null;
                                        c08501.I$0 = i;
                                        c08501.label = 6;
                                        objWithContext = BuildersKt.withContext(main, anonymousClass3, c08501);
                                        if (objWithContext == coroutine_suspended) {
                                            return objWithContext;
                                        }
                                    }
                                } else {
                                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                    AnonymousClass3 anonymousClass4 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                    c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                    c08501.L$6 = null;
                                    c08501.L$7 = null;
                                    c08501.I$0 = i;
                                    c08501.label = 6;
                                    objWithContext = BuildersKt.withContext(main2, anonymousClass4, c08501);
                                    if (objWithContext == coroutine_suspended) {
                                        return objWithContext;
                                    }
                                }
                            }
                        } else {
                            IOktaService oktaService2 = getViewModel().getOktaService();
                            c08501.L$0 = waitUntilFunction;
                            c08501.L$1 = token;
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            c08501.I$0 = i2;
                            c08501.label = 3;
                            objIsTokenExpiredAsync = oktaService2.isTokenExpiredAsync(c08501);
                            if (objIsTokenExpiredAsync == coroutine_suspended) {
                                WaitUntilFunction waitUntilFunction5 = waitUntilFunction;
                                token2 = token;
                                obj2 = objIsTokenExpiredAsync;
                                waitUntilFunction2 = waitUntilFunction5;
                                int i4 = i2;
                                str3 = str2;
                                i = i4;
                                if (((Boolean) obj2).booleanValue() && i == 0) {
                                    token4 = token2;
                                    waitUntilFunction3 = waitUntilFunction2;
                                    str4 = str;
                                    str5 = reason;
                                    str6 = str3;
                                    objectRef = new Ref.ObjectRef();
                                    if (token4 != null) {
                                        SessionErrorAlertViewModel viewModel3 = getViewModel();
                                        c08501.L$0 = waitUntilFunction3;
                                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                        c08501.L$5 = objectRef;
                                        c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                                        c08501.L$7 = objectRef;
                                        c08501.I$0 = i;
                                        c08501.I$1 = 0;
                                        c08501.label = 5;
                                        objAuthenticateUserAsync = viewModel3.authenticateUserAsync(token4, c08501);
                                        if (objAuthenticateUserAsync == coroutine_suspended) {
                                            objectRef2 = objectRef;
                                            t = objAuthenticateUserAsync;
                                            objectRef.element = t;
                                            objectRef = objectRef2;
                                            MainCoroutineDispatcher main3 = Dispatchers.getMain();
                                            AnonymousClass3 anonymousClass5 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                            c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                            c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                            c08501.L$6 = null;
                                            c08501.L$7 = null;
                                            c08501.I$0 = i;
                                            c08501.label = 6;
                                            objWithContext = BuildersKt.withContext(main3, anonymousClass5, c08501);
                                            if (objWithContext == coroutine_suspended) {
                                                return objWithContext;
                                            }
                                        }
                                    } else {
                                        MainCoroutineDispatcher main4 = Dispatchers.getMain();
                                        AnonymousClass3 anonymousClass6 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                        c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                        c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                        c08501.L$6 = null;
                                        c08501.L$7 = null;
                                        c08501.I$0 = i;
                                        c08501.label = 6;
                                        objWithContext = BuildersKt.withContext(main4, anonymousClass6, c08501);
                                        if (objWithContext == coroutine_suspended) {
                                            return objWithContext;
                                        }
                                    }
                                } else {
                                    SessionErrorAlertViewModel viewModel4 = getViewModel();
                                    c08501.L$0 = waitUntilFunction2;
                                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token2);
                                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                                    c08501.I$0 = i;
                                    c08501.label = 4;
                                    objRefreshTokenAsync = viewModel4.refreshTokenAsync(c08501);
                                    if (objRefreshTokenAsync != coroutine_suspended) {
                                        waitUntilFunction = waitUntilFunction2;
                                        obj4 = objRefreshTokenAsync;
                                        token3 = (Token) obj4;
                                        token4 = token3;
                                        str5 = reason;
                                        waitUntilFunction3 = waitUntilFunction;
                                        str6 = str3;
                                        str4 = str;
                                        objectRef = new Ref.ObjectRef();
                                        if (token4 != null) {
                                            SessionErrorAlertViewModel viewModel5 = getViewModel();
                                            c08501.L$0 = waitUntilFunction3;
                                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                            c08501.L$5 = objectRef;
                                            c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                                            c08501.L$7 = objectRef;
                                            c08501.I$0 = i;
                                            c08501.I$1 = 0;
                                            c08501.label = 5;
                                            objAuthenticateUserAsync = viewModel5.authenticateUserAsync(token4, c08501);
                                            if (objAuthenticateUserAsync == coroutine_suspended) {
                                                objectRef2 = objectRef;
                                                t = objAuthenticateUserAsync;
                                                objectRef.element = t;
                                                objectRef = objectRef2;
                                                MainCoroutineDispatcher main5 = Dispatchers.getMain();
                                                AnonymousClass3 anonymousClass7 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                                c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                                c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                                c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                                c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                                c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                                c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                                c08501.L$6 = null;
                                                c08501.L$7 = null;
                                                c08501.I$0 = i;
                                                c08501.label = 6;
                                                objWithContext = BuildersKt.withContext(main5, anonymousClass7, c08501);
                                                if (objWithContext == coroutine_suspended) {
                                                    return objWithContext;
                                                }
                                            }
                                        } else {
                                            MainCoroutineDispatcher main6 = Dispatchers.getMain();
                                            AnonymousClass3 anonymousClass8 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                            c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                            c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                            c08501.L$6 = null;
                                            c08501.L$7 = null;
                                            c08501.I$0 = i;
                                            c08501.label = 6;
                                            objWithContext = BuildersKt.withContext(main6, anonymousClass8, c08501);
                                            if (objWithContext == coroutine_suspended) {
                                                return objWithContext;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    WaitUntilFunction waitUntilFunction6 = (WaitUntilFunction) c08501.L$0;
                    ResultKt.throwOnFailure(obj5);
                    waitUntilFunction = waitUntilFunction6;
                    obj = obj5;
                    token = (Token) obj;
                    th = this.invalidSessionError;
                    if (th != null) {
                        reason = null;
                    } else {
                        reason = null;
                    }
                    th2 = this.invalidSessionError;
                    if (th2 != null) {
                        str = null;
                    } else {
                        str = null;
                    }
                    if (reason == null) {
                        str2 = str;
                    } else {
                        str2 = reason;
                    }
                    if (!Intrinsics.areEqual(str2, InvalidSessionException.REASON_OKTA_TOKEN_EXPIRED)) {
                        i2 = 0;
                    }
                    if (token == null) {
                        SessionErrorAlertViewModel viewModel6 = getViewModel();
                        c08501.L$0 = waitUntilFunction;
                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token);
                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                        c08501.I$0 = i2;
                        c08501.label = 2;
                        objAttemptSigninAsync = viewModel6.attemptSigninAsync(c08501);
                        if (objAttemptSigninAsync == coroutine_suspended) {
                            int i5 = i2;
                            str3 = str2;
                            i = i5;
                            obj3 = objAttemptSigninAsync;
                            token3 = (Token) obj3;
                            token4 = token3;
                            str5 = reason;
                            waitUntilFunction3 = waitUntilFunction;
                            str6 = str3;
                            str4 = str;
                            objectRef = new Ref.ObjectRef();
                            if (token4 != null) {
                                SessionErrorAlertViewModel viewModel7 = getViewModel();
                                c08501.L$0 = waitUntilFunction3;
                                c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                c08501.L$5 = objectRef;
                                c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                                c08501.L$7 = objectRef;
                                c08501.I$0 = i;
                                c08501.I$1 = 0;
                                c08501.label = 5;
                                objAuthenticateUserAsync = viewModel7.authenticateUserAsync(token4, c08501);
                                if (objAuthenticateUserAsync == coroutine_suspended) {
                                    objectRef2 = objectRef;
                                    t = objAuthenticateUserAsync;
                                    objectRef.element = t;
                                    objectRef = objectRef2;
                                    MainCoroutineDispatcher main7 = Dispatchers.getMain();
                                    AnonymousClass3 anonymousClass9 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                    c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                    c08501.L$6 = null;
                                    c08501.L$7 = null;
                                    c08501.I$0 = i;
                                    c08501.label = 6;
                                    objWithContext = BuildersKt.withContext(main7, anonymousClass9, c08501);
                                    if (objWithContext == coroutine_suspended) {
                                        return objWithContext;
                                    }
                                }
                            } else {
                                MainCoroutineDispatcher main8 = Dispatchers.getMain();
                                AnonymousClass3 anonymousClass10 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                c08501.L$6 = null;
                                c08501.L$7 = null;
                                c08501.I$0 = i;
                                c08501.label = 6;
                                objWithContext = BuildersKt.withContext(main8, anonymousClass10, c08501);
                                if (objWithContext == coroutine_suspended) {
                                    return objWithContext;
                                }
                            }
                        }
                    } else {
                        IOktaService oktaService3 = getViewModel().getOktaService();
                        c08501.L$0 = waitUntilFunction;
                        c08501.L$1 = token;
                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                        c08501.I$0 = i2;
                        c08501.label = 3;
                        objIsTokenExpiredAsync = oktaService3.isTokenExpiredAsync(c08501);
                        if (objIsTokenExpiredAsync == coroutine_suspended) {
                            WaitUntilFunction waitUntilFunction7 = waitUntilFunction;
                            token2 = token;
                            obj2 = objIsTokenExpiredAsync;
                            waitUntilFunction2 = waitUntilFunction7;
                            int i6 = i2;
                            str3 = str2;
                            i = i6;
                            if (((Boolean) obj2).booleanValue()) {
                            }
                            SessionErrorAlertViewModel viewModel8 = getViewModel();
                            c08501.L$0 = waitUntilFunction2;
                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token2);
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                            c08501.I$0 = i;
                            c08501.label = 4;
                            objRefreshTokenAsync = viewModel8.refreshTokenAsync(c08501);
                            if (objRefreshTokenAsync != coroutine_suspended) {
                                waitUntilFunction = waitUntilFunction2;
                                obj4 = objRefreshTokenAsync;
                                token3 = (Token) obj4;
                                token4 = token3;
                                str5 = reason;
                                waitUntilFunction3 = waitUntilFunction;
                                str6 = str3;
                                str4 = str;
                                objectRef = new Ref.ObjectRef();
                                if (token4 != null) {
                                    SessionErrorAlertViewModel viewModel9 = getViewModel();
                                    c08501.L$0 = waitUntilFunction3;
                                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    c08501.L$5 = objectRef;
                                    c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$7 = objectRef;
                                    c08501.I$0 = i;
                                    c08501.I$1 = 0;
                                    c08501.label = 5;
                                    objAuthenticateUserAsync = viewModel9.authenticateUserAsync(token4, c08501);
                                    if (objAuthenticateUserAsync == coroutine_suspended) {
                                        objectRef2 = objectRef;
                                        t = objAuthenticateUserAsync;
                                        objectRef.element = t;
                                        objectRef = objectRef2;
                                        MainCoroutineDispatcher main9 = Dispatchers.getMain();
                                        AnonymousClass3 anonymousClass11 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                        c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                        c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                        c08501.L$6 = null;
                                        c08501.L$7 = null;
                                        c08501.I$0 = i;
                                        c08501.label = 6;
                                        objWithContext = BuildersKt.withContext(main9, anonymousClass11, c08501);
                                        if (objWithContext == coroutine_suspended) {
                                            return objWithContext;
                                        }
                                    }
                                } else {
                                    MainCoroutineDispatcher main10 = Dispatchers.getMain();
                                    AnonymousClass3 anonymousClass12 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                    c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                    c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                    c08501.L$6 = null;
                                    c08501.L$7 = null;
                                    c08501.I$0 = i;
                                    c08501.label = 6;
                                    objWithContext = BuildersKt.withContext(main10, anonymousClass12, c08501);
                                    if (objWithContext == coroutine_suspended) {
                                        return objWithContext;
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    i = c08501.I$0;
                    str3 = (String) c08501.L$4;
                    str = (String) c08501.L$3;
                    reason = (String) c08501.L$2;
                    waitUntilFunction = (WaitUntilFunction) c08501.L$0;
                    ResultKt.throwOnFailure(obj5);
                    obj3 = obj5;
                    token3 = (Token) obj3;
                    token4 = token3;
                    str5 = reason;
                    waitUntilFunction3 = waitUntilFunction;
                    str6 = str3;
                    str4 = str;
                    objectRef = new Ref.ObjectRef();
                    if (token4 != null) {
                        SessionErrorAlertViewModel viewModel10 = getViewModel();
                        c08501.L$0 = waitUntilFunction3;
                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                        c08501.L$5 = objectRef;
                        c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                        c08501.L$7 = objectRef;
                        c08501.I$0 = i;
                        c08501.I$1 = 0;
                        c08501.label = 5;
                        objAuthenticateUserAsync = viewModel10.authenticateUserAsync(token4, c08501);
                        if (objAuthenticateUserAsync == coroutine_suspended) {
                            objectRef2 = objectRef;
                            t = objAuthenticateUserAsync;
                            objectRef.element = t;
                            objectRef = objectRef2;
                            MainCoroutineDispatcher main11 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass13 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                            c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                            c08501.L$6 = null;
                            c08501.L$7 = null;
                            c08501.I$0 = i;
                            c08501.label = 6;
                            objWithContext = BuildersKt.withContext(main11, anonymousClass13, c08501);
                            if (objWithContext == coroutine_suspended) {
                                return objWithContext;
                            }
                        }
                    } else {
                        MainCoroutineDispatcher main12 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass14 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                        c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                        c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                        c08501.L$6 = null;
                        c08501.L$7 = null;
                        c08501.I$0 = i;
                        c08501.label = 6;
                        objWithContext = BuildersKt.withContext(main12, anonymousClass14, c08501);
                        if (objWithContext == coroutine_suspended) {
                            return objWithContext;
                        }
                    }
                    return coroutine_suspended;
                case 3:
                    i = c08501.I$0;
                    str3 = (String) c08501.L$4;
                    str = (String) c08501.L$3;
                    reason = (String) c08501.L$2;
                    token2 = (Token) c08501.L$1;
                    waitUntilFunction2 = (WaitUntilFunction) c08501.L$0;
                    ResultKt.throwOnFailure(obj5);
                    obj2 = obj5;
                    if (((Boolean) obj2).booleanValue()) {
                    }
                    SessionErrorAlertViewModel viewModel11 = getViewModel();
                    c08501.L$0 = waitUntilFunction2;
                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token2);
                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(reason);
                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                    c08501.I$0 = i;
                    c08501.label = 4;
                    objRefreshTokenAsync = viewModel11.refreshTokenAsync(c08501);
                    if (objRefreshTokenAsync != coroutine_suspended) {
                        waitUntilFunction = waitUntilFunction2;
                        obj4 = objRefreshTokenAsync;
                        token3 = (Token) obj4;
                        token4 = token3;
                        str5 = reason;
                        waitUntilFunction3 = waitUntilFunction;
                        str6 = str3;
                        str4 = str;
                        objectRef = new Ref.ObjectRef();
                        if (token4 != null) {
                            SessionErrorAlertViewModel viewModel12 = getViewModel();
                            c08501.L$0 = waitUntilFunction3;
                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            c08501.L$5 = objectRef;
                            c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                            c08501.L$7 = objectRef;
                            c08501.I$0 = i;
                            c08501.I$1 = 0;
                            c08501.label = 5;
                            objAuthenticateUserAsync = viewModel12.authenticateUserAsync(token4, c08501);
                            if (objAuthenticateUserAsync == coroutine_suspended) {
                                objectRef2 = objectRef;
                                t = objAuthenticateUserAsync;
                                objectRef.element = t;
                                objectRef = objectRef2;
                                MainCoroutineDispatcher main13 = Dispatchers.getMain();
                                AnonymousClass3 anonymousClass15 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                                c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                                c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                                c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                                c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                                c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                c08501.L$6 = null;
                                c08501.L$7 = null;
                                c08501.I$0 = i;
                                c08501.label = 6;
                                objWithContext = BuildersKt.withContext(main13, anonymousClass15, c08501);
                                if (objWithContext == coroutine_suspended) {
                                    return objWithContext;
                                }
                            }
                        } else {
                            MainCoroutineDispatcher main14 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass16 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                            c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                            c08501.L$6 = null;
                            c08501.L$7 = null;
                            c08501.I$0 = i;
                            c08501.label = 6;
                            objWithContext = BuildersKt.withContext(main14, anonymousClass16, c08501);
                            if (objWithContext == coroutine_suspended) {
                                return objWithContext;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    i = c08501.I$0;
                    str3 = (String) c08501.L$4;
                    str = (String) c08501.L$3;
                    reason = (String) c08501.L$2;
                    waitUntilFunction = (WaitUntilFunction) c08501.L$0;
                    ResultKt.throwOnFailure(obj5);
                    obj4 = obj5;
                    token3 = (Token) obj4;
                    token4 = token3;
                    str5 = reason;
                    waitUntilFunction3 = waitUntilFunction;
                    str6 = str3;
                    str4 = str;
                    objectRef = new Ref.ObjectRef();
                    if (token4 != null) {
                        SessionErrorAlertViewModel viewModel13 = getViewModel();
                        c08501.L$0 = waitUntilFunction3;
                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                        c08501.L$5 = objectRef;
                        c08501.L$6 = SpillingKt.nullOutSpilledVariable(token4);
                        c08501.L$7 = objectRef;
                        c08501.I$0 = i;
                        c08501.I$1 = 0;
                        c08501.label = 5;
                        objAuthenticateUserAsync = viewModel13.authenticateUserAsync(token4, c08501);
                        if (objAuthenticateUserAsync == coroutine_suspended) {
                            objectRef2 = objectRef;
                            t = objAuthenticateUserAsync;
                            objectRef.element = t;
                            objectRef = objectRef2;
                            MainCoroutineDispatcher main15 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass17 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                            c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                            c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                            c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                            c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                            c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                            c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                            c08501.L$6 = null;
                            c08501.L$7 = null;
                            c08501.I$0 = i;
                            c08501.label = 6;
                            objWithContext = BuildersKt.withContext(main15, anonymousClass17, c08501);
                            if (objWithContext == coroutine_suspended) {
                                return objWithContext;
                            }
                        }
                    } else {
                        MainCoroutineDispatcher main16 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass18 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                        c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                        c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                        c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                        c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                        c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                        c08501.L$6 = null;
                        c08501.L$7 = null;
                        c08501.I$0 = i;
                        c08501.label = 6;
                        objWithContext = BuildersKt.withContext(main16, anonymousClass18, c08501);
                        if (objWithContext == coroutine_suspended) {
                            return objWithContext;
                        }
                    }
                    return coroutine_suspended;
                case 5:
                    int i7 = c08501.I$1;
                    i = c08501.I$0;
                    objectRef = (Ref.ObjectRef) c08501.L$7;
                    objectRef2 = (Ref.ObjectRef) c08501.L$5;
                    str6 = (String) c08501.L$4;
                    str4 = (String) c08501.L$3;
                    str5 = (String) c08501.L$2;
                    token4 = (Token) c08501.L$1;
                    waitUntilFunction3 = (WaitUntilFunction) c08501.L$0;
                    ResultKt.throwOnFailure(obj5);
                    t = obj5;
                    objectRef.element = t;
                    objectRef = objectRef2;
                    MainCoroutineDispatcher main17 = Dispatchers.getMain();
                    AnonymousClass3 anonymousClass19 = new AnonymousClass3(waitUntilFunction3, objectRef, null);
                    c08501.L$0 = SpillingKt.nullOutSpilledVariable(waitUntilFunction3);
                    c08501.L$1 = SpillingKt.nullOutSpilledVariable(token4);
                    c08501.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                    c08501.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    c08501.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                    c08501.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                    c08501.L$6 = null;
                    c08501.L$7 = null;
                    c08501.I$0 = i;
                    c08501.label = 6;
                    objWithContext = BuildersKt.withContext(main17, anonymousClass19, c08501);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                case 6:
                    int i8 = c08501.I$0;
                    ResultKt.throwOnFailure(obj5);
                    return obj5;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to authenticate during invalid session.", new Object[0]);
            showSessionExpired();
            return Boxing.boxBoolean(false);
        }
    }

    static final AuthenticationResponse tryAuthenticateAsync$lambda$0(final SessionErrorAlertViewController sessionErrorAlertViewController, final AuthenticationResponse authenticationResponse) {
        if (authenticationResponse != null) {
            sessionErrorAlertViewController.dismiss(new Action() { // from class: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$$ExternalSyntheticLambda1
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    SessionErrorAlertViewController.tryAuthenticateAsync$lambda$0$0(this.f$0, authenticationResponse);
                }
            });
            return authenticationResponse;
        }
        Tracer.traceWarning("Authentication was not successful.  Token was either missing/not refreshed or RFCloud didn't return an AuthResponse", new Object[0]);
        sessionErrorAlertViewController.showSessionExpired();
        return authenticationResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryAuthenticateAsync$lambda$0$0(SessionErrorAlertViewController sessionErrorAlertViewController, AuthenticationResponse authenticationResponse) {
        sessionErrorAlertViewController.eventBus.post(new UserReauthenticatedEvent(authenticationResponse));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$tryAuthenticateAsync$3, reason: invalid class name */
    /* JADX INFO: compiled from: SessionErrorAlertViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController$tryAuthenticateAsync$3", f = "SessionErrorAlertViewController.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Ref.ObjectRef<AuthenticationResponse> $authResponse;
        final /* synthetic */ WaitUntilFunction<AuthenticationResponse, AuthenticationResponse> $waitDismissAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(WaitUntilFunction<AuthenticationResponse, AuthenticationResponse> waitUntilFunction, Ref.ObjectRef<AuthenticationResponse> objectRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$waitDismissAction = waitUntilFunction;
            this.$authResponse = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$waitDismissAction, this.$authResponse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WaitUntilFunction<AuthenticationResponse, AuthenticationResponse> waitUntilFunction = this.$waitDismissAction;
                AuthenticationResponse authenticationResponse = this.$authResponse.element;
                this.label = 1;
                obj = waitUntilFunction.invokeAsync(authenticationResponse, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(obj != null);
        }
    }

    @Override // com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController, com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss() {
        if (this._shouldNavigateToAuthentication) {
            navigateToLogin();
        }
        super.dismiss();
    }

    private final void navigateToLogin() {
        if (getViewModel().resetPin()) {
            getNavigator().setNextUI(AppStartupActivity.class).setEnterTransitionResourceId(com.cccis.framework.ui.R.anim.slide_in_bottom).setExitTransitionResourceId(com.cccis.framework.ui.R.anim.hold).showNextUI();
            this.activity.finishAfterTransition();
        } else {
            this.appDialog.displayAlertBar(PinCodeViewModelKt.PIN_RESET_ERROR_MESSAGE);
        }
    }

    private final void showSessionExpired() {
        this._shouldNavigateToAuthentication = true;
        ((ErrorAlertView) this.view).getTitleTextView().setText("Your session expired");
        ((ErrorAlertView) this.view).getSubTitleTextView().setText("You'll need to log in again.");
        startAutoDismissTimer();
    }
}
