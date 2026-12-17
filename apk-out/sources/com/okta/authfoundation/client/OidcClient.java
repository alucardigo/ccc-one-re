package com.okta.authfoundation.client;

import com.okta.authfoundation.claims.ClaimsProviderKt;
import com.okta.authfoundation.claims.DefaultClaimsProvider;
import com.okta.authfoundation.client.dto.OidcIntrospectInfo;
import com.okta.authfoundation.client.dto.OidcUserInfo;
import com.okta.authfoundation.client.events.TokenCreatedEvent;
import com.okta.authfoundation.client.internal.NetworkUtilsKt;
import com.okta.authfoundation.credential.Credential;
import com.okta.authfoundation.credential.TokenType;
import com.okta.authfoundation.jwt.Jwks;
import com.okta.authfoundation.jwt.SerializableJwks;
import com.okta.authfoundation.util.CoalescingOrchestrator;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonObject;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* JADX INFO: compiled from: OidcClient.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 42\u00020\u0001:\u00014BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\u0004\b\u0000\u0010\u0019H\u0007J\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ'\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00062\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010%J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u0014\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0005H\u0002J\u001f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00062\u0006\u0010'\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00062\u0006\u0010$\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ7\u0010+\u001a\b\u0012\u0004\u0012\u00020(0\u00062\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0087@ø\u0001\u0000¢\u0006\u0002\u00101J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b3R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"Lcom/okta/authfoundation/client/OidcClient;", "", "configuration", "Lcom/okta/authfoundation/client/OidcConfiguration;", "endpoints", "Lcom/okta/authfoundation/util/CoalescingOrchestrator;", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/client/OidcEndpoints;", "jwks", "Lcom/okta/authfoundation/jwt/Jwks;", "credential", "Lcom/okta/authfoundation/credential/Credential;", "(Lcom/okta/authfoundation/client/OidcConfiguration;Lcom/okta/authfoundation/util/CoalescingOrchestrator;Lcom/okta/authfoundation/util/CoalescingOrchestrator;Lcom/okta/authfoundation/credential/Credential;)V", "getConfiguration$annotations", "()V", "getConfiguration", "()Lcom/okta/authfoundation/client/OidcConfiguration;", "getCredential$auth_foundation_release", "()Lcom/okta/authfoundation/credential/Credential;", "getEndpoints$auth_foundation_release", "()Lcom/okta/authfoundation/util/CoalescingOrchestrator;", "actualJwks", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endpointNotAvailableError", "Lcom/okta/authfoundation/client/OidcClientResult$Error;", "T", "endpointsOrNull", "getUserInfo", "Lcom/okta/authfoundation/client/dto/OidcUserInfo;", "accessToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "introspectToken", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo;", "tokenType", "Lcom/okta/authfoundation/credential/TokenType;", "token", "(Lcom/okta/authfoundation/credential/TokenType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jwksCoalescingOrchestrator", "refreshToken", "Lcom/okta/authfoundation/credential/Token;", "revokeToken", "", "tokenRequest", "request", "Lokhttp3/Request;", "nonce", "maxAge", "", "(Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withCredential", "withCredential$auth_foundation_release", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OidcClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OidcConfiguration configuration;
    private final Credential credential;
    private final CoalescingOrchestrator<OidcClientResult<OidcEndpoints>> endpoints;
    private final CoalescingOrchestrator<OidcClientResult<Jwks>> jwks;

    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TokenType.values().length];
            try {
                iArr[TokenType.ACCESS_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TokenType.REFRESH_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TokenType.ID_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TokenType.DEVICE_SECRET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$actualJwks$1, reason: invalid class name */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient", f = "OidcClient.kt", i = {0}, l = {228, 238}, m = "actualJwks", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OidcClient.this.actualJwks(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$endpointsOrNull$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient", f = "OidcClient.kt", i = {}, l = {245}, m = "endpointsOrNull", n = {}, s = {})
    static final class C12891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12891(Continuation<? super C12891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OidcClient.this.endpointsOrNull(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$getUserInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient", f = "OidcClient.kt", i = {0, 0}, l = {103, 110}, m = "getUserInfo", n = {"this", "accessToken"}, s = {"L$0", "L$1"})
    static final class C12901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12901(Continuation<? super C12901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OidcClient.this.getUserInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$introspectToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient", f = "OidcClient.kt", i = {0, 0, 0}, l = {176, 204}, m = "introspectToken", n = {"this", "tokenType", "token"}, s = {"L$0", "L$1", "L$2"})
    static final class C12921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12921(Continuation<? super C12921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OidcClient.this.introspectToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient", f = "OidcClient.kt", i = {0, 0}, l = {127, 140}, m = "refreshToken", n = {"this", "refreshToken"}, s = {"L$0", "L$1"})
    static final class C12961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12961(Continuation<? super C12961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OidcClient.this.refreshToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$revokeToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient", f = "OidcClient.kt", i = {0, 0}, l = {151, Token.WITHEXPR}, m = "revokeToken", n = {"this", "token"}, s = {"L$0", "L$1"})
    static final class C12971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12971(Continuation<? super C12971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OidcClient.this.revokeToken(null, this);
        }
    }

    public static /* synthetic */ void getConfiguration$annotations() {
    }

    private OidcClient(OidcConfiguration oidcConfiguration, CoalescingOrchestrator<OidcClientResult<OidcEndpoints>> coalescingOrchestrator, CoalescingOrchestrator<OidcClientResult<Jwks>> coalescingOrchestrator2, Credential credential) {
        this.configuration = oidcConfiguration;
        this.endpoints = coalescingOrchestrator;
        this.credential = credential;
        this.jwks = coalescingOrchestrator2 == null ? jwksCoalescingOrchestrator() : coalescingOrchestrator2;
    }

    /* synthetic */ OidcClient(OidcConfiguration oidcConfiguration, CoalescingOrchestrator coalescingOrchestrator, CoalescingOrchestrator coalescingOrchestrator2, Credential credential, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcConfiguration, coalescingOrchestrator, (i & 4) != 0 ? null : coalescingOrchestrator2, (i & 8) != 0 ? null : credential);
    }

    public final OidcConfiguration getConfiguration() {
        return this.configuration;
    }

    public final CoalescingOrchestrator<OidcClientResult<OidcEndpoints>> getEndpoints$auth_foundation_release() {
        return this.endpoints;
    }

    /* JADX INFO: renamed from: getCredential$auth_foundation_release, reason: from getter */
    public final Credential getCredential() {
        return this.credential;
    }

    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/client/OidcClient$Companion;", "", "()V", "create", "Lcom/okta/authfoundation/client/OidcClient;", "configuration", "Lcom/okta/authfoundation/client/OidcConfiguration;", "endpoints", "Lcom/okta/authfoundation/client/OidcEndpoints;", "createFromDiscoveryUrl", "discoveryUrl", "Lokhttp3/HttpUrl;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OidcClient createFromDiscoveryUrl(OidcConfiguration configuration, HttpUrl discoveryUrl) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(discoveryUrl, "discoveryUrl");
            Credential credential = null;
            return new OidcClient(configuration, new CoalescingOrchestrator(new OidcClient$Companion$createFromDiscoveryUrl$1(configuration, discoveryUrl, null), new Function1<OidcClientResult<OidcEndpoints>, Boolean>() { // from class: com.okta.authfoundation.client.OidcClient$Companion$createFromDiscoveryUrl$2
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(OidcClientResult<OidcEndpoints> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    return Boolean.valueOf(result instanceof OidcClientResult.Success);
                }
            }, null, 4, null), null, credential, 12, null);
        }

        public final OidcClient create(OidcConfiguration configuration, OidcEndpoints endpoints) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(endpoints, "endpoints");
            Credential credential = null;
            return new OidcClient(configuration, new CoalescingOrchestrator(new OidcClient$Companion$create$1(endpoints, null), new Function1<OidcClientResult<OidcEndpoints>, Boolean>() { // from class: com.okta.authfoundation.client.OidcClient$Companion$create$2
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(OidcClientResult<OidcEndpoints> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return true;
                }
            }, null, 4, null), null, credential, 12, null);
        }
    }

    public final OidcClient withCredential$auth_foundation_release(Credential credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        return new OidcClient(this.configuration, this.endpoints, this.jwks, credential);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getUserInfo(String str, Continuation<? super OidcClientResult<OidcUserInfo>> continuation) {
        C12901 c12901;
        HttpUrl userInfoEndpoint;
        if (continuation instanceof C12901) {
            c12901 = (C12901) continuation;
            if ((c12901.label & Integer.MIN_VALUE) != 0) {
                c12901.label -= Integer.MIN_VALUE;
            } else {
                c12901 = new C12901(continuation);
            }
        } else {
            c12901 = new C12901(continuation);
        }
        C12901 c12902 = c12901;
        Object objEndpointsOrNull = c12902.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12902.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            c12902.L$0 = this;
            c12902.L$1 = str;
            c12902.label = 1;
            objEndpointsOrNull = endpointsOrNull(c12902);
            if (objEndpointsOrNull != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEndpointsOrNull);
            return objEndpointsOrNull;
        }
        str = (String) c12902.L$1;
        this = (OidcClient) c12902.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcClient oidcClient = this;
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (userInfoEndpoint = oidcEndpoints.getUserInfoEndpoint()) == null) {
            return oidcClient.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().addHeader("authorization", "Bearer " + str).url(userInfoEndpoint).build();
        KSerializer<JsonObject> kSerializerSerializer = JsonObject.INSTANCE.serializer();
        Function1<JsonObject, OidcUserInfo> function1 = new Function1<JsonObject, OidcUserInfo>() { // from class: com.okta.authfoundation.client.OidcClient.getUserInfo.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final OidcUserInfo invoke(JsonObject it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DefaultClaimsProvider defaultClaimsProviderCreateClaimsDeserializer = DefaultClaimsProvider.INSTANCE.createClaimsDeserializer(OidcClient.this.getConfiguration(), it);
                String subject = ClaimsProviderKt.getSubject(defaultClaimsProviderCreateClaimsDeserializer);
                if (subject == null || StringsKt.isBlank(subject)) {
                    throw new IllegalArgumentException("The user info endpoint must return a valid sub claim.");
                }
                return new OidcUserInfo(defaultClaimsProviderCreateClaimsDeserializer);
            }
        };
        c12902.L$0 = null;
        c12902.L$1 = null;
        c12902.label = 2;
        Object objPerformRequest$default = NetworkUtilsKt.performRequest$default(oidcClient, kSerializerSerializer, requestBuild, null, function1, c12902, 4, null);
        return objPerformRequest$default == coroutine_suspended ? coroutine_suspended : objPerformRequest$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object refreshToken(String str, Continuation<? super OidcClientResult<com.okta.authfoundation.credential.Token>> continuation) {
        C12961 c12961;
        if (continuation instanceof C12961) {
            c12961 = (C12961) continuation;
            if ((c12961.label & Integer.MIN_VALUE) != 0) {
                c12961.label -= Integer.MIN_VALUE;
            } else {
                c12961 = new C12961(continuation);
            }
        } else {
            c12961 = new C12961(continuation);
        }
        C12961 c12962 = c12961;
        Object objEndpointsOrNull = c12962.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12962.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            c12962.L$0 = this;
            c12962.L$1 = str;
            c12962.label = 1;
            objEndpointsOrNull = endpointsOrNull(c12962);
            if (objEndpointsOrNull != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEndpointsOrNull);
            return objEndpointsOrNull;
        }
        str = (String) c12962.L$1;
        this = (OidcClient) c12962.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcClient oidcClient = this;
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null) {
            return oidcClient.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().url(oidcEndpoints.getTokenEndpoint()).post(new FormBody.Builder(null, i2, 0 == true ? 1 : 0).add("client_id", oidcClient.configuration.getClientId()).add("grant_type", "refresh_token").add("refresh_token", str).build()).build();
        c12962.L$0 = null;
        c12962.L$1 = null;
        c12962.label = 2;
        Object obj = tokenRequest$default(oidcClient, requestBuild, null, null, c12962, 6, null);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object revokeToken(String str, Continuation<? super OidcClientResult<Unit>> continuation) {
        C12971 c12971;
        HttpUrl revocationEndpoint;
        if (continuation instanceof C12971) {
            c12971 = (C12971) continuation;
            if ((c12971.label & Integer.MIN_VALUE) != 0) {
                c12971.label -= Integer.MIN_VALUE;
            } else {
                c12971 = new C12971(continuation);
            }
        } else {
            c12971 = new C12971(continuation);
        }
        Object objEndpointsOrNull = c12971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12971.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            c12971.L$0 = this;
            c12971.L$1 = str;
            c12971.label = 1;
            objEndpointsOrNull = endpointsOrNull(c12971);
            if (objEndpointsOrNull != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEndpointsOrNull);
            return objEndpointsOrNull;
        }
        str = (String) c12971.L$1;
        this = (OidcClient) c12971.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (revocationEndpoint = oidcEndpoints.getRevocationEndpoint()) == null) {
            return this.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().url(revocationEndpoint).post(new FormBody.Builder(null, i2, 0 == true ? 1 : 0).add("client_id", this.configuration.getClientId()).add("token", str).build()).build();
        c12971.L$0 = null;
        c12971.L$1 = null;
        c12971.label = 2;
        Object objPerformRequestNonJson = NetworkUtilsKt.performRequestNonJson(this, requestBuild, c12971);
        return objPerformRequestNonJson == coroutine_suspended ? coroutine_suspended : objPerformRequestNonJson;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object introspectToken(TokenType tokenType, String str, Continuation<? super OidcClientResult<OidcIntrospectInfo>> continuation) {
        C12921 c12921;
        HttpUrl introspectionEndpoint;
        String str2;
        if (continuation instanceof C12921) {
            c12921 = (C12921) continuation;
            if ((c12921.label & Integer.MIN_VALUE) != 0) {
                c12921.label -= Integer.MIN_VALUE;
            } else {
                c12921 = new C12921(continuation);
            }
        } else {
            c12921 = new C12921(continuation);
        }
        C12921 c12922 = c12921;
        Object objEndpointsOrNull = c12922.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12922.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            c12922.L$0 = this;
            c12922.L$1 = tokenType;
            c12922.L$2 = str;
            c12922.label = 1;
            objEndpointsOrNull = endpointsOrNull(c12922);
            if (objEndpointsOrNull != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEndpointsOrNull);
            return objEndpointsOrNull;
        }
        str = (String) c12922.L$2;
        tokenType = (TokenType) c12922.L$1;
        this = (OidcClient) c12922.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcClient oidcClient = this;
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (introspectionEndpoint = oidcEndpoints.getIntrospectionEndpoint()) == null) {
            return oidcClient.endpointNotAvailableError();
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[tokenType.ordinal()];
        if (i3 == 1) {
            str2 = "access_token";
        } else if (i3 == 2) {
            str2 = "refresh_token";
        } else if (i3 == 3) {
            str2 = "id_token";
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "device_secret";
        }
        Request requestBuild = new Request.Builder().url(introspectionEndpoint).post(new FormBody.Builder(null, i2, 0 == true ? 1 : 0).add("client_id", oidcClient.configuration.getClientId()).add("token", str).add("token_type_hint", str2).build()).build();
        KSerializer<JsonObject> kSerializerSerializer = JsonObject.INSTANCE.serializer();
        Function1<JsonObject, OidcIntrospectInfo> function1 = new Function1<JsonObject, OidcIntrospectInfo>() { // from class: com.okta.authfoundation.client.OidcClient.introspectToken.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final OidcIntrospectInfo invoke(JsonObject response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return OidcIntrospectInfo.INSTANCE.asOidcIntrospectInfo$auth_foundation_release(response, OidcClient.this.getConfiguration());
            }
        };
        c12922.L$0 = null;
        c12922.L$1 = null;
        c12922.L$2 = null;
        c12922.label = 2;
        Object objPerformRequest$default = NetworkUtilsKt.performRequest$default(oidcClient, kSerializerSerializer, requestBuild, null, function1, c12922, 4, null);
        return objPerformRequest$default == coroutine_suspended ? coroutine_suspended : objPerformRequest$default;
    }

    public final Object jwks(Continuation<? super OidcClientResult<Jwks>> continuation) {
        return this.jwks.get(continuation);
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$jwksCoalescingOrchestrator$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/jwt/Jwks;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient$jwksCoalescingOrchestrator$1", f = "OidcClient.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
    static final class C12941 extends SuspendLambda implements Function1<Continuation<? super OidcClientResult<Jwks>>, Object> {
        int label;

        C12941(Continuation<? super C12941> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OidcClient.this.new C12941(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super OidcClientResult<Jwks>> continuation) {
            return ((C12941) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objActualJwks = OidcClient.this.actualJwks(this);
            return objActualJwks == coroutine_suspended ? coroutine_suspended : objActualJwks;
        }
    }

    private final CoalescingOrchestrator<OidcClientResult<Jwks>> jwksCoalescingOrchestrator() {
        return new CoalescingOrchestrator<>(new C12941(null), new Function1<OidcClientResult<Jwks>, Boolean>() { // from class: com.okta.authfoundation.client.OidcClient.jwksCoalescingOrchestrator.2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(OidcClientResult<Jwks> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return Boolean.valueOf(result instanceof OidcClientResult.Success);
            }
        }, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object actualJwks(Continuation<? super OidcClientResult<Jwks>> continuation) {
        AnonymousClass1 anonymousClass1;
        HttpUrl jwksUri;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objEndpointsOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            anonymousClass2.L$0 = this;
            anonymousClass2.label = 1;
            objEndpointsOrNull = endpointsOrNull(anonymousClass2);
            if (objEndpointsOrNull != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEndpointsOrNull);
            return objEndpointsOrNull;
        }
        this = (OidcClient) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcClient oidcClient = this;
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (jwksUri = oidcEndpoints.getJwksUri()) == null) {
            return oidcClient.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().url(jwksUri.newBuilder().addQueryParameter("client_id", oidcClient.configuration.getClientId()).build()).build();
        KSerializer<SerializableJwks> kSerializerSerializer = SerializableJwks.INSTANCE.serializer();
        AnonymousClass2 anonymousClass3 = new Function1<SerializableJwks, Jwks>() { // from class: com.okta.authfoundation.client.OidcClient.actualJwks.2
            @Override // kotlin.jvm.functions.Function1
            public final Jwks invoke(SerializableJwks serializableJwks) {
                Intrinsics.checkNotNullParameter(serializableJwks, "serializableJwks");
                return serializableJwks.toJwks();
            }
        };
        anonymousClass2.L$0 = null;
        anonymousClass2.label = 2;
        Object objPerformRequest$default = NetworkUtilsKt.performRequest$default(oidcClient, kSerializerSerializer, requestBuild, null, anonymousClass3, anonymousClass2, 4, null);
        return objPerformRequest$default == coroutine_suspended ? coroutine_suspended : objPerformRequest$default;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object endpointsOrNull(Continuation<? super OidcEndpoints> continuation) {
        C12891 c12891;
        if (continuation instanceof C12891) {
            c12891 = (C12891) continuation;
            if ((c12891.label & Integer.MIN_VALUE) != 0) {
                c12891.label -= Integer.MIN_VALUE;
            } else {
                c12891 = new C12891(continuation);
            }
        } else {
            c12891 = new C12891(continuation);
        }
        Object obj = c12891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12891.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoalescingOrchestrator<OidcClientResult<OidcEndpoints>> coalescingOrchestrator = this.endpoints;
            c12891.label = 1;
            obj = coalescingOrchestrator.get(c12891);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        OidcClientResult oidcClientResult = (OidcClientResult) obj;
        if (oidcClientResult instanceof OidcClientResult.Error) {
            return null;
        }
        if (oidcClientResult instanceof OidcClientResult.Success) {
            return (OidcEndpoints) ((OidcClientResult.Success) oidcClientResult).getResult();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final <T> OidcClientResult.Error<T> endpointNotAvailableError() {
        return new OidcClientResult.Error<>(new OidcClientResult.Error.OidcEndpointsNotAvailableException());
    }

    public static /* synthetic */ Object tokenRequest$default(OidcClient oidcClient, Request request, String str, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        return oidcClient.tokenRequest(request, str, num, continuation);
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.OidcClient$tokenRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OidcClient.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.OidcClient$tokenRequest$2", f = "OidcClient.kt", i = {0, 1, 1, 2, 2, 3}, l = {276, 281, 281, 283}, m = "invokeSuspend", n = {"jwksDeferred", "tokenResult", "token", "tokenResult", "token", "tokenResult"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C12982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OidcClientResult<com.okta.authfoundation.credential.Token>>, Object> {
        final /* synthetic */ Integer $maxAge;
        final /* synthetic */ String $nonce;
        final /* synthetic */ Request $request;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12982(String str, Integer num, Request request, Continuation<? super C12982> continuation) {
            super(2, continuation);
            this.$nonce = str;
            this.$maxAge = num;
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12982 c12982 = OidcClient.this.new C12982(this.$nonce, this.$maxAge, this.$request, continuation);
            c12982.L$0 = obj;
            return c12982;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OidcClientResult<com.okta.authfoundation.credential.Token>> continuation) {
            return ((C12982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:37:0x010f A[Catch: Exception -> 0x0123, TRY_LEAVE, TryCatch #0 {Exception -> 0x0123, blocks: (B:9:0x0019, B:14:0x002d, B:35:0x00ef, B:37:0x010f, B:17:0x004b, B:31:0x00cc, B:27:0x00a7), top: B:44:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            OidcClient oidcClient;
            OidcClientResult oidcClientResult;
            com.okta.authfoundation.credential.Token token;
            String str;
            Integer num;
            com.okta.authfoundation.credential.Token token2;
            OidcClientResult oidcClientResult2;
            com.okta.authfoundation.credential.Token token3;
            Credential credential;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OidcClient$tokenRequest$2$tokenDeferred$1(OidcClient.this, this.$request, null), 3, null);
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OidcClient$tokenRequest$2$jwksDeferred$1(OidcClient.this, null), 3, null);
                    this.L$0 = deferredAsync$default;
                    this.label = 1;
                    obj = deferredAsync$default2.await(this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    deferredAsync$default = (Deferred) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        Integer num2 = (Integer) this.L$5;
                        String str2 = (String) this.L$4;
                        com.okta.authfoundation.credential.Token token4 = (com.okta.authfoundation.credential.Token) this.L$3;
                        oidcClient = (OidcClient) this.L$2;
                        com.okta.authfoundation.credential.Token token5 = (com.okta.authfoundation.credential.Token) this.L$1;
                        OidcClientResult oidcClientResult3 = (OidcClientResult) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        num = num2;
                        str = str2;
                        token = token5;
                        oidcClientResult = oidcClientResult3;
                        token2 = token4;
                        this.L$0 = oidcClientResult;
                        this.L$1 = token;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 3;
                        if (new TokenValidator(oidcClient, token2, str, num, (OidcClientResult) obj).validate(this) == coroutine_suspended) {
                            oidcClientResult2 = oidcClientResult;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        OidcClientResult oidcClientResult4 = (OidcClientResult) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return oidcClientResult4;
                    }
                    token = (com.okta.authfoundation.credential.Token) this.L$1;
                    oidcClientResult2 = (OidcClientResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                token3 = token;
                OidcClient.this.getConfiguration().getEventCoordinator().sendEvent(new TokenCreatedEvent(token3, OidcClient.this.getCredential()));
                credential = OidcClient.this.getCredential();
                if (credential != null) {
                    this.L$0 = oidcClientResult2;
                    this.L$1 = null;
                    this.label = 4;
                    if (Credential.storeToken$default(credential, token3, null, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return oidcClientResult2;
                OidcClientResult oidcClientResult5 = (OidcClientResult) obj;
                if (!(oidcClientResult5 instanceof OidcClientResult.Success)) {
                    return oidcClientResult5;
                }
                com.okta.authfoundation.credential.Token token6 = (com.okta.authfoundation.credential.Token) ((OidcClientResult.Success) oidcClientResult5).getResult();
                oidcClient = OidcClient.this;
                String str3 = this.$nonce;
                Integer num3 = this.$maxAge;
                this.L$0 = oidcClientResult5;
                this.L$1 = token6;
                this.L$2 = oidcClient;
                this.L$3 = token6;
                this.L$4 = str3;
                this.L$5 = num3;
                this.label = 2;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait != coroutine_suspended) {
                    oidcClientResult = oidcClientResult5;
                    obj = objAwait;
                    token = token6;
                    str = str3;
                    num = num3;
                    token2 = token;
                    this.L$0 = oidcClientResult;
                    this.L$1 = token;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.label = 3;
                    if (new TokenValidator(oidcClient, token2, str, num, (OidcClientResult) obj).validate(this) == coroutine_suspended) {
                        oidcClientResult2 = oidcClientResult;
                        token3 = token;
                        OidcClient.this.getConfiguration().getEventCoordinator().sendEvent(new TokenCreatedEvent(token3, OidcClient.this.getCredential()));
                        credential = OidcClient.this.getCredential();
                        if (credential != null) {
                            this.L$0 = oidcClientResult2;
                            this.L$1 = null;
                            this.label = 4;
                            if (Credential.storeToken$default(credential, token3, null, this, 2, null) == coroutine_suspended) {
                            }
                        }
                        return oidcClientResult2;
                    }
                }
                return coroutine_suspended;
            } catch (Exception e) {
                return new OidcClientResult.Error(e);
            }
        }
    }

    public final Object tokenRequest(Request request, String str, Integer num, Continuation<? super OidcClientResult<com.okta.authfoundation.credential.Token>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C12982(str, num, request, null), continuation);
    }
}
