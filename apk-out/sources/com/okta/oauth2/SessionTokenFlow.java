package com.okta.oauth2;

import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.internal.NetworkUtilsKt;
import com.okta.authfoundation.credential.Token;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: SessionTokenFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JG\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\b\b\u0002\u0010\r\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/okta/oauth2/SessionTokenFlow;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "(Lcom/okta/authfoundation/client/OidcClient;)V", "start", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "sessionToken", "", "redirectUrl", "extraRequestParameters", "", "scope", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SessionTokenFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OidcClient oidcClient;

    /* JADX INFO: renamed from: com.okta.oauth2.SessionTokenFlow$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionTokenFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.SessionTokenFlow", f = "SessionTokenFlow.kt", i = {0, 0, 1, 1}, l = {63, 76, 87}, m = "start", n = {"this", "authorizationCodeFlow", "authorizationCodeFlow", "flowContext"}, s = {"L$0", "L$1", "L$0", "L$1"})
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
            return SessionTokenFlow.this.start(null, null, null, null, this);
        }
    }

    public /* synthetic */ SessionTokenFlow(OidcClient oidcClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient);
    }

    private SessionTokenFlow(OidcClient oidcClient) {
        this.oidcClient = oidcClient;
    }

    /* JADX INFO: compiled from: SessionTokenFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/SessionTokenFlow$Companion;", "", "()V", "createSessionTokenFlow", "Lcom/okta/oauth2/SessionTokenFlow;", "Lcom/okta/authfoundation/client/OidcClient;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SessionTokenFlow createSessionTokenFlow(OidcClient oidcClient) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            return new SessionTokenFlow(oidcClient, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start(String str, String str2, Map<String, String> map, String str3, Continuation<? super OidcClientResult<Token>> continuation) {
        AnonymousClass1 anonymousClass1;
        AuthorizationCodeFlow authorizationCodeFlow;
        AuthorizationCodeFlow.Context context;
        OidcClientResult oidcClientResult;
        String strHeader$default;
        Object objResume;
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
        Object objPerformRequest = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                AuthorizationCodeFlow authorizationCodeFlow2 = (AuthorizationCodeFlow) anonymousClass1.L$1;
                SessionTokenFlow sessionTokenFlow = (SessionTokenFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objPerformRequest);
                authorizationCodeFlow = authorizationCodeFlow2;
                this = sessionTokenFlow;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objPerformRequest);
                    return objPerformRequest;
                }
                context = (AuthorizationCodeFlow.Context) anonymousClass1.L$1;
                authorizationCodeFlow = (AuthorizationCodeFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objPerformRequest);
            }
            oidcClientResult = (OidcClientResult) objPerformRequest;
            if (oidcClientResult instanceof OidcClientResult.Error) {
                return new OidcClientResult.Error(((OidcClientResult.Error) oidcClientResult).getException());
            }
            if (oidcClientResult instanceof OidcClientResult.Success) {
                strHeader$default = Response.header$default((Response) ((OidcClientResult.Success) oidcClientResult).getResult(), FirebaseAnalytics.Param.LOCATION, null, 2, null);
                if (strHeader$default == null) {
                    return new OidcClientResult.Error(new IllegalStateException("No location header."));
                }
                Uri uri = Uri.parse(strHeader$default);
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objResume = authorizationCodeFlow.resume(uri, context, anonymousClass1);
                if (objResume != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objResume;
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(objPerformRequest);
        AuthorizationCodeFlow authorizationCodeFlowCreateAuthorizationCodeFlow = AuthorizationCodeFlow.INSTANCE.createAuthorizationCodeFlow(this.oidcClient);
        Map<String, String> mutableMap = MapsKt.toMutableMap(map);
        mutableMap.put("sessionToken", str);
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = authorizationCodeFlowCreateAuthorizationCodeFlow;
        anonymousClass1.label = 1;
        Object objStart = authorizationCodeFlowCreateAuthorizationCodeFlow.start(str2, mutableMap, str3, anonymousClass1);
        if (objStart != coroutine_suspended) {
            objPerformRequest = objStart;
            authorizationCodeFlow = authorizationCodeFlowCreateAuthorizationCodeFlow;
        }
        return coroutine_suspended;
        OidcClientResult oidcClientResult2 = (OidcClientResult) objPerformRequest;
        if (oidcClientResult2 instanceof OidcClientResult.Error) {
            return new OidcClientResult.Error(((OidcClientResult.Error) oidcClientResult2).getException());
        }
        if (oidcClientResult2 instanceof OidcClientResult.Success) {
            AuthorizationCodeFlow.Context context2 = (AuthorizationCodeFlow.Context) ((OidcClientResult.Success) oidcClientResult2).getResult();
            Request requestBuild = new Request.Builder().url(context2.getUrl()).build();
            OidcClient oidcClient = this.oidcClient;
            anonymousClass1.L$0 = authorizationCodeFlow;
            anonymousClass1.L$1 = context2;
            anonymousClass1.label = 2;
            objPerformRequest = NetworkUtilsKt.performRequest(oidcClient, requestBuild, anonymousClass1);
            if (objPerformRequest != coroutine_suspended) {
                context = context2;
                oidcClientResult = (OidcClientResult) objPerformRequest;
                if (oidcClientResult instanceof OidcClientResult.Error) {
                    return new OidcClientResult.Error(((OidcClientResult.Error) oidcClientResult).getException());
                }
                if (oidcClientResult instanceof OidcClientResult.Success) {
                    strHeader$default = Response.header$default((Response) ((OidcClientResult.Success) oidcClientResult).getResult(), FirebaseAnalytics.Param.LOCATION, null, 2, null);
                    if (strHeader$default == null) {
                        return new OidcClientResult.Error(new IllegalStateException("No location header."));
                    }
                    Uri uri2 = Uri.parse(strHeader$default);
                    Intrinsics.checkNotNullExpressionValue(uri2, "uri");
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    objResume = authorizationCodeFlow.resume(uri2, context, anonymousClass1);
                    if (objResume != coroutine_suspended) {
                        return objResume;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return coroutine_suspended;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object start$default(SessionTokenFlow sessionTokenFlow, String str, String str2, Map map, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            str3 = sessionTokenFlow.oidcClient.getConfiguration().getDefaultScope();
        }
        return sessionTokenFlow.start(str, str2, map2, str3, continuation);
    }
}
