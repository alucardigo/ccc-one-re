package com.okta.oauth2;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.OidcEndpoints;
import com.okta.authfoundation.client.internal.SdkVersionsRegistry;
import com.okta.authfoundation.credential.Token;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Request;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0005\u0019\u001a\u001b\u001c\u001dB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJU\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/okta/oauth2/AuthorizationCodeFlow;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "(Lcom/okta/authfoundation/client/OidcClient;)V", "resume", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "uri", "Landroid/net/Uri;", "flowContext", "Lcom/okta/oauth2/AuthorizationCodeFlow$Context;", "(Landroid/net/Uri;Lcom/okta/oauth2/AuthorizationCodeFlow$Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "redirectUrl", "", "codeVerifier", RemoteConfigConstants.ResponseFieldKey.STATE, "nonce", "extraRequestParameters", "", "scope", "start$oauth2_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Context", "MissingResultCodeException", "RedirectSchemeMismatchException", "ResumeException", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AuthorizationCodeFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OidcClient oidcClient;

    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0000¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/okta/oauth2/AuthorizationCodeFlow$MissingResultCodeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class MissingResultCodeException extends Exception {
    }

    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0000¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/okta/oauth2/AuthorizationCodeFlow$RedirectSchemeMismatchException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RedirectSchemeMismatchException extends Exception {
    }

    /* JADX INFO: renamed from: com.okta.oauth2.AuthorizationCodeFlow$resume$1, reason: invalid class name */
    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.AuthorizationCodeFlow", f = "AuthorizationCodeFlow.kt", i = {0, 0, 0}, l = {177, 191}, m = "resume", n = {"this", "flowContext", "code"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorizationCodeFlow.this.resume(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.okta.oauth2.AuthorizationCodeFlow$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.AuthorizationCodeFlow", f = "AuthorizationCodeFlow.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {129}, m = "start$oauth2_release", n = {"this", "redirectUrl", "codeVerifier", RemoteConfigConstants.ResponseFieldKey.STATE, "nonce", "extraRequestParameters", "scope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthorizationCodeFlow.this.start$oauth2_release(null, null, null, null, null, null, this);
        }
    }

    public /* synthetic */ AuthorizationCodeFlow(OidcClient oidcClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient);
    }

    private AuthorizationCodeFlow(OidcClient oidcClient) {
        this.oidcClient = oidcClient;
    }

    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/AuthorizationCodeFlow$Companion;", "", "()V", "createAuthorizationCodeFlow", "Lcom/okta/oauth2/AuthorizationCodeFlow;", "Lcom/okta/authfoundation/client/OidcClient;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AuthorizationCodeFlow createAuthorizationCodeFlow(OidcClient oidcClient) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            return new AuthorizationCodeFlow(oidcClient, null);
        }
    }

    static {
        SdkVersionsRegistry.INSTANCE.register(_InternalVersionKt.SDK_VERSION);
    }

    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/okta/oauth2/AuthorizationCodeFlow$Context;", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", "redirectUrl", "", "codeVerifier", RemoteConfigConstants.ResponseFieldKey.STATE, "nonce", "maxAge", "", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getCodeVerifier$oauth2_release", "()Ljava/lang/String;", "getMaxAge$oauth2_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNonce$oauth2_release", "getRedirectUrl$oauth2_release", "getState$oauth2_release", "getUrl", "()Lokhttp3/HttpUrl;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Context {
        private final String codeVerifier;
        private final Integer maxAge;
        private final String nonce;
        private final String redirectUrl;
        private final String state;
        private final HttpUrl url;

        public Context(HttpUrl url, String redirectUrl, String codeVerifier, String state, String nonce, Integer num) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
            Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            this.url = url;
            this.redirectUrl = redirectUrl;
            this.codeVerifier = codeVerifier;
            this.state = state;
            this.nonce = nonce;
            this.maxAge = num;
        }

        public final HttpUrl getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: getRedirectUrl$oauth2_release, reason: from getter */
        public final String getRedirectUrl() {
            return this.redirectUrl;
        }

        /* JADX INFO: renamed from: getCodeVerifier$oauth2_release, reason: from getter */
        public final String getCodeVerifier() {
            return this.codeVerifier;
        }

        /* JADX INFO: renamed from: getState$oauth2_release, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: getNonce$oauth2_release, reason: from getter */
        public final String getNonce() {
            return this.nonce;
        }

        /* JADX INFO: renamed from: getMaxAge$oauth2_release, reason: from getter */
        public final Integer getMaxAge() {
            return this.maxAge;
        }
    }

    /* JADX INFO: compiled from: AuthorizationCodeFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/okta/oauth2/AuthorizationCodeFlow$ResumeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_ID, "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorId", "()Ljava/lang/String;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ResumeException extends Exception {
        private final String errorId;

        public final String getErrorId() {
            return this.errorId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResumeException(String message, String errorId) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(errorId, "errorId");
            this.errorId = errorId;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object start$default(AuthorizationCodeFlow authorizationCodeFlow, String str, Map map, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 4) != 0) {
            str2 = authorizationCodeFlow.oidcClient.getConfiguration().getDefaultScope();
        }
        return authorizationCodeFlow.start(str, map, str2, continuation);
    }

    public final Object start(String str, Map<String, String> map, String str2, Continuation<? super OidcClientResult<Context>> continuation) {
        String strCodeVerifier = PkceGenerator.INSTANCE.codeVerifier();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "randomUUID().toString()");
        return start$oauth2_release(str, strCodeVerifier, string, string2, map, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start$oauth2_release(String str, String str2, String str3, String str4, Map<String, String> map, String str5, Continuation<? super OidcClientResult<Context>> continuation) {
        AnonymousClass2 anonymousClass2;
        HttpUrl authorizationEndpoint;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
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
            anonymousClass2.L$5 = map;
            anonymousClass2.L$6 = str5;
            anonymousClass2.label = 1;
            objEndpointsOrNull = oidcClient.endpointsOrNull(anonymousClass2);
            if (objEndpointsOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str5 = (String) anonymousClass2.L$6;
            map = (Map) anonymousClass2.L$5;
            str4 = (String) anonymousClass2.L$4;
            str3 = (String) anonymousClass2.L$3;
            str2 = (String) anonymousClass2.L$2;
            str = (String) anonymousClass2.L$1;
            this = (AuthorizationCodeFlow) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objEndpointsOrNull);
        }
        String str6 = str3;
        String str7 = str;
        Map<String, String> map2 = map;
        String str8 = str4;
        String str9 = str2;
        String str10 = str5;
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (authorizationEndpoint = oidcEndpoints.getAuthorizationEndpoint()) == null) {
            return this.oidcClient.endpointNotAvailableError();
        }
        HttpUrl.Builder builderNewBuilder = authorizationEndpoint.newBuilder();
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            builderNewBuilder.addQueryParameter(entry.getKey(), entry.getValue());
        }
        String str11 = map2.get("max_age");
        Integer intOrNull = str11 != null ? StringsKt.toIntOrNull(str11) : null;
        builderNewBuilder.addQueryParameter("code_challenge", PkceGenerator.INSTANCE.codeChallenge(str9));
        builderNewBuilder.addQueryParameter("code_challenge_method", PkceGenerator.CODE_CHALLENGE_METHOD);
        builderNewBuilder.addQueryParameter("client_id", this.oidcClient.getConfiguration().getClientId());
        builderNewBuilder.addQueryParameter("scope", str10);
        builderNewBuilder.addQueryParameter("redirect_uri", str7);
        builderNewBuilder.addQueryParameter("response_type", "code");
        builderNewBuilder.addQueryParameter(RemoteConfigConstants.ResponseFieldKey.STATE, str6);
        builderNewBuilder.addQueryParameter("nonce", str8);
        return new OidcClientResult.Success(new Context(builderNewBuilder.build(), str7, str9, str6, str8, intOrNull));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object resume(Uri uri, Context context, Continuation<? super OidcClientResult<Token>> continuation) {
        AnonymousClass1 anonymousClass1;
        String queryParameter;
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
        Object objEndpointsOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        int i2 = 1;
        Charset charset = null;
        Object[] objArr = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(objEndpointsOrNull);
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            if (!StringsKt.startsWith$default(string, context.getRedirectUrl(), false, 2, (Object) null)) {
                return new OidcClientResult.Error(new RedirectSchemeMismatchException());
            }
            String queryParameter2 = uri.getQueryParameter(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            if (queryParameter2 != null) {
                String queryParameter3 = uri.getQueryParameter("error_description");
                if (queryParameter3 == null) {
                    queryParameter3 = "An error occurred.";
                }
                return new OidcClientResult.Error(new ResumeException(queryParameter3, queryParameter2));
            }
            if (!Intrinsics.areEqual(context.getState(), uri.getQueryParameter(RemoteConfigConstants.ResponseFieldKey.STATE))) {
                return new OidcClientResult.Error(new ResumeException("Failed due to state mismatch.", "state_mismatch"));
            }
            queryParameter = uri.getQueryParameter("code");
            if (queryParameter == null) {
                return new OidcClientResult.Error(new MissingResultCodeException());
            }
            OidcClient oidcClient = this.oidcClient;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = context;
            anonymousClass1.L$2 = queryParameter;
            anonymousClass1.label = 1;
            objEndpointsOrNull = oidcClient.endpointsOrNull(anonymousClass1);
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
        String str = (String) anonymousClass1.L$2;
        context = (Context) anonymousClass1.L$1;
        AuthorizationCodeFlow authorizationCodeFlow = (AuthorizationCodeFlow) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        queryParameter = str;
        this = authorizationCodeFlow;
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null) {
            return this.oidcClient.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().post(new FormBody.Builder(charset, i2, objArr == true ? 1 : 0).add("redirect_uri", context.getRedirectUrl()).add("code_verifier", context.getCodeVerifier()).add("client_id", this.oidcClient.getConfiguration().getClientId()).add("grant_type", "authorization_code").add("code", queryParameter).build()).url(oidcEndpoints.getTokenEndpoint()).build();
        OidcClient oidcClient2 = this.oidcClient;
        String nonce = context.getNonce();
        Integer maxAge = context.getMaxAge();
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        Object obj = oidcClient2.tokenRequest(requestBuild, nonce, maxAge, anonymousClass1);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
