package io.ktor.client.plugins.cache;

import com.google.android.gms.common.internal.ImagesContract;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.KtorDsl;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: HttpCache.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 (2\u00020\u0001:\u0002)(B9\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0018\u001a\u0004\u0018\u00010\u000f*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b#\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u001a\u0010\n\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache;", "", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "publicStorage", "privateStorage", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "publicStorageNew", "privateStorageNew", "", "useOldStorage", "isSharedClient", "<init>", "(Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/plugins/cache/storage/CacheStorage;ZZ)V", "Lio/ktor/client/statement/HttpResponse;", "response", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "cacheResponse", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequest;", "request", "findAndRefresh", "(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/Url;", ImagesContract.URL, "selectResponseToUpdate", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/statement/HttpResponse;Lio/ktor/http/Url;Lio/ktor/client/request/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "Lio/ktor/http/content/OutgoingContent;", "content", "findResponse", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "getPublicStorage$ktor_client_core", "()Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "getPrivateStorage$ktor_client_core", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "Z", "isSharedClient$ktor_client_core", "()Z", "Companion", "Config", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HttpCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0 == true ? 1 : 0);
    private static final EventDefinition<HttpResponse> HttpResponseFromCache;
    private static final AttributeKey<HttpCache> key;
    private final boolean isSharedClient;
    private final HttpCacheStorage privateStorage;
    private final CacheStorage privateStorageNew;
    private final HttpCacheStorage publicStorage;
    private final CacheStorage publicStorageNew;
    private final boolean useOldStorage;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpCache.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCache", f = "HttpCache.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {327, 334, 336}, m = "findAndRefresh", n = {"request", "response", ImagesContract.URL, "cacheControl", "storage", "isPrivate", "request", "response", ImagesContract.URL, "cacheControl", "storage", "cache", "newVaryKeys", "mergedHeaders", "expires", "updatedCache", "isPrivate", "request", "response", ImagesContract.URL, "cacheControl", "storage", "cache", "newVaryKeys", "mergedHeaders", "expires", "updatedCache", "isPrivate"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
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
            return HttpCache.this.findAndRefresh(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCache$findResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpCache.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCache", f = "HttpCache.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {361, 361}, m = "findResponse", n = {"context", "content", ImagesContract.URL, "lookup", "context", "content", ImagesContract.URL, "lookup"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C13251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13251(Continuation<? super C13251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCache.this.findResponse(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.HttpCache$selectResponseToUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpCache.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.HttpCache", f = "HttpCache.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {346, 349}, m = "selectResponseToUpdate", n = {"$this$selectResponseToUpdate", "response", ImagesContract.URL, "request", "varyKeys", "it", "$i$a$-let-HttpCache$selectResponseToUpdate$2", "$this$selectResponseToUpdate", "response", ImagesContract.URL, "request", "varyKeys", "requestHeaders"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class C13261 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C13261(Continuation<? super C13261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpCache.this.selectResponseToUpdate(null, null, null, null, this);
        }
    }

    public /* synthetic */ HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpCacheStorage, httpCacheStorage2, cacheStorage, cacheStorage2, z, z2);
    }

    private HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2, boolean z, boolean z2) {
        this.publicStorage = httpCacheStorage;
        this.privateStorage = httpCacheStorage2;
        this.publicStorageNew = cacheStorage;
        this.privateStorageNew = cacheStorage2;
        this.useOldStorage = z;
        this.isSharedClient = z2;
    }

    /* JADX INFO: renamed from: getPublicStorage$ktor_client_core, reason: from getter */
    public final HttpCacheStorage getPublicStorage() {
        return this.publicStorage;
    }

    /* JADX INFO: renamed from: getPrivateStorage$ktor_client_core, reason: from getter */
    public final HttpCacheStorage getPrivateStorage() {
        return this.privateStorage;
    }

    /* JADX INFO: renamed from: isSharedClient$ktor_client_core, reason: from getter */
    public final boolean getIsSharedClient() {
        return this.isSharedClient;
    }

    /* JADX INFO: compiled from: HttpCache.kt */
    @KtorDsl
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\"\u0010\n\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\bR\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R0\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R0\u0010\t\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\u001d\u0012\u0004\b%\u0010\u0003\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!¨\u0006&"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Config;", "", "<init>", "()V", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "storage", "", "publicStorage", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;)V", "privateStorage", "publicStorageNew", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "getPublicStorageNew$ktor_client_core", "()Lio/ktor/client/plugins/cache/storage/CacheStorage;", "setPublicStorageNew$ktor_client_core", "privateStorageNew", "getPrivateStorageNew$ktor_client_core", "setPrivateStorageNew$ktor_client_core", "", "useOldStorage", "Z", "getUseOldStorage$ktor_client_core", "()Z", "setUseOldStorage$ktor_client_core", "(Z)V", "isShared", "setShared", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "value", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "getPublicStorage", "()Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "setPublicStorage", "(Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;)V", "getPublicStorage$annotations", "getPrivateStorage", "setPrivateStorage", "getPrivateStorage$annotations", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Config {
        private boolean isShared;
        private boolean useOldStorage;
        private CacheStorage publicStorageNew = CacheStorage.INSTANCE.getUnlimited().invoke();
        private CacheStorage privateStorageNew = CacheStorage.INSTANCE.getUnlimited().invoke();
        private HttpCacheStorage publicStorage = HttpCacheStorage.INSTANCE.getUnlimited().invoke();
        private HttpCacheStorage privateStorage = HttpCacheStorage.INSTANCE.getUnlimited().invoke();

        @Deprecated(level = DeprecationLevel.ERROR, message = "This will become internal. Use setter method instead with new storage interface")
        public static /* synthetic */ void getPrivateStorage$annotations() {
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "This will become internal. Use setter method instead with new storage interface")
        public static /* synthetic */ void getPublicStorage$annotations() {
        }

        /* JADX INFO: renamed from: getPublicStorageNew$ktor_client_core, reason: from getter */
        public final CacheStorage getPublicStorageNew() {
            return this.publicStorageNew;
        }

        public final void setPublicStorageNew$ktor_client_core(CacheStorage cacheStorage) {
            Intrinsics.checkNotNullParameter(cacheStorage, "<set-?>");
            this.publicStorageNew = cacheStorage;
        }

        /* JADX INFO: renamed from: getPrivateStorageNew$ktor_client_core, reason: from getter */
        public final CacheStorage getPrivateStorageNew() {
            return this.privateStorageNew;
        }

        public final void setPrivateStorageNew$ktor_client_core(CacheStorage cacheStorage) {
            Intrinsics.checkNotNullParameter(cacheStorage, "<set-?>");
            this.privateStorageNew = cacheStorage;
        }

        /* JADX INFO: renamed from: getUseOldStorage$ktor_client_core, reason: from getter */
        public final boolean getUseOldStorage() {
            return this.useOldStorage;
        }

        public final void setUseOldStorage$ktor_client_core(boolean z) {
            this.useOldStorage = z;
        }

        /* JADX INFO: renamed from: isShared, reason: from getter */
        public final boolean getIsShared() {
            return this.isShared;
        }

        public final void setShared(boolean z) {
            this.isShared = z;
        }

        public final HttpCacheStorage getPublicStorage() {
            return this.publicStorage;
        }

        public final void setPublicStorage(HttpCacheStorage value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.useOldStorage = true;
            this.publicStorage = value;
        }

        public final HttpCacheStorage getPrivateStorage() {
            return this.privateStorage;
        }

        public final void setPrivateStorage(HttpCacheStorage value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.useOldStorage = true;
            this.privateStorage = value;
        }

        public final void publicStorage(CacheStorage storage) {
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.publicStorageNew = storage;
        }

        public final void privateStorage(CacheStorage storage) {
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.privateStorageNew = storage;
        }
    }

    /* JADX INFO: compiled from: HttpCache.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0018\u001a\u00020\u0007*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J8\u0010\u001d\u001a\u00020\u0007*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010!\u001a\u00020\u0007*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0080@¢\u0006\u0004\b\u001f\u0010 R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cache/HttpCache$Config;", "Lio/ktor/client/plugins/cache/HttpCache;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "prepare", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/cache/HttpCache;", "plugin", "Lio/ktor/client/HttpClient;", "scope", "install", "(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/client/call/HttpClientCall;", "cachedCall", "proceedWithCache$ktor_client_core", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/HttpClient;Lio/ktor/client/call/HttpClientCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "proceedWithCache", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "cachedResponse", "Lkotlin/coroutines/CoroutineContext;", "callContext", "proceedWithWarning", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lio/ktor/client/HttpClient;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "proceedWithMissingCache$ktor_client_core", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "proceedWithMissingCache", "Lio/ktor/util/AttributeKey;", "key", "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "Lio/ktor/events/EventDefinition;", "Lio/ktor/client/statement/HttpResponse;", "HttpResponseFromCache", "Lio/ktor/events/EventDefinition;", "getHttpResponseFromCache", "()Lio/ktor/events/EventDefinition;", "ktor-client-core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpCache> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey<HttpCache> getKey() {
            return HttpCache.key;
        }

        public final EventDefinition<HttpResponse> getHttpResponseFromCache() {
            return HttpCache.HttpResponseFromCache;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public HttpCache prepare(Function1<? super Config, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Config config = new Config();
            block.invoke(config);
            return new HttpCache(config.getPublicStorage(), config.getPrivateStorage(), config.getPublicStorageNew(), config.getPrivateStorageNew(), config.getUseOldStorage(), config.getIsShared(), null);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(HttpCache plugin, HttpClient scope) {
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            Intrinsics.checkNotNullParameter(scope, "scope");
            PipelinePhase pipelinePhase = new PipelinePhase("Cache");
            scope.getSendPipeline().insertPhaseAfter(HttpSendPipeline.INSTANCE.getState(), pipelinePhase);
            scope.getSendPipeline().intercept(pipelinePhase, new HttpCache$Companion$install$1(plugin, scope, null));
            PipelinePhase pipelinePhase2 = new PipelinePhase("Cache");
            scope.getReceivePipeline().insertPhaseAfter(HttpReceivePipeline.INSTANCE.getState(), pipelinePhase2);
            scope.getReceivePipeline().intercept(pipelinePhase2, new HttpCache$Companion$install$2(plugin, scope, null));
        }

        public final Object proceedWithCache$ktor_client_core(PipelineContext<Object, HttpRequestBuilder> pipelineContext, HttpClient httpClient, HttpClientCall httpClientCall, Continuation<? super Unit> continuation) {
            pipelineContext.finish();
            httpClient.getMonitor().raise(getHttpResponseFromCache(), httpClientCall.getResponse());
            Object objProceedWith = pipelineContext.proceedWith(httpClientCall, continuation);
            return objProceedWith == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object proceedWithWarning(PipelineContext<Object, HttpRequestBuilder> pipelineContext, CachedResponseData cachedResponseData, HttpClient httpClient, CoroutineContext coroutineContext, Continuation<? super Unit> continuation) {
            HttpRequestData httpRequestDataBuild = pipelineContext.getContext().build();
            HttpStatusCode statusCode = cachedResponseData.getStatusCode();
            GMTDate requestTime = cachedResponseData.getRequestTime();
            Headers.Companion companion = Headers.INSTANCE;
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            headersBuilder.appendAll(cachedResponseData.getHeaders());
            headersBuilder.append("Warning", "110");
            Unit unit = Unit.INSTANCE;
            HttpClientCall httpClientCall = new HttpClientCall(httpClient, httpRequestDataBuild, new HttpResponseData(statusCode, requestTime, headersBuilder.build(), cachedResponseData.getVersion(), ByteChannelCtorKt.ByteReadChannel$default(cachedResponseData.getBody(), 0, 0, 6, null), coroutineContext));
            pipelineContext.finish();
            httpClient.getMonitor().raise(getHttpResponseFromCache(), httpClientCall.getResponse());
            Object objProceedWith = pipelineContext.proceedWith(httpClientCall, continuation);
            return objProceedWith == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
        }

        public final Object proceedWithMissingCache$ktor_client_core(PipelineContext<Object, HttpRequestBuilder> pipelineContext, HttpClient httpClient, Continuation<? super Unit> continuation) {
            pipelineContext.finish();
            HttpRequestData httpRequestDataBuild = pipelineContext.getContext().build();
            Object objProceedWith = pipelineContext.proceedWith(new HttpClientCall(httpClient, httpRequestDataBuild, new HttpResponseData(HttpStatusCode.INSTANCE.getGatewayTimeout(), DateJvmKt.GMTDate$default(null, 1, null), Headers.INSTANCE.getEmpty(), HttpProtocolVersion.INSTANCE.getHTTP_1_1(), ByteChannelCtorKt.ByteReadChannel$default(new byte[0], 0, 0, 6, null), httpRequestDataBuild.getExecutionContext())), continuation);
            return objProceedWith == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProceedWith : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cacheResponse(HttpResponse httpResponse, Continuation<? super CachedResponseData> continuation) {
        CacheStorage cacheStorage;
        HttpRequest request = httpResponse.getCall().getRequest();
        List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
        List<HeaderValue> listCacheControl2 = HttpMessagePropertiesKt.cacheControl(request);
        boolean zContains = listCacheControl.contains(CacheControl.INSTANCE.getPRIVATE$ktor_client_core());
        if (zContains && this.isSharedClient) {
            return null;
        }
        if (zContains) {
            cacheStorage = this.privateStorageNew;
        } else {
            cacheStorage = this.publicStorageNew;
        }
        if (listCacheControl.contains(CacheControl.INSTANCE.getNO_STORE$ktor_client_core()) || listCacheControl2.contains(CacheControl.INSTANCE.getNO_STORE$ktor_client_core())) {
            return null;
        }
        return HttpCacheStorageKt.store(cacheStorage, httpResponse, HttpCacheEntryKt.varyKeys(httpResponse), this.isSharedClient, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object findAndRefresh(HttpRequest httpRequest, HttpResponse httpResponse, Continuation<? super HttpResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        Url url;
        CacheStorage cacheStorage;
        List<HeaderValue> list;
        boolean z;
        HttpResponse httpResponse2;
        CacheStorage cacheStorage2;
        HttpRequest httpRequest2;
        CachedResponseData cachedResponseData;
        Map<String, String> mapVaryKeys;
        Headers headersMerge;
        boolean z2;
        HttpResponse httpResponse3;
        List<HeaderValue> list2;
        Url url2;
        GMTDate gMTDate;
        CachedResponseData cachedResponseData2;
        Map<String, String> map;
        HttpResponse httpResponse4;
        Headers headers;
        HttpRequest httpRequest3;
        Url url3;
        boolean z3;
        CachedResponseData cachedResponseData3;
        CachedResponseData cachedResponseData4;
        Url url4;
        HttpRequest httpRequest4;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            url = httpResponse.getCall().getRequest().getUrl();
            List<HeaderValue> listCacheControl = HttpMessagePropertiesKt.cacheControl(httpResponse);
            boolean zContains = listCacheControl.contains(CacheControl.INSTANCE.getPRIVATE$ktor_client_core());
            if (zContains && this.isSharedClient) {
                return null;
            }
            if (zContains) {
                cacheStorage = this.privateStorageNew;
            } else {
                cacheStorage = this.publicStorageNew;
            }
            anonymousClass2.L$0 = httpRequest;
            anonymousClass2.L$1 = httpResponse;
            anonymousClass2.L$2 = url;
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(listCacheControl);
            anonymousClass2.L$4 = cacheStorage;
            anonymousClass2.Z$0 = zContains;
            anonymousClass2.label = 1;
            Object objSelectResponseToUpdate = selectResponseToUpdate(cacheStorage, httpResponse, url, httpRequest, anonymousClass2);
            if (objSelectResponseToUpdate != coroutine_suspended) {
                list = listCacheControl;
                z = zContains;
                httpResponse2 = httpResponse;
                cacheStorage2 = cacheStorage;
                obj = objSelectResponseToUpdate;
                httpRequest2 = httpRequest;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            z = anonymousClass2.Z$0;
            CacheStorage cacheStorage3 = (CacheStorage) anonymousClass2.L$4;
            list = (List) anonymousClass2.L$3;
            Url url5 = (Url) anonymousClass2.L$2;
            httpResponse2 = (HttpResponse) anonymousClass2.L$1;
            httpRequest2 = (HttpRequest) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
            cacheStorage2 = cacheStorage3;
            url = url5;
        } else {
            if (i == 2) {
                z3 = anonymousClass2.Z$0;
                cachedResponseData3 = (CachedResponseData) anonymousClass2.L$9;
                gMTDate = (GMTDate) anonymousClass2.L$8;
                headers = (Headers) anonymousClass2.L$7;
                map = (Map) anonymousClass2.L$6;
                cachedResponseData4 = (CachedResponseData) anonymousClass2.L$5;
                cacheStorage2 = (CacheStorage) anonymousClass2.L$4;
                list2 = (List) anonymousClass2.L$3;
                url3 = (Url) anonymousClass2.L$2;
                httpResponse4 = (HttpResponse) anonymousClass2.L$1;
                httpRequest3 = (HttpRequest) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                cachedResponseData = cachedResponseData4;
                url2 = url3;
                httpRequest2 = httpRequest3;
                headersMerge = headers;
                z2 = z3;
                cachedResponseData2 = cachedResponseData3;
                httpResponse3 = httpResponse4;
                mapVaryKeys = map;
                url4 = httpRequest2.getUrl();
                anonymousClass2.L$0 = httpRequest2;
                anonymousClass2.L$1 = httpResponse3;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(url2);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(cacheStorage2);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(cachedResponseData);
                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(headersMerge);
                anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(gMTDate);
                anonymousClass2.L$9 = cachedResponseData2;
                anonymousClass2.Z$0 = z2;
                anonymousClass2.label = 3;
                if (cacheStorage2.store(url4, cachedResponseData2, anonymousClass2) != coroutine_suspended) {
                    httpRequest4 = httpRequest2;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z4 = anonymousClass2.Z$0;
            cachedResponseData2 = (CachedResponseData) anonymousClass2.L$9;
            httpResponse3 = (HttpResponse) anonymousClass2.L$1;
            httpRequest4 = (HttpRequest) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return HttpCacheStorageKt.createResponse(cachedResponseData2, httpRequest4.getCall().getClient(), httpRequest4, httpResponse3.getCoroutineContext());
        cachedResponseData = (CachedResponseData) obj;
        if (cachedResponseData == null) {
            return null;
        }
        mapVaryKeys = HttpCacheEntryKt.varyKeys(httpResponse2);
        if (mapVaryKeys.isEmpty()) {
            mapVaryKeys = cachedResponseData.getVaryKeys();
        }
        headersMerge = HttpCacheStorageKt.merge(cachedResponseData.getHeaders(), httpResponse2.getHeaders());
        GMTDate gMTDateCacheExpires$default = HttpCacheEntryKt.cacheExpires$default(httpResponse2, this.isSharedClient, null, 2, null);
        CachedResponseData cachedResponseDataCopy$ktor_client_core = cachedResponseData.copy$ktor_client_core(mapVaryKeys, gMTDateCacheExpires$default, headersMerge);
        if (!Intrinsics.areEqual(cachedResponseData.getVaryKeys(), mapVaryKeys)) {
            Map<String, String> varyKeys = cachedResponseData.getVaryKeys();
            anonymousClass2.L$0 = httpRequest2;
            anonymousClass2.L$1 = httpResponse2;
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(url);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(list);
            anonymousClass2.L$4 = cacheStorage2;
            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(cachedResponseData);
            anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
            anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(headersMerge);
            anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(gMTDateCacheExpires$default);
            anonymousClass2.L$9 = cachedResponseDataCopy$ktor_client_core;
            anonymousClass2.Z$0 = z;
            anonymousClass2.label = 2;
            if (cacheStorage2.remove(url, varyKeys, anonymousClass2) != coroutine_suspended) {
                map = mapVaryKeys;
                httpResponse4 = httpResponse2;
                list2 = list;
                headers = headersMerge;
                httpRequest3 = httpRequest2;
                url3 = url;
                gMTDate = gMTDateCacheExpires$default;
                z3 = z;
                cachedResponseData3 = cachedResponseDataCopy$ktor_client_core;
                cachedResponseData4 = cachedResponseData;
                cachedResponseData = cachedResponseData4;
                url2 = url3;
                httpRequest2 = httpRequest3;
                headersMerge = headers;
                z2 = z3;
                cachedResponseData2 = cachedResponseData3;
                httpResponse3 = httpResponse4;
                mapVaryKeys = map;
                url4 = httpRequest2.getUrl();
                anonymousClass2.L$0 = httpRequest2;
                anonymousClass2.L$1 = httpResponse3;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(url2);
                anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(cacheStorage2);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(cachedResponseData);
                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
                anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(headersMerge);
                anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(gMTDate);
                anonymousClass2.L$9 = cachedResponseData2;
                anonymousClass2.Z$0 = z2;
                anonymousClass2.label = 3;
                if (cacheStorage2.store(url4, cachedResponseData2, anonymousClass2) != coroutine_suspended) {
                    httpRequest4 = httpRequest2;
                    return HttpCacheStorageKt.createResponse(cachedResponseData2, httpRequest4.getCall().getClient(), httpRequest4, httpResponse3.getCoroutineContext());
                }
            }
        } else {
            List<HeaderValue> list3 = list;
            z2 = z;
            httpResponse3 = httpResponse2;
            list2 = list3;
            url2 = url;
            gMTDate = gMTDateCacheExpires$default;
            cachedResponseData2 = cachedResponseDataCopy$ktor_client_core;
            url4 = httpRequest2.getUrl();
            anonymousClass2.L$0 = httpRequest2;
            anonymousClass2.L$1 = httpResponse3;
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(url2);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(list2);
            anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(cacheStorage2);
            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(cachedResponseData);
            anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
            anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(headersMerge);
            anonymousClass2.L$8 = SpillingKt.nullOutSpilledVariable(gMTDate);
            anonymousClass2.L$9 = cachedResponseData2;
            anonymousClass2.Z$0 = z2;
            anonymousClass2.label = 3;
            if (cacheStorage2.store(url4, cachedResponseData2, anonymousClass2) != coroutine_suspended) {
                httpRequest4 = httpRequest2;
                return HttpCacheStorageKt.createResponse(cachedResponseData2, httpRequest4.getCall().getClient(), httpRequest4, httpResponse3.getCoroutineContext());
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x010d  */
    /* JADX WARN: Code duplicated, block: B:39:0x011f  */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:48:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0150  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:34:0x0107->B:54:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:1: B:40:0x0127->B:55:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object selectResponseToUpdate(CacheStorage cacheStorage, HttpResponse httpResponse, Url url, HttpRequest httpRequest, Continuation<? super CachedResponseData> continuation) {
        C13261 c13261;
        Map<String, String> mapVaryKeys;
        Map<String, String> map;
        HttpRequest httpRequest2;
        HttpResponse httpResponse2;
        Function1<String, String> function1MergedHeadersLookup;
        Function1<String, String> function1;
        List listSortedWith;
        CachedResponseData cachedResponseData;
        Map<String, String> varyKeys;
        Iterator<Map.Entry<String, String>> it;
        Map.Entry<String, String> next;
        if (continuation instanceof C13261) {
            c13261 = (C13261) continuation;
            if ((c13261.label & Integer.MIN_VALUE) != 0) {
                c13261.label -= Integer.MIN_VALUE;
            } else {
                c13261 = new C13261(continuation);
            }
        } else {
            c13261 = new C13261(continuation);
        }
        Object objFindAll = c13261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13261.label;
        Object obj = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objFindAll);
            mapVaryKeys = HttpCacheEntryKt.varyKeys(httpResponse);
            if (mapVaryKeys.isEmpty()) {
                mapVaryKeys = null;
            }
            if (mapVaryKeys != null) {
                c13261.L$0 = cacheStorage;
                c13261.L$1 = httpResponse;
                c13261.L$2 = url;
                c13261.L$3 = httpRequest;
                c13261.L$4 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
                c13261.L$5 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
                c13261.I$0 = 0;
                c13261.label = 1;
                Object objFind = cacheStorage.find(url, mapVaryKeys, c13261);
                if (objFind != coroutine_suspended) {
                    map = mapVaryKeys;
                    objFindAll = objFind;
                    httpRequest2 = httpRequest;
                    httpResponse2 = httpResponse;
                }
            } else {
                function1MergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(httpRequest.getContent(), new HttpCache$selectResponseToUpdate$requestHeaders$1(httpRequest.getHeaders()), new HttpCache$selectResponseToUpdate$requestHeaders$2(httpRequest.getHeaders()));
                c13261.L$0 = SpillingKt.nullOutSpilledVariable(cacheStorage);
                c13261.L$1 = httpResponse;
                c13261.L$2 = SpillingKt.nullOutSpilledVariable(url);
                c13261.L$3 = SpillingKt.nullOutSpilledVariable(httpRequest);
                c13261.L$4 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
                c13261.L$5 = function1MergedHeadersLookup;
                c13261.label = 2;
                objFindAll = cacheStorage.findAll(url, c13261);
                if (objFindAll != coroutine_suspended) {
                    function1 = function1MergedHeadersLookup;
                    listSortedWith = CollectionsKt.sortedWith((Iterable) objFindAll, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$selectResponseToUpdate$$inlined$sortedByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((CachedResponseData) t2).getResponseTime(), ((CachedResponseData) t).getResponseTime());
                        }
                    });
                    loop0: for (Object obj2 : listSortedWith) {
                        varyKeys = ((CachedResponseData) obj2).getVaryKeys();
                        if (!varyKeys.isEmpty()) {
                            it = varyKeys.entrySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (!Intrinsics.areEqual(function1.invoke(next.getKey()), next.getValue())) {
                                    }
                                }
                            }
                        }
                        obj = obj2;
                    }
                    cachedResponseData = (CachedResponseData) obj;
                    if (cachedResponseData != null) {
                        return cachedResponseData;
                    }
                    return HttpCacheValidationKt.selectResponseToFreshen(listSortedWith, httpResponse, new Function1() { // from class: io.ktor.client.plugins.cache.HttpCache$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return HttpCache.selectResponseToUpdate$lambda$6((CachedResponseData) obj3);
                        }
                    });
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            int i2 = c13261.I$0;
            Map<String, String> map2 = (Map) c13261.L$4;
            HttpRequest httpRequest3 = (HttpRequest) c13261.L$3;
            url = (Url) c13261.L$2;
            httpResponse2 = (HttpResponse) c13261.L$1;
            CacheStorage cacheStorage2 = (CacheStorage) c13261.L$0;
            ResultKt.throwOnFailure(objFindAll);
            map = map2;
            cacheStorage = cacheStorage2;
            httpRequest2 = httpRequest3;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) c13261.L$5;
            httpResponse = (HttpResponse) c13261.L$1;
            ResultKt.throwOnFailure(objFindAll);
        }
        listSortedWith = CollectionsKt.sortedWith((Iterable) objFindAll, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$selectResponseToUpdate$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((CachedResponseData) t2).getResponseTime(), ((CachedResponseData) t).getResponseTime());
            }
        });
        loop0: while (r11.hasNext()) {
            varyKeys = ((CachedResponseData) obj2).getVaryKeys();
            if (!varyKeys.isEmpty()) {
                it = varyKeys.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (!Intrinsics.areEqual(function1.invoke(next.getKey()), next.getValue())) {
                        }
                    }
                }
            }
            obj = obj2;
        }
        cachedResponseData = (CachedResponseData) obj;
        if (cachedResponseData != null) {
            return cachedResponseData;
        }
        return HttpCacheValidationKt.selectResponseToFreshen(listSortedWith, httpResponse, new Function1() { // from class: io.ktor.client.plugins.cache.HttpCache$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return HttpCache.selectResponseToUpdate$lambda$6((CachedResponseData) obj3);
            }
        });
        CachedResponseData cachedResponseData2 = (CachedResponseData) objFindAll;
        if (cachedResponseData2 != null) {
            return cachedResponseData2;
        }
        mapVaryKeys = map;
        httpResponse = httpResponse2;
        httpRequest = httpRequest2;
        function1MergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(httpRequest.getContent(), new HttpCache$selectResponseToUpdate$requestHeaders$1(httpRequest.getHeaders()), new HttpCache$selectResponseToUpdate$requestHeaders$2(httpRequest.getHeaders()));
        c13261.L$0 = SpillingKt.nullOutSpilledVariable(cacheStorage);
        c13261.L$1 = httpResponse;
        c13261.L$2 = SpillingKt.nullOutSpilledVariable(url);
        c13261.L$3 = SpillingKt.nullOutSpilledVariable(httpRequest);
        c13261.L$4 = SpillingKt.nullOutSpilledVariable(mapVaryKeys);
        c13261.L$5 = function1MergedHeadersLookup;
        c13261.label = 2;
        objFindAll = cacheStorage.findAll(url, c13261);
        if (objFindAll != coroutine_suspended) {
            function1 = function1MergedHeadersLookup;
            listSortedWith = CollectionsKt.sortedWith((Iterable) objFindAll, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$selectResponseToUpdate$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((CachedResponseData) t2).getResponseTime(), ((CachedResponseData) t).getResponseTime());
                }
            });
            loop0: while (r11.hasNext()) {
                varyKeys = ((CachedResponseData) obj2).getVaryKeys();
                if (!varyKeys.isEmpty()) {
                    it = varyKeys.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (!Intrinsics.areEqual(function1.invoke(next.getKey()), next.getValue())) {
                            }
                        }
                    }
                }
                obj = obj2;
            }
            cachedResponseData = (CachedResponseData) obj;
            if (cachedResponseData != null) {
                return cachedResponseData;
            }
            return HttpCacheValidationKt.selectResponseToFreshen(listSortedWith, httpResponse, new Function1() { // from class: io.ktor.client.plugins.cache.HttpCache$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return HttpCache.selectResponseToUpdate$lambda$6((CachedResponseData) obj3);
                }
            });
        }
        return coroutine_suspended;
    }

    static final Headers selectResponseToUpdate$lambda$6(CachedResponseData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHeaders();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object findResponse(HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, Continuation<? super CachedResponseData> continuation) {
        C13251 c13251;
        Function1<String, String> function1MergedHeadersLookup;
        Object objFindAll;
        OutgoingContent outgoingContent2;
        Url url;
        Function1<String, String> function1;
        Set set;
        Map<String, String> varyKeys;
        if (continuation instanceof C13251) {
            c13251 = (C13251) continuation;
            if ((c13251.label & Integer.MIN_VALUE) != 0) {
                c13251.label -= Integer.MIN_VALUE;
            } else {
                c13251 = new C13251(continuation);
            }
        } else {
            c13251 = new C13251(continuation);
        }
        Object objFindAll2 = c13251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13251.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFindAll2);
            Url Url = URLUtilsKt.Url(httpRequestBuilder.getUrl());
            function1MergedHeadersLookup = HttpCacheKt.mergedHeadersLookup(outgoingContent, new HttpCache$findResponse$lookup$1(httpRequestBuilder.getHeaders()), new HttpCache$findResponse$lookup$2(httpRequestBuilder.getHeaders()));
            CacheStorage cacheStorage = this.privateStorageNew;
            c13251.L$0 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            c13251.L$1 = SpillingKt.nullOutSpilledVariable(outgoingContent);
            c13251.L$2 = Url;
            c13251.L$3 = function1MergedHeadersLookup;
            c13251.label = 1;
            objFindAll = cacheStorage.findAll(Url, c13251);
            if (objFindAll != coroutine_suspended) {
                outgoingContent2 = outgoingContent;
                url = Url;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            Function1<String, String> function2 = (Function1) c13251.L$3;
            url = (Url) c13251.L$2;
            OutgoingContent outgoingContent3 = (OutgoingContent) c13251.L$1;
            HttpRequestBuilder httpRequestBuilder2 = (HttpRequestBuilder) c13251.L$0;
            ResultKt.throwOnFailure(objFindAll2);
            function1MergedHeadersLookup = function2;
            httpRequestBuilder = httpRequestBuilder2;
            objFindAll = objFindAll2;
            outgoingContent2 = outgoingContent3;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            set = (Set) c13251.L$4;
            function1 = (Function1) c13251.L$3;
            ResultKt.throwOnFailure(objFindAll2);
        }
        for (CachedResponseData cachedResponseData : SetsKt.plus(set, (Iterable) objFindAll2)) {
            varyKeys = cachedResponseData.getVaryKeys();
            if (!varyKeys.isEmpty() || varyKeys.isEmpty()) {
                return cachedResponseData;
            }
            for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                if (!Intrinsics.areEqual(function1.invoke(entry.getKey()), entry.getValue())) {
                }
            }
            return cachedResponseData;
        }
        return null;
        Set set2 = (Set) objFindAll;
        CacheStorage cacheStorage2 = this.publicStorageNew;
        c13251.L$0 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
        c13251.L$1 = SpillingKt.nullOutSpilledVariable(outgoingContent2);
        c13251.L$2 = SpillingKt.nullOutSpilledVariable(url);
        c13251.L$3 = function1MergedHeadersLookup;
        c13251.L$4 = set2;
        c13251.label = 2;
        objFindAll2 = cacheStorage2.findAll(url, c13251);
        if (objFindAll2 != coroutine_suspended) {
            function1 = function1MergedHeadersLookup;
            set = set2;
            while (r8.hasNext()) {
                varyKeys = cachedResponseData.getVaryKeys();
                if (varyKeys.isEmpty()) {
                    return cachedResponseData;
                }
                return cachedResponseData;
            }
            return null;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpCache.class);
        try {
            kTypeTypeOf = Reflection.typeOf(HttpCache.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("HttpCache", new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
        HttpResponseFromCache = new EventDefinition<>();
    }
}
