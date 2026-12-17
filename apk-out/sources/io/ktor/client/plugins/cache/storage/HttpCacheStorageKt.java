package io.ktor.client.plugins.cache.storage;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: HttpCacheStorage.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\u001a,\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\b\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0087@¢\u0006\u0004\b\b\u0010\r\u001a:\u0010\b\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\b\u0010\u0011\u001a+\u0010\u0018\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e*\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010\"\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u000f0\u001e2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u001a*\u00020\u001aH\u0000¢\u0006\u0004\b$\u0010%\u001a!\u0010'\u001a\u00020\u001a*\u00020\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001eH\u0002¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010*\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0000¢\u0006\u0004\b*\u0010+\"\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-\"\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-\"\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010-¨\u00061"}, d2 = {"Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "Lio/ktor/http/Url;", ImagesContract.URL, "Lio/ktor/client/statement/HttpResponse;", "value", "", "isShared", "Lio/ktor/client/plugins/cache/HttpCacheEntry;", "store", "(Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Lio/ktor/http/Url;Lio/ktor/client/statement/HttpResponse;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "response", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "varyKeys", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/statement/HttpResponse;Ljava/util/Map;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/HttpClient;", "client", "Lio/ktor/client/request/HttpRequest;", "request", "Lkotlin/coroutines/CoroutineContext;", "responseContext", "createResponse", "(Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lio/ktor/client/HttpClient;Lio/ktor/client/request/HttpRequest;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/client/statement/HttpResponse;", "Lio/ktor/http/Headers;", "", "connectionOptionFieldNames", "(Lio/ktor/http/Headers;)Ljava/util/Set;", "", "excludedNamesForCacheStorage", "(Lio/ktor/http/Headers;)Ljava/util/List;", "element", "containsIgnoreCase", "(Ljava/util/List;Ljava/lang/String;)Z", "filterForCacheStorage", "(Lio/ktor/http/Headers;)Lio/ktor/http/Headers;", "excluded", "filterExcluded", "(Lio/ktor/http/Headers;Ljava/util/List;)Lio/ktor/http/Headers;", "other", "merge", "(Lio/ktor/http/Headers;Lio/ktor/http/Headers;)Lio/ktor/http/Headers;", "hopByHopHeaders", "Ljava/util/List;", "proxyAuthHeaders", "staticStorageExcludedHeaders", "connectionOptionsWithoutFieldNames", "ktor-client-core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HttpCacheStorageKt {
    private static final List<String> connectionOptionsWithoutFieldNames;
    private static final List<String> hopByHopHeaders;
    private static final List<String> proxyAuthHeaders;
    private static final List<String> staticStorageExcludedHeaders;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", f = "HttpCacheStorage.kt", i = {0, 0, 0, 0}, l = {69}, m = "store", n = {"$this$store", ImagesContract.URL, "value", "isShared"}, s = {"L$0", "L$1", "L$2", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheStorageKt.store((HttpCacheStorage) null, (Url) null, (HttpResponse) null, false, (Continuation<? super HttpCacheEntry>) this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$store$3, reason: invalid class name */
    /* JADX INFO: compiled from: HttpCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.HttpCacheStorageKt", f = "HttpCacheStorage.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {159, Token.TEMPLATE_CHARS}, m = "store", n = {"$this$store", "response", "varyKeys", ImagesContract.URL, "isShared", "$this$store", "response", "varyKeys", ImagesContract.URL, "body", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "isShared"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"}, v = 1)
    static final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCacheStorageKt.store((CacheStorage) null, (HttpResponse) null, (Map<String, String>) null, false, (Continuation<? super CachedResponseData>) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object store(HttpCacheStorage httpCacheStorage, Url url, HttpResponse httpResponse, boolean z, Continuation<? super HttpCacheEntry> continuation) throws Throwable {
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
        Object objHttpCacheEntry = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objHttpCacheEntry);
            anonymousClass1.L$0 = httpCacheStorage;
            anonymousClass1.L$1 = url;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            objHttpCacheEntry = HttpCacheEntryKt.HttpCacheEntry(z, httpResponse, anonymousClass1);
            if (objHttpCacheEntry == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = anonymousClass1.Z$0;
            url = (Url) anonymousClass1.L$1;
            httpCacheStorage = (HttpCacheStorage) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objHttpCacheEntry);
        }
        HttpCacheEntry httpCacheEntry = (HttpCacheEntry) objHttpCacheEntry;
        httpCacheStorage.store(url, httpCacheEntry);
        return httpCacheEntry;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Please use method with `response.varyKeys()` and `isShared` arguments", replaceWith = @ReplaceWith(expression = "store(response, response.varyKeys(), isShared)", imports = {}))
    public static final Object store(CacheStorage cacheStorage, HttpResponse httpResponse, Continuation<? super CachedResponseData> continuation) {
        return store$default(cacheStorage, httpResponse, HttpCacheEntryKt.varyKeys(httpResponse), false, continuation, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object store(CacheStorage cacheStorage, HttpResponse httpResponse, Map<String, String> map, boolean z, Continuation<? super CachedResponseData> continuation) throws Throwable {
        AnonymousClass3 anonymousClass3;
        CacheStorage cacheStorage2;
        HttpResponse httpResponse2;
        Url url;
        Map<String, String> map2;
        boolean z2;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            if ((anonymousClass3.label & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object obj = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass3.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Url url2 = httpResponse.getCall().getRequest().getUrl();
            ByteReadChannel rawContent = httpResponse.getRawContent();
            cacheStorage2 = cacheStorage;
            anonymousClass3.L$0 = cacheStorage2;
            httpResponse2 = httpResponse;
            anonymousClass3.L$1 = httpResponse2;
            anonymousClass3.L$2 = map;
            anonymousClass3.L$3 = url2;
            anonymousClass3.Z$0 = z;
            anonymousClass3.label = 1;
            Object remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, anonymousClass3);
            if (remaining != coroutine_suspended) {
                url = url2;
                obj = remaining;
                map2 = map;
                z2 = z;
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = anonymousClass3.Z$0;
            CachedResponseData cachedResponseData = (CachedResponseData) anonymousClass3.L$5;
            ResultKt.throwOnFailure(obj);
            return cachedResponseData;
        }
        z2 = anonymousClass3.Z$0;
        url = (Url) anonymousClass3.L$3;
        Map<String, String> map3 = (Map) anonymousClass3.L$2;
        httpResponse2 = (HttpResponse) anonymousClass3.L$1;
        CacheStorage cacheStorage3 = (CacheStorage) anonymousClass3.L$0;
        ResultKt.throwOnFailure(obj);
        map2 = map3;
        cacheStorage2 = cacheStorage3;
        byte[] bytes = StringsKt.readBytes((Source) obj);
        CachedResponseData cachedResponseData2 = new CachedResponseData(httpResponse2.getCall().getRequest().getUrl(), httpResponse2.getStatus(), httpResponse2.getRequestTime(), httpResponse2.getResponseTime(), httpResponse2.getVersion(), HttpCacheEntryKt.cacheExpires$default(httpResponse2, z2, null, 2, null), filterForCacheStorage(httpResponse2.getHeaders()), map2, bytes);
        anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(cacheStorage2);
        anonymousClass3.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse2);
        anonymousClass3.L$2 = SpillingKt.nullOutSpilledVariable(map2);
        anonymousClass3.L$3 = SpillingKt.nullOutSpilledVariable(url);
        anonymousClass3.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
        anonymousClass3.L$5 = cachedResponseData2;
        anonymousClass3.Z$0 = z2;
        anonymousClass3.label = 2;
        return cacheStorage2.store(url, cachedResponseData2, anonymousClass3) == coroutine_suspended ? coroutine_suspended : cachedResponseData2;
    }

    public static /* synthetic */ Object store$default(CacheStorage cacheStorage, HttpResponse httpResponse, Map map, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return store(cacheStorage, httpResponse, (Map<String, String>) map, z, (Continuation<? super CachedResponseData>) continuation);
    }

    public static final HttpResponse createResponse(final CachedResponseData cachedResponseData, HttpClient client, HttpRequest request, final CoroutineContext responseContext) {
        Intrinsics.checkNotNullParameter(cachedResponseData, "<this>");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(responseContext, "responseContext");
        return new SavedHttpCall(client, request, new HttpResponse(cachedResponseData, responseContext) { // from class: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$createResponse$response$1
            private final CoroutineContext coroutineContext;
            private final Headers headers;
            private final GMTDate requestTime;
            private final GMTDate responseTime;
            private final HttpStatusCode status;
            private final HttpProtocolVersion version;

            public static /* synthetic */ void getRawContent$annotations() {
            }

            {
                this.status = cachedResponseData.getStatusCode();
                this.version = cachedResponseData.getVersion();
                this.requestTime = cachedResponseData.getRequestTime();
                this.responseTime = cachedResponseData.getResponseTime();
                this.headers = cachedResponseData.getHeaders();
                this.coroutineContext = responseContext;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpClientCall getCall() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpStatusCode getStatus() {
                return this.status;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public HttpProtocolVersion getVersion() {
                return this.version;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public GMTDate getRequestTime() {
                return this.requestTime;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public GMTDate getResponseTime() {
                return this.responseTime;
            }

            @Override // io.ktor.client.statement.HttpResponse
            public ByteReadChannel getRawContent() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.http.HttpMessage
            public Headers getHeaders() {
                return this.headers;
            }

            @Override // kotlinx.coroutines.CoroutineScope
            public CoroutineContext getCoroutineContext() {
                return this.coroutineContext;
            }
        }, cachedResponseData.getBody()).getResponse();
    }

    static {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"Connection", "TE", "Transfer-Encoding", "Upgrade", "Content-Range", HttpHeaders.KEEP_ALIVE, "Proxy-Connection"});
        hopByHopHeaders = listListOf;
        List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"Proxy-Authenticate", io.ktor.http.HttpHeaders.ProxyAuthenticationInfo, "Proxy-Authorization"});
        proxyAuthHeaders = listListOf2;
        staticStorageExcludedHeaders = CollectionsKt.plus((Collection) listListOf, (Iterable) listListOf2);
        connectionOptionsWithoutFieldNames = CollectionsKt.listOf((Object[]) new String[]{"close", "keep-alive", "upgrade"});
    }

    private static final Set<String> connectionOptionFieldNames(Headers headers) {
        String str = headers.get("Connection");
        if (str == null) {
            return SetsKt.emptySet();
        }
        List listSplit$default = kotlin.text.StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlin.text.StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if (str2.length() > 0) {
                List<String> list = connectionOptionsWithoutFieldNames;
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!list.contains(lowerCase)) {
                    arrayList2.add(obj);
                }
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }

    private static final List<String> excludedNamesForCacheStorage(Headers headers) {
        Set<String> setConnectionOptionFieldNames = connectionOptionFieldNames(headers);
        return setConnectionOptionFieldNames.isEmpty() ? staticStorageExcludedHeaders : CollectionsKt.plus((Collection) staticStorageExcludedHeaders, (Iterable) setConnectionOptionFieldNames);
    }

    private static final boolean containsIgnoreCase(List<String> list, String str) {
        List<String> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (kotlin.text.StringsKt.equals((String) it.next(), str, true)) {
                return true;
            }
        }
        return false;
    }

    public static final Headers filterForCacheStorage(Headers headers) {
        Intrinsics.checkNotNullParameter(headers, "<this>");
        return filterExcluded(headers, excludedNamesForCacheStorage(headers));
    }

    private static final Headers filterExcluded(Headers headers, List<String> list) {
        Headers.Companion companion = Headers.INSTANCE;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        for (Map.Entry<String, List<String>> entry : headers.entries()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (!containsIgnoreCase(list, key)) {
                headersBuilder.appendAll(key, value);
            }
        }
        return headersBuilder.build();
    }

    public static final Headers merge(Headers headers, Headers other) {
        Intrinsics.checkNotNullParameter(headers, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Headers.Companion companion = Headers.INSTANCE;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        headersBuilder.appendAll(headers);
        List listPlus = CollectionsKt.plus((Collection<? extends String>) excludedNamesForCacheStorage(other), "Content-Length");
        for (Map.Entry<String, List<String>> entry : other.entries()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (!containsIgnoreCase(listPlus, key)) {
                headersBuilder.remove(key);
                headersBuilder.appendAll(key, value);
            }
        }
        return headersBuilder.build();
    }
}
