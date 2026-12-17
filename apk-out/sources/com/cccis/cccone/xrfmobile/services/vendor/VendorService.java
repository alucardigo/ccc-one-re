package com.cccis.cccone.xrfmobile.services.vendor;

import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.util.reflect.TypeInfo;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: VendorService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/vendor/VendorService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "Lcom/cccis/cccone/xrfmobile/services/vendor/IVendorService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "oneCoreBaseUrl", "", "getVendorsByRepairOrder", "", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "repairOrderId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VendorService extends DataServiceBase implements IVendorService {
    private final String oneCoreBaseUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VendorService(IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.oneCoreBaseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.vendor.VendorService$getVendorsByRepairOrder$2, reason: invalid class name */
    /* JADX INFO: compiled from: VendorService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.vendor.VendorService$getVendorsByRepairOrder$2", f = "VendorService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {65, 66}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-VendorService$getVendorsByRepairOrder$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "$this$use$iv", "httpClient", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-VendorService$getVendorsByRepairOrder$2$response$1", "$i$f$body"}, nl = {64, 39}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Vendor>>, Object> {
        final /* synthetic */ long $repairOrderId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repairOrderId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendorService.this.new AnonymousClass2(this.$repairOrderId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Vendor>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Vendor>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Vendor>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x01a9 A[Catch: all -> 0x002d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x002d, blocks: (B:7:0x0028, B:38:0x01a9, B:45:0x01dc, B:46:0x01e3), top: B:65:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x01cb A[Catch: Exception -> 0x01ec, LOOP:0: B:40:0x01c5->B:42:0x01cb, LOOP_END, TryCatch #1 {Exception -> 0x01ec, blocks: (B:39:0x01ab, B:40:0x01c5, B:42:0x01cb, B:43:0x01d9, B:51:0x01e8, B:52:0x01eb, B:19:0x007c, B:21:0x008c, B:22:0x0094, B:24:0x00ac, B:23:0x009d, B:49:0x01e6), top: B:58:0x007c, inners: #4 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x01dc A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #5 {all -> 0x002d, blocks: (B:7:0x0028, B:38:0x01a9, B:45:0x01dc, B:46:0x01e3), top: B:65:0x0028 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VendorsServiceError {
            Scope rootScope;
            Class<HttpClient> cls;
            HttpClient httpClient;
            HttpClient httpClient2;
            HttpClient httpClient3;
            HttpClient httpClient4;
            int i;
            int i2;
            AutoCloseable autoCloseable;
            KType kTypeTypeOf;
            ArrayList arrayList;
            Iterator<T> it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        KoinComponent koinComponent = VendorService.this;
                        StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                        if (koinComponent instanceof KoinScopeComponent) {
                            rootScope = ((KoinScopeComponent) koinComponent).getScope();
                            cls = HttpClient.class;
                        } else {
                            rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                            cls = HttpClient.class;
                        }
                        httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), stringQualifierQualifier, null);
                        httpClient2 = httpClient;
                        VendorService vendorService = VendorService.this;
                        final long j = this.$repairOrderId;
                        httpClient3 = httpClient2;
                        try {
                            httpClient4 = httpClient3;
                            String str = vendorService.oneCoreBaseUrl + "/api/vendors/v1";
                            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                            HttpRequestKt.url(httpRequestBuilder, str);
                            httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.xrfmobile.services.vendor.VendorService$getVendorsByRepairOrder$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return VendorService.AnonymousClass2.invokeSuspend$lambda$0$0$0(j, (URLBuilder) obj2, (URLBuilder) obj3);
                                }
                            });
                            HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                            httpRequestBuilder.setMethod(HttpMethod.Get);
                            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$2 = httpClient3;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient4);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient4);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient4);
                            this.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                            this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient4);
                            this.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.I$4 = 0;
                            this.I$5 = 0;
                            this.label = 1;
                            obj = httpStatement.execute(this);
                            if (obj != coroutine_suspended) {
                                i = 0;
                                i2 = 0;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            th = th;
                            autoCloseable = httpClient3;
                        }
                    } catch (Exception e) {
                        throw new VendorsServiceError("Failed to get vendors for repair order " + this.$repairOrderId, e);
                    }
                } else {
                    if (i3 == 1) {
                        int i4 = this.I$1;
                        int i5 = this.I$0;
                        HttpClient httpClient5 = (HttpClient) this.L$3;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                        httpClient2 = (Closeable) this.L$1;
                        httpClient = (HttpClient) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            httpClient4 = httpClient5;
                            i2 = i5;
                            i = i4;
                            httpClient3 = autoCloseable2;
                        } catch (Throwable th2) {
                            th = th2;
                            autoCloseable = autoCloseable2;
                        }
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        autoCloseable = (AutoCloseable) this.L$2;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                                GetVendorsByRepairOrderResponse getVendorsByRepairOrderResponse = (GetVendorsByRepairOrderResponse) obj;
                                AutoCloseableKt.closeFinally(autoCloseable, null);
                                List<VendorSearchResult> vendors = getVendorsByRepairOrderResponse.getVendors();
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(vendors, 10));
                                it = vendors.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(VendorSearchResultKt.toVendor((VendorSearchResult) it.next()));
                                }
                                return arrayList;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.xrfmobile.services.vendor.GetVendorsByRepairOrderResponse");
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        AutoCloseableKt.closeFinally(autoCloseable, th);
                        throw th4;
                    }
                }
                kTypeTypeOf = Reflection.typeOf(GetVendorsByRepairOrderResponse.class);
            } catch (Throwable unused) {
                kTypeTypeOf = null;
            }
            HttpResponse httpResponse = (HttpResponse) obj;
            HttpClientCall call = httpResponse.getCall();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GetVendorsByRepairOrderResponse.class);
            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
            this.L$2 = httpClient3;
            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
            this.L$5 = SpillingKt.nullOutSpilledVariable(this);
            this.L$6 = null;
            this.L$7 = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.L$11 = null;
            this.I$0 = i2;
            this.I$1 = i;
            this.I$2 = 0;
            this.label = 2;
            obj = call.bodyNullable(typeInfo, this);
            if (obj != coroutine_suspended) {
                autoCloseable = httpClient3;
                if (obj != null) {
                    GetVendorsByRepairOrderResponse getVendorsByRepairOrderResponse2 = (GetVendorsByRepairOrderResponse) obj;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    List<VendorSearchResult> vendors2 = getVendorsByRepairOrderResponse2.getVendors();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(vendors2, 10));
                    it = vendors2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(VendorSearchResultKt.toVendor((VendorSearchResult) it.next()));
                    }
                    return arrayList;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.xrfmobile.services.vendor.GetVendorsByRepairOrderResponse");
            }
            return coroutine_suspended;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(long j, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"ro", String.valueOf(j)}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.vendor.IVendorService
    public Object getVendorsByRepairOrder(long j, Continuation<? super List<Vendor>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(j, null), continuation);
    }
}
