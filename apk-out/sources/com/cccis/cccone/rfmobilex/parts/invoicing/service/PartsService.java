package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceErrorAnalyticsEvent;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceScanHeaderResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanRequest;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.GetInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanChangeResultCode;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadAsyncResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadRequest;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.UpsertInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResponse;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.exceptions.Exception_ExtKt;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.io.FileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.util.Exception_AnalyticsKt;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import external.sdk.pendo.io.mozilla.javascript.Token;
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
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import java.io.Closeable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.time.Clock;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.io.ByteStringsKt;
import kotlinx.io.CoreKt;
import kotlinx.io.Source;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;
import kotlinx.io.files.PathsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PartsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0096@¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020%2\u0006\u0010)\u001a\u00020*H\u0096@¢\u0006\u0002\u0010+JL\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001d2\b\u0010/\u001a\u0004\u0018\u00010\u001d2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001012\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u000101H\u0096@¢\u0006\u0002\u00103J\u001c\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020701H\u0096@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u0002052\u0006\u0010!\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010:\u001a\u0002052\u0006\u0010;\u001a\u00020<H\u0096@¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020*H\u0082@¢\u0006\u0002\u0010?J!\u0010@\u001a\u0002052\u0006\u0010A\u001a\u00020B2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0002\u0010CR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartsService;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "pendoService", "Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;)V", "baseUrl", "", "oneCoreBaseUrl", "uploadInvoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadAsyncResponse;", "request", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequest;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoices", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse;", "invoiceId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse;", "invoiceExtractId", "updateInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finalizeInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "saveAsDraft", "", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchPartInfo", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResponse;", "invoiceID", "repairOrderId", "ocrData", "", "barcodeData", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmParts", "", "invoicePartItems", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "archiveInvoiceScan", "recordInvoiceScan", "record", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeProcessingList", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logErrorEvent", "event", "Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceErrorAnalyticsEvent;", "(Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceErrorAnalyticsEvent;Ljava/lang/Long;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PartsService extends DataServiceBase implements IPartsService {
    private final IAnalyticsService analyticsService;
    private final String baseUrl;
    private final ISecureFileSystemCache fileSystemCache;
    private final String oneCoreBaseUrl;
    private final IPendoService pendoService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$recordInvoiceScan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService", f = "PartsService.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {439, 454}, m = "recordInvoiceScan$suspendImpl", n = {"$this", "record", "appViewModel", "$this", "record", "appViewModel", "ex"}, nl = {446, 459}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C08921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C08921(Continuation<? super C08921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartsService.recordInvoiceScan$suspendImpl(PartsService.this, null, this);
        }
    }

    public Object archiveInvoiceScan(long j, Continuation<? super Unit> continuation) {
        return archiveInvoiceScan$suspendImpl(this, j, continuation);
    }

    public Object confirmParts(List<WorkfileInvoiceItem> list, Continuation<? super Unit> continuation) {
        return confirmParts$suspendImpl(this, list, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object finalizeInvoiceScan(InvoiceScan invoiceScan, boolean z, Continuation<? super FinalizeInvoiceScanResponse> continuation) {
        return finalizeInvoiceScan$suspendImpl(this, invoiceScan, z, continuation);
    }

    public Object getInvoice(long j, Continuation<? super GetInvoiceResponse> continuation) {
        return getInvoice$suspendImpl(this, j, continuation);
    }

    public Object getInvoiceScan(long j, Continuation<? super GetInvoiceScanResponse> continuation) {
        return getInvoiceScan$suspendImpl(this, j, continuation);
    }

    public Object getInvoices(int i, Continuation<? super GetInvoiceScanHeaderResponse> continuation) {
        return getInvoices$suspendImpl(this, i, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object recordInvoiceScan(InvoiceScanUploadRecord invoiceScanUploadRecord, Continuation<? super Unit> continuation) {
        return recordInvoiceScan$suspendImpl(this, invoiceScanUploadRecord, continuation);
    }

    public Object searchPartInfo(Long l, Long l2, Long l3, List<String> list, List<String> list2, Continuation<? super InvoicePartScanSearchResponse> continuation) {
        return searchPartInfo$suspendImpl(this, l, l2, l3, list, list2, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object updateInvoiceScan(InvoiceScan invoiceScan, Continuation<? super UpsertInvoiceScanResponse> continuation) {
        return updateInvoiceScan$suspendImpl(this, invoiceScan, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object uploadInvoice(InvoiceUploadRequest invoiceUploadRequest, Continuation<? super InvoiceUploadAsyncResponse> continuation) {
        return uploadInvoice$suspendImpl(this, invoiceUploadRequest, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartsService(IEnvironmentSettingsService environmentSettingsService, IAnalyticsService analyticsService, ISecureFileSystemCache fileSystemCache, IPendoService pendoService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        this.analyticsService = analyticsService;
        this.fileSystemCache = fileSystemCache;
        this.pendoService = pendoService;
        this.baseUrl = environmentSettingsService.getSelectedEnvironment().getPartsServiceConfig().getBaseUrl();
        this.oneCoreBaseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$1", f = "PartsService.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, nl = {83}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = PartsService.this.removeProcessingList(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Cached processing list was removed from system", null, 2, null);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Failed to load InvoiceScan processingList", e);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$uploadInvoice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadAsyncResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$uploadInvoice$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2}, l = {551, 132, 143}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$uploadInvoice$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "response", "ex"}, nl = {550, 552, -1}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$0"}, v = 2)
    static final class C08962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InvoiceUploadAsyncResponse>, Object> {
        final /* synthetic */ InvoiceUploadRequest $request;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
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
        C08962(InvoiceUploadRequest invoiceUploadRequest, Continuation<? super C08962> continuation) {
            super(2, continuation);
            this.$request = invoiceUploadRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08962(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InvoiceUploadAsyncResponse> continuation) {
            return ((C08962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0276 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x0277 A[Catch: Exception -> 0x029b, TryCatch #3 {Exception -> 0x029b, blocks: (B:11:0x0035, B:52:0x0257, B:55:0x0277, B:56:0x0287, B:47:0x0216, B:49:0x0225, B:57:0x0288, B:58:0x0291, B:63:0x0297, B:64:0x029a, B:20:0x007b, B:22:0x008b, B:23:0x0093, B:25:0x00ab, B:24:0x009c, B:61:0x0295), top: B:77:0x000e, inners: #4 }] */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x02dc, code lost:
        
            if (r0 == r2) goto L68;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 738
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.C08962.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static /* synthetic */ Object uploadInvoice$suspendImpl(PartsService partsService, InvoiceUploadRequest invoiceUploadRequest, Continuation<? super InvoiceUploadAsyncResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08962(invoiceUploadRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$getInvoices$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$getInvoices$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {516, 517, 170}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$getInvoices$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$getInvoices$2$response$1", "$i$f$body", "ex"}, nl = {515, Token.WITHEXPR, -1}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class C08912 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetInvoiceScanHeaderResponse>, Object> {
        final /* synthetic */ int $repairFacilityId;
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
        C08912(int i, Continuation<? super C08912> continuation) {
            super(2, continuation);
            this.$repairFacilityId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08912(this.$repairFacilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetInvoiceScanHeaderResponse> continuation) {
            return ((C08912) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x01c0 A[Catch: all -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0048, blocks: (B:11:0x0041, B:40:0x01c0, B:43:0x01c6, B:44:0x01cd), top: B:55:0x0041 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x01c6 A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #0 {all -> 0x0048, blocks: (B:11:0x0041, B:40:0x01c0, B:43:0x01c6, B:44:0x01cd), top: B:55:0x0041 }] */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0215, code lost:
        
            if (r0 == r2) goto L52;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 539
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.C08912.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoice-scan", "rf", String.valueOf(i), "headers"}, false, 2, (Object) null);
            uRLBuilder.getParameters().append("days", "60");
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getInvoices$suspendImpl(PartsService partsService, int i, Continuation<? super GetInvoiceScanHeaderResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08912(i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$getInvoice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$getInvoice$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {525, 526, 200}, m = "invokeSuspend", n = {"httpClient", "appViewModel", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$getInvoice$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "appViewModel", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$getInvoice$2$response$1", "$i$f$body", "ex"}, nl = {524, 193, -1}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class C08892 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetInvoiceResponse>, Object> {
        final /* synthetic */ long $invoiceId;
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
        Object L$12;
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
        C08892(long j, Continuation<? super C08892> continuation) {
            super(2, continuation);
            this.$invoiceId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08892(this.$invoiceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetInvoiceResponse> continuation) {
            return ((C08892) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:44:0x0201 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:11:0x0045, B:44:0x0201, B:47:0x0207, B:48:0x020e, B:36:0x01a4, B:40:0x01b8), top: B:67:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0207 A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #4 {all -> 0x004c, blocks: (B:11:0x0045, B:44:0x0201, B:47:0x0207, B:48:0x020e, B:36:0x01a4, B:40:0x01b8), top: B:67:0x000d }] */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x026a, code lost:
        
            if (r0 == r2) goto L58;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r4v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 624
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.C08892.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(long j, SharedAppViewModel sharedAppViewModel, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoices", String.valueOf(j), "rf", String.valueOf(sharedAppViewModel.getSelectedRepairFacilityId())}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getInvoice$suspendImpl(PartsService partsService, long j, Continuation<? super GetInvoiceResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08892(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$getInvoiceScan$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$getInvoiceScan$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {525, 526, 230}, m = "invokeSuspend", n = {"httpClient", "appViewModel", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$getInvoiceScan$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "appViewModel", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$getInvoiceScan$2$response$1", "$i$f$body", "ex"}, nl = {524, 223, -1}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class C08902 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetInvoiceScanResponse>, Object> {
        final /* synthetic */ long $invoiceExtractId;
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
        Object L$12;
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
        C08902(long j, Continuation<? super C08902> continuation) {
            super(2, continuation);
            this.$invoiceExtractId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08902(this.$invoiceExtractId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetInvoiceScanResponse> continuation) {
            return ((C08902) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:44:0x0200 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:11:0x0045, B:44:0x0200, B:47:0x0206, B:48:0x020d, B:36:0x01a3, B:40:0x01b7), top: B:67:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0206 A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #4 {all -> 0x004c, blocks: (B:11:0x0045, B:44:0x0200, B:47:0x0206, B:48:0x020d, B:36:0x01a3, B:40:0x01b7), top: B:67:0x000d }] */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x026e, code lost:
        
            if (r0 == r2) goto L58;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r4v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 628
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.C08902.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(long j, SharedAppViewModel sharedAppViewModel, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoice-scan", String.valueOf(j), "rf", String.valueOf(sharedAppViewModel.getSelectedRepairFacilityId())}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getInvoiceScan$suspendImpl(PartsService partsService, long j, Continuation<? super GetInvoiceScanResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08902(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$updateInvoiceScan$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$updateInvoiceScan$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {552, 553, 277}, m = "invokeSuspend", n = {"httpClient", "appViewModel", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$updateInvoiceScan$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "appViewModel", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$updateInvoiceScan$2$response$1", "$i$f$body", "ex"}, nl = {551, 257, -1}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class C08952 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpsertInvoiceScanResponse>, Object> {
        final /* synthetic */ InvoiceScan $invoiceScan;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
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

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$updateInvoiceScan$2$WhenMappings */
        /* JADX INFO: compiled from: PartsService.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[InvoiceScanChangeResultCode.values().length];
                try {
                    iArr[InvoiceScanChangeResultCode.Success.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InvoiceScanChangeResultCode.Archived.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InvoiceScanChangeResultCode.InvalidInvoiceState.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08952(InvoiceScan invoiceScan, Continuation<? super C08952> continuation) {
            super(2, continuation);
            this.$invoiceScan = invoiceScan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08952(this.$invoiceScan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UpsertInvoiceScanResponse> continuation) {
            return ((C08952) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:57:0x023f  */
        /* JADX WARN: Code duplicated, block: B:59:0x0243 A[Catch: all -> 0x02ab, TRY_LEAVE, TryCatch #5 {all -> 0x02ab, blocks: (B:59:0x0243, B:76:0x02a3, B:77:0x02aa, B:51:0x01e3, B:55:0x01f9, B:32:0x0103, B:34:0x013e, B:38:0x0151, B:47:0x017e, B:39:0x015a, B:41:0x015e, B:42:0x0165, B:46:0x0176), top: B:100:0x0103 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0258  */
        /* JADX WARN: Code duplicated, block: B:65:0x025b  */
        /* JADX WARN: Code duplicated, block: B:67:0x025e A[Catch: Exception -> 0x02b4, TryCatch #6 {Exception -> 0x02b4, blocks: (B:61:0x0246, B:67:0x025e, B:68:0x0263, B:69:0x0264, B:70:0x027f, B:71:0x0280, B:74:0x0287, B:75:0x02a2, B:82:0x02b0, B:83:0x02b3, B:21:0x009b, B:23:0x00ab, B:24:0x00b3, B:26:0x00cb, B:28:0x00d6, B:29:0x00de, B:31:0x00f6, B:30:0x00e7, B:25:0x00bc, B:80:0x02ae), top: B:101:0x009b, inners: #7 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0264 A[Catch: Exception -> 0x02b4, TryCatch #6 {Exception -> 0x02b4, blocks: (B:61:0x0246, B:67:0x025e, B:68:0x0263, B:69:0x0264, B:70:0x027f, B:71:0x0280, B:74:0x0287, B:75:0x02a2, B:82:0x02b0, B:83:0x02b3, B:21:0x009b, B:23:0x00ab, B:24:0x00b3, B:26:0x00cb, B:28:0x00d6, B:29:0x00de, B:31:0x00f6, B:30:0x00e7, B:25:0x00bc, B:80:0x02ae), top: B:101:0x009b, inners: #7 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0280 A[Catch: Exception -> 0x02b4, TryCatch #6 {Exception -> 0x02b4, blocks: (B:61:0x0246, B:67:0x025e, B:68:0x0263, B:69:0x0264, B:70:0x027f, B:71:0x0280, B:74:0x0287, B:75:0x02a2, B:82:0x02b0, B:83:0x02b3, B:21:0x009b, B:23:0x00ab, B:24:0x00b3, B:26:0x00cb, B:28:0x00d6, B:29:0x00de, B:31:0x00f6, B:30:0x00e7, B:25:0x00bc, B:80:0x02ae), top: B:101:0x009b, inners: #7 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0287 A[Catch: Exception -> 0x02b4, TryCatch #6 {Exception -> 0x02b4, blocks: (B:61:0x0246, B:67:0x025e, B:68:0x0263, B:69:0x0264, B:70:0x027f, B:71:0x0280, B:74:0x0287, B:75:0x02a2, B:82:0x02b0, B:83:0x02b3, B:21:0x009b, B:23:0x00ab, B:24:0x00b3, B:26:0x00cb, B:28:0x00d6, B:29:0x00de, B:31:0x00f6, B:30:0x00e7, B:25:0x00bc, B:80:0x02ae), top: B:101:0x009b, inners: #7 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x02a3 A[Catch: all -> 0x02ab, TRY_ENTER, TryCatch #5 {all -> 0x02ab, blocks: (B:59:0x0243, B:76:0x02a3, B:77:0x02aa, B:51:0x01e3, B:55:0x01f9, B:32:0x0103, B:34:0x013e, B:38:0x0151, B:47:0x017e, B:39:0x015a, B:41:0x015e, B:42:0x0165, B:46:0x0176), top: B:100:0x0103 }] */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0300, code lost:
        
            if (r0 == r3) goto L87;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:69:0x0264, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:74:0x0287, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 774
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.C08952.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(InvoiceScan invoiceScan, SharedAppViewModel sharedAppViewModel, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoice-scan", String.valueOf(invoiceScan.getInvoiceExtractID()), "rf", String.valueOf(sharedAppViewModel.getSelectedRepairFacilityId())}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object updateInvoiceScan$suspendImpl(PartsService partsService, InvoiceScan invoiceScan, Continuation<? super UpsertInvoiceScanResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08952(invoiceScan, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$finalizeInvoiceScan$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$finalizeInvoiceScan$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2}, l = {552, 553, 314}, m = "invokeSuspend", n = {"httpClient", "appViewModel", "request", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$finalizeInvoiceScan$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "appViewModel", "request", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$finalizeInvoiceScan$2$response$1", "$i$f$body", "ex", "timestampMillis"}, nl = {551, 307, PaddleTextPredictor.INPUT_WIDTH}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1"}, v = 2)
    static final class C08882 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FinalizeInvoiceScanResponse>, Object> {
        final /* synthetic */ InvoiceScan $invoiceScan;
        final /* synthetic */ boolean $saveAsDraft;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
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
        C08882(InvoiceScan invoiceScan, boolean z, Continuation<? super C08882> continuation) {
            super(2, continuation);
            this.$invoiceScan = invoiceScan;
            this.$saveAsDraft = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08882(this.$invoiceScan, this.$saveAsDraft, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FinalizeInvoiceScanResponse> continuation) {
            return ((C08882) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0260  */
        /* JADX WARN: Code duplicated, block: B:55:0x0263 A[Catch: all -> 0x0269, TRY_LEAVE, TryCatch #6 {all -> 0x0269, blocks: (B:55:0x0263, B:60:0x026b, B:61:0x0272, B:51:0x0215), top: B:103:0x0215 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x026b A[Catch: all -> 0x0269, TRY_ENTER, TryCatch #6 {all -> 0x0269, blocks: (B:55:0x0263, B:60:0x026b, B:61:0x0272, B:51:0x0215), top: B:103:0x0215 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x02cf  */
        /* JADX WARN: Code duplicated, block: B:83:0x02dc  */
        /* JADX WARN: Code duplicated, block: B:86:0x0302  */
        /* JADX WARN: Code duplicated, block: B:88:0x0308  */
        /* JADX WARN: Code duplicated, block: B:89:0x033f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws PartsServiceError {
            Object objCreateInstance;
            Exception exc;
            String str;
            PartsServiceError partsServiceError;
            InvoiceErrorAnalyticsEvent invoiceErrorAnalyticsEventErrorInvoiceFinalize;
            PartsServiceError partsServiceError2;
            String label;
            Scope rootScope;
            Class<HttpClient> cls;
            HttpClient httpClient;
            Scope rootScope2;
            Class<SharedAppViewModel> cls2;
            final SharedAppViewModel sharedAppViewModel;
            HttpClient httpClient2;
            Throwable th;
            AutoCloseable autoCloseable;
            Object objExecute;
            int i;
            int i2;
            HttpClient httpClient3;
            FinalizeInvoiceScanRequest finalizeInvoiceScanRequest;
            KType kTypeTypeOf;
            KType kTypeTypeOf2;
            Object objBodyNullable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            char c = 1;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        KoinComponent koinComponent = PartsService.this;
                        StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                        if (koinComponent instanceof KoinScopeComponent) {
                            rootScope = ((KoinScopeComponent) koinComponent).getScope();
                            cls = HttpClient.class;
                        } else {
                            rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                            cls = HttpClient.class;
                        }
                        httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), stringQualifierQualifier, null);
                        KoinComponent koinComponent2 = PartsService.this;
                        if (koinComponent2 instanceof KoinScopeComponent) {
                            rootScope2 = ((KoinScopeComponent) koinComponent2).getScope();
                            cls2 = SharedAppViewModel.class;
                        } else {
                            rootScope2 = koinComponent2.getKoin().getScopeRegistry().getRootScope();
                            cls2 = SharedAppViewModel.class;
                        }
                        sharedAppViewModel = (SharedAppViewModel) rootScope2.get(Reflection.getOrCreateKotlinClass(cls2), null, null);
                        InvoiceScan invoiceScan = this.$invoiceScan;
                        FinalizeInvoiceScanRequest finalizeInvoiceScanRequest2 = new FinalizeInvoiceScanRequest(invoiceScan, invoiceScan.getInvoiceExtractID(), this.$invoiceScan.getRepairFacilityID(), this.$saveAsDraft);
                        httpClient2 = httpClient;
                        PartsService partsService = PartsService.this;
                        final InvoiceScan invoiceScan2 = this.$invoiceScan;
                        HttpClient httpClient4 = httpClient2;
                        try {
                            HttpClient httpClient5 = httpClient4;
                            String str2 = partsService.oneCoreBaseUrl + "/api/invoices/v1/";
                            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                            httpRequestBuilder.setMethod(HttpMethod.Post);
                            HttpRequestKt.url(httpRequestBuilder, str2);
                            HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                            httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$finalizeInvoiceScan$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return PartsService.C08882.invokeSuspend$lambda$0$0$0(invoiceScan2, sharedAppViewModel, (URLBuilder) obj2, (URLBuilder) obj3);
                                }
                            });
                            if (finalizeInvoiceScanRequest2 instanceof OutgoingContent) {
                                try {
                                    httpRequestBuilder.setBody(finalizeInvoiceScanRequest2);
                                    httpRequestBuilder.setBodyType(null);
                                } catch (Throwable th2) {
                                    th = th2;
                                    autoCloseable = httpClient4;
                                }
                            } else {
                                httpRequestBuilder.setBody(finalizeInvoiceScanRequest2);
                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FinalizeInvoiceScanRequest.class);
                                try {
                                    kTypeTypeOf = Reflection.typeOf(FinalizeInvoiceScanRequest.class);
                                } catch (Throwable unused) {
                                    kTypeTypeOf = null;
                                }
                                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
                            }
                            httpRequestBuilder.setMethod(HttpMethod.Post);
                            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient5);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(finalizeInvoiceScanRequest2);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$4 = httpClient4;
                            this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(this);
                            this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                            this.L$11 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.I$3 = 0;
                            this.I$4 = 0;
                            this.label = 1;
                            objExecute = httpStatement.execute(this);
                            if (objExecute != coroutine_suspended) {
                                i = 0;
                                i2 = 0;
                                autoCloseable = httpClient4;
                                httpClient3 = httpClient5;
                                finalizeInvoiceScanRequest = finalizeInvoiceScanRequest2;
                                HttpResponse httpResponse = (HttpResponse) objExecute;
                                HttpClientCall call = httpResponse.getCall();
                                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(FinalizeInvoiceScanResponse.class);
                                kTypeTypeOf2 = Reflection.typeOf(FinalizeInvoiceScanResponse.class);
                                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf2);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(finalizeInvoiceScanRequest);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                                this.L$4 = autoCloseable;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                                this.L$8 = null;
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.I$2 = 0;
                                this.label = 2;
                                objBodyNullable = call.bodyNullable(typeInfo, this);
                                if (objBodyNullable == coroutine_suspended) {
                                }
                                if (objBodyNullable != null) {
                                    FinalizeInvoiceScanResponse finalizeInvoiceScanResponse = (FinalizeInvoiceScanResponse) objBodyNullable;
                                    AutoCloseableKt.closeFinally(autoCloseable, null);
                                    return finalizeInvoiceScanResponse;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e) {
                        e = e;
                        c = 1;
                        String strValueOf = String.valueOf(Clock.System.INSTANCE.now().toEpochMilliseconds());
                        this.L$0 = e;
                        this.L$1 = strValueOf;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$12 = null;
                        this.label = 3;
                        objCreateInstance = PartsServiceErrorFactory.INSTANCE.createInstance(e, "Failed to finalize invoiceScan", Boxing.boxBoolean(this.$saveAsDraft), this);
                        if (objCreateInstance != coroutine_suspended) {
                            exc = e;
                            str = strValueOf;
                            partsServiceError = (PartsServiceError) objCreateInstance;
                            if (this.$saveAsDraft) {
                                invoiceErrorAnalyticsEventErrorInvoiceFinalize = InvoiceAnalyticsEvents.INSTANCE.ErrorInvoiceSaveAsDraft(Exception_AnalyticsKt.getAnalyticsLabel(exc));
                            } else {
                                invoiceErrorAnalyticsEventErrorInvoiceFinalize = InvoiceAnalyticsEvents.INSTANCE.ErrorInvoiceFinalize(Exception_AnalyticsKt.getAnalyticsLabel(exc));
                            }
                            PartsService.this.analyticsService.trackEvent(invoiceErrorAnalyticsEventErrorInvoiceFinalize);
                            partsServiceError2 = partsServiceError;
                            if (!Exception_TypesKt.isCCCBusinessLogicException(partsServiceError2)) {
                                Throwable firstExceptionOfType = Exception_ExtKt.getFirstExceptionOfType(partsServiceError2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                Intrinsics.checkNotNull(firstExceptionOfType);
                                IPendoService iPendoService = PartsService.this.pendoService;
                                String name = invoiceErrorAnalyticsEventErrorInvoiceFinalize.getName();
                                Pair[] pairArr = new Pair[3];
                                pairArr[0] = TuplesKt.to("timestamp", str);
                                pairArr[c] = TuplesKt.to("invoice_extract_id", String.valueOf(this.$invoiceScan.getInvoiceExtractID()));
                                pairArr[2] = TuplesKt.to("error_code", String.valueOf(((CCCBusinessLogicException) firstExceptionOfType).getCode()));
                                iPendoService.track(name, MapsKt.mapOf(pairArr));
                                throw partsServiceError;
                            }
                            label = invoiceErrorAnalyticsEventErrorInvoiceFinalize.getLabel();
                            if (label != null) {
                                PartsService partsService2 = PartsService.this;
                                InvoiceScan invoiceScan3 = this.$invoiceScan;
                                IPendoService iPendoService2 = partsService2.pendoService;
                                String name2 = invoiceErrorAnalyticsEventErrorInvoiceFinalize.getName();
                                Pair[] pairArr2 = new Pair[3];
                                pairArr2[0] = TuplesKt.to("timestamp", str);
                                pairArr2[c] = TuplesKt.to("invoice_extract_id", String.valueOf(invoiceScan3.getInvoiceExtractID()));
                                pairArr2[2] = TuplesKt.to("label", label);
                                iPendoService2.track(name2, MapsKt.mapOf(pairArr2));
                                throw partsServiceError;
                            }
                            throw partsServiceError;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    int i4 = this.I$1;
                    int i5 = this.I$0;
                    httpClient3 = (HttpClient) this.L$5;
                    AutoCloseable autoCloseable2 = (AutoCloseable) this.L$4;
                    httpClient2 = (Closeable) this.L$3;
                    finalizeInvoiceScanRequest = (FinalizeInvoiceScanRequest) this.L$2;
                    sharedAppViewModel = (SharedAppViewModel) this.L$1;
                    httpClient = (HttpClient) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i = i4;
                        i2 = i5;
                        autoCloseable = autoCloseable2;
                        objExecute = obj;
                        try {
                            HttpResponse httpResponse2 = (HttpResponse) objExecute;
                            HttpClientCall call2 = httpResponse2.getCall();
                            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(FinalizeInvoiceScanResponse.class);
                            try {
                                kTypeTypeOf2 = Reflection.typeOf(FinalizeInvoiceScanResponse.class);
                            } catch (Throwable unused2) {
                                kTypeTypeOf2 = null;
                            }
                            try {
                                TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass3, kTypeTypeOf2);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(finalizeInvoiceScanRequest);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                                this.L$4 = autoCloseable;
                                this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient3);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                                this.L$8 = null;
                                this.L$9 = null;
                                this.L$10 = null;
                                this.L$11 = null;
                                this.L$12 = null;
                                this.I$0 = i2;
                                this.I$1 = i;
                                this.I$2 = 0;
                                this.label = 2;
                                objBodyNullable = call2.bodyNullable(typeInfo2, this);
                                if (objBodyNullable == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (objBodyNullable != null) {
                                    FinalizeInvoiceScanResponse finalizeInvoiceScanResponse2 = (FinalizeInvoiceScanResponse) objBodyNullable;
                                    AutoCloseableKt.closeFinally(autoCloseable, null);
                                    return finalizeInvoiceScanResponse2;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse");
                            } catch (Throwable th4) {
                                th = th4;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c = 1;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        c = 1;
                        autoCloseable = autoCloseable2;
                    }
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) this.L$1;
                        exc = (Exception) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objCreateInstance = obj;
                        c = 1;
                        partsServiceError = (PartsServiceError) objCreateInstance;
                        if (this.$saveAsDraft) {
                            invoiceErrorAnalyticsEventErrorInvoiceFinalize = InvoiceAnalyticsEvents.INSTANCE.ErrorInvoiceSaveAsDraft(Exception_AnalyticsKt.getAnalyticsLabel(exc));
                        } else {
                            invoiceErrorAnalyticsEventErrorInvoiceFinalize = InvoiceAnalyticsEvents.INSTANCE.ErrorInvoiceFinalize(Exception_AnalyticsKt.getAnalyticsLabel(exc));
                        }
                        PartsService.this.analyticsService.trackEvent(invoiceErrorAnalyticsEventErrorInvoiceFinalize);
                        partsServiceError2 = partsServiceError;
                        if (!Exception_TypesKt.isCCCBusinessLogicException(partsServiceError2)) {
                            Throwable firstExceptionOfType2 = Exception_ExtKt.getFirstExceptionOfType(partsServiceError2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                            Intrinsics.checkNotNull(firstExceptionOfType2);
                            IPendoService iPendoService3 = PartsService.this.pendoService;
                            String name3 = invoiceErrorAnalyticsEventErrorInvoiceFinalize.getName();
                            Pair[] pairArr3 = new Pair[3];
                            pairArr3[0] = TuplesKt.to("timestamp", str);
                            pairArr3[c] = TuplesKt.to("invoice_extract_id", String.valueOf(this.$invoiceScan.getInvoiceExtractID()));
                            pairArr3[2] = TuplesKt.to("error_code", String.valueOf(((CCCBusinessLogicException) firstExceptionOfType2).getCode()));
                            iPendoService3.track(name3, MapsKt.mapOf(pairArr3));
                            throw partsServiceError;
                        }
                        label = invoiceErrorAnalyticsEventErrorInvoiceFinalize.getLabel();
                        if (label != null) {
                            PartsService partsService3 = PartsService.this;
                            InvoiceScan invoiceScan4 = this.$invoiceScan;
                            IPendoService iPendoService4 = partsService3.pendoService;
                            String name4 = invoiceErrorAnalyticsEventErrorInvoiceFinalize.getName();
                            Pair[] pairArr4 = new Pair[3];
                            pairArr4[0] = TuplesKt.to("timestamp", str);
                            pairArr4[c] = TuplesKt.to("invoice_extract_id", String.valueOf(invoiceScan4.getInvoiceExtractID()));
                            pairArr4[2] = TuplesKt.to("label", label);
                            iPendoService4.track(name4, MapsKt.mapOf(pairArr4));
                            throw partsServiceError;
                        }
                        throw partsServiceError;
                    }
                    autoCloseable = (AutoCloseable) this.L$4;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                        if (objBodyNullable != null) {
                            FinalizeInvoiceScanResponse finalizeInvoiceScanResponse3 = (FinalizeInvoiceScanResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return finalizeInvoiceScanResponse3;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse");
                    } catch (Throwable th7) {
                        th = th7;
                        c = 1;
                    }
                }
                try {
                    throw th;
                } catch (Throwable th8) {
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    throw th8;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(InvoiceScan invoiceScan, SharedAppViewModel sharedAppViewModel, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoice-scan", String.valueOf(invoiceScan.getInvoiceExtractID()), "rf", String.valueOf(sharedAppViewModel.getSelectedRepairFacilityId()), "finalize"}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object finalizeInvoiceScan$suspendImpl(PartsService partsService, InvoiceScan invoiceScan, boolean z, Continuation<? super FinalizeInvoiceScanResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08882(invoiceScan, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$searchPartInfo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$searchPartInfo$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {552, 553, 390}, m = "invokeSuspend", n = {"httpClient", "appViewModel", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$searchPartInfo$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "appViewModel", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$searchPartInfo$2$response$1", "$i$f$body", "ex"}, nl = {551, 385, -1}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class C08942 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InvoicePartScanSearchResponse>, Object> {
        final /* synthetic */ List<String> $barcodeData;
        final /* synthetic */ Long $invoiceExtractId;
        final /* synthetic */ Long $invoiceID;
        final /* synthetic */ List<String> $ocrData;
        final /* synthetic */ Long $repairOrderId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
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
        C08942(List<String> list, List<String> list2, Long l, Long l2, Long l3, Continuation<? super C08942> continuation) {
            super(2, continuation);
            this.$barcodeData = list;
            this.$ocrData = list2;
            this.$repairOrderId = l;
            this.$invoiceID = l2;
            this.$invoiceExtractId = l3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08942(this.$barcodeData, this.$ocrData, this.$repairOrderId, this.$invoiceID, this.$invoiceExtractId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InvoicePartScanSearchResponse> continuation) {
            return ((C08942) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x0239 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #3 {all -> 0x004b, blocks: (B:11:0x0044, B:52:0x0239, B:55:0x023f, B:56:0x0246, B:44:0x01dd, B:48:0x01f1), top: B:75:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:55:0x023f A[Catch: all -> 0x004b, TRY_ENTER, TryCatch #3 {all -> 0x004b, blocks: (B:11:0x0044, B:52:0x0239, B:55:0x023f, B:56:0x0246, B:44:0x01dd, B:48:0x01f1), top: B:75:0x000c }] */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0280, code lost:
        
            if (r0 == r2) goto L66;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 646
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.C08942.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(SharedAppViewModel sharedAppViewModel, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoice-part-scan", "rf", String.valueOf(sharedAppViewModel.getSelectedRepairFacilityId()), FirebaseAnalytics.Event.SEARCH}, false, 2, (Object) null);
            uRLBuilder.getParameters().append("days", "60");
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object searchPartInfo$suspendImpl(PartsService partsService, Long l, Long l2, Long l3, List<String> list, List<String> list2, Continuation<? super InvoicePartScanSearchResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), partsService.new C08942(list2, list, l3, l, l2, null), continuation);
    }

    static /* synthetic */ Object confirmParts$suspendImpl(PartsService partsService, List<WorkfileInvoiceItem> list, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$archiveInvoiceScan$2, reason: invalid class name */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$archiveInvoiceScan$2", f = "PartsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {552, 553, 428}, m = "invokeSuspend", n = {"httpClient", "appViewModel", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-PartsService$archiveInvoiceScan$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "appViewModel", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-PartsService$archiveInvoiceScan$2$response$1", "$i$f$body", "ex"}, nl = {551, 419, 433}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $invoiceExtractId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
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
        final /* synthetic */ PartsService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, PartsService partsService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$invoiceExtractId = j;
            this.this$0 = partsService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$invoiceExtractId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:51:0x0243  */
        /* JADX WARN: Code duplicated, block: B:53:0x0247 A[Catch: all -> 0x0282, TRY_LEAVE, TryCatch #1 {all -> 0x0282, blocks: (B:53:0x0247, B:61:0x027a, B:62:0x0281, B:45:0x01ea, B:49:0x01fe, B:33:0x011a, B:35:0x0164, B:41:0x0184, B:36:0x016b, B:40:0x017c), top: B:77:0x011a }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0253  */
        /* JADX WARN: Code duplicated, block: B:59:0x0256 A[Catch: Exception -> 0x028b, TRY_ENTER, TryCatch #3 {Exception -> 0x028b, blocks: (B:54:0x0249, B:59:0x0256, B:60:0x0279, B:67:0x0287, B:68:0x028a, B:22:0x009b, B:24:0x00c2, B:25:0x00ca, B:27:0x00e2, B:29:0x00ed, B:30:0x00f5, B:32:0x010d, B:31:0x00fe, B:26:0x00d3, B:65:0x0285), top: B:80:0x009b, inners: #4 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x027a A[Catch: all -> 0x0282, TRY_ENTER, TryCatch #1 {all -> 0x0282, blocks: (B:53:0x0247, B:61:0x027a, B:62:0x0281, B:45:0x01ea, B:49:0x01fe, B:33:0x011a, B:35:0x0164, B:41:0x0184, B:36:0x016b, B:40:0x017c), top: B:77:0x011a }] */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x02d8, code lost:
        
            if (r0 == r3) goto L72;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:59:0x0256, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 734
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(SharedAppViewModel sharedAppViewModel, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"invoice-scan", "rf", String.valueOf(sharedAppViewModel.getSelectedRepairFacilityId()), "archive"}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object archiveInvoiceScan$suspendImpl(PartsService partsService, long j, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(j, partsService, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0104  */
    /* JADX WARN: Code duplicated, block: B:34:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f4, code lost:
    
        if (r1.updateInvoiceScan(r8, r7) == r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012e, code lost:
    
        if (r0 == r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0130, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object recordInvoiceScan$suspendImpl(com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService r43, com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord r44, kotlin.coroutines.Continuation<? super kotlin.Unit> r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService.recordInvoiceScan$suspendImpl(com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$removeProcessingList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService$removeProcessingList$2", f = "PartsService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C08932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        C08932(Continuation<? super C08932> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsService.this.new C08932(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08932) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IFileSystemCache iFileSystemCache = PartsService.this.fileSystemCache;
                Intrinsics.checkNotNull(iFileSystemCache, "null cannot be cast to non-null type com.cccis.cccone.xrfmobile.core.io.FileSystemCache");
                FileSystemCache fileSystemCache = (FileSystemCache) iFileSystemCache;
                fileSystemCache.throwIfNotConfigured();
                Path Path = PathsKt.Path(fileSystemCache.getRootPath(), "InvoiceScanProcessingList.bin");
                Object objDecodeFromString = null;
                if (!FileSystemJvmKt.SystemFileSystem.exists(Path)) {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache file not found at path: " + Path, null, 2, null);
                } else {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache getting file at path: " + Path, null, 2, null);
                    Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(Path));
                    try {
                        ByteString byteString = ByteStringsKt.readByteString(sourceBuffered);
                        AutoCloseableKt.closeFinally(sourceBuffered, null);
                        String strDecodeToString = ByteStringKt.decodeToString(byteString);
                        Json.Companion companion = Json.INSTANCE;
                        companion.getSerializersModule();
                        objDecodeFromString = companion.decodeFromString(BuiltinSerializersKt.getNullable(new ArrayListSerializer(InvoiceScanUploadRecord.INSTANCE.serializer())), strDecodeToString);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.closeFinally(sourceBuffered, th);
                            throw th2;
                        }
                    }
                }
                if (((List) objDecodeFromString) != null) {
                    return Boxing.boxBoolean(((FileSystemCache) PartsService.this.fileSystemCache).remove("InvoiceScanProcessingList"));
                }
                return Boxing.boxBoolean(false);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeProcessingList(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08932(null), continuation);
    }

    static /* synthetic */ void logErrorEvent$default(PartsService partsService, InvoiceErrorAnalyticsEvent invoiceErrorAnalyticsEvent, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logErrorEvent");
        }
        if ((i & 2) != 0) {
            l = null;
        }
        partsService.logErrorEvent(invoiceErrorAnalyticsEvent, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logErrorEvent(InvoiceErrorAnalyticsEvent event, Long invoiceExtractId) {
        Map<String, ? extends Object> mapMapOf;
        String strValueOf = String.valueOf(Clock.System.INSTANCE.now().toEpochMilliseconds());
        this.analyticsService.trackEvent(event);
        String label = event.getLabel();
        if (label != null) {
            IPendoService iPendoService = this.pendoService;
            String name = event.getName();
            if (invoiceExtractId != null) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to("timestamp", strValueOf), TuplesKt.to("invoice_extract_id", String.valueOf(invoiceExtractId.longValue())), TuplesKt.to("label", label));
            } else {
                mapMapOf = MapsKt.mapOf(TuplesKt.to("timestamp", strValueOf), TuplesKt.to("label", label));
            }
            iPendoService.track(name, mapMapOf);
        }
    }
}
