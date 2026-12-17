package com.okta.oauth2;

import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.OidcEndpoints;
import com.okta.authfoundation.client.internal.SdkVersionsRegistry;
import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import okhttp3.Request;

/* JADX INFO: compiled from: TokenExchangeFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J;\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/okta/oauth2/TokenExchangeFlow;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "(Lcom/okta/authfoundation/client/OidcClient;)V", "start", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "idToken", "", "deviceSecret", "audience", "scope", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TokenExchangeFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OidcClient oidcClient;

    /* JADX INFO: renamed from: com.okta.oauth2.TokenExchangeFlow$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: TokenExchangeFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.TokenExchangeFlow", f = "TokenExchangeFlow.kt", i = {0, 0, 0, 0, 0}, l = {65, 82}, m = "start", n = {"this", "idToken", "deviceSecret", "audience", "scope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TokenExchangeFlow.this.start(null, null, null, null, this);
        }
    }

    public /* synthetic */ TokenExchangeFlow(OidcClient oidcClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient);
    }

    private TokenExchangeFlow(OidcClient oidcClient) {
        this.oidcClient = oidcClient;
    }

    /* JADX INFO: compiled from: TokenExchangeFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/TokenExchangeFlow$Companion;", "", "()V", "createTokenExchangeFlow", "Lcom/okta/oauth2/TokenExchangeFlow;", "Lcom/okta/authfoundation/client/OidcClient;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TokenExchangeFlow createTokenExchangeFlow(OidcClient oidcClient) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            return new TokenExchangeFlow(oidcClient, null);
        }
    }

    static {
        SdkVersionsRegistry.INSTANCE.register(_InternalVersionKt.SDK_VERSION);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start(String str, String str2, String str3, String str4, Continuation<? super OidcClientResult<Token>> continuation) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objEndpointsOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            OidcClient oidcClient = this.oidcClient;
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = str;
            anonymousClass2.L$2 = str2;
            anonymousClass2.L$3 = str3;
            anonymousClass2.L$4 = str4;
            anonymousClass2.label = 1;
            objEndpointsOrNull = oidcClient.endpointsOrNull(anonymousClass2);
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
        str4 = (String) anonymousClass2.L$4;
        str3 = (String) anonymousClass2.L$3;
        str2 = (String) anonymousClass2.L$2;
        str = (String) anonymousClass2.L$1;
        this = (TokenExchangeFlow) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null) {
            return this.oidcClient.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().post(new FormBody.Builder(null, 1, null).add("audience", str3).add("subject_token_type", "urn:ietf:params:oauth:token-type:id_token").add("subject_token", str).add("actor_token_type", "urn:x-oath:params:oauth:token-type:device-secret").add("actor_token", str2).add("client_id", this.oidcClient.getConfiguration().getClientId()).add("grant_type", "urn:ietf:params:oauth:grant-type:token-exchange").add("scope", str4).build()).url(oidcEndpoints.getTokenEndpoint()).build();
        OidcClient oidcClient2 = this.oidcClient;
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = null;
        anonymousClass2.L$3 = null;
        anonymousClass2.L$4 = null;
        anonymousClass2.label = 2;
        Object obj = OidcClient.tokenRequest$default(oidcClient2, requestBuild, null, null, anonymousClass2, 6, null);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }

    public static /* synthetic */ Object start$default(TokenExchangeFlow tokenExchangeFlow, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "api://default";
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            str4 = tokenExchangeFlow.oidcClient.getConfiguration().getDefaultScope();
        }
        return tokenExchangeFlow.start(str, str2, str5, str4, continuation);
    }
}
