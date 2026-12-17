package com.cccis.cccone.services.sso;

import android.content.Context;
import android.content.SharedPreferences;
import com.cccis.cccone.app.okta.CredentialTokenStorage;
import com.cccis.cccone.app.okta.DefaultCredentialSharedPrefs;
import com.cccis.cccone.events.SSOTokenRefreshed;
import com.cccis.cccone.events.UserSignedInEvent;
import com.cccis.cccone.xrfmobile.services.environment.EnvironmentSetting;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.environment.OktaConfig;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.okta.authfoundation.AuthFoundationDefaults;
import com.okta.authfoundation.client.IdTokenValidator;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.OidcConfiguration;
import com.okta.authfoundation.client.SharedPreferencesCache;
import com.okta.authfoundation.credential.Credential;
import com.okta.authfoundation.credential.CredentialDataSource;
import com.okta.webauthenticationui.WebAuthenticationClient;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import external.sdk.pendo.io.mozilla.javascript.Token;
import javax.inject.Inject;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: OktaService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-BC\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0016\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0007J\u000e\u0010%\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0018J\u0016\u0010&\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010'J\u000e\u0010)\u001a\u00020 H\u0096@¢\u0006\u0002\u0010\u0018J\u000e\u0010*\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010\u0018J\u000e\u0010+\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010\u0018J\b\u0010,\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/cccis/cccone/services/sso/OktaService;", "Lcom/cccis/cccone/services/sso/IOktaService;", "context", "Landroid/content/Context;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "credentialTokenStorage", "Lcom/cccis/cccone/app/okta/CredentialTokenStorage;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "eventBus", "Lcom/squareup/otto/Bus;", "defaultSharedPrefsProvider", "Ljavax/inject/Provider;", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/cccone/app/okta/CredentialTokenStorage;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/squareup/otto/Bus;Ljavax/inject/Provider;)V", "initialized", "", "oktaConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;", "isSignedIn", "getDefaultCredential", "Lcom/okta/authfoundation/credential/Credential;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "getOidcClient", "()Lcom/okta/authfoundation/client/OidcClient;", "isSSOEnabled", "()Z", "getCachedTokenAsync", "Lcom/okta/authfoundation/credential/Token;", "onSelectedEnvironmentChanged", "", "environmentSetting", "Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "isTokenExpiredAsync", "startSigninFlowAsync", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signoutAsync", "refreshTokenAsync", "clearAsync", "initializeAsync", "initializeCredentialBootstrap", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OktaService implements IOktaService {
    public static final String OKTA_INVALID_DATE_TIME_ERROR = "The current time MUST be before the time represented by the exp Claim.";
    public static final String OKTA_INVALID_GRANT_ERROR = "invalid_grant";
    public static final String SSO_INVALID_DATE_TIME_ERROR_MSG = "The device date/time is invalid, please ensure your clock is correct";
    private final Context context;
    private final CredentialTokenStorage credentialTokenStorage;
    private final Provider<SharedPreferences> defaultSharedPrefsProvider;
    private final IEnvironmentSettingsService environmentSettingsService;
    private final Bus eventBus;
    private boolean initialized;
    private boolean isSignedIn;
    private final NetworkConnectivityService networkConnectivityService;
    private OktaConfig oktaConfig;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$clearAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {}, l = {186, 186}, m = "clearAsync", n = {}, nl = {186, 187}, s = {}, v = 2)
    static final class C10191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10191(Continuation<? super C10191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.clearAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$getCachedTokenAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {}, l = {69}, m = "getCachedTokenAsync", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C10201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10201(Continuation<? super C10201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.getCachedTokenAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$initializeAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {}, l = {192, 199}, m = "initializeAsync", n = {}, nl = {195, 200}, s = {}, v = 2)
    static final class C10211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10211(Continuation<? super C10211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.initializeAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$isTokenExpiredAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {1}, l = {83, 87}, m = "isTokenExpiredAsync", n = {"token"}, nl = {85, 91}, s = {"L$0"}, v = 2)
    static final class C10221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10221(Continuation<? super C10221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.isTokenExpiredAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$refreshTokenAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {2, 2}, l = {Token.GENEXPR, Token.GENEXPR, 176}, m = "refreshTokenAsync", n = {"result", "token"}, nl = {Token.GENEXPR, Token.METHOD, external.sdk.pendo.io.mozilla.javascript.Context.VERSION_1_8}, s = {"L$0", "L$1"}, v = 2)
    static final class C10231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10231(Continuation<? super C10231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.refreshTokenAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$signoutAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4}, l = {141, 141, 143, 155, 156}, m = "signoutAsync", n = {"context", "context", "context", "idToken", "context", "idToken", "result", "context", "idToken", "result", "credential", "$i$a$-let-OktaService$signoutAsync$2"}, nl = {141, 143, 149, 156, 157}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    static final class C10241 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C10241(Continuation<? super C10241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.signoutAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$startSigninFlowAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService", f = "OktaService.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 3}, l = {99, 115, 116, 122}, m = "startSigninFlowAsync", n = {"context", "context", "result", "context", "result", "credential", "context", "result", "credential", "token"}, nl = {104, 116, 117, 126}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C10251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C10251(Continuation<? super C10251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OktaService.this.startSigninFlowAsync(null, this);
        }
    }

    @Override // com.cccis.cccone.services.sso.IOktaService
    public boolean isSSOEnabled() {
        return true;
    }

    @Inject
    public OktaService(@ForApplication Context context, NetworkConnectivityService networkConnectivityService, CredentialTokenStorage credentialTokenStorage, IEnvironmentSettingsService environmentSettingsService, Bus eventBus, @DefaultCredentialSharedPrefs Provider<SharedPreferences> defaultSharedPrefsProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(credentialTokenStorage, "credentialTokenStorage");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(defaultSharedPrefsProvider, "defaultSharedPrefsProvider");
        this.context = context;
        this.networkConnectivityService = networkConnectivityService;
        this.credentialTokenStorage = credentialTokenStorage;
        this.environmentSettingsService = environmentSettingsService;
        this.eventBus = eventBus;
        this.defaultSharedPrefsProvider = defaultSharedPrefsProvider;
        eventBus.register(this);
        this.oktaConfig = environmentSettingsService.getSelectedEnvironment().getOktaConfigInfo();
        BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(null), 1, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$1, reason: invalid class name */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService$1", f = "OktaService.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, nl = {56}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OktaService.this.new AnonymousClass1(continuation);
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
                if (OktaService.this.initializeAsync(this) == coroutine_suspended) {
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
    public final Object getDefaultCredential(Continuation<? super Credential> continuation) {
        return OktaCredentialBootstrap.INSTANCE.defaultCredential(continuation);
    }

    private final OidcClient getOidcClient() {
        return OktaCredentialBootstrap.INSTANCE.getOidcClient();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.sso.IOktaService
    public Object getCachedTokenAsync(Continuation<? super com.okta.authfoundation.credential.Token> continuation) {
        C10201 c10201;
        if (continuation instanceof C10201) {
            c10201 = (C10201) continuation;
            if ((c10201.label & Integer.MIN_VALUE) != 0) {
                c10201.label -= Integer.MIN_VALUE;
            } else {
                c10201 = new C10201(continuation);
            }
        } else {
            c10201 = new C10201(continuation);
        }
        Object defaultCredential = c10201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10201.label;
        if (i == 0) {
            ResultKt.throwOnFailure(defaultCredential);
            c10201.label = 1;
            defaultCredential = getDefaultCredential(c10201);
            if (defaultCredential == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(defaultCredential);
        }
        return ((Credential) defaultCredential).getToken();
    }

    @Subscribe
    public final void onSelectedEnvironmentChanged(EnvironmentSetting environmentSetting) {
        Intrinsics.checkNotNullParameter(environmentSetting, "environmentSetting");
        try {
            this.oktaConfig = environmentSetting.getOktaConfigInfo();
            OktaCredentialBootstrap.INSTANCE.reset$androidApp();
            initializeCredentialBootstrap();
        } catch (Exception e) {
            Tracer.traceError(e, "failed to re-initialize the Okta Credential bootstrap after changing active environment", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (r7 == r1) goto L28;
     */
    @Override // com.cccis.cccone.services.sso.IOktaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isTokenExpiredAsync(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.services.sso.OktaService.C10221
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.services.sso.OktaService$isTokenExpiredAsync$1 r0 = (com.cccis.cccone.services.sso.OktaService.C10221) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.services.sso.OktaService$isTokenExpiredAsync$1 r0 = new com.cccis.cccone.services.sso.OktaService$isTokenExpiredAsync$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            com.okta.authfoundation.credential.Token r6 = (com.okta.authfoundation.credential.Token) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L77
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.label = r4
            java.lang.Object r7 = r6.getDefaultCredential(r0)
            if (r7 != r1) goto L49
            goto L76
        L49:
            com.okta.authfoundation.credential.Credential r7 = (com.okta.authfoundation.credential.Credential) r7
            com.okta.authfoundation.credential.Token r7 = r7.getToken()
            if (r7 == 0) goto L56
            java.lang.String r2 = r7.getAccessToken()
            goto L57
        L56:
            r2 = 0
        L57:
            if (r2 != 0) goto L5e
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r6
        L5e:
            com.okta.authfoundation.client.OidcClient r6 = r6.getOidcClient()
            com.okta.authfoundation.credential.TokenType r2 = com.okta.authfoundation.credential.TokenType.ACCESS_TOKEN
            java.lang.String r5 = r7.getAccessToken()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r7 = r6.introspectToken(r2, r5, r0)
            if (r7 != r1) goto L77
        L76:
            return r1
        L77:
            com.okta.authfoundation.client.OidcClientResult r7 = (com.okta.authfoundation.client.OidcClientResult) r7
            java.lang.Object r6 = r7.getOrThrow()
            com.okta.authfoundation.client.dto.OidcIntrospectInfo r6 = (com.okta.authfoundation.client.dto.OidcIntrospectInfo) r6
            boolean r6 = r6.getActive()
            r6 = r6 ^ r4
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.sso.OktaService.isTokenExpiredAsync(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x012e  */
    /* JADX WARN: Code duplicated, block: B:50:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.cccis.cccone.services.sso.IOktaService
    public Object startSigninFlowAsync(Context context, Continuation<? super com.okta.authfoundation.credential.Token> continuation) throws DeviceOfflineException, SSOError {
        C10251 c10251;
        C10251 c10252;
        Context context2;
        OidcClientResult oidcClientResult;
        Context context3;
        Credential credential;
        com.okta.authfoundation.credential.Token token;
        C10251 c10253;
        C10251 c10254;
        OidcClientResult oidcClientResult2;
        Context context4;
        com.okta.authfoundation.credential.Token token2;
        MainCoroutineDispatcher main;
        C10262 c10262;
        if (continuation instanceof C10251) {
            c10251 = (C10251) continuation;
            if ((c10251.label & Integer.MIN_VALUE) != 0) {
                c10251.label -= Integer.MIN_VALUE;
            } else {
                c10251 = new C10251(continuation);
            }
        } else {
            c10251 = new C10251(continuation);
        }
        C10251 c10255 = c10251;
        Object objLogin$default = c10255.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10255.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLogin$default);
            if (!this.networkConnectivityService.isDeviceOnline()) {
                throw new DeviceOfflineException();
            }
            WebAuthenticationClient webAuthenticationClientCreateWebAuthenticationClient$default = WebAuthenticationClient.Companion.createWebAuthenticationClient$default(WebAuthenticationClient.INSTANCE, getOidcClient(), null, 1, null);
            String signinRedirectUri = this.oktaConfig.getSigninRedirectUri();
            c10255.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c10255.label = 1;
            c10252 = c10255;
            objLogin$default = WebAuthenticationClient.login$default(webAuthenticationClientCreateWebAuthenticationClient$default, context, signinRedirectUri, null, null, c10252, 12, null);
            if (objLogin$default != coroutine_suspended) {
                context2 = context;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            context2 = (Context) c10255.L$0;
            ResultKt.throwOnFailure(objLogin$default);
            c10252 = c10255;
        } else {
            if (i == 2) {
                OidcClientResult oidcClientResult3 = (OidcClientResult) c10255.L$1;
                Context context5 = (Context) c10255.L$0;
                ResultKt.throwOnFailure(objLogin$default);
                oidcClientResult = oidcClientResult3;
                context3 = context5;
                c10252 = c10255;
                credential = (Credential) objLogin$default;
                token = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult).getResult();
                c10252.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c10252.L$1 = oidcClientResult;
                c10252.L$2 = SpillingKt.nullOutSpilledVariable(credential);
                c10252.label = 3;
                c10253 = c10252;
                c10254 = c10253;
                if (Credential.storeToken$default(credential, token, null, c10253, 2, null) != coroutine_suspended) {
                    oidcClientResult2 = oidcClientResult;
                    context4 = context3;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.okta.authfoundation.credential.Token token3 = (com.okta.authfoundation.credential.Token) c10255.L$3;
                ResultKt.throwOnFailure(objLogin$default);
                return token3;
            }
            credential = (Credential) c10255.L$2;
            oidcClientResult2 = (OidcClientResult) c10255.L$1;
            context4 = (Context) c10255.L$0;
            ResultKt.throwOnFailure(objLogin$default);
            c10254 = c10255;
        }
        Tracer.traceInfo("Okta token stored", new Object[0]);
        token2 = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult2).getResult();
        main = Dispatchers.getMain();
        c10262 = new C10262(token2, null);
        c10254.L$0 = SpillingKt.nullOutSpilledVariable(context4);
        c10254.L$1 = SpillingKt.nullOutSpilledVariable(oidcClientResult2);
        c10254.L$2 = SpillingKt.nullOutSpilledVariable(credential);
        c10254.L$3 = token2;
        c10254.label = 4;
        if (BuildersKt.withContext(main, c10262, c10254) != coroutine_suspended) {
            return coroutine_suspended;
        }
        return token2;
        OidcClientResult oidcClientResult4 = (OidcClientResult) objLogin$default;
        if (oidcClientResult4 instanceof OidcClientResult.Error) {
            OidcClientResult.Error error = (OidcClientResult.Error) oidcClientResult4;
            if ((error.getException() instanceof IdTokenValidator.Error) && Intrinsics.areEqual(error.getException().getLocalizedMessage(), OKTA_INVALID_DATE_TIME_ERROR)) {
                throw new SSOInvalidDateTimeError(error.getException(), SSO_INVALID_DATE_TIME_ERROR_MSG);
            }
            throw new SSOError(error.getException(), "Okta sign-in failed");
        }
        if (!(oidcClientResult4 instanceof OidcClientResult.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        this.isSignedIn = true;
        c10252.L$0 = SpillingKt.nullOutSpilledVariable(context2);
        c10252.L$1 = oidcClientResult4;
        c10252.label = 2;
        Object defaultCredential = getDefaultCredential(c10252);
        if (defaultCredential != coroutine_suspended) {
            oidcClientResult = oidcClientResult4;
            context3 = context2;
            objLogin$default = defaultCredential;
            credential = (Credential) objLogin$default;
            token = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult).getResult();
            c10252.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c10252.L$1 = oidcClientResult;
            c10252.L$2 = SpillingKt.nullOutSpilledVariable(credential);
            c10252.label = 3;
            c10253 = c10252;
            c10254 = c10253;
            if (Credential.storeToken$default(credential, token, null, c10253, 2, null) != coroutine_suspended) {
                oidcClientResult2 = oidcClientResult;
                context4 = context3;
                Tracer.traceInfo("Okta token stored", new Object[0]);
                token2 = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult2).getResult();
                main = Dispatchers.getMain();
                c10262 = new C10262(token2, null);
                c10254.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                c10254.L$1 = SpillingKt.nullOutSpilledVariable(oidcClientResult2);
                c10254.L$2 = SpillingKt.nullOutSpilledVariable(credential);
                c10254.L$3 = token2;
                c10254.label = 4;
                if (BuildersKt.withContext(main, c10262, c10254) != coroutine_suspended) {
                    return token2;
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$startSigninFlowAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService$startSigninFlowAsync$2", f = "OktaService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C10262 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.okta.authfoundation.credential.Token $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10262(com.okta.authfoundation.credential.Token token, Continuation<? super C10262> continuation) {
            super(2, continuation);
            this.$token = token;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OktaService.this.new C10262(this.$token, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10262) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                OktaService.this.eventBus.post(new UserSignedInEvent(this.$token));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0133, code lost:
    
        if (r14.delete(r0) == r1) goto L50;
     */
    @Override // com.cccis.cccone.services.sso.IOktaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object signoutAsync(android.content.Context r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) throws com.cccis.framework.core.android.net.DeviceOfflineException, com.cccis.cccone.services.sso.SSOError {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.sso.OktaService.signoutAsync(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.sso.IOktaService
    public Object refreshTokenAsync(Continuation<? super com.okta.authfoundation.credential.Token> continuation) throws SSOError {
        C10231 c10231;
        OidcClientResult oidcClientResult;
        com.okta.authfoundation.credential.Token token;
        MainCoroutineDispatcher main;
        AnonymousClass2 anonymousClass2;
        OidcClientResult.Error error;
        if (continuation instanceof C10231) {
            c10231 = (C10231) continuation;
            if ((c10231.label & Integer.MIN_VALUE) != 0) {
                c10231.label -= Integer.MIN_VALUE;
            } else {
                c10231 = new C10231(continuation);
            }
        } else {
            c10231 = new C10231(continuation);
        }
        Object defaultCredential = c10231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10231.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(defaultCredential);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.okta.authfoundation.credential.Token token2 = (com.okta.authfoundation.credential.Token) c10231.L$1;
                    ResultKt.throwOnFailure(defaultCredential);
                    return token2;
                }
                ResultKt.throwOnFailure(defaultCredential);
            }
            oidcClientResult = (OidcClientResult) defaultCredential;
            if (oidcClientResult instanceof OidcClientResult.Error) {
                error = (OidcClientResult.Error) oidcClientResult;
                if (!(error.getException() instanceof IdTokenValidator.Error) && Intrinsics.areEqual(error.getException().getLocalizedMessage(), OKTA_INVALID_DATE_TIME_ERROR)) {
                    throw new SSOInvalidDateTimeError(error.getException(), SSO_INVALID_DATE_TIME_ERROR_MSG);
                }
                throw new SSOError(error.getException(), "Refresh token failed");
            }
            if (oidcClientResult instanceof OidcClientResult.Success) {
                throw new NoWhenBranchMatchedException();
            }
            token = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult).getOrThrow();
            main = Dispatchers.getMain();
            anonymousClass2 = new AnonymousClass2(token, null);
            c10231.L$0 = SpillingKt.nullOutSpilledVariable(oidcClientResult);
            c10231.L$1 = token;
            c10231.label = 3;
            if (BuildersKt.withContext(main, anonymousClass2, c10231) != coroutine_suspended) {
                return coroutine_suspended;
            }
            return token;
        }
        ResultKt.throwOnFailure(defaultCredential);
        c10231.label = 1;
        defaultCredential = getDefaultCredential(c10231);
        if (defaultCredential != coroutine_suspended) {
        }
        return coroutine_suspended;
        c10231.label = 2;
        defaultCredential = ((Credential) defaultCredential).refreshToken(c10231);
        if (defaultCredential != coroutine_suspended) {
            oidcClientResult = (OidcClientResult) defaultCredential;
            if (oidcClientResult instanceof OidcClientResult.Error) {
                error = (OidcClientResult.Error) oidcClientResult;
                if (!(error.getException() instanceof IdTokenValidator.Error)) {
                }
                throw new SSOError(error.getException(), "Refresh token failed");
            }
            if (oidcClientResult instanceof OidcClientResult.Success) {
                throw new NoWhenBranchMatchedException();
            }
            token = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult).getOrThrow();
            main = Dispatchers.getMain();
            anonymousClass2 = new AnonymousClass2(token, null);
            c10231.L$0 = SpillingKt.nullOutSpilledVariable(oidcClientResult);
            c10231.L$1 = token;
            c10231.label = 3;
            if (BuildersKt.withContext(main, anonymousClass2, c10231) != coroutine_suspended) {
                return token;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.sso.OktaService$refreshTokenAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: OktaService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.sso.OktaService$refreshTokenAsync$2", f = "OktaService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.okta.authfoundation.credential.Token $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(com.okta.authfoundation.credential.Token token, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$token = token;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OktaService.this.new AnonymousClass2(this.$token, continuation);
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
                OktaService.this.eventBus.post(new SSOTokenRefreshed(this.$token));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (((com.okta.authfoundation.credential.Credential) r6).delete(r0) == r1) goto L21;
     */
    @Override // com.cccis.cccone.services.sso.IOktaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clearAsync(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.cccis.cccone.services.sso.OktaService.C10191
            if (r0 == 0) goto L14
            r0 = r6
            com.cccis.cccone.services.sso.OktaService$clearAsync$1 r0 = (com.cccis.cccone.services.sso.OktaService.C10191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.cccis.cccone.services.sso.OktaService$clearAsync$1 r0 = new com.cccis.cccone.services.sso.OktaService$clearAsync$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.getDefaultCredential(r0)
            if (r6 != r1) goto L45
            goto L4f
        L45:
            com.okta.authfoundation.credential.Credential r6 = (com.okta.authfoundation.credential.Credential) r6
            r0.label = r3
            java.lang.Object r5 = r6.delete(r0)
            if (r5 != r1) goto L50
        L4f:
            return r1
        L50:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.sso.OktaService.clearAsync(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.sso.IOktaService
    public Object initializeAsync(Continuation<? super Unit> continuation) {
        C10211 c10211;
        OktaService oktaService;
        boolean z;
        if (continuation instanceof C10211) {
            c10211 = (C10211) continuation;
            if ((c10211.label & Integer.MIN_VALUE) != 0) {
                c10211.label -= Integer.MIN_VALUE;
            } else {
                c10211 = new C10211(continuation);
            }
        } else {
            c10211 = new C10211(continuation);
        }
        Object defaultCredential = c10211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10211.label;
        if (i == 0) {
            ResultKt.throwOnFailure(defaultCredential);
            if (this.initialized) {
                return Unit.INSTANCE;
            }
            CredentialTokenStorage credentialTokenStorage = this.credentialTokenStorage;
            SharedPreferences sharedPreferences = this.defaultSharedPrefsProvider.get();
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "get(...)");
            c10211.label = 1;
            if (credentialTokenStorage.setSharedPreferences(sharedPreferences, c10211) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(defaultCredential);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oktaService = (OktaService) c10211.L$0;
            ResultKt.throwOnFailure(defaultCredential);
        }
        if (((Credential) defaultCredential).getToken() != null) {
            z = true;
        } else {
            z = false;
        }
        oktaService.isSignedIn = z;
        this.initialized = true;
        return Unit.INSTANCE;
        AuthFoundationDefaults.INSTANCE.setCache(SharedPreferencesCache.INSTANCE.create(this.context));
        initializeCredentialBootstrap();
        c10211.L$0 = this;
        c10211.label = 2;
        defaultCredential = getDefaultCredential(c10211);
        if (defaultCredential != coroutine_suspended) {
            oktaService = this;
            if (((Credential) defaultCredential).getToken() != null) {
                z = true;
            } else {
                z = false;
            }
            oktaService.isSignedIn = z;
            this.initialized = true;
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    private final void initializeCredentialBootstrap() {
        OidcConfiguration oidcConfiguration = new OidcConfiguration(this.oktaConfig.getClientId(), this.oktaConfig.getScopes());
        OktaCredentialBootstrap.INSTANCE.initialize(CredentialDataSource.INSTANCE.createCredentialDataSource(OidcClient.INSTANCE.createFromDiscoveryUrl(oidcConfiguration, HttpUrl.INSTANCE.get(this.oktaConfig.getIssuer() + "/.well-known/openid-configuration")), this.credentialTokenStorage));
    }
}
