package com.okta.oauth2;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.OidcEndpoints;
import com.okta.authfoundation.client.internal.SdkVersionsRegistry;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: RedirectEndSessionFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0004\u0014\u0015\u0016\u0017B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ'\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/okta/oauth2/RedirectEndSessionFlow;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "(Lcom/okta/authfoundation/client/OidcClient;)V", "resume", "Lcom/okta/authfoundation/client/OidcClientResult;", "", "uri", "Landroid/net/Uri;", "flowContext", "Lcom/okta/oauth2/RedirectEndSessionFlow$Context;", "start", "redirectUrl", "", "idToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RemoteConfigConstants.ResponseFieldKey.STATE, "start$oauth2_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Context", "RedirectSchemeMismatchException", "ResumeException", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RedirectEndSessionFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OidcClient oidcClient;

    /* JADX INFO: compiled from: RedirectEndSessionFlow.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0000¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/okta/oauth2/RedirectEndSessionFlow$RedirectSchemeMismatchException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class RedirectSchemeMismatchException extends Exception {
    }

    /* JADX INFO: renamed from: com.okta.oauth2.RedirectEndSessionFlow$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: RedirectEndSessionFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.RedirectEndSessionFlow", f = "RedirectEndSessionFlow.kt", i = {0, 0, 0, 0}, l = {90}, m = "start$oauth2_release", n = {"this", "redirectUrl", "idToken", RemoteConfigConstants.ResponseFieldKey.STATE}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RedirectEndSessionFlow.this.start$oauth2_release(null, null, null, this);
        }
    }

    public /* synthetic */ RedirectEndSessionFlow(OidcClient oidcClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient);
    }

    private RedirectEndSessionFlow(OidcClient oidcClient) {
        this.oidcClient = oidcClient;
    }

    /* JADX INFO: compiled from: RedirectEndSessionFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/RedirectEndSessionFlow$Companion;", "", "()V", "createRedirectEndSessionFlow", "Lcom/okta/oauth2/RedirectEndSessionFlow;", "Lcom/okta/authfoundation/client/OidcClient;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RedirectEndSessionFlow createRedirectEndSessionFlow(OidcClient oidcClient) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            return new RedirectEndSessionFlow(oidcClient, null);
        }
    }

    static {
        SdkVersionsRegistry.INSTANCE.register(_InternalVersionKt.SDK_VERSION);
    }

    /* JADX INFO: compiled from: RedirectEndSessionFlow.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/okta/oauth2/RedirectEndSessionFlow$Context;", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", "redirectUrl", "", RemoteConfigConstants.ResponseFieldKey.STATE, "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/lang/String;)V", "getRedirectUrl$oauth2_release", "()Ljava/lang/String;", "getState$oauth2_release", "getUrl", "()Lokhttp3/HttpUrl;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Context {
        private final String redirectUrl;
        private final String state;
        private final HttpUrl url;

        public Context(HttpUrl url, String redirectUrl, String state) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
            Intrinsics.checkNotNullParameter(state, "state");
            this.url = url;
            this.redirectUrl = redirectUrl;
            this.state = state;
        }

        public final HttpUrl getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: getRedirectUrl$oauth2_release, reason: from getter */
        public final String getRedirectUrl() {
            return this.redirectUrl;
        }

        /* JADX INFO: renamed from: getState$oauth2_release, reason: from getter */
        public final String getState() {
            return this.state;
        }
    }

    /* JADX INFO: compiled from: RedirectEndSessionFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/RedirectEndSessionFlow$ResumeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ResumeException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResumeException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final Object start(String str, String str2, Continuation<? super OidcClientResult<Context>> continuation) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return start$oauth2_release(str, str2, string, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start$oauth2_release(String str, String str2, String str3, Continuation<? super OidcClientResult<Context>> continuation) {
        AnonymousClass2 anonymousClass2;
        HttpUrl endSessionEndpoint;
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
            anonymousClass2.label = 1;
            objEndpointsOrNull = oidcClient.endpointsOrNull(anonymousClass2);
            if (objEndpointsOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) anonymousClass2.L$3;
            str2 = (String) anonymousClass2.L$2;
            str = (String) anonymousClass2.L$1;
            this = (RedirectEndSessionFlow) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objEndpointsOrNull);
        }
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null || (endSessionEndpoint = oidcEndpoints.getEndSessionEndpoint()) == null) {
            return this.oidcClient.endpointNotAvailableError();
        }
        HttpUrl.Builder builderNewBuilder = endSessionEndpoint.newBuilder();
        builderNewBuilder.addQueryParameter("id_token_hint", str2);
        builderNewBuilder.addQueryParameter("post_logout_redirect_uri", str);
        builderNewBuilder.addQueryParameter(RemoteConfigConstants.ResponseFieldKey.STATE, str3);
        return new OidcClientResult.Success(new Context(builderNewBuilder.build(), str, str3));
    }

    public final OidcClientResult<Unit> resume(Uri uri, Context flowContext) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        if (!StringsKt.startsWith$default(string, flowContext.getRedirectUrl(), false, 2, (Object) null)) {
            return new OidcClientResult.Error(new RedirectSchemeMismatchException());
        }
        if (uri.getQueryParameter(Constants.IPC_BUNDLE_KEY_SEND_ERROR) != null) {
            String queryParameter = uri.getQueryParameter("error_description");
            if (queryParameter == null) {
                queryParameter = "An error occurred.";
            }
            return new OidcClientResult.Error(new ResumeException(queryParameter));
        }
        if (!Intrinsics.areEqual(flowContext.getState(), uri.getQueryParameter(RemoteConfigConstants.ResponseFieldKey.STATE))) {
            return new OidcClientResult.Error(new ResumeException("Failed due to state mismatch."));
        }
        return new OidcClientResult.Success(Unit.INSTANCE);
    }
}
