package com.cccis.cccone.rfmobilex.tlvaluation.service;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationProfilesResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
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
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* JADX INFO: compiled from: TLValuationOfficeConfigService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016J\u001e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/service/TLValuationOfficeConfigService;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "tlValuationService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "baseUrl", "", "configs", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;", "currentConfig", "getCurrentConfig", "onCurrentValuationOfficeChanged", "valuationOfficeId", "workfileId", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationOfficeProfiles", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationProfilesResponse;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConditionSettings", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "request", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationOfficeConfigService extends DataServiceBase implements ITLValuationOfficeConfigService {
    private final String baseUrl;
    private List<ValuationOfficeConfig> configs;
    private ValuationOfficeConfig currentConfig;
    private final ITLValuationService tlValuationService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$onCurrentValuationOfficeChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationOfficeConfigService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService", f = "TLValuationOfficeConfigService.kt", i = {0, 0, 0}, l = {70}, m = "onCurrentValuationOfficeChanged", n = {"valuationOfficeId", "config", "workfileId"}, nl = {73}, s = {"L$0", "L$1", "J$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationOfficeConfigService.this.onCurrentValuationOfficeChanged(null, 0L, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TLValuationOfficeConfigService(ITLValuationService tlValuationService, IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(tlValuationService, "tlValuationService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.tlValuationService = tlValuationService;
        this.baseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
        this.configs = new ArrayList();
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService
    public ValuationOfficeConfig getCurrentConfig() {
        return this.currentConfig;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x012c, please report this as an issue */
    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService
    public Object onCurrentValuationOfficeChanged(String str, long j, Continuation<? super ValuationOfficeConfig> continuation) throws CCCException {
        AnonymousClass1 anonymousClass1;
        Object next;
        ValuationOfficeConfig valuationOfficeConfig;
        Object next2;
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
        Object valuationOfficeProfiles = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(valuationOfficeProfiles);
            Iterator<T> it = this.configs.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ValuationOfficeConfig) next).getTlUserProfile().getUserId(), str));
            ValuationOfficeConfig valuationOfficeConfig2 = (ValuationOfficeConfig) next;
            if (valuationOfficeConfig2 == null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Valuation Office config is not found in cache, retrieving all of them configured for workfile: " + j, null, 2, null);
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(valuationOfficeConfig2);
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                valuationOfficeProfiles = getValuationOfficeProfiles(j, anonymousClass1);
                if (valuationOfficeProfiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.currentConfig = valuationOfficeConfig2;
            }
            valuationOfficeConfig = this.currentConfig;
            if (valuationOfficeConfig != null) {
                return valuationOfficeConfig;
            }
            throw new CCCException("Valuation Office configuration is missing for " + str, null, 2, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j2 = anonymousClass1.J$0;
        str = (String) anonymousClass1.L$0;
        ResultKt.throwOnFailure(valuationOfficeProfiles);
        GetValuationProfilesResponse getValuationProfilesResponse = (GetValuationProfilesResponse) valuationOfficeProfiles;
        if (!getValuationProfilesResponse.getTotalLossIds().isEmpty()) {
            this.configs.clear();
            List<ValuationOfficeConfig> list = this.configs;
            List<TotalLossIdResponse> totalLossIds = getValuationProfilesResponse.getTotalLossIds();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(totalLossIds, 10));
            Iterator<T> it2 = totalLossIds.iterator();
            while (it2.hasNext()) {
                arrayList.add(new ValuationOfficeConfig(TLValuationOfficeConfigServiceKt.toTotalLossUserProfile((TotalLossIdResponse) it2.next(), getValuationProfilesResponse.getCompanyCode()), (SearchConditionsDetailResponse) null, 2, (DefaultConstructorMarker) null));
            }
            list.addAll(arrayList);
            Iterator<T> it3 = this.configs.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!Intrinsics.areEqual(((ValuationOfficeConfig) next2).getTlUserProfile().getUserId(), str));
            this.currentConfig = (ValuationOfficeConfig) next2;
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Updated active Valuation Office config to TotalLossId: " + str, null, 2, null);
        }
        valuationOfficeConfig = this.currentConfig;
        if (valuationOfficeConfig != null) {
            return valuationOfficeConfig;
        }
        throw new CCCException("Valuation Office configuration is missing for " + str, null, 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$getValuationOfficeProfiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationOfficeConfigService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationProfilesResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$getValuationOfficeProfiles$2", f = "TLValuationOfficeConfigService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {Token.GENEXPR, Token.METHOD}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationOfficeConfigService$getValuationOfficeProfiles$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "$this$use$iv", "httpClient", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationOfficeConfigService$getValuationOfficeProfiles$2$response$1", "$i$f$body"}, nl = {Token.COMMENT, 108}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class C09262 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetValuationProfilesResponse>, Object> {
        final /* synthetic */ long $workfileId;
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
        C09262(long j, Continuation<? super C09262> continuation) {
            super(2, continuation);
            this.$workfileId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationOfficeConfigService.this.new C09262(this.$workfileId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetValuationProfilesResponse> continuation) {
            return ((C09262) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01a6 A[Catch: all -> 0x002d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x0028, B:36:0x01a6, B:39:0x01ac, B:40:0x01b3), top: B:55:0x0028 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x01ac A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x0028, B:36:0x01a6, B:39:0x01ac, B:40:0x01b3), top: B:55:0x0028 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Scope rootScope;
            HttpClient httpClient;
            HttpClient httpClient2;
            HttpClient httpClient3;
            HttpClient httpClient4;
            int i;
            int i2;
            AutoCloseable autoCloseable;
            KType kTypeTypeOf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    KoinComponent koinComponent = TLValuationOfficeConfigService.this;
                    StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                    if (koinComponent instanceof KoinScopeComponent) {
                        rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    } else {
                        rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    }
                    httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
                    httpClient2 = httpClient;
                    TLValuationOfficeConfigService tLValuationOfficeConfigService = TLValuationOfficeConfigService.this;
                    final long j = this.$workfileId;
                    httpClient3 = httpClient2;
                    try {
                        httpClient4 = httpClient3;
                        String str = tLValuationOfficeConfigService.baseUrl + "/api/valuations/v1/";
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        HttpRequestKt.url(httpRequestBuilder, str);
                        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                        httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$getValuationOfficeProfiles$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return TLValuationOfficeConfigService.C09262.invokeSuspend$lambda$0$0$0(j, (URLBuilder) obj2, (URLBuilder) obj3);
                            }
                        });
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
                                GetValuationProfilesResponse getValuationProfilesResponse = (GetValuationProfilesResponse) obj;
                                AutoCloseableKt.closeFinally(autoCloseable, null);
                                return getValuationProfilesResponse;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationProfilesResponse");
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
                kTypeTypeOf = Reflection.typeOf(GetValuationProfilesResponse.class);
            } catch (Throwable unused) {
                kTypeTypeOf = null;
            }
            HttpResponse httpResponse = (HttpResponse) obj;
            HttpClientCall call = httpResponse.getCall();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GetValuationProfilesResponse.class);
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
                    GetValuationProfilesResponse getValuationProfilesResponse2 = (GetValuationProfilesResponse) obj;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    return getValuationProfilesResponse2;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationProfilesResponse");
            }
            return coroutine_suspended;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(long j, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"valuations-profiles", "workfiles", String.valueOf(j)}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService
    public Object getValuationOfficeProfiles(long j, Continuation<? super GetValuationProfilesResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09262(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$getConditionSettings$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationOfficeConfigService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$getConditionSettings$2", f = "TLValuationOfficeConfigService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {193, 194}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-TLValuationOfficeConfigService$getConditionSettings$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-TLValuationOfficeConfigService$getConditionSettings$2$response$1", "$i$f$body"}, nl = {192, 129}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SearchConditionsDetailResponse>, Object> {
        final /* synthetic */ SearchConditionsDetailRequest $request;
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
        AnonymousClass2(SearchConditionsDetailRequest searchConditionsDetailRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = searchConditionsDetailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationOfficeConfigService.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SearchConditionsDetailResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x01ed A[Catch: all -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:52:0x01ed, B:59:0x0222, B:60:0x0229), top: B:67:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:55:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:56:0x0200  */
        /* JADX WARN: Code duplicated, block: B:59:0x0222 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x002a, B:52:0x01ed, B:59:0x0222, B:60:0x0229), top: B:67:0x002a }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            HttpClient httpClient;
            KType kTypeTypeOf;
            Object objExecute;
            int i;
            HttpClient httpClient2;
            Closeable closeable;
            HttpClient httpClient3;
            int i2;
            KType kTypeTypeOf2;
            KType kTypeTypeOf3;
            Object objBodyNullable;
            AutoCloseable autoCloseable;
            Throwable th;
            SearchConditionsDetailResponse searchConditionsDetailResponse;
            ValuationOfficeConfig valuationOfficeConfig;
            ValuationOfficeConfig valuationOfficeConfigCopy$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        int i4 = this.I$1;
                        int i5 = this.I$0;
                        HttpClient httpClient4 = (HttpClient) this.L$3;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$2;
                        Closeable closeable2 = (Closeable) this.L$1;
                        HttpClient httpClient5 = (HttpClient) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            httpClient2 = httpClient5;
                            closeable = closeable2;
                            httpClient3 = httpClient4;
                            httpClient = autoCloseable2;
                            i2 = i5;
                            i = i4;
                            objExecute = obj;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable2;
                            throw th;
                        }
                    } else {
                        if (i3 != 2) {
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
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse");
                    }
                    searchConditionsDetailResponse = (SearchConditionsDetailResponse) objBodyNullable;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    TLValuationOfficeConfigService tLValuationOfficeConfigService = TLValuationOfficeConfigService.this;
                    valuationOfficeConfig = tLValuationOfficeConfigService.currentConfig;
                    if (valuationOfficeConfig != null) {
                        valuationOfficeConfigCopy$default = ValuationOfficeConfig.copy$default(valuationOfficeConfig, null, searchConditionsDetailResponse, 1, null);
                    } else {
                        valuationOfficeConfigCopy$default = null;
                    }
                    tLValuationOfficeConfigService.currentConfig = valuationOfficeConfigCopy$default;
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Updated ValuationOffice config with conditions settings for valuation officeId: " + this.$request.getTotalLossId(), null, 2, null);
                    return searchConditionsDetailResponse;
                }
                ResultKt.throwOnFailure(obj);
                KoinComponent koinComponent = TLValuationOfficeConfigService.this;
                HttpClient httpClient6 = (HttpClient) (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(HttpClient.class), QualifierKt.qualifier("OneCore"), null);
                HttpClient httpClient7 = httpClient6;
                TLValuationOfficeConfigService tLValuationOfficeConfigService2 = TLValuationOfficeConfigService.this;
                SearchConditionsDetailRequest searchConditionsDetailRequest = this.$request;
                httpClient = httpClient7;
                try {
                    HttpClient httpClient8 = httpClient;
                    String str = tLValuationOfficeConfigService2.baseUrl + "/api/valuations/v1/";
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    httpRequestBuilder.setMethod(HttpMethod.Post);
                    HttpRequestKt.url(httpRequestBuilder, str);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService$getConditionSettings$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return TLValuationOfficeConfigService.AnonymousClass2.invokeSuspend$lambda$0$0$0((URLBuilder) obj2, (URLBuilder) obj3);
                        }
                    });
                    if (searchConditionsDetailRequest == null) {
                        httpRequestBuilder.setBody(NullBody.INSTANCE);
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SearchConditionsDetailRequest.class);
                        try {
                            kTypeTypeOf2 = Reflection.typeOf(SearchConditionsDetailRequest.class);
                        } catch (Throwable unused) {
                            kTypeTypeOf2 = null;
                        }
                        httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf2));
                    } else if (searchConditionsDetailRequest instanceof OutgoingContent) {
                        httpRequestBuilder.setBody(searchConditionsDetailRequest);
                        httpRequestBuilder.setBodyType(null);
                    } else {
                        httpRequestBuilder.setBody(searchConditionsDetailRequest);
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(SearchConditionsDetailRequest.class);
                        try {
                            kTypeTypeOf = Reflection.typeOf(SearchConditionsDetailRequest.class);
                        } catch (Throwable unused2) {
                            kTypeTypeOf = null;
                        }
                        httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf));
                    }
                    httpRequestBuilder.setMethod(HttpMethod.Post);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient8);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient7);
                    this.L$2 = httpClient;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient8);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient8);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient8);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient8);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
                    this.label = 1;
                    objExecute = httpStatement.execute(this);
                    if (objExecute != coroutine_suspended) {
                        i = 0;
                        httpClient2 = httpClient6;
                        closeable = httpClient7;
                        httpClient3 = httpClient8;
                        i2 = 0;
                    }
                    return coroutine_suspended;
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    throw th;
                }
                kTypeTypeOf3 = Reflection.typeOf(SearchConditionsDetailResponse.class);
            } catch (Throwable unused3) {
                kTypeTypeOf3 = null;
            }
            HttpResponse httpResponse = (HttpResponse) objExecute;
            HttpClientCall call = httpResponse.getCall();
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(SearchConditionsDetailResponse.class);
            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass3, kTypeTypeOf3);
            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(closeable);
            this.L$2 = httpClient;
            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient3);
            this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
            this.L$5 = SpillingKt.nullOutSpilledVariable(this);
            this.L$6 = null;
            this.L$7 = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.I$0 = i2;
            this.I$1 = i;
            this.I$2 = 0;
            this.label = 2;
            objBodyNullable = call.bodyNullable(typeInfo, this);
            if (objBodyNullable != coroutine_suspended) {
                autoCloseable = httpClient;
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse");
                }
                searchConditionsDetailResponse = (SearchConditionsDetailResponse) objBodyNullable;
                AutoCloseableKt.closeFinally(autoCloseable, null);
                TLValuationOfficeConfigService tLValuationOfficeConfigService3 = TLValuationOfficeConfigService.this;
                valuationOfficeConfig = tLValuationOfficeConfigService3.currentConfig;
                if (valuationOfficeConfig != null) {
                    valuationOfficeConfigCopy$default = ValuationOfficeConfig.copy$default(valuationOfficeConfig, null, searchConditionsDetailResponse, 1, null);
                } else {
                    valuationOfficeConfigCopy$default = null;
                }
                tLValuationOfficeConfigService3.currentConfig = valuationOfficeConfigCopy$default;
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Updated ValuationOffice config with conditions settings for valuation officeId: " + this.$request.getTotalLossId(), null, 2, null);
                return searchConditionsDetailResponse;
            }
            return coroutine_suspended;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"conditions", "details"}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService
    public Object getConditionSettings(SearchConditionsDetailRequest searchConditionsDetailRequest, Continuation<? super SearchConditionsDetailResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(searchConditionsDetailRequest, null), continuation);
    }
}
