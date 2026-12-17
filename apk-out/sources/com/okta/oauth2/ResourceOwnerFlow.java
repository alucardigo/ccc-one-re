package com.okta.oauth2;

import androidx.autofill.HintConstants;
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

/* JADX INFO: compiled from: ResourceOwnerFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/okta/oauth2/ResourceOwnerFlow;", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "(Lcom/okta/authfoundation/client/OidcClient;)V", "start", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", HintConstants.AUTOFILL_HINT_USERNAME, "", HintConstants.AUTOFILL_HINT_PASSWORD, "scope", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ResourceOwnerFlow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final OidcClient oidcClient;

    /* JADX INFO: renamed from: com.okta.oauth2.ResourceOwnerFlow$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceOwnerFlow.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.oauth2.ResourceOwnerFlow", f = "ResourceOwnerFlow.kt", i = {0, 0, 0, 0}, l = {63, 77}, m = "start", n = {"this", HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "scope"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResourceOwnerFlow.this.start(null, null, null, this);
        }
    }

    public /* synthetic */ ResourceOwnerFlow(OidcClient oidcClient, DefaultConstructorMarker defaultConstructorMarker) {
        this(oidcClient);
    }

    private ResourceOwnerFlow(OidcClient oidcClient) {
        this.oidcClient = oidcClient;
    }

    /* JADX INFO: compiled from: ResourceOwnerFlow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/oauth2/ResourceOwnerFlow$Companion;", "", "()V", "createResourceOwnerFlow", "Lcom/okta/oauth2/ResourceOwnerFlow;", "Lcom/okta/authfoundation/client/OidcClient;", "oauth2_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ResourceOwnerFlow createResourceOwnerFlow(OidcClient oidcClient) {
            Intrinsics.checkNotNullParameter(oidcClient, "<this>");
            return new ResourceOwnerFlow(oidcClient, null);
        }
    }

    static {
        SdkVersionsRegistry.INSTANCE.register(_InternalVersionKt.SDK_VERSION);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object start(String str, String str2, String str3, Continuation<? super OidcClientResult<Token>> continuation) {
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
        str3 = (String) anonymousClass2.L$3;
        str2 = (String) anonymousClass2.L$2;
        str = (String) anonymousClass2.L$1;
        this = (ResourceOwnerFlow) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objEndpointsOrNull);
        OidcEndpoints oidcEndpoints = (OidcEndpoints) objEndpointsOrNull;
        if (oidcEndpoints == null) {
            return this.oidcClient.endpointNotAvailableError();
        }
        Request requestBuild = new Request.Builder().post(new FormBody.Builder(null, 1, null).add(HintConstants.AUTOFILL_HINT_USERNAME, str).add(HintConstants.AUTOFILL_HINT_PASSWORD, str2).add("client_id", this.oidcClient.getConfiguration().getClientId()).add("grant_type", HintConstants.AUTOFILL_HINT_PASSWORD).add("scope", str3).build()).url(oidcEndpoints.getTokenEndpoint()).build();
        OidcClient oidcClient2 = this.oidcClient;
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = null;
        anonymousClass2.L$3 = null;
        anonymousClass2.label = 2;
        Object obj = OidcClient.tokenRequest$default(oidcClient2, requestBuild, null, null, anonymousClass2, 6, null);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }

    public static /* synthetic */ Object start$default(ResourceOwnerFlow resourceOwnerFlow, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = resourceOwnerFlow.oidcClient.getConfiguration().getDefaultScope();
        }
        return resourceOwnerFlow.start(str, str2, str3, continuation);
    }
}
