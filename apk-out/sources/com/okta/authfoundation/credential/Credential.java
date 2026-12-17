package com.okta.authfoundation.credential;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.dto.OidcIntrospectInfo;
import com.okta.authfoundation.client.dto.OidcUserInfo;
import com.okta.authfoundation.credential.events.CredentialStoredAfterRemovedEvent;
import com.okta.authfoundation.credential.events.CredentialStoredEvent;
import com.okta.authfoundation.jwt.Jwt;
import com.okta.authfoundation.jwt.JwtParser;
import com.okta.authfoundation.util.CoalescingOrchestrator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Interceptor;

/* JADX INFO: compiled from: Credential.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BI\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\u0010\u000eJ\u0006\u0010\"\u001a\u00020#J\u0011\u0010$\u001a\u00020%H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0013\u0010)\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0+J\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u0013\u0010.\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\b\u0010/\u001a\u000200H\u0016J\u0013\u00101\u001a\u0004\u0018\u000102H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u001f\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00182\u0006\u00105\u001a\u000206H\u0086@ø\u0001\u0000¢\u0006\u0002\u00107J\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010&J\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020%0\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u001f\u0010;\u001a\b\u0012\u0004\u0012\u00020%0\u00182\u0006\u00105\u001a\u00020<H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010=J\u0006\u0010>\u001a\u00020\tJ3\u0010?\u001a\u00020%2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010@R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006A"}, d2 = {"Lcom/okta/authfoundation/credential/Credential;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "storage", "Lcom/okta/authfoundation/credential/TokenStorage;", "credentialDataSource", "Lcom/okta/authfoundation/credential/CredentialDataSource;", "storageIdentifier", "", "token", "Lcom/okta/authfoundation/credential/Token;", "tags", "", "(Lcom/okta/authfoundation/client/OidcClient;Lcom/okta/authfoundation/credential/TokenStorage;Lcom/okta/authfoundation/credential/CredentialDataSource;Ljava/lang/String;Lcom/okta/authfoundation/credential/Token;Ljava/util/Map;)V", "isDeleted", "", "()Z", "getOidcClient$auth_foundation_release$annotations", "()V", "getOidcClient$auth_foundation_release", "()Lcom/okta/authfoundation/client/OidcClient;", "refreshCoalescingOrchestrator", "Lcom/okta/authfoundation/util/CoalescingOrchestrator;", "Lcom/okta/authfoundation/client/OidcClientResult;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/okta/authfoundation/credential/CredentialState;", "getStorageIdentifier$auth_foundation_release", "()Ljava/lang/String;", "getTags", "()Ljava/util/Map;", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "accessTokenInterceptor", "Lokhttp3/Interceptor;", "delete", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "equals", "other", "getAccessTokenIfValid", "getTokenFlow", "Lkotlinx/coroutines/flow/Flow;", "getUserInfo", "Lcom/okta/authfoundation/client/dto/OidcUserInfo;", "getValidAccessToken", "hashCode", "", "idToken", "Lcom/okta/authfoundation/jwt/Jwt;", "introspectToken", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo;", "tokenType", "Lcom/okta/authfoundation/credential/TokenType;", "(Lcom/okta/authfoundation/credential/TokenType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performRealRefresh", "refreshToken", "revokeAllTokens", "revokeToken", "Lcom/okta/authfoundation/credential/RevokeTokenType;", "(Lcom/okta/authfoundation/credential/RevokeTokenType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scope", "storeToken", "(Lcom/okta/authfoundation/credential/Token;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Credential {
    private final CredentialDataSource credentialDataSource;
    private final OidcClient oidcClient;
    private final CoalescingOrchestrator<OidcClientResult<Token>> refreshCoalescingOrchestrator;
    private final MutableStateFlow<CredentialState> state;
    private final TokenStorage storage;
    private final String storageIdentifier;

    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TokenType.values().length];
            try {
                iArr[TokenType.REFRESH_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TokenType.ACCESS_TOKEN.ordinal()] = 2;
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
            int[] iArr2 = new int[RevokeTokenType.values().length];
            try {
                iArr2[RevokeTokenType.REFRESH_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RevokeTokenType.ACCESS_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RevokeTokenType.DEVICE_SECRET.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$delete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential", f = "Credential.kt", i = {0, 1}, l = {181, 182}, m = "delete", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C13031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13031(Continuation<? super C13031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Credential.this.delete(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getAccessTokenIfValid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential", f = "Credential.kt", i = {0, 0}, l = {292}, m = "getAccessTokenIfValid", n = {"this", "localToken"}, s = {"L$0", "L$1"})
    static final class C13041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13041(Continuation<? super C13041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Credential.this.getAccessTokenIfValid(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getUserInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential", f = "Credential.kt", i = {0}, l = {115, 116}, m = "getUserInfo", n = {"this"}, s = {"L$0"})
    static final class C13061 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13061(Continuation<? super C13061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Credential.this.getUserInfo(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getValidAccessToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential", f = "Credential.kt", i = {0, 1}, l = {314, TypedValues.AttributesType.TYPE_PATH_ROTATE, TypedValues.AttributesType.TYPE_EASING}, m = "getValidAccessToken", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C13071 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13071(Continuation<? super C13071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Credential.this.getValidAccessToken(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$idToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential", f = "Credential.kt", i = {}, l = {275}, m = "idToken", n = {}, s = {})
    static final class C13081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13081(Continuation<? super C13081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Credential.this.idToken(this);
        }
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$storeToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential", f = "Credential.kt", i = {0, 0, 0}, l = {external.sdk.pendo.io.mozilla.javascript.Token.WITHEXPR}, m = "storeToken", n = {"this", "tokenToStore", "tagsCopy"}, s = {"L$0", "L$1", "L$2"})
    static final class C13091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13091(Continuation<? super C13091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Credential.this.storeToken(null, null, this);
        }
    }

    public static /* synthetic */ void getOidcClient$auth_foundation_release$annotations() {
    }

    public Credential(OidcClient oidcClient, TokenStorage storage, CredentialDataSource credentialDataSource, String storageIdentifier, Token token, Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(oidcClient, "oidcClient");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(credentialDataSource, "credentialDataSource");
        Intrinsics.checkNotNullParameter(storageIdentifier, "storageIdentifier");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.storage = storage;
        this.credentialDataSource = credentialDataSource;
        this.storageIdentifier = storageIdentifier;
        this.refreshCoalescingOrchestrator = new CoalescingOrchestrator<>(new Credential$refreshCoalescingOrchestrator$1(this), new Function1<OidcClientResult<Token>, Boolean>() { // from class: com.okta.authfoundation.credential.Credential$refreshCoalescingOrchestrator$2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(OidcClientResult<Token> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return false;
            }
        }, null, 4, null);
        this.state = StateFlowKt.MutableStateFlow(new CredentialState.Data(token, tags));
        this.oidcClient = oidcClient.withCredential$auth_foundation_release(this);
    }

    /* JADX INFO: renamed from: getStorageIdentifier$auth_foundation_release, reason: from getter */
    public final String getStorageIdentifier() {
        return this.storageIdentifier;
    }

    public /* synthetic */ Credential(OidcClient oidcClient, TokenStorage tokenStorage, CredentialDataSource credentialDataSource, String str, Token token, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient, tokenStorage, credentialDataSource, str, (i & 16) != 0 ? null : token, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    private final boolean isDeleted() {
        return Intrinsics.areEqual(this.state.getValue(), CredentialState.Deleted.INSTANCE);
    }

    /* JADX INFO: renamed from: getOidcClient$auth_foundation_release, reason: from getter */
    public final OidcClient getOidcClient() {
        return this.oidcClient;
    }

    public final Token getToken() {
        return this.state.getValue().getToken();
    }

    public final Map<String, String> getTags() {
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(this.state.getValue().getTags());
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(state.value.tags)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getTokenFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/okta/authfoundation/credential/CredentialState;", "it"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential$getTokenFlow$1", f = "Credential.kt", i = {0}, l = {102}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    static final class C13051 extends SuspendLambda implements Function3<FlowCollector<? super CredentialState>, CredentialState, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C13051(Continuation<? super C13051> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super CredentialState> flowCollector, CredentialState credentialState, Continuation<? super Boolean> continuation) {
            C13051 c13051 = new C13051(continuation);
            c13051.L$0 = flowCollector;
            c13051.L$1 = credentialState;
            return c13051.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CredentialState credentialState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                CredentialState credentialState2 = (CredentialState) this.L$1;
                this.L$0 = credentialState2;
                this.label = 1;
                if (flowCollector.emit(credentialState2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                credentialState = credentialState2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                credentialState = (CredentialState) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(!(credentialState instanceof CredentialState.Deleted));
        }
    }

    public final Flow<Token> getTokenFlow() {
        final Flow flowDropWhile = FlowKt.dropWhile(FlowKt.transformWhile(this.state, new C13051(null)), new AnonymousClass2(null));
        return new Flow<Token>() { // from class: com.okta.authfoundation.credential.Credential$getTokenFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getTokenFlow$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getTokenFlow$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                @DebugMetadata(c = "com.okta.authfoundation.credential.Credential$getTokenFlow$$inlined$map$1$2", f = "Credential.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Token token = ((CredentialState) obj).getToken();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(token, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Token> flowCollector, Continuation continuation) {
                Object objCollect = flowDropWhile.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$getTokenFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/okta/authfoundation/credential/CredentialState;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential$getTokenFlow$2", f = "Credential.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CredentialState, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CredentialState credentialState, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(credentialState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!(((CredentialState) this.L$0) instanceof CredentialState.Data));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getUserInfo(Continuation<? super OidcClientResult<OidcUserInfo>> continuation) {
        C13061 c13061;
        if (continuation instanceof C13061) {
            c13061 = (C13061) continuation;
            if ((c13061.label & Integer.MIN_VALUE) != 0) {
                c13061.label -= Integer.MIN_VALUE;
            } else {
                c13061 = new C13061(continuation);
            }
        } else {
            c13061 = new C13061(continuation);
        }
        Object validAccessToken = c13061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13061.label;
        if (i == 0) {
            ResultKt.throwOnFailure(validAccessToken);
            c13061.L$0 = this;
            c13061.label = 1;
            validAccessToken = getValidAccessToken(c13061);
            if (validAccessToken != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(validAccessToken);
            return validAccessToken;
        }
        this = (Credential) c13061.L$0;
        ResultKt.throwOnFailure(validAccessToken);
        String str = (String) validAccessToken;
        if (str == null) {
            return new OidcClientResult.Error(new IllegalStateException("No Access Token."));
        }
        OidcClient oidcClient = this.oidcClient;
        c13061.L$0 = null;
        c13061.label = 2;
        Object userInfo = oidcClient.getUserInfo(str, c13061);
        return userInfo == coroutine_suspended ? coroutine_suspended : userInfo;
    }

    public final Object introspectToken(TokenType tokenType, Continuation<? super OidcClientResult<OidcIntrospectInfo>> continuation) {
        String refreshToken;
        Token token = getToken();
        if (token == null) {
            return new OidcClientResult.Error(new IllegalStateException("No token."));
        }
        int i = WhenMappings.$EnumSwitchMapping$0[tokenType.ordinal()];
        if (i == 1) {
            refreshToken = token.getRefreshToken();
            if (refreshToken == null) {
                return new OidcClientResult.Error(new IllegalStateException("No refresh token."));
            }
        } else if (i == 2) {
            refreshToken = token.getAccessToken();
        } else if (i == 3) {
            refreshToken = token.getIdToken();
            if (refreshToken == null) {
                return new OidcClientResult.Error(new IllegalStateException("No id token."));
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            refreshToken = token.getDeviceSecret();
            if (refreshToken == null) {
                return new OidcClientResult.Error(new IllegalStateException("No device secret."));
            }
        }
        return this.oidcClient.introspectToken(tokenType, refreshToken, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object storeToken$default(Credential credential, Token token, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            token = credential.getToken();
        }
        if ((i & 2) != 0) {
            map = credential.getTags();
        }
        return credential.storeToken(token, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object storeToken(Token token, Map<String, String> map, Continuation<? super Unit> continuation) {
        C13091 c13091;
        Token tokenCopy$auth_foundation_release;
        Map map2;
        if (continuation instanceof C13091) {
            c13091 = (C13091) continuation;
            if ((c13091.label & Integer.MIN_VALUE) != 0) {
                c13091.label -= Integer.MIN_VALUE;
            } else {
                c13091 = new C13091(continuation);
            }
        } else {
            c13091 = new C13091(continuation);
        }
        Object obj = c13091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13091.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (isDeleted()) {
                this.oidcClient.getConfiguration().getEventCoordinator().sendEvent(new CredentialStoredAfterRemovedEvent(this));
                return Unit.INSTANCE;
            }
            String deviceSecret = null;
            if (token != null) {
                String refreshToken = token.getRefreshToken();
                if (refreshToken == null) {
                    Token token2 = getToken();
                    refreshToken = token2 != null ? token2.getRefreshToken() : null;
                }
                String deviceSecret2 = token.getDeviceSecret();
                if (deviceSecret2 == null) {
                    Token token3 = getToken();
                    if (token3 != null) {
                        deviceSecret = token3.getDeviceSecret();
                    }
                } else {
                    deviceSecret = deviceSecret2;
                }
                tokenCopy$auth_foundation_release = token.copy$auth_foundation_release(refreshToken, deviceSecret);
            } else {
                tokenCopy$auth_foundation_release = null;
            }
            map2 = MapsKt.toMap(map);
            TokenStorage tokenStorage = this.storage;
            TokenStorage.Entry entry = new TokenStorage.Entry(this.storageIdentifier, tokenCopy$auth_foundation_release, map2);
            c13091.L$0 = this;
            c13091.L$1 = tokenCopy$auth_foundation_release;
            c13091.L$2 = map2;
            c13091.label = 1;
            if (tokenStorage.replace(entry, c13091) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map3 = (Map) c13091.L$2;
            tokenCopy$auth_foundation_release = (Token) c13091.L$1;
            Credential credential = (Credential) c13091.L$0;
            ResultKt.throwOnFailure(obj);
            map2 = map3;
            this = credential;
        }
        this.state.setValue(new CredentialState.Data(tokenCopy$auth_foundation_release, map2));
        this.oidcClient.getConfiguration().getEventCoordinator().sendEvent(new CredentialStoredEvent(this, this.getToken(), this.getTags()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r6.remove(r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object delete(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.okta.authfoundation.credential.Credential.C13031
            if (r0 == 0) goto L14
            r0 = r6
            com.okta.authfoundation.credential.Credential$delete$1 r0 = (com.okta.authfoundation.credential.Credential.C13031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.okta.authfoundation.credential.Credential$delete$1 r0 = new com.okta.authfoundation.credential.Credential$delete$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            com.okta.authfoundation.credential.Credential r5 = (com.okta.authfoundation.credential.Credential) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L69
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            com.okta.authfoundation.credential.Credential r5 = (com.okta.authfoundation.credential.Credential) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5a
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.isDeleted()
            if (r6 == 0) goto L4d
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L4d:
            com.okta.authfoundation.credential.CredentialDataSource r6 = r5.credentialDataSource
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.remove$auth_foundation_release(r5, r0)
            if (r6 != r1) goto L5a
            goto L68
        L5a:
            com.okta.authfoundation.credential.TokenStorage r6 = r5.storage
            java.lang.String r2 = r5.storageIdentifier
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.remove(r2, r0)
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            kotlinx.coroutines.flow.MutableStateFlow<com.okta.authfoundation.credential.CredentialState> r6 = r5.state
            com.okta.authfoundation.credential.CredentialState$Deleted r0 = com.okta.authfoundation.credential.CredentialState.Deleted.INSTANCE
            r6.setValue(r0)
            com.okta.authfoundation.client.OidcClient r6 = r5.oidcClient
            com.okta.authfoundation.client.OidcConfiguration r6 = r6.getConfiguration()
            com.okta.authfoundation.events.EventCoordinator r6 = r6.getEventCoordinator()
            com.okta.authfoundation.credential.events.CredentialDeletedEvent r0 = new com.okta.authfoundation.credential.events.CredentialDeletedEvent
            r0.<init>(r5)
            r6.sendEvent(r0)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okta.authfoundation.credential.Credential.delete(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object refreshToken(Continuation<? super OidcClientResult<Token>> continuation) {
        return this.refreshCoalescingOrchestrator.get(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object performRealRefresh(Continuation<? super OidcClientResult<Token>> continuation) {
        Token token = getToken();
        if (token == null) {
            return new OidcClientResult.Error(new IllegalStateException("No Token."));
        }
        String refreshToken = token.getRefreshToken();
        return refreshToken == null ? new OidcClientResult.Error(new IllegalStateException("No Refresh Token.")) : this.oidcClient.refreshToken(refreshToken, continuation);
    }

    public final Object revokeToken(RevokeTokenType revokeTokenType, Continuation<? super OidcClientResult<Unit>> continuation) {
        String refreshToken;
        Token token = getToken();
        if (token == null) {
            return new OidcClientResult.Error(new IllegalStateException("No token."));
        }
        int i = WhenMappings.$EnumSwitchMapping$1[revokeTokenType.ordinal()];
        if (i == 1) {
            refreshToken = token.getRefreshToken();
            if (refreshToken == null) {
                return new OidcClientResult.Error(new IllegalStateException("No refresh token."));
            }
        } else if (i == 2) {
            refreshToken = token.getAccessToken();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            refreshToken = token.getDeviceSecret();
            if (refreshToken == null) {
                return new OidcClientResult.Error(new IllegalStateException("No device secret."));
            }
        }
        return this.oidcClient.revokeToken(refreshToken, continuation);
    }

    public final Object revokeAllTokens(Continuation<? super OidcClientResult<Unit>> continuation) {
        Token token = getToken();
        if (token == null) {
            return new OidcClientResult.Error(new IllegalStateException("No token."));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RevokeTokenType.ACCESS_TOKEN, token.getAccessToken());
        String refreshToken = token.getRefreshToken();
        if (refreshToken != null) {
            linkedHashMap.put(RevokeTokenType.REFRESH_TOKEN, refreshToken);
        }
        String deviceSecret = token.getDeviceSecret();
        if (deviceSecret != null) {
            linkedHashMap.put(RevokeTokenType.DEVICE_SECRET, deviceSecret);
        }
        return CoroutineScopeKt.coroutineScope(new AnonymousClass4(linkedHashMap, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$revokeAllTokens$4, reason: invalid class name */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.credential.Credential$revokeAllTokens$4", f = "Credential.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OidcClientResult<Unit>>, Object> {
        final /* synthetic */ Map<RevokeTokenType, String> $pairsToRevoke;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ Credential this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Map<RevokeTokenType, String> map, Credential credential, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$pairsToRevoke = map;
            this.this$0 = credential;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$pairsToRevoke, this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OidcClientResult<Unit>> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Map<RevokeTokenType, String> map = this.$pairsToRevoke;
                Credential credential = this.this$0;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<RevokeTokenType, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new Credential$revokeAllTokens$4$exceptionPairs$1$1(credential, it.next(), null), 3, null));
                }
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Map map2 = MapsKt.toMap(CollectionsKt.filterNotNull((Iterable) obj));
            if (map2.isEmpty()) {
                return new OidcClientResult.Success(Unit.INSTANCE);
            }
            return new OidcClientResult.Error(new RevokeAllException(map2));
        }
    }

    public final String scope() {
        String scope;
        Token token = getToken();
        return (token == null || (scope = token.getScope()) == null) ? this.oidcClient.getConfiguration().getDefaultScope() : scope;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object idToken(Continuation<? super Jwt> continuation) {
        C13081 c13081;
        String idToken;
        if (continuation instanceof C13081) {
            c13081 = (C13081) continuation;
            if ((c13081.label & Integer.MIN_VALUE) != 0) {
                c13081.label -= Integer.MIN_VALUE;
            } else {
                c13081 = new C13081(continuation);
            }
        } else {
            c13081 = new C13081(continuation);
        }
        Object obj = c13081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13081.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Token token = getToken();
            if (token != null && (idToken = token.getIdToken()) != null) {
                JwtParser jwtParser = new JwtParser(this.oidcClient.getConfiguration().getJson(), this.oidcClient.getConfiguration().getComputeDispatcher());
                c13081.label = 1;
                Object obj2 = jwtParser.parse(idToken, c13081);
                return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
            }
            return null;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getAccessTokenIfValid(Continuation<? super String> continuation) {
        C13041 c13041;
        Credential credential;
        Token token;
        if (continuation instanceof C13041) {
            c13041 = (C13041) continuation;
            if ((c13041.label & Integer.MIN_VALUE) != 0) {
                c13041.label -= Integer.MIN_VALUE;
            } else {
                c13041 = new C13041(continuation);
            }
        } else {
            c13041 = new C13041(continuation);
        }
        Object obj = c13041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13041.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Token token2 = getToken();
            if (token2 == null) {
                return null;
            }
            c13041.L$0 = this;
            c13041.L$1 = token2;
            c13041.label = 1;
            Object objIdToken = idToken(c13041);
            if (objIdToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            credential = this;
            token = token2;
            obj = objIdToken;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            token = (Token) c13041.L$1;
            credential = (Credential) c13041.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Jwt jwt = (Jwt) obj;
        if (jwt == null) {
            return null;
        }
        String accessToken = token.getAccessToken();
        try {
            if (((TokenIssuedAtPayload) jwt.deserializeClaims(TokenIssuedAtPayload.INSTANCE.serializer())).getIssueAt() + ((long) token.getExpiresIn()) > credential.oidcClient.getConfiguration().getClock().currentTimeEpochSecond()) {
                return accessToken;
            }
            return null;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getValidAccessToken(Continuation<? super String> continuation) {
        C13071 c13071;
        Object accessTokenIfValid;
        if (continuation instanceof C13071) {
            c13071 = (C13071) continuation;
            if ((c13071.label & Integer.MIN_VALUE) != 0) {
                c13071.label -= Integer.MIN_VALUE;
            } else {
                c13071 = new C13071(continuation);
            }
        } else {
            c13071 = new C13071(continuation);
        }
        Object accessTokenIfValid2 = c13071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13071.label;
        if (i == 0) {
            ResultKt.throwOnFailure(accessTokenIfValid2);
            c13071.L$0 = this;
            c13071.label = 1;
            accessTokenIfValid2 = getAccessTokenIfValid(c13071);
            if (accessTokenIfValid2 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            this = (Credential) c13071.L$0;
            ResultKt.throwOnFailure(accessTokenIfValid2);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(accessTokenIfValid2);
                return accessTokenIfValid2;
            }
            this = (Credential) c13071.L$0;
            ResultKt.throwOnFailure(accessTokenIfValid2);
        }
        if (accessTokenIfValid2 instanceof OidcClientResult.Success) {
            return null;
        }
        c13071.L$0 = null;
        c13071.label = 3;
        accessTokenIfValid = this.getAccessTokenIfValid(c13071);
        if (accessTokenIfValid != coroutine_suspended) {
            return coroutine_suspended;
        }
        return accessTokenIfValid;
        String str = (String) accessTokenIfValid2;
        if (str != null) {
            return str;
        }
        c13071.L$0 = this;
        c13071.label = 2;
        accessTokenIfValid2 = this.refreshToken(c13071);
        if (accessTokenIfValid2 != coroutine_suspended) {
            if (accessTokenIfValid2 instanceof OidcClientResult.Success) {
                return null;
            }
            c13071.L$0 = null;
            c13071.label = 3;
            accessTokenIfValid = this.getAccessTokenIfValid(c13071);
            if (accessTokenIfValid != coroutine_suspended) {
                return accessTokenIfValid;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.credential.Credential$accessTokenInterceptor$1, reason: invalid class name */
    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Continuation<? super String>, Object>, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(1, obj, Credential.class, "getValidAccessToken", "getValidAccessToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((Credential) this.receiver).getValidAccessToken(continuation);
        }
    }

    public final Interceptor accessTokenInterceptor() {
        return new AccessTokenInterceptor(new AnonymousClass1(this), this.oidcClient.getConfiguration().getEventCoordinator(), this);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) other;
        return Intrinsics.areEqual(this.storageIdentifier, credential.storageIdentifier) && Intrinsics.areEqual(this.state.getValue(), credential.state.getValue());
    }

    public int hashCode() {
        return Objects.hash(this.storageIdentifier, this.state.getValue());
    }
}
