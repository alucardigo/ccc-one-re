package com.cccis.cccone.services.authentication;

import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.authentication.LogoutError;
import com.cccis.cccone.p002domainobjects.AuthenticationErrorSource;
import com.cccis.cccone.p002domainobjects.AuthenticationRequest;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.authentication.LogoutRequest;
import com.cccis.cccone.p002domainobjects.authentication.LogoutResponse;
import com.cccis.cccone.services.appInstall.ApplicationInstallService;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.userCredentials.UserCredentialService;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.security.UserCredential;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.CCCUnauthorizedException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.ui.android.CCCApplication;
import java.util.Date;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AuthenticationServiceImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0!H\u0082@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0013H\u0016J\b\u0010%\u001a\u00020\u0013H\u0016J\u000e\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010!H\u0003J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/cccis/cccone/services/authentication/AuthenticationServiceImpl;", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "authenticationRestApi", "Lcom/cccis/cccone/services/authentication/AuthenticationRestApi;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "userCredentialService", "Lcom/cccis/cccone/services/userCredentials/UserCredentialService;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "applicationInstallService", "Lcom/cccis/cccone/services/appInstall/ApplicationInstallService;", "app", "Lcom/cccis/framework/ui/android/CCCApplication;", "<init>", "(Lcom/cccis/cccone/services/authentication/AuthenticationRestApi;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/cccis/cccone/services/userCredentials/UserCredentialService;Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/cccis/cccone/services/sso/IOktaService;Lcom/cccis/cccone/services/appInstall/ApplicationInstallService;Lcom/cccis/framework/ui/android/CCCApplication;)V", "isSessionExpired", "", "lastAuthenticationTimeStamp", "Ljava/util/Date;", "clearCachedCredentials", "isAuthenticationRequired", "()Z", "authenticateAsync", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "authenticationRequest", "Lcom/cccis/cccone/domainobjects/AuthenticationRequest;", "(Lcom/cccis/cccone/domainobjects/AuthenticationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAuthenticationResult", "", "apiResult", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "(Lcom/cccis/framework/core/common/objectmodel/ApiResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSessionExpired", "isExpired", "didAuthenticateToday", "logoutAsync", "Lcom/cccis/cccone/domainobjects/authentication/LogoutResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyRequiredFeatures", "hasAuthenticationResponseExpired", "authenticationResponse", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationServiceImpl implements AuthenticationService {
    public static final int $stable = 8;
    private final CCCApplication app;
    private final ApplicationInstallService applicationInstallService;
    private final AuthenticationResponseProvider authenticationResponseProvider;
    private final AuthenticationRestApi authenticationRestApi;
    private final AuthorizationService authorizationService;
    private boolean isSessionExpired;
    private Date lastAuthenticationTimeStamp;
    private final IOktaService oktaService;
    private final UserCredentialService userCredentialService;

    /* JADX INFO: renamed from: com.cccis.cccone.services.authentication.AuthenticationServiceImpl$authenticateAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthenticationServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.authentication.AuthenticationServiceImpl", f = "AuthenticationServiceImpl.kt", i = {0, 1, 1}, l = {77, 79}, m = "authenticateAsync", n = {"authenticationRequest", "authenticationRequest", "apiResult"}, nl = {79, 81}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationServiceImpl.this.authenticateAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.authentication.AuthenticationServiceImpl$logoutAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.authentication.AuthenticationServiceImpl", f = "AuthenticationServiceImpl.kt", i = {0, 0}, l = {133}, m = "logoutAsync", n = {"credentials", "request"}, nl = {135}, s = {"L$0", "L$1"}, v = 2)
    static final class C09691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09691(Continuation<? super C09691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationServiceImpl.this.logoutAsync(this);
        }
    }

    @Inject
    public AuthenticationServiceImpl(AuthenticationRestApi authenticationRestApi, AuthenticationResponseProvider authenticationResponseProvider, UserCredentialService userCredentialService, AuthorizationService authorizationService, IOktaService oktaService, ApplicationInstallService applicationInstallService, @ForApplication CCCApplication app) {
        Intrinsics.checkNotNullParameter(authenticationRestApi, "authenticationRestApi");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(userCredentialService, "userCredentialService");
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(applicationInstallService, "applicationInstallService");
        Intrinsics.checkNotNullParameter(app, "app");
        this.authenticationRestApi = authenticationRestApi;
        this.authenticationResponseProvider = authenticationResponseProvider;
        this.userCredentialService = userCredentialService;
        this.authorizationService = authorizationService;
        this.oktaService = oktaService;
        this.applicationInstallService = applicationInstallService;
        this.app = app;
    }

    @Override // com.cccis.cccone.services.authentication.AuthenticationService
    public boolean clearCachedCredentials() {
        try {
            boolean zRemoveCredentials = this.userCredentialService.removeCredentials();
            this.authenticationResponseProvider.clear();
            BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new C09681(null), 1, null);
            return zRemoveCredentials;
        } catch (Exception e) {
            Tracer.traceError(e, "failed to clear cached credentials", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.authentication.AuthenticationServiceImpl$clearCachedCredentials$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AuthenticationServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.authentication.AuthenticationServiceImpl$clearCachedCredentials$1", f = "AuthenticationServiceImpl.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09681(Continuation<? super C09681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthenticationServiceImpl.this.new C09681(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AuthenticationServiceImpl.this.oktaService.clearAsync(this) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.services.authentication.AuthenticationService
    public boolean isAuthenticationRequired() {
        boolean z = this.isSessionExpired;
        boolean z2 = !z;
        if (!z) {
            AuthenticationResponse authenticationResponse = this.authenticationResponseProvider.getAuthenticationResponse();
            if (authenticationResponse == null) {
                Tracer.traceDebug("re-authentication required, authentication response is null", new Object[0]);
            } else if (!hasAuthenticationResponseExpired(authenticationResponse)) {
                if (!didAuthenticateToday()) {
                    Tracer.traceDebug("re-authentication required, user has not authenticated today.", new Object[0]);
                }
            }
            z2 = false;
        }
        return !z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.authentication.AuthenticationService
    public Object authenticateAsync(AuthenticationRequest authenticationRequest, Continuation<? super AuthenticationResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        ApiResult<AuthenticationResponse> apiResult;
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
        Object objAuthenticateAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAuthenticateAsync);
            AuthenticationRestApi authenticationRestApi = this.authenticationRestApi;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(authenticationRequest);
            anonymousClass1.label = 1;
            objAuthenticateAsync = authenticationRestApi.authenticateAsync(authenticationRequest, anonymousClass1);
            if (objAuthenticateAsync != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            authenticationRequest = (AuthenticationRequest) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAuthenticateAsync);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            apiResult = (ApiResult) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objAuthenticateAsync);
        }
        return apiResult.response;
        ApiResult<AuthenticationResponse> apiResult2 = (ApiResult) objAuthenticateAsync;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(authenticationRequest);
        anonymousClass1.L$1 = apiResult2;
        anonymousClass1.label = 2;
        if (handleAuthenticationResult(apiResult2, anonymousClass1) != coroutine_suspended) {
            apiResult = apiResult2;
            return apiResult.response;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleAuthenticationResult(ApiResult<AuthenticationResponse> apiResult, Continuation<? super Unit> continuation) throws CCCUnauthorizedException {
        String errorMessage;
        if (!apiResult.hasError() && apiResult.response != null && this.app.isInForeground()) {
            this.lastAuthenticationTimeStamp = new Date();
            setSessionExpired(false);
            AuthenticationResponse authenticationResponse = apiResult.response;
            Intrinsics.checkNotNull(authenticationResponse);
            AuthenticationResponse authenticationResponse2 = authenticationResponse;
            this.authenticationResponseProvider.setAuthenticationResponse(authenticationResponse2);
            this.userCredentialService.storeCredentials(new UserCredential(authenticationResponse2.userName, ""));
            List<RepairFacility> repairFacilities = authenticationResponse2.repairFacilities;
            Intrinsics.checkNotNullExpressionValue(repairFacilities, "repairFacilities");
            for (RepairFacility repairFacility : repairFacilities) {
                if (repairFacility.id == 0) {
                    Tracer.traceError(new CCCException("Invalid repair facility Id", null, 2, null), "Repair Facility ID is 0 for " + repairFacility + ".name", new Object[0]);
                }
            }
            ApiResult<AuthenticationResponse> apiResultVerifyRequiredFeatures = verifyRequiredFeatures();
            if (apiResultVerifyRequiredFeatures != null && (errorMessage = apiResultVerifyRequiredFeatures.getErrorMessage()) != null) {
                Tracer.traceDebug("onUnauthorizedAccess->" + errorMessage, new Object[0]);
                throw new CCCUnauthorizedException(errorMessage, 0, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.authentication.AuthenticationService
    public void setSessionExpired(boolean isExpired) {
        this.isSessionExpired = isExpired;
    }

    @Override // com.cccis.cccone.services.authentication.AuthenticationService
    public boolean didAuthenticateToday() {
        Date date = this.lastAuthenticationTimeStamp;
        if (date == null) {
            return false;
        }
        Intrinsics.checkNotNull(date);
        Date dateWithoutTime = DateTimeUtil.getDateWithoutTime(date);
        Intrinsics.checkNotNullExpressionValue(dateWithoutTime, "getDateWithoutTime(...)");
        Date dateWithoutTime2 = DateTimeUtil.getDateWithoutTime(new Date());
        Intrinsics.checkNotNullExpressionValue(dateWithoutTime2, "getDateWithoutTime(...)");
        return dateWithoutTime2.compareTo(dateWithoutTime) == 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.authentication.AuthenticationService
    public Object logoutAsync(Continuation<? super LogoutResponse> continuation) throws LogoutError {
        C09691 c09691;
        UserCredential userCredential;
        if (continuation instanceof C09691) {
            c09691 = (C09691) continuation;
            if ((c09691.label & Integer.MIN_VALUE) != 0) {
                c09691.label -= Integer.MIN_VALUE;
            } else {
                c09691 = new C09691(continuation);
            }
        } else {
            c09691 = new C09691(continuation);
        }
        Object obj = c09691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09691.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserCredential credentials = this.userCredentialService.getCredentials();
            if (credentials == null) {
                throw new LogoutError("Unable to logout user without valid credentials");
            }
            String username = credentials.username;
            Intrinsics.checkNotNullExpressionValue(username, "username");
            LogoutRequest logoutRequest = new LogoutRequest(username, this.applicationInstallService.getAppInstallationID());
            AuthenticationRestApi authenticationRestApi = this.authenticationRestApi;
            c09691.L$0 = credentials;
            c09691.L$1 = SpillingKt.nullOutSpilledVariable(logoutRequest);
            c09691.label = 1;
            Object objLogoutAsync = authenticationRestApi.logoutAsync(logoutRequest, c09691);
            if (objLogoutAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
            userCredential = credentials;
            obj = objLogoutAsync;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userCredential = (UserCredential) c09691.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult.hasError()) {
            String str = apiResult.errorMessage;
            if (str == null) {
                str = "Failed to logout user";
            }
            throw new LogoutError(str);
        }
        if (apiResult.response == 0) {
            throw new LogoutError("Invalid response when attempting logout");
        }
        TResponse tresponse = apiResult.response;
        Intrinsics.checkNotNull(tresponse);
        if (!((LogoutResponse) tresponse).getLoggedOut()) {
            throw new LogoutError("Attempt to logout user was not successful.  Username=" + userCredential.username + ", AppInstallID=" + this.applicationInstallService.getAppInstallationID());
        }
        TResponse tresponse2 = apiResult.response;
        Intrinsics.checkNotNull(tresponse2);
        return tresponse2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [TResponse, com.cccis.cccone.domainobjects.AuthenticationResponse] */
    private final ApiResult<AuthenticationResponse> verifyRequiredFeatures() {
        if (!this.authorizationService.hasFeatureCode(FeatureCodes.COMP_EST)) {
            return null;
        }
        ApiResult<AuthenticationResponse> apiResult = new ApiResult<>();
        apiResult.response = new AuthenticationResponse();
        AuthenticationResponse authenticationResponse = apiResult.response;
        Intrinsics.checkNotNull(authenticationResponse);
        authenticationResponse.serverErrorSource = AuthenticationErrorSource.AUTHENTICATION_ERROR_SOURCE_UNKNOWN;
        apiResult.errorMessage = "Comp-Est login not supported.";
        return apiResult;
    }

    private final boolean hasAuthenticationResponseExpired(AuthenticationResponse authenticationResponse) {
        if (DateTimeUtil.daysBetween(new Date(), authenticationResponse.createDateTime) <= 0) {
            return false;
        }
        Tracer.traceDebug("re-authentication required, last authentication response is over 24 hrs old.", new Object[0]);
        return true;
    }
}
