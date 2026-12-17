package com.cccis.cccone.xrfmobile.services.core;

import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.core.interceptor.HttpRequestInfo;
import com.cccis.cccone.xrfmobile.services.core.interceptor.InterceptRequestCommand;
import io.ktor.client.plugins.api.TransformRequestBodyContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.ranges.RangesKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\n"}, d2 = {"<anonymous>", "Lio/ktor/http/content/OutgoingContent;", "Lio/ktor/client/plugins/api/TransformRequestBodyContext;", "request", "Lio/ktor/client/request/HttpRequestBuilder;", "content", "", "bodyType", "Lio/ktor/util/reflect/TypeInfo;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1", f = "CCCHttpInterceptorPlugin.kt", i = {0, 1, 2, 2, 2}, l = {61, 76, 84}, m = "invokeSuspend", n = {"request", "request", "request", "requestInfo", "requestCommand"}, nl = {62, 77, 86}, s = {"L$0", "L$0", "L$0", "L$1", "L$2"}, v = 2)
final class CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1 extends SuspendLambda implements Function5<TransformRequestBodyContext, HttpRequestBuilder, Object, TypeInfo, Continuation<? super OutgoingContent>, Object> {
    final /* synthetic */ IHttpInterceptorClient $interceptorClient;
    final /* synthetic */ AttributeKey<String> $requestGuid;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1(IHttpInterceptorClient iHttpInterceptorClient, AttributeKey<String> attributeKey, Continuation<? super CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1> continuation) {
        super(5, continuation);
        this.$interceptorClient = iHttpInterceptorClient;
        this.$requestGuid = attributeKey;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(TransformRequestBodyContext transformRequestBodyContext, HttpRequestBuilder httpRequestBuilder, Object obj, TypeInfo typeInfo, Continuation<? super OutgoingContent> continuation) {
        CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1 cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1 = new CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1(this.$interceptorClient, this.$requestGuid, continuation);
        cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1.L$0 = httpRequestBuilder;
        return cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f5 A[LOOP:0: B:35:0x00ef->B:37:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0173 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        Object asString;
        String str5;
        String str6;
        String str7;
        LinkedHashMap linkedHashMap;
        Iterator<T> it;
        InterceptRequestCommand interceptRequestCommand;
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = httpRequestBuilder;
                this.label = 1;
                if (this.$interceptorClient.connect(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                str6 = (String) this.L$4;
                string = (String) this.L$3;
                String str8 = (String) this.L$2;
                String str9 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                str7 = str9;
                str5 = str8;
                asString = obj;
                str4 = str6;
                str2 = (String) asString;
                str = str5;
                str3 = str7;
                String str10 = string;
                Set<Map.Entry<String, List<String>>> setEntries = httpRequestBuilder.getHeaders().entries();
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntries, 10)), 16));
                it = setEntries.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Pair pair = TuplesKt.to(entry.getKey(), CollectionsKt.joinToString$default((Iterable) entry.getValue(), ",", null, null, 0, null, null, 62, null));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                HttpRequestInfo httpRequestInfo = new HttpRequestInfo(str3, str10, str2, linkedHashMap, str4, str);
                interceptRequestCommand = new InterceptRequestCommand(httpRequestInfo, "InterceptorRequest");
                httpRequestBuilder.getAttributes().put(this.$requestGuid, interceptRequestCommand.getRequest().getRequestID());
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpRequestInfo);
                this.L$2 = SpillingKt.nullOutSpilledVariable(interceptRequestCommand);
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                if (this.$interceptorClient.sendCommand(interceptRequestCommand, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return null;
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully connected to Interceptor", null, 2, null);
            String string2 = Uuid.INSTANCE.random().toString();
            String clientIpAddress = this.$interceptorClient.getClientIpAddress();
            string = httpRequestBuilder.getUrl().toString();
            String value = httpRequestBuilder.getMethod().getValue();
            Object body = httpRequestBuilder.getBody();
            ByteReadChannel byteReadChannel = body instanceof ByteReadChannel ? (ByteReadChannel) body : null;
            if (byteReadChannel != null) {
                this.L$0 = httpRequestBuilder;
                this.L$1 = string2;
                this.L$2 = clientIpAddress;
                this.L$3 = string;
                this.L$4 = value;
                this.label = 2;
                asString = CCCHttpInterceptorPluginKt.readAsString(byteReadChannel, this);
                if (asString != coroutine_suspended) {
                    str5 = clientIpAddress;
                    str6 = value;
                    str7 = string2;
                    str4 = str6;
                    str2 = (String) asString;
                    str = str5;
                    str3 = str7;
                    String str11 = string;
                    Set<Map.Entry<String, List<String>>> setEntries2 = httpRequestBuilder.getHeaders().entries();
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntries2, 10)), 16));
                    it = setEntries2.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        Pair pair2 = TuplesKt.to(entry2.getKey(), CollectionsKt.joinToString$default((Iterable) entry2.getValue(), ",", null, null, 0, null, null, 62, null));
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    }
                    HttpRequestInfo httpRequestInfo2 = new HttpRequestInfo(str3, str11, str2, linkedHashMap, str4, str);
                    interceptRequestCommand = new InterceptRequestCommand(httpRequestInfo2, "InterceptorRequest");
                    httpRequestBuilder.getAttributes().put(this.$requestGuid, interceptRequestCommand.getRequest().getRequestID());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpRequestInfo2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(interceptRequestCommand);
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    if (this.$interceptorClient.sendCommand(interceptRequestCommand, this) == coroutine_suspended) {
                        return null;
                    }
                }
            } else {
                str = clientIpAddress;
                str2 = null;
                str3 = string2;
                str4 = value;
                String str12 = string;
                Set<Map.Entry<String, List<String>>> setEntries3 = httpRequestBuilder.getHeaders().entries();
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntries3, 10)), 16));
                it = setEntries3.iterator();
                while (it.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it.next();
                    Pair pair3 = TuplesKt.to(entry3.getKey(), CollectionsKt.joinToString$default((Iterable) entry3.getValue(), ",", null, null, 0, null, null, 62, null));
                    linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
                }
                HttpRequestInfo httpRequestInfo3 = new HttpRequestInfo(str3, str12, str2, linkedHashMap, str4, str);
                interceptRequestCommand = new InterceptRequestCommand(httpRequestInfo3, "InterceptorRequest");
                httpRequestBuilder.getAttributes().put(this.$requestGuid, interceptRequestCommand.getRequest().getRequestID());
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpRequestInfo3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(interceptRequestCommand);
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                if (this.$interceptorClient.sendCommand(interceptRequestCommand, this) == coroutine_suspended) {
                    return null;
                }
            }
            return coroutine_suspended;
        } catch (SocketTimeoutException e) {
            TracerKt.getTracerX().traceError("Connection timeout to Interceptor.  Please verify Interceptor is running and IP Address is correct.", e);
            return null;
        } catch (Exception e2) {
            TracerKt.getTracerX().traceError("Failed to connect to interceptor server", e2);
            return null;
        }
    }
}
