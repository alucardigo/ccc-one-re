package com.cccis.cccone.rfmobilex.tlvaluation.service;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetConditionsResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetRefurbsResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetConditionsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetRefurbsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SubmitTotalLossValuationResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SubmitTotalLossValuationValidationErrorResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOffice;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationResponse;
import com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileEstimatingService;
import com.cccis.cccone.xrfmobile.core.exceptions.ValidationException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.ClientRequestException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.util.reflect.TypeInfo;
import java.io.Closeable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: TLValuationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00060 j\u0002`!*\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J\u000e\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u00104\u001a\u00020)2\u0006\u0010/\u001a\u000205H\u0096@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u00020)2\u0006\u0010/\u001a\u000208H\u0096@¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u0004\u0018\u00010;H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020>H\u0096@¢\u0006\u0002\u0010?R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006@"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/service/TLValuationService;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/services/WorkfileEstimatingService;", "workfileId", "", "eaasService", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(JLcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "oneCoreBaseUrl", "", "reportService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationReportService;", "getReportService", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationReportService;", "reportService$delegate", "Lkotlin/Lazy;", "getValuationOffices", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOffice;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequest;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationResponse;", "officeId", "companyCode", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toValidationExceptionOrSelf", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lio/ktor/client/plugins/ClientRequestException;", "(Lio/ktor/client/plugins/ClientRequestException;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationRequestStatus", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;", "vrNumber", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheReports", "", "response", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefurbishments", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse;", "setRefurbishments", "request", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetRefurbsRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetRefurbsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConditions", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetConditionsResponse;", "setConditions", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetConditionsRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetConditionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setValuationData", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationData", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse;", "saveSession", "overrideLock", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationService extends WorkfileEstimatingService implements ITLValuationService {
    private final String oneCoreBaseUrl;

    /* JADX INFO: renamed from: reportService$delegate, reason: from kotlin metadata */
    private final Lazy reportService;
    private final long workfileId;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$cacheReports$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService", f = "TLValuationService.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {184, 188}, m = "cacheReports", n = {"response", "vrNumber", "mvrReport", "$i$a$-let-TLValuationService$cacheReports$2", "response", "vrNumber", "mvsReport", "$i$a$-let-TLValuationService$cacheReports$3"}, nl = {ModuleDescriptor.MODULE_VERSION, 189}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return TLValuationService.this.cacheReports(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$toValidationExceptionOrSelf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService", f = "TLValuationService.kt", i = {0, 0, 0, 0}, l = {141}, m = "toValidationExceptionOrSelf", n = {"$this$toValidationExceptionOrSelf", "$this$toValidationExceptionOrSelf_u24lambda_u240", "workfileId", "$i$a$-runCatching-TLValuationService$toValidationExceptionOrSelf$errorJson$1"}, nl = {141}, s = {"L$0", "L$1", "J$0", "I$0"}, v = 2)
    static final class C09381 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09381(Continuation<? super C09381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationService.this.toValidationExceptionOrSelf(null, 0L, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TLValuationService(long j, IEaasService eaasService, IEnvironmentSettingsService environmentSettingsService) {
        super(eaasService, environmentSettingsService);
        Intrinsics.checkNotNullParameter(eaasService, "eaasService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.workfileId = j;
        this.oneCoreBaseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
        final TLValuationService tLValuationService = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.reportService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<ITLValuationReportService>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ITLValuationReportService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = tLValuationService;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationReportService.class), qualifier2, function0);
            }
        });
    }

    private final ITLValuationReportService getReportService() {
        return (ITLValuationReportService) this.reportService.getValue();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationOffices$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOffice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationOffices$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {72, TypedValues.AttributesType.TYPE_PATH_ROTATE, TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$getValuationOffices$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sessionId", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationService$getValuationOffices$2$response$1", "$i$f$body"}, nl = {73, 315, 82}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class C09302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ValuationOffice>>, Object> {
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

        C09302(Continuation<? super C09302> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09302(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ValuationOffice>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<ValuationOffice>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ValuationOffice>> continuation) {
            return ((C09302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:38:0x01a4 A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x01a4, B:41:0x01aa, B:42:0x01b1), top: B:53:0x002d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x01aa A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x01a4, B:41:0x01aa, B:42:0x01b1), top: B:53:0x002d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objOpenEaasSession;
            final String str;
            HttpClient httpClientNewHttpClient;
            HttpClient httpClient;
            Object objExecute;
            int i;
            String str2;
            Closeable closeable;
            HttpClient httpClient2;
            int i2;
            KType kTypeTypeOf;
            Object objBodyNullable;
            AutoCloseable autoCloseable;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objOpenEaasSession = TLValuationService.this.openEaasSession(this);
                    if (objOpenEaasSession != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objOpenEaasSession = obj;
                } else {
                    if (i3 == 2) {
                        int i4 = this.I$1;
                        int i5 = this.I$0;
                        HttpClient httpClient3 = (HttpClient) this.L$3;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                        Closeable closeable2 = (Closeable) this.L$1;
                        String str3 = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            str2 = str3;
                            closeable = closeable2;
                            httpClient2 = httpClient3;
                            httpClient = autoCloseable2;
                            i2 = i5;
                            i = i4;
                            objExecute = obj;
                            HttpResponse httpResponse = (HttpResponse) objExecute;
                            HttpClientCall call = httpResponse.getCall();
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ValuationOffice.class)));
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                            this.L$2 = httpClient;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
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
                            this.label = 3;
                            objBodyNullable = call.bodyNullable(typeInfo, this);
                            if (objBodyNullable != coroutine_suspended) {
                                autoCloseable = httpClient;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable2;
                            throw th;
                        }
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    autoCloseable = (AutoCloseable) this.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        httpClient = autoCloseable;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            AutoCloseableKt.closeFinally(httpClient, th);
                            throw th4;
                        }
                    }
                }
                if (objBodyNullable != null) {
                    List list = (List) objBodyNullable;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    return list;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOffice>");
                HttpClient httpClient4 = httpClient;
                String str4 = TLValuationService.this.getBaseUrl() + "/estimating/v1/";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str4);
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationOffices$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TLValuationService.C09302.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
                    }
                });
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpClientNewHttpClient);
                this.L$2 = httpClient;
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str4);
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
                this.label = 2;
                objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    i = 0;
                    str2 = str;
                    closeable = httpClientNewHttpClient;
                    httpClient2 = httpClient4;
                    i2 = 0;
                    HttpResponse httpResponse2 = (HttpResponse) objExecute;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(List.class);
                    kTypeTypeOf = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(ValuationOffice.class)));
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                    this.L$2 = httpClient;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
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
                    this.label = 3;
                    objBodyNullable = call2.bodyNullable(typeInfo2, this);
                    if (objBodyNullable != coroutine_suspended) {
                        autoCloseable = httpClient;
                        if (objBodyNullable != null) {
                            List list2 = (List) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return list2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOffice>");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
            str = (String) objOpenEaasSession;
            httpClientNewHttpClient = TLValuationService.this.newHttpClient();
            httpClient = httpClientNewHttpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "valuation", "offices"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object getValuationOffices(Continuation<? super List<ValuationOffice>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09302(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequest;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationRequest$2", f = "TLValuationService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TLValuationRequest>, Object> {
        int label;

        C09312(Continuation<? super C09312> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09312(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TLValuationRequest> continuation) {
            return ((C09312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object getValuationRequest(long j, Continuation<? super TLValuationRequest> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09312(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$submitValuationRequest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$submitValuationRequest$2", f = "TLValuationService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {352, 353, 122}, m = "invokeSuspend", n = {"httpClient", "request", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$submitValuationRequest$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "request", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationService$submitValuationRequest$2$response$1", "$i$f$body", "httpClient", "request", "ex", "clientRequestException"}, nl = {351, 116, 123}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C09372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SubmitTotalLossValuationResponse>, Object> {
        final /* synthetic */ String $companyCode;
        final /* synthetic */ String $officeId;
        final /* synthetic */ long $workfileId;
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
        final /* synthetic */ TLValuationService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09372(long j, TLValuationService tLValuationService, String str, String str2, Continuation<? super C09372> continuation) {
            super(2, continuation);
            this.$workfileId = j;
            this.this$0 = tLValuationService;
            this.$officeId = str;
            this.$companyCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09372(this.$workfileId, this.this$0, this.$officeId, this.$companyCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SubmitTotalLossValuationResponse> continuation) {
            return ((C09372) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0221  */
        /* JADX WARN: Code duplicated, block: B:47:0x0224 A[Catch: all -> 0x005a, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x005a, blocks: (B:11:0x0053, B:47:0x0224, B:51:0x0244, B:52:0x024b), top: B:98:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x0244 A[Catch: all -> 0x005a, TRY_ENTER, TryCatch #6 {all -> 0x005a, blocks: (B:11:0x0053, B:47:0x0224, B:51:0x0244, B:52:0x024b), top: B:98:0x0053 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0262  */
        /* JADX WARN: Code duplicated, block: B:67:0x0266  */
        /* JADX WARN: Code duplicated, block: B:69:0x0269  */
        /* JADX WARN: Code duplicated, block: B:71:0x0271  */
        /* JADX WARN: Code duplicated, block: B:72:0x0274  */
        /* JADX WARN: Code duplicated, block: B:77:0x0282  */
        /* JADX WARN: Code duplicated, block: B:80:0x028f  */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x02c1, code lost:
        
            if (r1 == r2) goto L82;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 716
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.C09372.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(long j, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"workfiles", String.valueOf(j)}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object submitValuationRequest(long j, String str, String str2, Continuation<? super SubmitTotalLossValuationResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09372(j, this, str, str2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object toValidationExceptionOrSelf(ClientRequestException clientRequestException, long j, Continuation<? super Exception> continuation) {
        C09381 c09381;
        Object objM12054constructorimpl;
        String title;
        if (continuation instanceof C09381) {
            c09381 = (C09381) continuation;
            if ((c09381.label & Integer.MIN_VALUE) != 0) {
                c09381.label -= Integer.MIN_VALUE;
            } else {
                c09381 = new C09381(continuation);
            }
        } else {
            c09381 = new C09381(continuation);
        }
        Object objBodyAsText$default = c09381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09381.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objBodyAsText$default);
                Result.Companion companion = Result.INSTANCE;
                HttpResponse response = clientRequestException.getResponse();
                c09381.L$0 = clientRequestException;
                c09381.L$1 = SpillingKt.nullOutSpilledVariable(clientRequestException);
                c09381.J$0 = j;
                c09381.I$0 = 0;
                c09381.label = 1;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, null, c09381, 1, null);
                if (objBodyAsText$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = c09381.I$0;
                j = c09381.J$0;
                clientRequestException = (ClientRequestException) c09381.L$0;
                ResultKt.throwOnFailure(objBodyAsText$default);
            }
            objM12054constructorimpl = Result.m12054constructorimpl((String) objBodyAsText$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
        if (str == null) {
            str = "";
        }
        SubmitTotalLossValuationValidationErrorResponse submitTotalLossValuationValidationErrorResponseFromJson = SubmitTotalLossValuationValidationErrorResponse.INSTANCE.fromJson(str);
        if (submitTotalLossValuationValidationErrorResponseFromJson == null || (title = submitTotalLossValuationValidationErrorResponseFromJson.getTitle()) == null || !StringsKt.contains((CharSequence) title, (CharSequence) "validation", true)) {
            return clientRequestException;
        }
        String str2 = (String) CollectionsKt.firstOrNull((List) submitTotalLossValuationValidationErrorResponseFromJson.getErrorMessages());
        if (str2 == null) {
            str2 = "Unable to submit valuation request";
        }
        TracerKt.getTracerX().traceError("Validation error submitting valuation request for workfileId: " + j + " - " + str2, clientRequestException);
        return new ValidationException(str2, submitTotalLossValuationValidationErrorResponseFromJson.getTitle());
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationRequestStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationRequestStatus$2", f = "TLValuationService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2}, l = {325, 326, 176}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$getValuationRequestStatus$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "$this$use$iv", "httpClient", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationService$getValuationRequestStatus$2$response$1", "$i$f$body", "httpClient", "response"}, nl = {324, 170, 178}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1"}, v = 2)
    static final class C09322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetValuationRequestStatusResponse>, Object> {
        final /* synthetic */ String $vrNumber;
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
        C09322(String str, Continuation<? super C09322> continuation) {
            super(2, continuation);
            this.$vrNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09322(this.$vrNumber, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetValuationRequestStatusResponse> continuation) {
            return ((C09322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01d5  */
        /* JADX WARN: Code duplicated, block: B:37:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:39:0x01d9 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:12:0x0041, B:39:0x01d9, B:44:0x0225, B:45:0x022c, B:30:0x0182, B:34:0x0196), top: B:56:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:43:0x0224 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x0225 A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #2 {all -> 0x0048, blocks: (B:12:0x0041, B:39:0x01d9, B:44:0x0225, B:45:0x022c, B:30:0x0182, B:34:0x0196), top: B:56:0x000d }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v30 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Throwable th;
            ?? r2;
            Scope rootScope;
            HttpClient httpClient;
            HttpClient httpClient2;
            Object objExecute;
            HttpClient httpClient3;
            AutoCloseable autoCloseable;
            int i;
            int i2;
            KType kTypeTypeOf;
            Object objBodyNullable;
            HttpClient httpClient4;
            GetValuationRequestStatusResponse getValuationRequestStatusResponse;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        int i4 = this.I$1;
                        int i5 = this.I$0;
                        HttpClient httpClient5 = (HttpClient) this.L$3;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                        httpClient = (Closeable) this.L$1;
                        httpClient3 = (HttpClient) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            httpClient2 = httpClient5;
                            i = i4;
                            autoCloseable = autoCloseable2;
                            i2 = i5;
                            objExecute = obj;
                            HttpResponse httpResponse = (HttpResponse) objExecute;
                            HttpClientCall call = httpResponse.getCall();
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GetValuationRequestStatusResponse.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(GetValuationRequestStatusResponse.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient3);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                            this.L$2 = autoCloseable;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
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
                            objBodyNullable = call.bodyNullable(typeInfo, this);
                            if (objBodyNullable == coroutine_suspended) {
                                httpClient4 = httpClient3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r2 = autoCloseable2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AutoCloseableKt.closeFinally(r2, th);
                                throw th3;
                            }
                        }
                    } else {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            GetValuationRequestStatusResponse getValuationRequestStatusResponse2 = (GetValuationRequestStatusResponse) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            return getValuationRequestStatusResponse2;
                        }
                        autoCloseable = (AutoCloseable) this.L$2;
                        httpClient4 = (HttpClient) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                    }
                    if (objBodyNullable != null) {
                        getValuationRequestStatusResponse = (GetValuationRequestStatusResponse) objBodyNullable;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation request status for vrNumber: " + this.$vrNumber + " is " + getValuationRequestStatusResponse.getVrStatus(), null, 2, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient4);
                        this.L$1 = getValuationRequestStatusResponse;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 3;
                        if (TLValuationService.this.cacheReports(getValuationRequestStatusResponse, this.$vrNumber, this) == coroutine_suspended) {
                            return getValuationRequestStatusResponse;
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    KoinComponent koinComponent = TLValuationService.this;
                    StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                    if (koinComponent instanceof KoinScopeComponent) {
                        rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    } else {
                        rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    }
                    HttpClient httpClient6 = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Getting valuation request status for vrNumber: " + this.$vrNumber, null, 2, null);
                    httpClient = httpClient6;
                    TLValuationService tLValuationService = TLValuationService.this;
                    final String str = this.$vrNumber;
                    HttpClient httpClient7 = httpClient;
                    try {
                        httpClient2 = httpClient7;
                        String str2 = tLValuationService.oneCoreBaseUrl + "/api/valuations/v1/";
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        HttpRequestKt.url(httpRequestBuilder, str2);
                        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                        httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationRequestStatus$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return TLValuationService.C09322.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
                            }
                        });
                        httpRequestBuilder.setMethod(HttpMethod.Get);
                        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient6);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$2 = httpClient7;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.I$5 = 0;
                        this.label = 1;
                        objExecute = httpStatement.execute(this);
                        if (objExecute != coroutine_suspended) {
                            httpClient3 = httpClient6;
                            autoCloseable = httpClient7;
                            i = 0;
                            i2 = 0;
                            HttpResponse httpResponse2 = (HttpResponse) objExecute;
                            HttpClientCall call2 = httpResponse2.getCall();
                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(GetValuationRequestStatusResponse.class);
                            kTypeTypeOf = Reflection.typeOf(GetValuationRequestStatusResponse.class);
                            TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient3);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                            this.L$2 = autoCloseable;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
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
                            objBodyNullable = call2.bodyNullable(typeInfo2, this);
                            if (objBodyNullable == coroutine_suspended) {
                                httpClient4 = httpClient3;
                                if (objBodyNullable != null) {
                                    getValuationRequestStatusResponse = (GetValuationRequestStatusResponse) objBodyNullable;
                                    AutoCloseableKt.closeFinally(autoCloseable, null);
                                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation request status for vrNumber: " + this.$vrNumber + " is " + getValuationRequestStatusResponse.getVrStatus(), null, 2, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient4);
                                    this.L$1 = getValuationRequestStatusResponse;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.label = 3;
                                    if (TLValuationService.this.cacheReports(getValuationRequestStatusResponse, this.$vrNumber, this) == coroutine_suspended) {
                                        return getValuationRequestStatusResponse;
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse");
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = httpClient7;
                        throw th;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                r2 = i3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{str}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object getValuationRequestStatus(String str, Continuation<? super GetValuationRequestStatusResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09322(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a1, code lost:
    
        if (r7.cacheReport(r10, r9, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cacheReports(com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse r8, java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r10
            com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$cacheReports$1 r0 = (com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$cacheReports$1 r0 = new com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$cacheReports$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L44
            if (r2 != r4) goto L3c
            int r7 = r0.I$0
            java.lang.Object r7 = r0.L$2
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport r7 = (com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport) r7
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse r7 = (com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto La4
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            int r8 = r0.I$0
            java.lang.Object r8 = r0.L$2
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport r8 = (com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport) r8
            java.lang.Object r8 = r0.L$1
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$0
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse r8 = (com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7b
        L57:
            kotlin.ResultKt.throwOnFailure(r10)
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType r10 = com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType.MarketValuationReport
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport r10 = r8.getReportByType(r10)
            if (r10 == 0) goto L7b
            com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService r2 = r7.getReportService()
            r0.L$0 = r8
            r0.L$1 = r9
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$2 = r6
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r10 = r2.cacheReport(r10, r9, r0)
            if (r10 != r1) goto L7b
            goto La3
        L7b:
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType r10 = com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType.MarketValuationSummary
            com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport r10 = r8.getReportByType(r10)
            if (r10 == 0) goto La4
            com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService r7 = r7.getReportService()
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$2 = r8
            r0.I$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.cacheReport(r10, r9, r0)
            if (r7 != r1) goto La4
        La3:
            return r1
        La4:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.cacheReports(com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getRefurbishments$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getRefurbishments$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {194, TypedValues.AttributesType.TYPE_PATH_ROTATE, TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$getRefurbishments$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sessionId", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationService$getRefurbishments$2$response$1", "$i$f$body"}, nl = {195, 315, 204}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class C09282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetRefurbsResponse>, Object> {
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

        C09282(Continuation<? super C09282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09282(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetRefurbsResponse> continuation) {
            return ((C09282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:38:0x01a3 A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x01a3, B:41:0x01a9, B:42:0x01b0), top: B:53:0x002d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x01a9 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x01a3, B:41:0x01a9, B:42:0x01b0), top: B:53:0x002d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objOpenEaasSession;
            final String str;
            HttpClient httpClientNewHttpClient;
            HttpClient httpClient;
            Object objExecute;
            int i;
            String str2;
            Closeable closeable;
            HttpClient httpClient2;
            int i2;
            KType kTypeTypeOf;
            Object objBodyNullable;
            AutoCloseable autoCloseable;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objOpenEaasSession = TLValuationService.this.openEaasSession(this);
                    if (objOpenEaasSession != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objOpenEaasSession = obj;
                } else {
                    if (i3 == 2) {
                        int i4 = this.I$1;
                        int i5 = this.I$0;
                        HttpClient httpClient3 = (HttpClient) this.L$3;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                        Closeable closeable2 = (Closeable) this.L$1;
                        String str3 = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            str2 = str3;
                            closeable = closeable2;
                            httpClient2 = httpClient3;
                            httpClient = autoCloseable2;
                            i2 = i5;
                            i = i4;
                            objExecute = obj;
                            HttpResponse httpResponse = (HttpResponse) objExecute;
                            HttpClientCall call = httpResponse.getCall();
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GetRefurbsResponse.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(GetRefurbsResponse.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                            this.L$2 = httpClient;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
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
                            this.label = 3;
                            objBodyNullable = call.bodyNullable(typeInfo, this);
                            if (objBodyNullable != coroutine_suspended) {
                                autoCloseable = httpClient;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable2;
                            throw th;
                        }
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    autoCloseable = (AutoCloseable) this.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        httpClient = autoCloseable;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            AutoCloseableKt.closeFinally(httpClient, th);
                            throw th4;
                        }
                    }
                }
                if (objBodyNullable != null) {
                    GetRefurbsResponse getRefurbsResponse = (GetRefurbsResponse) objBodyNullable;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    return getRefurbsResponse;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetRefurbsResponse");
                HttpClient httpClient4 = httpClient;
                String str4 = TLValuationService.this.getBaseUrl() + "/estimating/v1/";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str4);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getRefurbishments$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TLValuationService.C09282.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
                    }
                });
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpClientNewHttpClient);
                this.L$2 = httpClient;
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str4);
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
                this.label = 2;
                objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    i = 0;
                    str2 = str;
                    closeable = httpClientNewHttpClient;
                    httpClient2 = httpClient4;
                    i2 = 0;
                    HttpResponse httpResponse2 = (HttpResponse) objExecute;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(GetRefurbsResponse.class);
                    kTypeTypeOf = Reflection.typeOf(GetRefurbsResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                    this.L$2 = httpClient;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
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
                    this.label = 3;
                    objBodyNullable = call2.bodyNullable(typeInfo2, this);
                    if (objBodyNullable != coroutine_suspended) {
                        autoCloseable = httpClient;
                        if (objBodyNullable != null) {
                            GetRefurbsResponse getRefurbsResponse2 = (GetRefurbsResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return getRefurbsResponse2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetRefurbsResponse");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
            str = (String) objOpenEaasSession;
            httpClientNewHttpClient = TLValuationService.this.newHttpClient();
            httpClient = httpClientNewHttpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "refurbs"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object getRefurbishments(Continuation<? super GetRefurbsResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09282(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$setRefurbishments$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$setRefurbishments$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {211, 343, 226}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$put$iv", "urlString$iv", "$completion$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$setRefurbishments$2$1", "$i$f$put", "$i$f$put", "$i$f$request", "sessionId"}, nl = {213, 342, 227}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0"}, v = 2)
    static final class C09352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SetRefurbsRequest $request;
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
        C09352(SetRefurbsRequest setRefurbsRequest, Continuation<? super C09352> continuation) {
            super(2, continuation);
            this.$request = setRefurbsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09352(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0186, code lost:
        
            if (r13.this$0.getEaasService().saveSession(false, r13) == r0) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 404
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.C09352.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "refurbs"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object setRefurbishments(SetRefurbsRequest setRefurbsRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09352(setRefurbsRequest, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getConditions$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetConditionsResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getConditions$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {230, TypedValues.AttributesType.TYPE_PATH_ROTATE, TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$getConditions$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sessionId", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationService$getConditions$2$response$1", "$i$f$body"}, nl = {232, 315, 241}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetConditionsResponse>, Object> {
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

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetConditionsResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:38:0x01a3 A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x01a3, B:41:0x01a9, B:42:0x01b0), top: B:53:0x002d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x01a9 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x01a3, B:41:0x01a9, B:42:0x01b0), top: B:53:0x002d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objOpenEaasSession;
            final String str;
            HttpClient httpClientNewHttpClient;
            HttpClient httpClient;
            Object objExecute;
            int i;
            String str2;
            Closeable closeable;
            HttpClient httpClient2;
            int i2;
            KType kTypeTypeOf;
            Object objBodyNullable;
            AutoCloseable autoCloseable;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objOpenEaasSession = TLValuationService.this.openEaasSession(this);
                    if (objOpenEaasSession != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objOpenEaasSession = obj;
                } else {
                    if (i3 == 2) {
                        int i4 = this.I$1;
                        int i5 = this.I$0;
                        HttpClient httpClient3 = (HttpClient) this.L$3;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                        Closeable closeable2 = (Closeable) this.L$1;
                        String str3 = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            str2 = str3;
                            closeable = closeable2;
                            httpClient2 = httpClient3;
                            httpClient = autoCloseable2;
                            i2 = i5;
                            i = i4;
                            objExecute = obj;
                            HttpResponse httpResponse = (HttpResponse) objExecute;
                            HttpClientCall call = httpResponse.getCall();
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GetConditionsResponse.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(GetConditionsResponse.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                            this.L$2 = httpClient;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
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
                            this.label = 3;
                            objBodyNullable = call.bodyNullable(typeInfo, this);
                            if (objBodyNullable != coroutine_suspended) {
                                autoCloseable = httpClient;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable2;
                            throw th;
                        }
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    autoCloseable = (AutoCloseable) this.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        httpClient = autoCloseable;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            AutoCloseableKt.closeFinally(httpClient, th);
                            throw th4;
                        }
                    }
                }
                if (objBodyNullable != null) {
                    GetConditionsResponse getConditionsResponse = (GetConditionsResponse) objBodyNullable;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    return getConditionsResponse;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetConditionsResponse");
                HttpClient httpClient4 = httpClient;
                String str4 = TLValuationService.this.getBaseUrl() + "/estimating/v1/";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str4);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getConditions$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TLValuationService.AnonymousClass2.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
                    }
                });
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpClientNewHttpClient);
                this.L$2 = httpClient;
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str4);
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
                this.label = 2;
                objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    i = 0;
                    str2 = str;
                    closeable = httpClientNewHttpClient;
                    httpClient2 = httpClient4;
                    i2 = 0;
                    HttpResponse httpResponse2 = (HttpResponse) objExecute;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(GetConditionsResponse.class);
                    kTypeTypeOf = Reflection.typeOf(GetConditionsResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                    this.L$2 = httpClient;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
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
                    this.label = 3;
                    objBodyNullable = call2.bodyNullable(typeInfo2, this);
                    if (objBodyNullable != coroutine_suspended) {
                        autoCloseable = httpClient;
                        if (objBodyNullable != null) {
                            GetConditionsResponse getConditionsResponse2 = (GetConditionsResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return getConditionsResponse2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetConditionsResponse");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
            str = (String) objOpenEaasSession;
            httpClientNewHttpClient = TLValuationService.this.newHttpClient();
            httpClient = httpClientNewHttpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "conditions"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object getConditions(Continuation<? super GetConditionsResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$setConditions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$setConditions$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {248, 343, 263}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$put$iv", "urlString$iv", "$completion$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$setConditions$2$1", "$i$f$put", "$i$f$put", "$i$f$request", "sessionId"}, nl = {250, 342, 264}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0"}, v = 2)
    static final class C09342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SetConditionsRequest $request;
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
        C09342(SetConditionsRequest setConditionsRequest, Continuation<? super C09342> continuation) {
            super(2, continuation);
            this.$request = setConditionsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09342(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0186, code lost:
        
            if (r13.this$0.getEaasService().saveSession(false, r13) == r0) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 404
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.C09342.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "conditions"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object setConditions(SetConditionsRequest setConditionsRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09342(setConditionsRequest, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$setValuationData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$setValuationData$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {267, 343, 282}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$put$iv", "urlString$iv", "$completion$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$setValuationData$2$1", "$i$f$put", "$i$f$put", "$i$f$request", "sessionId"}, nl = {269, 342, 283}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0"}, v = 2)
    static final class C09362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ValuationRequest $request;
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
        C09362(ValuationRequest valuationRequest, Continuation<? super C09362> continuation) {
            super(2, continuation);
            this.$request = valuationRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09362(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0186, code lost:
        
            if (r13.this$0.getEaasService().saveSession(false, r13) == r0) goto L42;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 404
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService.C09362.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "valuation"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object setValuationData(ValuationRequest valuationRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09362(valuationRequest, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationData$2", f = "TLValuationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {286, TypedValues.AttributesType.TYPE_PATH_ROTATE, TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationService$getValuationData$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sessionId", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationService$getValuationData$2$response$1", "$i$f$body"}, nl = {288, 315, 297}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class C09292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ValuationResponse>, Object> {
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

        C09292(Continuation<? super C09292> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09292(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ValuationResponse> continuation) {
            return ((C09292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01a0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objOpenEaasSession;
            final String str;
            HttpClient httpClientNewHttpClient;
            HttpClient httpClient;
            Object objExecute;
            int i;
            String str2;
            Closeable closeable;
            HttpClient httpClient2;
            int i2;
            KType kTypeNullableTypeOf;
            Object objBodyNullable;
            AutoCloseable autoCloseable;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objOpenEaasSession = TLValuationService.this.openEaasSession(this);
                    if (objOpenEaasSession != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        autoCloseable = (AutoCloseable) this.L$2;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objBodyNullable = obj;
                            ValuationResponse valuationResponse = (ValuationResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return valuationResponse;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AutoCloseableKt.closeFinally(httpClient, th);
                                throw th3;
                            }
                        }
                    }
                    int i4 = this.I$1;
                    int i5 = this.I$0;
                    HttpClient httpClient3 = (HttpClient) this.L$3;
                    AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                    Closeable closeable2 = (Closeable) this.L$1;
                    String str3 = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        str2 = str3;
                        closeable = closeable2;
                        httpClient2 = httpClient3;
                        httpClient = autoCloseable2;
                        i2 = i5;
                        i = i4;
                        objExecute = obj;
                        HttpResponse httpResponse = (HttpResponse) objExecute;
                        HttpClientCall call = httpResponse.getCall();
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ValuationResponse.class);
                        try {
                            kTypeNullableTypeOf = Reflection.nullableTypeOf(ValuationResponse.class);
                        } catch (Throwable unused) {
                            kTypeNullableTypeOf = null;
                        }
                        TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeNullableTypeOf);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                        this.L$2 = httpClient;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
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
                        this.label = 3;
                        objBodyNullable = call.bodyNullable(typeInfo, this);
                        if (objBodyNullable != coroutine_suspended) {
                            autoCloseable = httpClient;
                            ValuationResponse valuationResponse2 = (ValuationResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return valuationResponse2;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th4) {
                        th = th4;
                        httpClient = autoCloseable2;
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
                objOpenEaasSession = obj;
                HttpClient httpClient4 = httpClient;
                String str4 = TLValuationService.this.getBaseUrl() + "/estimating/v1/";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str4);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$getValuationData$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TLValuationService.C09292.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
                    }
                });
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpClientNewHttpClient);
                this.L$2 = httpClient;
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str4);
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
                this.label = 2;
                objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    i = 0;
                    str2 = str;
                    closeable = httpClientNewHttpClient;
                    httpClient2 = httpClient4;
                    i2 = 0;
                    HttpResponse httpResponse2 = (HttpResponse) objExecute;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ValuationResponse.class);
                    kTypeNullableTypeOf = Reflection.nullableTypeOf(ValuationResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeNullableTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
                    this.L$2 = httpClient;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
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
                    this.label = 3;
                    objBodyNullable = call2.bodyNullable(typeInfo2, this);
                    if (objBodyNullable != coroutine_suspended) {
                        autoCloseable = httpClient;
                        ValuationResponse valuationResponse3 = (ValuationResponse) objBodyNullable;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        return valuationResponse3;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
            str = (String) objOpenEaasSession;
            httpClientNewHttpClient = TLValuationService.this.newHttpClient();
            httpClient = httpClientNewHttpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "valuation"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object getValuationData(Continuation<? super ValuationResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09292(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$saveSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService$saveSession$2", f = "TLValuationService.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, nl = {305}, s = {}, v = 2)
    static final class C09332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $overrideLock;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09332(boolean z, Continuation<? super C09332> continuation) {
            super(2, continuation);
            this.$overrideLock = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationService.this.new C09332(this.$overrideLock, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TLValuationService.this.getEaasService().saveSession(this.$overrideLock, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService
    public Object saveSession(boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09332(z, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
