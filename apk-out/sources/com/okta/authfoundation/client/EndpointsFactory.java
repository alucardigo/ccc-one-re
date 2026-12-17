package com.okta.authfoundation.client;

import com.okta.authfoundation.client.internal.NetworkUtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.serialization.json.okio.OkioStreamsKt;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSource;

/* JADX INFO: compiled from: EndpointsFactory.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/okta/authfoundation/client/EndpointsFactory;", "", "()V", "prefix", "", "getPrefix$annotations", "get", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/client/OidcEndpoints;", "configuration", "Lcom/okta/authfoundation/client/OidcConfiguration;", "discoveryUrl", "Lokhttp3/HttpUrl;", "(Lcom/okta/authfoundation/client/OidcConfiguration;Lokhttp3/HttpUrl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EndpointsFactory {
    public static final EndpointsFactory INSTANCE = new EndpointsFactory();
    public static final String prefix = "endpoints:";

    /* JADX INFO: renamed from: com.okta.authfoundation.client.EndpointsFactory$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: EndpointsFactory.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.EndpointsFactory", f = "EndpointsFactory.kt", i = {0, 0, 0}, l = {32, 49}, m = "get", n = {"configuration", "discoveryUrl", "cacheKey"}, s = {"L$0", "L$1", "L$2"})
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
            return EndpointsFactory.this.get(null, null, this);
        }
    }

    public static /* synthetic */ void getPrefix$annotations() {
    }

    private EndpointsFactory() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(final OidcConfiguration oidcConfiguration, HttpUrl httpUrl, Continuation<? super OidcClientResult<OidcEndpoints>> continuation) {
        AnonymousClass1 anonymousClass1;
        HttpUrl httpUrl2;
        final String str;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = prefix + httpUrl;
            CoroutineContext computeDispatcher = oidcConfiguration.getComputeDispatcher();
            EndpointsFactory$get$endpoints$1 endpointsFactory$get$endpoints$1 = new EndpointsFactory$get$endpoints$1(oidcConfiguration, str2, null);
            anonymousClass1.L$0 = oidcConfiguration;
            anonymousClass1.L$1 = httpUrl;
            anonymousClass1.L$2 = str2;
            anonymousClass1.label = 1;
            Object objWithContext = BuildersKt.withContext(computeDispatcher, endpointsFactory$get$endpoints$1, anonymousClass1);
            if (objWithContext != coroutine_suspended) {
                httpUrl2 = httpUrl;
                str = str2;
                obj = objWithContext;
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        String str3 = (String) anonymousClass1.L$2;
        HttpUrl httpUrl3 = (HttpUrl) anonymousClass1.L$1;
        OidcConfiguration oidcConfiguration2 = (OidcConfiguration) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        httpUrl2 = httpUrl3;
        str = str3;
        oidcConfiguration = oidcConfiguration2;
        HttpUrl httpUrl4 = httpUrl2;
        OidcClientResult.Success success = (OidcClientResult.Success) obj;
        if (success != null) {
            return success;
        }
        Request requestBuild = new Request.Builder().url(httpUrl4).build();
        AnonymousClass2 anonymousClass2 = new Function1<Response, Boolean>() { // from class: com.okta.authfoundation.client.EndpointsFactory.get.2
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Response it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.getIsSuccessful());
            }
        };
        Function1<BufferedSource, OidcEndpoints> function1 = new Function1<BufferedSource, OidcEndpoints>() { // from class: com.okta.authfoundation.client.EndpointsFactory.get.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final OidcEndpoints invoke(BufferedSource responseBody) {
                Intrinsics.checkNotNullParameter(responseBody, "responseBody");
                SerializableOidcEndpoints serializableOidcEndpoints = (SerializableOidcEndpoints) OkioStreamsKt.decodeFromBufferedSource(oidcConfiguration.getJson(), SerializableOidcEndpoints.INSTANCE.serializer(), responseBody.peek());
                oidcConfiguration.getCache().set(str, responseBody.readUtf8());
                return serializableOidcEndpoints.asOidcEndpoints();
            }
        };
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        Object objInternalPerformRequest = NetworkUtilsKt.internalPerformRequest(oidcConfiguration, requestBuild, anonymousClass2, function1, anonymousClass1);
        return objInternalPerformRequest == coroutine_suspended ? coroutine_suspended : objInternalPerformRequest;
    }
}
