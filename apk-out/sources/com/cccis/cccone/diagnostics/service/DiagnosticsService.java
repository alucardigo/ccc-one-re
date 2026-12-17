package com.cccis.cccone.diagnostics.service;

import com.cccis.cccone.domainObjects.rfcloud.ApiResult;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanRecentResponse;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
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
import io.ktor.http.ParametersBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.util.reflect.TypeInfo;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: DiagnosticsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006JD\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/diagnostics/service/DiagnosticsService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "baseUrl", "", "getDiagnosticsScansAsync", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "repairFacilityID", "", "phaseFlag", "typeFlag", "assignedToUser", "", "searchTerms", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDiagnosticsScanReportAsync", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", DiagnosticScanReportActivity.reportIdKey, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "diagnostics"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsService extends DataServiceBase implements IDiagnosticsService {
    private final String baseUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsService(IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.baseUrl = environmentSettingsService.getSelectedEnvironment().getUrl();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.diagnostics.service.DiagnosticsService$getDiagnosticsScansAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticsService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.diagnostics.service.DiagnosticsService$getDiagnosticsScansAsync$2", f = "DiagnosticsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {120, 121}, m = "invokeSuspend", n = {"httpClient", "trimmedTerms", "termsParameter", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-DiagnosticsService$getDiagnosticsScansAsync$2$apiResponse$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "trimmedTerms", "termsParameter", "$this$use$iv", "httpClient", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-DiagnosticsService$getDiagnosticsScansAsync$2$apiResponse$1", "$i$f$body"}, nl = {119, 58}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"}, v = 2)
    static final class C08522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends DiagnosticSearchResult>>, Object> {
        final /* synthetic */ Boolean $assignedToUser;
        final /* synthetic */ Integer $phaseFlag;
        final /* synthetic */ int $repairFacilityID;
        final /* synthetic */ String $searchTerms;
        final /* synthetic */ Integer $typeFlag;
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
        Object L$13;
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
        C08522(String str, int i, Integer num, Integer num2, Boolean bool, Continuation<? super C08522> continuation) {
            super(2, continuation);
            this.$searchTerms = str;
            this.$repairFacilityID = i;
            this.$phaseFlag = num;
            this.$typeFlag = num2;
            this.$assignedToUser = bool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticsService.this.new C08522(this.$searchTerms, this.$repairFacilityID, this.$phaseFlag, this.$typeFlag, this.$assignedToUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends DiagnosticSearchResult>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<DiagnosticSearchResult>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<DiagnosticSearchResult>> continuation) {
            return ((C08522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0219 A[Catch: all -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x003a, blocks: (B:7:0x0033, B:54:0x0219, B:71:0x026b, B:72:0x0272), top: B:94:0x0033 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0225 A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:56:0x021c, B:58:0x0225, B:61:0x0233, B:62:0x0243, B:63:0x0244, B:65:0x024c, B:69:0x0255, B:70:0x026a, B:79:0x027c, B:80:0x027f, B:19:0x0094, B:21:0x009c, B:22:0x00a4, B:24:0x00bc, B:26:0x00c3, B:28:0x00d0, B:30:0x00d5, B:35:0x00e1, B:23:0x00ad, B:77:0x027a), top: B:85:0x000d, inners: #6 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0231  */
        /* JADX WARN: Code duplicated, block: B:63:0x0244 A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:56:0x021c, B:58:0x0225, B:61:0x0233, B:62:0x0243, B:63:0x0244, B:65:0x024c, B:69:0x0255, B:70:0x026a, B:79:0x027c, B:80:0x027f, B:19:0x0094, B:21:0x009c, B:22:0x00a4, B:24:0x00bc, B:26:0x00c3, B:28:0x00d0, B:30:0x00d5, B:35:0x00e1, B:23:0x00ad, B:77:0x027a), top: B:85:0x000d, inners: #6 }] */
        /* JADX WARN: Code duplicated, block: B:65:0x024c A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:56:0x021c, B:58:0x0225, B:61:0x0233, B:62:0x0243, B:63:0x0244, B:65:0x024c, B:69:0x0255, B:70:0x026a, B:79:0x027c, B:80:0x027f, B:19:0x0094, B:21:0x009c, B:22:0x00a4, B:24:0x00bc, B:26:0x00c3, B:28:0x00d0, B:30:0x00d5, B:35:0x00e1, B:23:0x00ad, B:77:0x027a), top: B:85:0x000d, inners: #6 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0251  */
        /* JADX WARN: Code duplicated, block: B:68:0x0254 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:69:0x0255 A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:56:0x021c, B:58:0x0225, B:61:0x0233, B:62:0x0243, B:63:0x0244, B:65:0x024c, B:69:0x0255, B:70:0x026a, B:79:0x027c, B:80:0x027f, B:19:0x0094, B:21:0x009c, B:22:0x00a4, B:24:0x00bc, B:26:0x00c3, B:28:0x00d0, B:30:0x00d5, B:35:0x00e1, B:23:0x00ad, B:77:0x027a), top: B:85:0x000d, inners: #6 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x026b A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #5 {all -> 0x003a, blocks: (B:7:0x0033, B:54:0x0219, B:71:0x026b, B:72:0x0272), top: B:94:0x0033 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:69:0x0255, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws DiagnosticServiceError {
            Scope rootScope;
            Class<HttpClient> cls;
            HttpClient httpClient;
            String string;
            HttpClient httpClient2;
            AutoCloseable autoCloseable;
            Object objExecute;
            HttpClient httpClient3;
            String str;
            int i;
            int i2;
            Throwable th;
            AutoCloseable autoCloseable2;
            HttpResponse httpResponse;
            HttpResponse httpResponse2;
            KType kTypeTypeOf;
            Object objBodyNullable;
            ApiResult apiResult;
            DiagnosticsScanRecentResponse diagnosticsScanRecentResponse;
            List<DiagnosticSearchResult> searchResults;
            String errorMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                try {
                    try {
                        if (i3 == 0) {
                            ResultKt.throwOnFailure(obj);
                            KoinComponent koinComponent = DiagnosticsService.this;
                            if (koinComponent instanceof KoinScopeComponent) {
                                rootScope = ((KoinScopeComponent) koinComponent).getScope();
                                cls = HttpClient.class;
                            } else {
                                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                                cls = HttpClient.class;
                            }
                            httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                            String str2 = this.$searchTerms;
                            string = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
                            String str3 = string;
                            final String str4 = (str3 == null || str3.length() == 0) ? null : string;
                            httpClient2 = httpClient;
                            DiagnosticsService diagnosticsService = DiagnosticsService.this;
                            final int i4 = this.$repairFacilityID;
                            final Integer num = this.$phaseFlag;
                            final Integer num2 = this.$typeFlag;
                            final Boolean bool = this.$assignedToUser;
                            HttpClient httpClient4 = httpClient2;
                            try {
                                HttpClient httpClient5 = httpClient4;
                                String str5 = diagnosticsService.baseUrl + "/api/rfmobile/scans";
                                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                                HttpRequestKt.url(httpRequestBuilder, str5);
                                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                                autoCloseable = httpClient4;
                                try {
                                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.diagnostics.service.DiagnosticsService$getDiagnosticsScansAsync$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            return DiagnosticsService.C08522.invokeSuspend$lambda$0$0$0(i4, num, num2, bool, str4, (URLBuilder) obj2, (URLBuilder) obj3);
                                        }
                                    });
                                    httpRequestBuilder.setMethod(HttpMethod.Get);
                                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient5);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(string);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                                    this.L$4 = autoCloseable;
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient5);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(httpClient5);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(this);
                                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient5);
                                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient5);
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(httpClient5);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                                    this.I$0 = 0;
                                    this.I$1 = 0;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.I$4 = 0;
                                    this.I$5 = 0;
                                    this.label = 1;
                                    objExecute = httpStatement.execute(this);
                                    if (objExecute != coroutine_suspended) {
                                        httpClient3 = httpClient5;
                                        str = str4;
                                        i = 0;
                                        i2 = 0;
                                    }
                                    return coroutine_suspended;
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    autoCloseable2 = autoCloseable;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                autoCloseable = httpClient4;
                                th = th;
                                autoCloseable2 = autoCloseable;
                                throw th;
                            }
                        }
                        if (i3 == 1) {
                            int i5 = this.I$1;
                            int i6 = this.I$0;
                            httpClient3 = (HttpClient) this.L$5;
                            AutoCloseable autoCloseable3 = (AutoCloseable) this.L$4;
                            httpClient2 = (Closeable) this.L$3;
                            str = (String) this.L$2;
                            string = (String) this.L$1;
                            httpClient = (HttpClient) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                i = i5;
                                i2 = i6;
                                autoCloseable = autoCloseable3;
                                objExecute = obj;
                            } catch (Throwable th4) {
                                th = th4;
                                autoCloseable2 = autoCloseable3;
                            }
                        } else {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            autoCloseable2 = (AutoCloseable) this.L$4;
                            try {
                                ResultKt.throwOnFailure(obj);
                                objBodyNullable = obj;
                                if (objBodyNullable != null) {
                                    apiResult = (ApiResult) objBodyNullable;
                                    AutoCloseableKt.closeFinally(autoCloseable2, null);
                                    if (apiResult.getHasError()) {
                                        errorMessage = apiResult.getErrorMessage();
                                        if (errorMessage == null) {
                                            errorMessage = "Unknown error";
                                        }
                                        throw new DiagnosticServiceError("An error occurred while getting Diagnostics Scans", new CCCBusinessLogicException(errorMessage, apiResult.getErrorCode(), null, 4, null));
                                    }
                                    diagnosticsScanRecentResponse = (DiagnosticsScanRecentResponse) apiResult.getResponse();
                                    if (diagnosticsScanRecentResponse != null) {
                                        searchResults = diagnosticsScanRecentResponse.getSearchResults();
                                    } else {
                                        searchResults = null;
                                    }
                                    if (searchResults != null) {
                                        return searchResults;
                                    }
                                    throw new DiagnosticServiceError("no diagnostic scans returned for repairFacilityId " + this.$repairFacilityID, null, 2, null);
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.domainObjects.rfcloud.ApiResult<com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanRecentResponse>");
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                        try {
                            throw th;
                        } catch (Throwable th6) {
                            AutoCloseableKt.closeFinally(autoCloseable2, th);
                            throw th6;
                        }
                        kTypeTypeOf = Reflection.typeOf(ApiResult.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(DiagnosticsScanRecentResponse.class)));
                    } catch (Throwable unused) {
                        kTypeTypeOf = null;
                    }
                    httpResponse2 = httpResponse;
                } catch (Throwable unused2) {
                    httpResponse2 = httpResponse;
                }
                httpResponse = (HttpResponse) objExecute;
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ApiResult.class);
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                this.L$1 = SpillingKt.nullOutSpilledVariable(string);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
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
                this.L$13 = null;
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = 0;
                this.label = 2;
                objBodyNullable = call.bodyNullable(typeInfo, this);
                if (objBodyNullable != coroutine_suspended) {
                    autoCloseable2 = autoCloseable;
                    if (objBodyNullable != null) {
                        apiResult = (ApiResult) objBodyNullable;
                        AutoCloseableKt.closeFinally(autoCloseable2, null);
                        if (apiResult.getHasError()) {
                            errorMessage = apiResult.getErrorMessage();
                            if (errorMessage == null) {
                                errorMessage = "Unknown error";
                            }
                            throw new DiagnosticServiceError("An error occurred while getting Diagnostics Scans", new CCCBusinessLogicException(errorMessage, apiResult.getErrorCode(), null, 4, null));
                        }
                        diagnosticsScanRecentResponse = (DiagnosticsScanRecentResponse) apiResult.getResponse();
                        if (diagnosticsScanRecentResponse != null) {
                            searchResults = diagnosticsScanRecentResponse.getSearchResults();
                        } else {
                            searchResults = null;
                        }
                        if (searchResults != null) {
                            return searchResults;
                        }
                        throw new DiagnosticServiceError("no diagnostic scans returned for repairFacilityId " + this.$repairFacilityID, null, 2, null);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.domainObjects.rfcloud.ApiResult<com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanRecentResponse>");
                }
                return coroutine_suspended;
            } catch (Exception e) {
                throw new DiagnosticServiceError("Failed to get diagnostic scans", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, Integer num, Integer num2, Boolean bool, String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            uRLBuilder.getParameters().append("repairFacilityID", String.valueOf(i));
            uRLBuilder.getParameters().append("phaseFlags", String.valueOf(num));
            uRLBuilder.getParameters().append("typeFlags", String.valueOf(num2));
            uRLBuilder.getParameters().append("assignedToUser", String.valueOf(bool));
            ParametersBuilder parameters = uRLBuilder.getParameters();
            if (str == null) {
                str = "";
            }
            parameters.append("searchTerms", str);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.diagnostics.service.IDiagnosticsService
    public Object getDiagnosticsScansAsync(int i, Integer num, Integer num2, Boolean bool, String str, Continuation<? super List<DiagnosticSearchResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08522(str, i, num, num2, bool, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.diagnostics.service.DiagnosticsService$getDiagnosticsScanReportAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: DiagnosticsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.diagnostics.service.DiagnosticsService$getDiagnosticsScanReportAsync$2", f = "DiagnosticsService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {120, 121}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-DiagnosticsService$getDiagnosticsScanReportAsync$2$apiResponse$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "$this$use$iv", "httpClient", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-DiagnosticsService$getDiagnosticsScanReportAsync$2$apiResponse$1", "$i$f$body"}, nl = {119, 85}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiagnosticsScanReport>, Object> {
        final /* synthetic */ int $reportId;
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
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$reportId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticsService.this.new AnonymousClass2(this.$reportId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DiagnosticsScanReport> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x01bb A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:7:0x002e, B:38:0x01bb, B:53:0x0207, B:54:0x020e), top: B:66:0x002e }] */
        /* JADX WARN: Code duplicated, block: B:42:0x01c7 A[Catch: Exception -> 0x0215, TryCatch #3 {Exception -> 0x0215, blocks: (B:40:0x01be, B:42:0x01c7, B:44:0x01cf, B:45:0x01dd, B:46:0x01e2, B:47:0x01e3, B:49:0x01e9, B:51:0x01f1, B:52:0x0206, B:57:0x0211, B:58:0x0214, B:19:0x0086, B:21:0x008e, B:22:0x0096, B:24:0x00ae, B:23:0x009f, B:55:0x020f), top: B:67:0x0010, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x01cf A[Catch: Exception -> 0x0215, TryCatch #3 {Exception -> 0x0215, blocks: (B:40:0x01be, B:42:0x01c7, B:44:0x01cf, B:45:0x01dd, B:46:0x01e2, B:47:0x01e3, B:49:0x01e9, B:51:0x01f1, B:52:0x0206, B:57:0x0211, B:58:0x0214, B:19:0x0086, B:21:0x008e, B:22:0x0096, B:24:0x00ae, B:23:0x009f, B:55:0x020f), top: B:67:0x0010, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x01e3 A[Catch: Exception -> 0x0215, TryCatch #3 {Exception -> 0x0215, blocks: (B:40:0x01be, B:42:0x01c7, B:44:0x01cf, B:45:0x01dd, B:46:0x01e2, B:47:0x01e3, B:49:0x01e9, B:51:0x01f1, B:52:0x0206, B:57:0x0211, B:58:0x0214, B:19:0x0086, B:21:0x008e, B:22:0x0096, B:24:0x00ae, B:23:0x009f, B:55:0x020f), top: B:67:0x0010, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01e9 A[Catch: Exception -> 0x0215, TryCatch #3 {Exception -> 0x0215, blocks: (B:40:0x01be, B:42:0x01c7, B:44:0x01cf, B:45:0x01dd, B:46:0x01e2, B:47:0x01e3, B:49:0x01e9, B:51:0x01f1, B:52:0x0206, B:57:0x0211, B:58:0x0214, B:19:0x0086, B:21:0x008e, B:22:0x0096, B:24:0x00ae, B:23:0x009f, B:55:0x020f), top: B:67:0x0010, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01f1 A[Catch: Exception -> 0x0215, TryCatch #3 {Exception -> 0x0215, blocks: (B:40:0x01be, B:42:0x01c7, B:44:0x01cf, B:45:0x01dd, B:46:0x01e2, B:47:0x01e3, B:49:0x01e9, B:51:0x01f1, B:52:0x0206, B:57:0x0211, B:58:0x0214, B:19:0x0086, B:21:0x008e, B:22:0x0096, B:24:0x00ae, B:23:0x009f, B:55:0x020f), top: B:67:0x0010, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x0207 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #2 {all -> 0x0035, blocks: (B:7:0x002e, B:38:0x01bb, B:53:0x0207, B:54:0x020e), top: B:66:0x002e }] */
        /* JADX WARN: Instruction removed from duplicated block: B:44:0x01cf, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:51:0x01f1, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws DiagnosticServiceError {
            Throwable th;
            AutoCloseable autoCloseable;
            Scope rootScope;
            Class<HttpClient> cls;
            HttpClient httpClient;
            HttpClient httpClient2;
            HttpClient httpClient3;
            Object objExecute;
            int i;
            int i2;
            HttpClient httpClient4;
            KType kTypeTypeOf;
            Object objBodyNullable;
            ApiResult apiResult;
            String errorMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                try {
                    try {
                        if (i3 == 0) {
                            ResultKt.throwOnFailure(obj);
                            KoinComponent koinComponent = DiagnosticsService.this;
                            if (koinComponent instanceof KoinScopeComponent) {
                                rootScope = ((KoinScopeComponent) koinComponent).getScope();
                                cls = HttpClient.class;
                            } else {
                                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                                cls = HttpClient.class;
                            }
                            httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                            httpClient2 = httpClient;
                            DiagnosticsService diagnosticsService = DiagnosticsService.this;
                            final int i4 = this.$reportId;
                            httpClient3 = httpClient2;
                            HttpClient httpClient5 = httpClient3;
                            String str = diagnosticsService.baseUrl + "/api/rfmobile/scans/";
                            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                            HttpRequestKt.url(httpRequestBuilder, str);
                            HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                            httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.diagnostics.service.DiagnosticsService$getDiagnosticsScanReportAsync$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return DiagnosticsService.AnonymousClass2.invokeSuspend$lambda$0$0$0(i4, (URLBuilder) obj2, (URLBuilder) obj3);
                                }
                            });
                            httpRequestBuilder.setMethod(HttpMethod.Get);
                            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient5);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$2 = httpClient3;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                            this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient5);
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
                                i = 0;
                                i2 = 0;
                                httpClient4 = httpClient5;
                            }
                            return coroutine_suspended;
                        }
                        if (i3 == 1) {
                            int i5 = this.I$1;
                            int i6 = this.I$0;
                            httpClient4 = (HttpClient) this.L$3;
                            httpClient3 = (AutoCloseable) this.L$2;
                            httpClient2 = (Closeable) this.L$1;
                            httpClient = (HttpClient) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            i2 = i6;
                            i = i5;
                            objExecute = obj;
                        } else {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            autoCloseable = (AutoCloseable) this.L$2;
                            try {
                                ResultKt.throwOnFailure(obj);
                                objBodyNullable = obj;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    AutoCloseableKt.closeFinally(autoCloseable, th);
                                    throw th3;
                                }
                            }
                        }
                        if (objBodyNullable != null) {
                            apiResult = (ApiResult) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            if (apiResult.getHasError()) {
                                errorMessage = apiResult.getErrorMessage();
                                if (errorMessage == null) {
                                    errorMessage = "An error occurred while getting Diagnostics Report by report-id: " + this.$reportId;
                                }
                                throw new DiagnosticServiceError(errorMessage, null, 2, null);
                            }
                            if (apiResult.getResponse() != null) {
                                Object response = apiResult.getResponse();
                                Intrinsics.checkNotNull(response);
                                return response;
                            }
                            throw new DiagnosticServiceError("no diagnostic report returned for report-id " + this.$reportId, null, 2, null);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.domainObjects.rfcloud.ApiResult<com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport>");
                        kTypeTypeOf = Reflection.typeOf(ApiResult.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(DiagnosticsScanReport.class)));
                    } catch (Throwable unused) {
                        kTypeTypeOf = null;
                    }
                    HttpResponse httpResponse = (HttpResponse) objExecute;
                    HttpClientCall call = httpResponse.getCall();
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ApiResult.class);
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
                    objBodyNullable = call.bodyNullable(typeInfo, this);
                    if (objBodyNullable != coroutine_suspended) {
                        autoCloseable = httpClient3;
                        if (objBodyNullable != null) {
                            apiResult = (ApiResult) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            if (apiResult.getHasError()) {
                                errorMessage = apiResult.getErrorMessage();
                                if (errorMessage == null) {
                                    errorMessage = "An error occurred while getting Diagnostics Report by report-id: " + this.$reportId;
                                }
                                throw new DiagnosticServiceError(errorMessage, null, 2, null);
                            }
                            if (apiResult.getResponse() != null) {
                                Object response2 = apiResult.getResponse();
                                Intrinsics.checkNotNull(response2);
                                return response2;
                            }
                            throw new DiagnosticServiceError("no diagnostic report returned for report-id " + this.$reportId, null, 2, null);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.domainObjects.rfcloud.ApiResult<com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport>");
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    throw new DiagnosticServiceError("Failed to get diagnostic scan report", e);
                }
            } catch (Throwable th4) {
                th = th4;
                autoCloseable = httpClient3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{String.valueOf(i)}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.diagnostics.service.IDiagnosticsService
    public Object getDiagnosticsScanReportAsync(int i, Continuation<? super DiagnosticsScanReport> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
    }
}
