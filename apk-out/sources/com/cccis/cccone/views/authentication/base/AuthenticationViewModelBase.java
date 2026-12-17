package com.cccis.cccone.views.authentication.base;

import android.content.Context;
import android.content.DialogInterface;
import com.cccis.cccone.app.net.interceptors.ApiResultException;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.events.UserAuthenticatedEvent;
import com.cccis.cccone.modules.authentication.AuthenticationError;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.authentication.IdmDownException;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.sso.SSOError;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.security.UserCredential;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.core.common.ui.ViewModel;
import com.google.firebase.messaging.Constants;
import com.google.gson.reflect.TypeToken;
import com.okta.authfoundation.credential.Token;
import com.squareup.otto.Bus;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u00102\u001a\u0004\u0018\u000103H\u0086@¢\u0006\u0002\u00104J\u000e\u00105\u001a\u000206H\u0086@¢\u0006\u0002\u00104J\u0010\u00107\u001a\u0004\u0018\u000103H\u0086@¢\u0006\u0002\u00104J\b\u00108\u001a\u000209H\u0014J\u0012\u0010:\u001a\u0002092\n\u0010;\u001a\u00060<j\u0002`=J\b\u0010>\u001a\u000209H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/framework/core/android/security/UserCredential;", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "authenticationErrorFactory", "Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "eventBus", "Lcom/squareup/otto/Bus;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "authRequestFactory", "Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "context", "Landroid/content/Context;", "<init>", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/services/sso/IOktaService;Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;Landroid/content/Context;)V", "getAuthenticationService", "()Lcom/cccis/cccone/services/authentication/AuthenticationService;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationErrorFactory", "()Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "getEventBus", "()Lcom/squareup/otto/Bus;", "getClientInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "getOktaService", "()Lcom/cccis/cccone/services/sso/IOktaService;", "getAuthRequestFactory", "()Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "getContext", "()Landroid/content/Context;", "useCachedCredentials", "", "getUseCachedCredentials", "()Z", "setUseCachedCredentials", "(Z)V", "delegate", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase$Delegate;)V", "isSigningIn", "startSSOSignInAsync", "Lcom/okta/authfoundation/credential/Token;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticateAsync", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "refreshTokenIfNecessaryAsync", "onDispose", "", "handleLoginError", "authError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "autoSignoutUserAsync", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AuthenticationViewModelBase extends ViewModel<UserCredential> {
    public static final int $stable = 8;
    private final AuthenticationRequestFactory authRequestFactory;
    private final IAuthenticationErrorFactory authenticationErrorFactory;
    private final AuthenticationResponseProvider authenticationResponseProvider;
    private final AuthenticationService authenticationService;
    private final ClientInfo clientInfo;
    private final Context context;
    private Delegate delegate;
    private final Bus eventBus;
    private boolean isSigningIn;
    private final IOktaService oktaService;
    private boolean useCachedCredentials;

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$refreshTokenIfNecessaryAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase", f = "AuthenticationViewModelBase.kt", i = {4}, l = {104, 106, 108, 111, 117, 126}, m = "refreshTokenIfNecessaryAsync", n = {"ssoError"}, nl = {105, 108, 109, 112, 120, -1}, s = {"L$0"}, v = 2)
    static final class C10461 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10461(Continuation<? super C10461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationViewModelBase.this.refreshTokenIfNecessaryAsync(this);
        }
    }

    public AuthenticationViewModelBase(AuthenticationService authenticationService, AuthenticationResponseProvider authenticationResponseProvider, IAuthenticationErrorFactory authenticationErrorFactory, Bus eventBus, ClientInfo clientInfo, IOktaService oktaService, AuthenticationRequestFactory authRequestFactory, Context context) {
        Intrinsics.checkNotNullParameter(authenticationService, "authenticationService");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(authenticationErrorFactory, "authenticationErrorFactory");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(authRequestFactory, "authRequestFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        this.authenticationService = authenticationService;
        this.authenticationResponseProvider = authenticationResponseProvider;
        this.authenticationErrorFactory = authenticationErrorFactory;
        this.eventBus = eventBus;
        this.clientInfo = clientInfo;
        this.oktaService = oktaService;
        this.authRequestFactory = authRequestFactory;
        this.context = context;
    }

    public final AuthenticationService getAuthenticationService() {
        return this.authenticationService;
    }

    public final AuthenticationResponseProvider getAuthenticationResponseProvider() {
        return this.authenticationResponseProvider;
    }

    protected final IAuthenticationErrorFactory getAuthenticationErrorFactory() {
        return this.authenticationErrorFactory;
    }

    public final Bus getEventBus() {
        return this.eventBus;
    }

    public final ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    protected final IOktaService getOktaService() {
        return this.oktaService;
    }

    public final AuthenticationRequestFactory getAuthRequestFactory() {
        return this.authRequestFactory;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getUseCachedCredentials() {
        return this.useCachedCredentials;
    }

    public final void setUseCachedCredentials(boolean z) {
        this.useCachedCredentials = z;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$startSSOSignInAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/credential/Token;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$startSSOSignInAsync$2", f = "AuthenticationViewModelBase.kt", i = {}, l = {58, 61}, m = "invokeSuspend", n = {}, nl = {60, 70}, s = {}, v = 2)
    static final class C10472 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Token>, Object> {
        int label;

        C10472(Continuation<? super C10472> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationViewModelBase.this.new C10472(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Token> continuation) {
            return ((C10472) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
        
            if (r7 == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                goto L5f
            L14:
                r7 = move-exception
                goto L7d
            L16:
                r7 = move-exception
                goto L67
            L18:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L47
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r7 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this
                boolean r7 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.access$isSigningIn$p(r7)
                if (r7 == 0) goto L30
                return r2
            L30:
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r7 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.access$setSigningIn$p(r7, r4)
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r7 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this
                com.cccis.cccone.services.sso.IOktaService r7 = r7.getOktaService()
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r6.label = r4
                java.lang.Object r7 = r7.initializeAsync(r1)
                if (r7 != r0) goto L47
                goto L5e
            L47:
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r7 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                com.cccis.cccone.services.sso.IOktaService r7 = r7.getOktaService()     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r1 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                r6.label = r3     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                java.lang.Object r7 = r7.startSigninFlowAsync(r1, r4)     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                if (r7 != r0) goto L5f
            L5e:
                return r0
            L5f:
                com.okta.authfoundation.credential.Token r7 = (com.okta.authfoundation.credential.Token) r7     // Catch: java.lang.Throwable -> L14 com.cccis.cccone.services.sso.SSOError -> L16
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r6 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.access$setSigningIn$p(r6, r5)
                return r7
            L67:
                java.lang.Throwable r0 = r7.getError()     // Catch: java.lang.Throwable -> L14
                boolean r0 = r0 instanceof com.okta.webauthenticationui.WebAuthenticationClient.FlowCancelledException     // Catch: java.lang.Throwable -> L14
                if (r0 == 0) goto L7c
                java.lang.String r7 = "Sign-in attempt was cancelled by user"
                java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L14
                com.cccis.framework.core.common.api.Tracer.traceInfo(r7, r0)     // Catch: java.lang.Throwable -> L14
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r6 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.access$setSigningIn$p(r6, r5)
                return r2
            L7c:
                throw r7     // Catch: java.lang.Throwable -> L14
            L7d:
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase r6 = com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.this
                com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.access$setSigningIn$p(r6, r5)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase.C10472.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object startSSOSignInAsync(Continuation<? super Token> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C10472(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$authenticateAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$authenticateAsync$2", f = "AuthenticationViewModelBase.kt", i = {1}, l = {77, 79}, m = "invokeSuspend", n = {"authResponse"}, nl = {79, 83}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AuthenticationResponse>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationViewModelBase.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AuthenticationResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws AuthenticationError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Boolean boolBoxBoolean = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = AuthenticationViewModelBase.this.getAuthenticationService().authenticateAsync(AuthenticationViewModelBase.this.getAuthRequestFactory().create(), this);
                    if (obj == coroutine_suspended) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AuthenticationResponse authenticationResponse = (AuthenticationResponse) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return authenticationResponse;
                }
                ResultKt.throwOnFailure(obj);
                Intrinsics.checkNotNull(obj);
                AuthenticationResponse authenticationResponse2 = (AuthenticationResponse) obj;
                this.L$0 = authenticationResponse2;
                this.label = 2;
                return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(AuthenticationViewModelBase.this, authenticationResponse2, null), this) == coroutine_suspended ? coroutine_suspended : authenticationResponse2;
            } catch (Exception e) {
                Exception exc = e;
                Throwable thUnwrapExceptionToTypes = ExceptionUtilKt.unwrapExceptionToTypes(exc, (Class<?>) ApiResultException.class);
                ApiResultException apiResultException = thUnwrapExceptionToTypes instanceof ApiResultException ? (ApiResultException) thUnwrapExceptionToTypes : null;
                ApiResult<AuthenticationResponse> apiResult = apiResultException != null ? (ApiResult) new JsonSerializer().deserialize(apiResultException.getApiResultJson(), new TypeToken<ApiResult<AuthenticationResponse>>() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$authenticateAsync$2$invokeSuspend$$inlined$getApiResult$1
                }.getType()) : null;
                if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc) && apiResult != null) {
                    AuthenticationResponse authenticationResponse3 = AuthenticationViewModelBase.this.getAuthenticationResponseProvider().getAuthenticationResponse();
                    if (authenticationResponse3 != null) {
                        boolBoxBoolean = Boxing.boxBoolean(DateTimeUtil.daysBetween(authenticationResponse3.createDateTime, new Date()) < 10);
                    }
                    if (AuthenticationViewModelBase.this.getUseCachedCredentials() && ExceptionUtilExtensions.INSTANCE.isIdmDownError(apiResult) && boolBoxBoolean != null && boolBoxBoolean.booleanValue()) {
                        Tracer.traceError(new IdmDownException("Cached Credentials IDM Down."), "Unable to authenticate.  Utilizing non expired credentials to proceed.", new Object[0]);
                        AuthenticationResponse authenticationResponse4 = AuthenticationViewModelBase.this.getAuthenticationResponseProvider().getAuthenticationResponse();
                        Intrinsics.checkNotNull(authenticationResponse4);
                        return authenticationResponse4;
                    }
                    throw AuthenticationViewModelBase.this.getAuthenticationErrorFactory().createError(apiResult);
                }
                throw AuthenticationViewModelBase.this.getAuthenticationErrorFactory().createError(exc);
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$authenticateAsync$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$authenticateAsync$2$1", f = "AuthenticationViewModelBase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AuthenticationResponse $authResponse;
            int label;
            final /* synthetic */ AuthenticationViewModelBase this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AuthenticationViewModelBase authenticationViewModelBase, AuthenticationResponse authenticationResponse, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = authenticationViewModelBase;
                this.$authResponse = authenticationResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$authResponse, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getEventBus().post(new UserAuthenticatedEvent(this.$authResponse));
                return Unit.INSTANCE;
            }
        }
    }

    public final Object authenticateAsync(Continuation<? super AuthenticationResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[PHI: r7
  0x007e: PHI (r7v12 java.lang.Object) = (r7v9 java.lang.Object), (r7v1 java.lang.Object) binds: [B:33:0x007b, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object refreshTokenIfNecessaryAsync(Continuation<? super Token> continuation) throws Exception {
        C10461 c10461;
        Object objStartSSOSignInAsync;
        Object cachedTokenAsync;
        if (continuation instanceof C10461) {
            c10461 = (C10461) continuation;
            if ((c10461.label & Integer.MIN_VALUE) != 0) {
                c10461.label -= Integer.MIN_VALUE;
            } else {
                c10461 = new C10461(continuation);
            }
        } else {
            c10461 = new C10461(continuation);
        }
        Object cachedTokenAsync2 = c10461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c10461.label) {
                case 0:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    IOktaService iOktaService = this.oktaService;
                    c10461.label = 1;
                    cachedTokenAsync2 = iOktaService.getCachedTokenAsync(c10461);
                    if (cachedTokenAsync2 != coroutine_suspended) {
                        if (cachedTokenAsync2 == null) {
                            Tracer.traceInfo("Okta access token does not exist.  Will attempt to sign-in...", new Object[0]);
                            c10461.label = 2;
                            objStartSSOSignInAsync = startSSOSignInAsync(c10461);
                            if (objStartSSOSignInAsync == coroutine_suspended) {
                                return objStartSSOSignInAsync;
                            }
                        } else {
                            IOktaService iOktaService2 = this.oktaService;
                            c10461.label = 3;
                            cachedTokenAsync2 = iOktaService2.isTokenExpiredAsync(c10461);
                            if (cachedTokenAsync2 != coroutine_suspended) {
                                if (((Boolean) cachedTokenAsync2).booleanValue()) {
                                    Tracer.traceInfo("Okta access token is expired.  Will request a refresh token now...", new Object[0]);
                                    IOktaService iOktaService3 = this.oktaService;
                                    c10461.label = 4;
                                    cachedTokenAsync2 = iOktaService3.refreshTokenAsync(c10461);
                                    if (cachedTokenAsync2 == coroutine_suspended) {
                                    }
                                    Token token = (Token) cachedTokenAsync2;
                                    Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token.getAccessToken(), new Object[0]);
                                    return token;
                                }
                                Tracer.traceInfo("Okta access token is not expired.  Cached token will be used.", new Object[0]);
                                IOktaService iOktaService4 = this.oktaService;
                                c10461.label = 6;
                                cachedTokenAsync = iOktaService4.getCachedTokenAsync(c10461);
                                if (cachedTokenAsync != coroutine_suspended) {
                                    return cachedTokenAsync;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    if (cachedTokenAsync2 == null) {
                        Tracer.traceInfo("Okta access token does not exist.  Will attempt to sign-in...", new Object[0]);
                        c10461.label = 2;
                        objStartSSOSignInAsync = startSSOSignInAsync(c10461);
                        if (objStartSSOSignInAsync == coroutine_suspended) {
                            return objStartSSOSignInAsync;
                        }
                    } else {
                        IOktaService iOktaService5 = this.oktaService;
                        c10461.label = 3;
                        cachedTokenAsync2 = iOktaService5.isTokenExpiredAsync(c10461);
                        if (cachedTokenAsync2 != coroutine_suspended) {
                            if (((Boolean) cachedTokenAsync2).booleanValue()) {
                                Tracer.traceInfo("Okta access token is expired.  Will request a refresh token now...", new Object[0]);
                                IOktaService iOktaService6 = this.oktaService;
                                c10461.label = 4;
                                cachedTokenAsync2 = iOktaService6.refreshTokenAsync(c10461);
                                if (cachedTokenAsync2 == coroutine_suspended) {
                                }
                                Token token2 = (Token) cachedTokenAsync2;
                                Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token2.getAccessToken(), new Object[0]);
                                return token2;
                            }
                            Tracer.traceInfo("Okta access token is not expired.  Cached token will be used.", new Object[0]);
                            IOktaService iOktaService7 = this.oktaService;
                            c10461.label = 6;
                            cachedTokenAsync = iOktaService7.getCachedTokenAsync(c10461);
                            if (cachedTokenAsync != coroutine_suspended) {
                                return cachedTokenAsync;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    return cachedTokenAsync2;
                case 3:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    if (((Boolean) cachedTokenAsync2).booleanValue()) {
                        Tracer.traceInfo("Okta access token is expired.  Will request a refresh token now...", new Object[0]);
                        IOktaService iOktaService8 = this.oktaService;
                        c10461.label = 4;
                        cachedTokenAsync2 = iOktaService8.refreshTokenAsync(c10461);
                        if (cachedTokenAsync2 == coroutine_suspended) {
                        }
                        Token token3 = (Token) cachedTokenAsync2;
                        Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token3.getAccessToken(), new Object[0]);
                        return token3;
                    }
                    Tracer.traceInfo("Okta access token is not expired.  Cached token will be used.", new Object[0]);
                    IOktaService iOktaService9 = this.oktaService;
                    c10461.label = 6;
                    cachedTokenAsync = iOktaService9.getCachedTokenAsync(c10461);
                    if (cachedTokenAsync != coroutine_suspended) {
                        return cachedTokenAsync;
                    }
                    return coroutine_suspended;
                case 4:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    Token token4 = (Token) cachedTokenAsync2;
                    Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token4.getAccessToken(), new Object[0]);
                    return token4;
                case 5:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    return cachedTokenAsync2;
                case 6:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    return cachedTokenAsync2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (SSOError e) {
            if (e.isInvalidGrant()) {
                c10461.L$0 = SpillingKt.nullOutSpilledVariable(e);
                c10461.label = 5;
                Object objStartSSOSignInAsync2 = startSSOSignInAsync(c10461);
                if (objStartSSOSignInAsync2 != coroutine_suspended) {
                    return objStartSSOSignInAsync2;
                }
            } else {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    @Override // com.cccis.framework.core.android.objectModel.BaseModel
    protected void onDispose() {
        this.delegate = null;
        super.onDispose();
    }

    public final void handleLoginError(Exception authError) {
        Intrinsics.checkNotNullParameter(authError, "authError");
        if (authError instanceof AuthenticationError.PasswordResetOrExpired) {
            Delegate delegate = this.delegate;
            if (delegate != null) {
                Delegate.displayLoginError$default(delegate, ((AuthenticationError.PasswordResetOrExpired) authError).toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.EmptyUsername) {
            Delegate delegate2 = this.delegate;
            if (delegate2 != null) {
                Delegate.displayLoginError$default(delegate2, ((AuthenticationError.EmptyUsername) authError).toString(), null, null, 6, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.EmptyPassword) {
            Delegate delegate3 = this.delegate;
            if (delegate3 != null) {
                Delegate.displayLoginError$default(delegate3, ((AuthenticationError.EmptyPassword) authError).toString(), null, null, 6, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.Idm) {
            Delegate delegate4 = this.delegate;
            if (delegate4 != null) {
                Delegate.displayLoginError$default(delegate4, ((AuthenticationError.Idm) authError).getErrorMessage(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.Oam) {
            Delegate delegate5 = this.delegate;
            if (delegate5 != null) {
                Delegate.displayLoginError$default(delegate5, ((AuthenticationError.Oam) authError).getErrorMessage(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.Generic401) {
            Delegate delegate6 = this.delegate;
            if (delegate6 != null) {
                Delegate.displayLoginError$default(delegate6, ((AuthenticationError.Generic401) authError).getErrorMessage(), null, null, 6, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.Generic) {
            Delegate delegate7 = this.delegate;
            if (delegate7 != null) {
                delegate7.displayError(((AuthenticationError.Generic) authError).getError());
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.InvalidRFUserError) {
            Delegate delegate8 = this.delegate;
            if (delegate8 != null) {
                Delegate.displayLoginError$default(delegate8, ((AuthenticationError.InvalidRFUserError) authError).toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.InvalidRoleError) {
            Delegate delegate9 = this.delegate;
            if (delegate9 != null) {
                Delegate.displayLoginError$default(delegate9, ((AuthenticationError.InvalidRoleError) authError).toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda4
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
                return;
            }
            return;
        }
        if (authError instanceof AuthenticationError.UserAccountInactiveError) {
            Delegate delegate10 = this.delegate;
            if (delegate10 != null) {
                Delegate.displayLoginError$default(delegate10, ((AuthenticationError.UserAccountInactiveError) authError).toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
                return;
            }
            return;
        }
        boolean z = authError instanceof AuthenticationError.FeatureCodeMissingError;
        Delegate delegate11 = this.delegate;
        if (z) {
            if (delegate11 != null) {
                Delegate.displayLoginError$default(delegate11, ((AuthenticationError.FeatureCodeMissingError) authError).toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$$ExternalSyntheticLambda6
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        this.f$0.autoSignoutUserAsync();
                    }
                }, null, 4, null);
            }
        } else if (delegate11 != null) {
            String localizedMessage = authError.getLocalizedMessage();
            Intrinsics.checkNotNullExpressionValue(localizedMessage, "getLocalizedMessage(...)");
            Delegate.displayLoginError$default(delegate11, localizedMessage, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$autoSignoutUserAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase$autoSignoutUserAsync$1", f = "AuthenticationViewModelBase.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, nl = {158}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationViewModelBase.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (AuthenticationViewModelBase.this.getOktaService().signoutAsync(AuthenticationViewModelBase.this.getContext(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to start OKTA signout flow from authentication error.   User needs to logout of Okta in order to proceed.", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void autoSignoutUserAsync() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase$Delegate;", "", "displayLoginError", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "customTitle", "displayError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void displayError(Throwable error);

        void displayLoginError(String errorMessage, DialogInterface.OnDismissListener dismissListener, String customTitle);

        /* JADX INFO: compiled from: AuthenticationViewModelBase.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        static /* synthetic */ void displayLoginError$default(Delegate delegate, String str, DialogInterface.OnDismissListener onDismissListener, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayLoginError");
            }
            if ((i & 2) != 0) {
                onDismissListener = null;
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            delegate.displayLoginError(str, onDismissListener, str2);
        }
    }
}
