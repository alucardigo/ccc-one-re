package com.cccis.cccone.xrfmobile.services.core;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.core.interceptor.HttpResponseInfo;
import io.ktor.client.plugins.ClientRequestException;
import io.ktor.client.plugins.ServerResponseException;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a2\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0014\u001a&\u0010\u0015\u001a\u0004\u0018\u00010\u000f*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010\u0016\u001a\u0012\u0010\u0017\u001a\u00020\u0011*\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u0019\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"json", "Lkotlinx/serialization/json/Json;", "cccHttpInterceptorPlugin", "Lio/ktor/client/plugins/api/ClientPlugin;", "", "interceptorClient", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "onClientRequestError", "", "response", "Lio/ktor/client/statement/HttpResponse;", "responseInfo", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;", "onServerResponseError", "onSuccessResponse", "", "mimeType", "", "requestedType", "Lio/ktor/util/reflect/TypeInfo;", "(Ljava/lang/String;Lio/ktor/util/reflect/TypeInfo;Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResponseBodyForMimeType", "(Lio/ktor/client/statement/HttpResponse;Lio/ktor/util/reflect/TypeInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readAsString", "Lio/ktor/utils/io/ByteReadChannel;", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCHttpInterceptorPluginKt {
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CCCHttpInterceptorPluginKt.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$getResponseBodyForMimeType$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt", f = "CCCHttpInterceptorPlugin.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {205, ComposerKt.reuseKey, 208}, m = "getResponseBodyForMimeType", n = {"$this$getResponseBodyForMimeType", "requestedType", "mimeType", "$this$getResponseBodyForMimeType", "requestedType", "mimeType", "$this$getResponseBodyForMimeType", "requestedType", "mimeType"}, nl = {ComposerKt.providerValuesKey, 208, 201}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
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
            return CCCHttpInterceptorPluginKt.getResponseBodyForMimeType(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$onSuccessResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt", f = "CCCHttpInterceptorPlugin.kt", i = {0, 0, 0, 0}, l = {191}, m = "onSuccessResponse", n = {"mimeType", "requestedType", "responseInfo", "response"}, nl = {194}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C12381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12381(Continuation<? super C12381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CCCHttpInterceptorPluginKt.onSuccessResponse(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$readAsString$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt", f = "CCCHttpInterceptorPlugin.kt", i = {0}, l = {213}, m = "readAsString", n = {"$this$readAsString"}, nl = {214}, s = {"L$0"}, v = 2)
    static final class C12391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12391(Continuation<? super C12391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CCCHttpInterceptorPluginKt.readAsString(null, this);
        }
    }

    static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setLenient(true);
        Json.setExplicitNulls(false);
        Json.setIgnoreUnknownKeys(true);
        Json.setUseAlternativeNames(false);
        return Unit.INSTANCE;
    }

    public static final ClientPlugin<Unit> cccHttpInterceptorPlugin(final IHttpInterceptorClient interceptorClient) {
        Intrinsics.checkNotNullParameter(interceptorClient, "interceptorClient");
        return CreatePluginUtilsKt.createClientPlugin("cccHttpInterceptorPlugin", new Function1() { // from class: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCHttpInterceptorPluginKt.cccHttpInterceptorPlugin$lambda$0(interceptorClient, (ClientPluginBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void onClientRequestError(HttpResponse httpResponse, HttpResponseInfo httpResponseInfo) {
        throw new ClientRequestException(new InterceptorHttpResponse(httpResponse.getCall(), HttpStatusCode.INSTANCE.fromValue(httpResponseInfo.getStatusCode()), null, null, null, httpResponse.getHeaders(), httpResponseInfo.getResponseBody(), 28, null), httpResponseInfo.getResponseBody());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void onServerResponseError(HttpResponse httpResponse, HttpResponseInfo httpResponseInfo) {
        throw new ServerResponseException(new InterceptorHttpResponse(httpResponse.getCall(), HttpStatusCode.INSTANCE.fromValue(httpResponseInfo.getStatusCode()), null, null, null, httpResponse.getHeaders(), httpResponseInfo.getResponseBody(), 28, null), httpResponseInfo.getResponseBody());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object onSuccessResponse(String str, TypeInfo typeInfo, HttpResponseInfo httpResponseInfo, HttpResponse httpResponse, Continuation<Object> continuation) {
        C12381 c12381;
        if (continuation instanceof C12381) {
            c12381 = (C12381) continuation;
            if ((c12381.label & Integer.MIN_VALUE) != 0) {
                c12381.label -= Integer.MIN_VALUE;
            } else {
                c12381 = new C12381(continuation);
            }
        } else {
            c12381 = new C12381(continuation);
        }
        Object responseBodyForMimeType = c12381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(responseBodyForMimeType);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Response status code is in the 2xx range, processing response body.", null, 2, null);
            if (Intrinsics.areEqual(str, "application/json") || Intrinsics.areEqual(str, "text/json")) {
                if (typeInfo.getKotlinType() != null) {
                    Json json2 = json;
                    KType kotlinType = typeInfo.getKotlinType();
                    Intrinsics.checkNotNull(kotlinType);
                    return json2.decodeFromString(SerializersKt.serializer(kotlinType), httpResponseInfo.getResponseBody());
                }
                ITracer.traceDebug$default(TracerKt.getTracerX(), "No specific type requested for response, no response body to process.", null, 2, null);
                return null;
            }
            c12381.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c12381.L$1 = SpillingKt.nullOutSpilledVariable(typeInfo);
            c12381.L$2 = SpillingKt.nullOutSpilledVariable(httpResponseInfo);
            c12381.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
            c12381.label = 1;
            responseBodyForMimeType = getResponseBodyForMimeType(httpResponse, typeInfo, str, c12381);
            if (responseBodyForMimeType == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(responseBodyForMimeType);
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Received response data from interceptor, returning processed response body.", null, 2, null);
        return responseBodyForMimeType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fa, code lost:
    
        if (r9 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0118, code lost:
    
        if (r9 == r1) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object getResponseBodyForMimeType(io.ktor.client.statement.HttpResponse r6, io.ktor.util.reflect.TypeInfo r7, java.lang.String r8, kotlin.coroutines.Continuation<java.lang.Object> r9) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt.getResponseBodyForMimeType(io.ktor.client.statement.HttpResponse, io.ktor.util.reflect.TypeInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object readAsString(ByteReadChannel byteReadChannel, Continuation<? super String> continuation) throws Throwable {
        C12391 c12391;
        if (continuation instanceof C12391) {
            c12391 = (C12391) continuation;
            if ((c12391.label & Integer.MIN_VALUE) != 0) {
                c12391.label -= Integer.MIN_VALUE;
            } else {
                c12391 = new C12391(continuation);
            }
        } else {
            c12391 = new C12391(continuation);
        }
        Object remaining = c12391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12391.label;
        if (i == 0) {
            ResultKt.throwOnFailure(remaining);
            c12391.L$0 = SpillingKt.nullOutSpilledVariable(byteReadChannel);
            c12391.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, c12391);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(remaining);
        }
        return StringsKt.decodeToString(SourcesKt.readByteArray((Source) remaining));
    }

    static final Unit cccHttpInterceptorPlugin$lambda$0(IHttpInterceptorClient iHttpInterceptorClient, ClientPluginBuilder createClientPlugin) {
        KType kTypeTypeOf;
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        try {
            kTypeTypeOf = Reflection.typeOf(String.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        AttributeKey attributeKey = new AttributeKey("requestGuid", new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
        createClientPlugin.transformRequestBody(new CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1(iHttpInterceptorClient, attributeKey, null));
        createClientPlugin.transformResponseBody(new CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2(iHttpInterceptorClient, attributeKey, null));
        return Unit.INSTANCE;
    }
}
