package com.cccis.cccone.app.ui.views.alerts.session;

import android.content.Context;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.sso.SSOError;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.ui.ViewModel;
import com.okta.authfoundation.credential.Token;
import com.okta.webauthenticationui.WebAuthenticationClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SessionErrorAlertViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u001fB=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/app/ui/views/alerts/session/SessionErrorAlertViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "context", "Landroid/content/Context;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "authRequestFactory", "Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "<init>", "(Lcom/cccis/cccone/services/passcode/PasscodeService;Lcom/cccis/cccone/services/authentication/AuthenticationService;Lcom/cccis/cccone/services/sso/IOktaService;Landroid/content/Context;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;)V", "getOktaService", "()Lcom/cccis/cccone/services/sso/IOktaService;", "getAccessTokenAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshTokenAsync", "Lcom/okta/authfoundation/credential/Token;", "attemptSigninAsync", "authenticateUserAsync", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "token", "(Lcom/okta/authfoundation/credential/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPin", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SessionErrorAlertViewModel extends ViewModel<Object> {
    public static final String RECONNECTING_TITLE = "Reconnecting to CCC ONE";
    public static final String SESSION_EXPIRED_SUBTITLE = "You'll need to log in again.";
    public static final String SESSION_EXPIRED_TITLE = "Your session expired";
    private final AuthenticationRequestFactory authRequestFactory;
    private final AuthenticationService authenticationService;
    private final ClientInfo clientInfo;
    private final Context context;
    private final IOktaService oktaService;
    private final PasscodeService passcodeService;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel$getAccessTokenAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionErrorAlertViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel", f = "SessionErrorAlertViewModel.kt", i = {}, l = {30}, m = "getAccessTokenAsync", n = {}, nl = {-1}, s = {}, v = 2)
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
            return SessionErrorAlertViewModel.this.getAccessTokenAsync(this);
        }
    }

    @Inject
    public SessionErrorAlertViewModel(PasscodeService passcodeService, AuthenticationService authenticationService, IOktaService oktaService, @ForActivity Context context, ClientInfo clientInfo, AuthenticationRequestFactory authRequestFactory) {
        Intrinsics.checkNotNullParameter(passcodeService, "passcodeService");
        Intrinsics.checkNotNullParameter(authenticationService, "authenticationService");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authRequestFactory, "authRequestFactory");
        this.passcodeService = passcodeService;
        this.authenticationService = authenticationService;
        this.oktaService = oktaService;
        this.context = context;
        this.clientInfo = clientInfo;
        this.authRequestFactory = authRequestFactory;
    }

    public final IOktaService getOktaService() {
        return this.oktaService;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getAccessTokenAsync(Continuation<? super String> continuation) {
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
        Object cachedTokenAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(cachedTokenAsync);
            IOktaService iOktaService = this.oktaService;
            anonymousClass1.label = 1;
            cachedTokenAsync = iOktaService.getCachedTokenAsync(anonymousClass1);
            if (cachedTokenAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(cachedTokenAsync);
        }
        Token token = (Token) cachedTokenAsync;
        if (token != null) {
            return token.getAccessToken();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel$refreshTokenAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionErrorAlertViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/credential/Token;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel$refreshTokenAsync$2", f = "SessionErrorAlertViewModel.kt", i = {1}, l = {35, 41}, m = "invokeSuspend", n = {"ssoError"}, nl = {36, 44}, s = {"L$0"}, v = 2)
    static final class C08512 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Token>, Object> {
        Object L$0;
        int label;

        C08512(Continuation<? super C08512> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionErrorAlertViewModel.this.new C08512(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Token> continuation) {
            return ((C08512) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = SessionErrorAlertViewModel.this.getOktaService().refreshTokenAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Token token = (Token) obj;
                Tracer.traceInfo("Okta token was refreshed successfully during an invalid session", new Object[0]);
                return token;
            } catch (SSOError e) {
                if (e.isInvalidGrant()) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                    this.label = 2;
                    Object objAttemptSigninAsync = SessionErrorAlertViewModel.this.attemptSigninAsync(this);
                    if (objAttemptSigninAsync != coroutine_suspended) {
                        return objAttemptSigninAsync;
                    }
                } else {
                    throw e;
                }
            } catch (Exception e2) {
                throw e2;
            }
        }
    }

    public final Object refreshTokenAsync(Continuation<? super Token> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08512(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel$attemptSigninAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionErrorAlertViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/credential/Token;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewModel$attemptSigninAsync$2", f = "SessionErrorAlertViewModel.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, nl = {53}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Token>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SessionErrorAlertViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Token> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SSOError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = SessionErrorAlertViewModel.this.getOktaService().startSigninFlowAsync(SessionErrorAlertViewModel.this.context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (Token) obj;
            } catch (SSOError e) {
                if (e.getError() instanceof WebAuthenticationClient.FlowCancelledException) {
                    Tracer.traceInfo("Sign-in attempt was cancelled by user", new Object[0]);
                    return null;
                }
                throw e;
            }
        }
    }

    public final Object attemptSigninAsync(Continuation<? super Token> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(null), continuation);
    }

    public final Object authenticateUserAsync(Token token, Continuation<? super AuthenticationResponse> continuation) {
        return this.authenticationService.authenticateAsync(this.authRequestFactory.create(), continuation);
    }

    public final boolean resetPin() {
        return this.passcodeService.clearPasscode() && this.authenticationService.clearCachedCredentials();
    }
}
