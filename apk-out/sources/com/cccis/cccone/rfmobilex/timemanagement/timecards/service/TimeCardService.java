package com.cccis.cccone.rfmobilex.timemanagement.timecards.service;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetTimeCardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchCategoryType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimeCardBadRequestResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.PunchErrorReason;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.TimeClockError;
import com.cccis.cccone.xrfmobile.common.exceptions.Exception_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException;
import com.cccis.cccone.xrfmobile.core.time.ISleepResistantTimeSource;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.ClientRequestException;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import java.io.Closeable;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.time.ComparableTimeMark;
import kotlin.time.Instant;
import kotlin.time.TimeMark;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeCardService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020 H\u0002J8\u0010!\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010&H\u0096@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010*\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J&\u0010-\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010.\u001a\u00020&2\u0006\u0010*\u001a\u00020/H\u0096@¢\u0006\u0002\u00100J2\u00101\u001a\u0002H2\"\u0004\b\u0000\u001022\u001c\u00103\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H205\u0012\u0006\u0012\u0004\u0018\u00010604H\u0082@¢\u0006\u0002\u00107J&\u00108\u001a\u0002092\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010:J\u001e\u0010;\u001a\u00020<2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010=\u001a\u00020>H\u0096@¢\u0006\u0002\u0010?J(\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010:J\u001e\u0010B\u001a\u00020C2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010D\u001a\u00020&H\u0096@¢\u0006\u0002\u0010ER\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006F"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/TimeCardService;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "timeManagementBaseUrl", "", "onCoreBaseUrl", "timeSource", "Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "getTimeSource", "()Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "timeSource$delegate", "Lkotlin/Lazy;", "getTimeCardForWorker", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "workerId", "", "userId", "repairFacilityId", "dateTime", "(IIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleBadRequestError", "ex", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCHttpException;", "(Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCHttpException;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeServerDate", "", "dateHeader", "requestStartMark", "Lkotlin/time/TimeMark;", "getPunchCategories", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategoryResponse;", "punchCategoryType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;", "timeCardId", "", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;IILjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "command", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchOut", "timecardPunchId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "(IJLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchCall", "T", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRepairEligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchRepairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResponse;", "request", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "getTimeCard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timecardId", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TimeCardService extends DataServiceBase implements ITimeCardService {
    private final String onCoreBaseUrl;
    private final String timeManagementBaseUrl;

    /* JADX INFO: renamed from: timeSource$delegate, reason: from kotlin metadata */
    private final Lazy timeSource;

    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OvernightState.values().length];
            try {
                iArr[OvernightState.NeedsClockOut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OvernightState.WithinWindow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OvernightState.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$handleBadRequestError$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {161}, m = "handleBadRequestError", n = {"ex", "clientRequestEx", "it", "$this$handleBadRequestError_u24lambda_u240_u240", "workerId", "$i$a$-let-TimeCardService$handleBadRequestError$errorJson$1", "$i$a$-runCatching-TimeCardService$handleBadRequestError$errorJson$1$1"}, nl = {161}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeCardService.this.handleBadRequestError(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService", f = "TimeCardService.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {275, 287}, m = "punchCall", n = {"block", "callStartedAt", "block", "callStartedAt", "ex", "clientRequestEx", "it", "$this$punchCall_u24lambda_u240_u240", "$i$a$-let-TimeCardService$punchCall$errorJson$1", "$i$a$-runCatching-TimeCardService$punchCall$errorJson$1$1"}, nl = {276, 287}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"}, v = 2)
    static final class C09021<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C09021(Continuation<? super C09021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeCardService.this.punchCall(null, this);
        }
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getGeofenceSettings(int i, int i2, int i3, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) throws Exception {
        return getGeofenceSettings$suspendImpl(this, i, i2, i3, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getPunchCategories(int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, Continuation<? super TimecardPunchCategoryResponse> continuation) throws Exception {
        return getPunchCategories$suspendImpl(this, i, punchCategoryType, i2, i3, l, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getRepairEligibility(int i, int i2, int i3, Continuation<? super RepairEligibilityResponse> continuation) throws Exception {
        return getRepairEligibility$suspendImpl(this, i, i2, i3, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getTimeCard(int i, long j, Continuation<? super TimecardResponse> continuation) throws Exception {
        return getTimeCard$suspendImpl(this, i, j, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getTimeCardForWorker(int i, int i2, int i3, String str, Continuation<? super GetTimeCardResponse> continuation) {
        return getTimeCardForWorker$suspendImpl(this, i, i2, i3, str, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object punchIn(int i, PunchInCommand punchInCommand, Continuation<? super PunchInResponse> continuation) throws Exception {
        return punchIn$suspendImpl(this, i, punchInCommand, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object punchOut(int i, long j, PunchOutCommand punchOutCommand, Continuation<? super Unit> continuation) throws Exception {
        return punchOut$suspendImpl(this, i, j, punchOutCommand, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object searchRepairOrders(int i, ROSearchRequest rOSearchRequest, Continuation<? super ROSearchResponse> continuation) throws Exception {
        return searchRepairOrders$suspendImpl(this, i, rOSearchRequest, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeCardService(IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.timeManagementBaseUrl = environmentSettingsService.getSelectedEnvironment().getTimeManagementConfig().getBaseUrl();
        this.onCoreBaseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
        this.timeSource = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeCardService.timeSource_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ISleepResistantTimeSource getTimeSource() {
        return (ISleepResistantTimeSource) this.timeSource.getValue();
    }

    static final ISleepResistantTimeSource timeSource_delegate$lambda$0(TimeCardService timeCardService) {
        Scope rootScope;
        TimeCardService timeCardService2 = timeCardService;
        if (timeCardService2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) timeCardService2).getScope();
        } else {
            rootScope = timeCardService2.getKoin().getScopeRegistry().getRootScope();
        }
        return (ISleepResistantTimeSource) rootScope.get(Reflection.getOrCreateKotlinClass(ISleepResistantTimeSource.class), null, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getTimeCardForWorker$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getTimeCardForWorker$2", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {418, 419, 140}, m = "invokeSuspend", n = {"httpClient", "requestSentAt", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$a$-use-TimeCardService$getTimeCardForWorker$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "requestSentAt", "client", "$this$body$iv", "$completion$iv", "httpResponse", "$i$a$-use-TimeCardService$getTimeCardForWorker$2$response$1", "$i$f$body", "httpClient", "requestSentAt", "ex", "clientRequestEx"}, nl = {417, 124, 144}, s = {"L$0", "L$1", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C09012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetTimeCardResponse>, Object> {
        final /* synthetic */ String $dateTime;
        final /* synthetic */ int $repairFacilityId;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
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
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09012(int i, TimeCardService timeCardService, int i2, String str, int i3, Continuation<? super C09012> continuation) {
            super(2, continuation);
            this.$workerId = i;
            this.this$0 = timeCardService;
            this.$repairFacilityId = i2;
            this.$dateTime = str;
            this.$userId = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09012(this.$workerId, this.this$0, this.$repairFacilityId, this.$dateTime, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetTimeCardResponse> continuation) {
            return ((C09012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x021e  */
        /* JADX WARN: Code duplicated, block: B:40:0x0223 A[Catch: all -> 0x0059, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0059, blocks: (B:12:0x0052, B:40:0x0223, B:45:0x022f, B:46:0x0236), top: B:79:0x0052 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x022f A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #2 {all -> 0x0059, blocks: (B:12:0x0052, B:40:0x0223, B:45:0x022f, B:46:0x0236), top: B:79:0x0052 }] */
        /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.time.ComparableTimeMark] */
        /* JADX WARN: Type inference failed for: r6v3, types: [T, kotlin.time.ComparableTimeMark] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            HttpResponse response;
            Headers headers;
            Scope rootScope;
            HttpClient httpClient;
            Ref.ObjectRef objectRef;
            Throwable th;
            Closeable closeable;
            HttpClient httpClient2;
            Object objExecute;
            HttpClient httpClient3;
            Closeable closeable2;
            Ref.ObjectRef objectRef2;
            TimeCardService timeCardService;
            int i;
            KType kTypeTypeOf;
            Object objBodyNullable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        i = this.I$0;
                        HttpClient httpClient4 = (HttpClient) this.L$4;
                        timeCardService = (TimeCardService) this.L$3;
                        closeable2 = (Closeable) this.L$2;
                        objectRef2 = (Ref.ObjectRef) this.L$1;
                        httpClient3 = (HttpClient) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            httpClient2 = httpClient4;
                            objExecute = obj;
                            HttpResponse httpResponse = (HttpResponse) objExecute;
                            timeCardService.observeServerDate(httpResponse.getHeaders().get("Date"), (TimeMark) objectRef2.element);
                            HttpClientCall call = httpResponse.getCall();
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TimecardResponse.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(TimecardResponse.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient3);
                            this.L$1 = objectRef2;
                            this.L$2 = closeable2;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(this);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.L$12 = null;
                            this.I$0 = i;
                            this.I$1 = 0;
                            this.label = 2;
                            objBodyNullable = call.bodyNullable(typeInfo, this);
                            if (objBodyNullable != coroutine_suspended) {
                                closeable = closeable2;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = closeable2;
                            objectRef = objectRef2;
                            httpClient = httpClient3;
                            throw th;
                        }
                    }
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    closeable = (Closeable) this.L$2;
                    objectRef = (Ref.ObjectRef) this.L$1;
                    httpClient = (HttpClient) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th4;
                        }
                    }
                    if (objBodyNullable != null) {
                        TimecardResponse timecardResponse = (TimecardResponse) objBodyNullable;
                        CloseableKt.closeFinally(closeable, null);
                        return new GetTimeCardResponse(timecardResponse, false);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse");
                }
                ResultKt.throwOnFailure(obj);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "GetTimeCardForWorker: " + this.$workerId, null, 2, null);
                KoinComponent koinComponent = this.this$0;
                StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
                objectRef = new Ref.ObjectRef();
                objectRef.element = this.this$0.getTimeSource().markNow();
                HttpClient httpClient5 = httpClient;
                TimeCardService timeCardService2 = this.this$0;
                int i3 = this.$userId;
                final int i4 = this.$workerId;
                final String str = this.$dateTime;
                final int i5 = this.$repairFacilityId;
                try {
                    httpClient2 = httpClient5;
                    objectRef.element = timeCardService2.getTimeSource().markNow();
                    String str2 = timeCardService2.timeManagementBaseUrl + "/" + i3 + "/timecards/by-day";
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, str2);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getTimeCardForWorker$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return TimeCardService.C09012.invokeSuspend$lambda$0$0$0(i4, str, i5, (URLBuilder) obj2, (URLBuilder) obj3);
                        }
                    });
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$1 = objectRef;
                    this.L$2 = httpClient5;
                    this.L$3 = timeCardService2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
                    this.label = 1;
                    objExecute = httpStatement.execute(this);
                    if (objExecute != coroutine_suspended) {
                        httpClient3 = httpClient;
                        closeable2 = httpClient5;
                        objectRef2 = objectRef;
                        timeCardService = timeCardService2;
                        i = 0;
                        HttpResponse httpResponse2 = (HttpResponse) objExecute;
                        timeCardService.observeServerDate(httpResponse2.getHeaders().get("Date"), (TimeMark) objectRef2.element);
                        HttpClientCall call2 = httpResponse2.getCall();
                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(TimecardResponse.class);
                        kTypeTypeOf = Reflection.typeOf(TimecardResponse.class);
                        TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient3);
                        this.L$1 = objectRef2;
                        this.L$2 = closeable2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$12 = null;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.label = 2;
                        objBodyNullable = call2.bodyNullable(typeInfo2, this);
                        if (objBodyNullable != coroutine_suspended) {
                            closeable = closeable2;
                            if (objBodyNullable != null) {
                                TimecardResponse timecardResponse2 = (TimecardResponse) objBodyNullable;
                                CloseableKt.closeFinally(closeable, null);
                                return new GetTimeCardResponse(timecardResponse2, false);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse");
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th5) {
                    th = th5;
                    closeable = httpClient5;
                    throw th;
                }
            } catch (Exception e) {
                if (e instanceof CCCHttpException) {
                    ClientRequestException clientRequestException = (ClientRequestException) Exception_ExtKt.getFirstExceptionOfType(e, Reflection.getOrCreateKotlinClass(ClientRequestException.class));
                    this.this$0.observeServerDate((clientRequestException == null || (response = clientRequestException.getResponse()) == null || (headers = response.getHeaders()) == null) ? null : headers.get("Date"), (TimeMark) objectRef.element);
                    CCCHttpException cCCHttpException = (CCCHttpException) e;
                    if (cCCHttpException.getHttpStatusCode() == 404) {
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "No timecard found for workerId=" + this.$workerId + ", repairFacilityId=" + this.$repairFacilityId + ", dateTime=" + this.$dateTime + ". This is expected if the worker has not punched in that day.", null, 2, null);
                        return new GetTimeCardResponse(null, false);
                    }
                    if (cCCHttpException.getHttpStatusCode() == 400) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(e);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(clientRequestException);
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
                        Object objHandleBadRequestError = this.this$0.handleBadRequestError(cCCHttpException, this.$workerId, this);
                        if (objHandleBadRequestError != coroutine_suspended) {
                            return objHandleBadRequestError;
                        }
                    }
                }
                TracerKt.getTracerX().traceWarning("Failed to get timecard for workerId=" + this.$workerId + ", repairFacilityId=" + this.$repairFacilityId + ", dateTime=" + this.$dateTime + ". Exception: " + e.getMessage());
                throw e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, String str, int i2, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            uRLBuilder.getParameters().append("workerId", String.valueOf(i));
            uRLBuilder.getParameters().append("day", str);
            uRLBuilder.getParameters().append("repairFacilityId", String.valueOf(i2));
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getTimeCardForWorker$suspendImpl(TimeCardService timeCardService, int i, int i2, int i3, String str, Continuation<? super GetTimeCardResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09012(i, timeCardService, i3, str, i2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9 A[PHI: r7 r8
  0x00a9: PHI (r7v6 com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException) = 
  (r7v7 com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException)
  (r7v0 com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException)
 binds: [B:30:0x00a7, B:19:0x005e] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r8v7 int) = (r8v8 int), (r8v0 int) binds: [B:30:0x00a7, B:19:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00e6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0117, please report this as an issue */
    public final Object handleBadRequestError(CCCHttpException cCCHttpException, int i, Continuation<? super GetTimeCardResponse> continuation) throws PastTimeCardWithinWindowException, CCCHttpException {
        AnonymousClass1 anonymousClass1;
        Object objM12054constructorimpl;
        String str;
        TimeCardBadRequestResponse timeCardBadRequestResponseFromJson;
        int i2;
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
        Object objBodyAsText$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objBodyAsText$default);
                ClientRequestException clientRequestException = (ClientRequestException) Exception_ExtKt.getFirstExceptionOfType(cCCHttpException, Reflection.getOrCreateKotlinClass(ClientRequestException.class));
                if (clientRequestException != null) {
                    Result.Companion companion = Result.INSTANCE;
                    TimeCardService timeCardService = this;
                    HttpResponse response = clientRequestException.getResponse();
                    anonymousClass1.L$0 = cCCHttpException;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(clientRequestException);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(clientRequestException);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(this);
                    anonymousClass1.I$0 = i;
                    anonymousClass1.I$1 = 0;
                    anonymousClass1.I$2 = 0;
                    anonymousClass1.label = 1;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, null, anonymousClass1, 1, null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    str = "";
                }
                ITracer.traceDebug$default(TracerKt.getTracerX(), "GetTimeCardForWorker 400 response body: " + str, null, 2, null);
                timeCardBadRequestResponseFromJson = TimeCardBadRequestResponse.INSTANCE.fromJson(str);
                if (timeCardBadRequestResponseFromJson != null) {
                    i2 = WhenMappings.$EnumSwitchMapping$0[TimeCardServiceKt.overnightStateFrom(timeCardBadRequestResponseFromJson).ordinal()];
                    if (i2 != 1) {
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Worker " + i + " has an open timecard from the previous day that needs to be clocked out", null, 2, null);
                        return new GetTimeCardResponse(null, true);
                    }
                    if (i2 != 2) {
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Worker " + i + " has an open timecard from the previous day but is still within 8 hours window", null, 2, null);
                        throw new PastTimeCardWithinWindowException("Worker " + i + " has an open timecard from the previous day but is still within 8 hours window", cCCHttpException);
                    }
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                TracerKt.getTracerX().traceWarning("Unhandled 400 error for getTimeCardForWorker: " + str);
                throw cCCHttpException;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = anonymousClass1.I$2;
            int i5 = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            cCCHttpException = (CCCHttpException) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objBodyAsText$default);
            objM12054constructorimpl = Result.m12054constructorimpl((String) objBodyAsText$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = null;
        }
        str = (String) objM12054constructorimpl;
        if (str == null) {
            str = "";
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "GetTimeCardForWorker 400 response body: " + str, null, 2, null);
        timeCardBadRequestResponseFromJson = TimeCardBadRequestResponse.INSTANCE.fromJson(str);
        if (timeCardBadRequestResponseFromJson != null) {
            i2 = WhenMappings.$EnumSwitchMapping$0[TimeCardServiceKt.overnightStateFrom(timeCardBadRequestResponseFromJson).ordinal()];
            if (i2 != 1) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Worker " + i + " has an open timecard from the previous day that needs to be clocked out", null, 2, null);
                return new GetTimeCardResponse(null, true);
            }
            if (i2 != 2) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Worker " + i + " has an open timecard from the previous day but is still within 8 hours window", null, 2, null);
                throw new PastTimeCardWithinWindowException("Worker " + i + " has an open timecard from the previous day but is still within 8 hours window", cCCHttpException);
            }
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        TracerKt.getTracerX().traceWarning("Unhandled 400 error for getTimeCardForWorker: " + str);
        throw cCCHttpException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeServerDate(String dateHeader, TimeMark requestStartMark) {
        Object objM12054constructorimpl;
        if (dateHeader == null) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Timecard by-day response did not include a Date header", null, 2, null);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TimeCardService timeCardService = this;
            objM12054constructorimpl = Result.m12054constructorimpl(Instant.INSTANCE.fromEpochMilliseconds(DateUtilsKt.fromHttpToGmtDate(dateHeader).getTimestamp()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12061isSuccessimpl(objM12054constructorimpl)) {
            ServerClock.INSTANCE.observe((Instant) objM12054constructorimpl, requestStartMark);
        }
        if (Result.m12057exceptionOrNullimpl(objM12054constructorimpl) != null) {
            TracerKt.getTracerX().traceWarning("Unable to parse Timecard by-day Date header: " + dateHeader);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getPunchCategories$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategoryResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getPunchCategories$2", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {418, 419}, m = "invokeSuspend", n = {"httpClient", "client", "requestSentAt", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$a$-use-TimeCardService$getPunchCategories$2$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "client", "requestSentAt", "$this$body$iv", "$completion$iv", "httpResponse", "$i$a$-use-TimeCardService$getPunchCategories$2$1", "$i$f$body"}, nl = {417, 227}, s = {"L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 2)
    static final class C08982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimecardPunchCategoryResponse>, Object> {
        final /* synthetic */ PunchCategoryType $punchCategoryType;
        final /* synthetic */ int $repairFacilityId;
        final /* synthetic */ Long $timeCardId;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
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
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08982(int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, TimeCardService timeCardService, Continuation<? super C08982> continuation) {
            super(2, continuation);
            this.$repairFacilityId = i;
            this.$punchCategoryType = punchCategoryType;
            this.$userId = i2;
            this.$workerId = i3;
            this.$timeCardId = l;
            this.this$0 = timeCardService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08982(this.$repairFacilityId, this.$punchCategoryType, this.$userId, this.$workerId, this.$timeCardId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimecardPunchCategoryResponse> continuation) {
            return ((C08982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0209 A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:7:0x002d, B:37:0x0209, B:40:0x0210, B:41:0x0217), top: B:50:0x002d }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0210 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #1 {all -> 0x0034, blocks: (B:7:0x002d, B:37:0x0209, B:40:0x0210, B:41:0x0217), top: B:50:0x002d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            HttpClient httpClient;
            HttpClient httpClient2;
            TimeCardService timeCardService;
            Object objExecute;
            ComparableTimeMark comparableTimeMark;
            HttpClient httpClient3;
            int i;
            KType kTypeTypeOf;
            Object objBodyNullable;
            Closeable closeable;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        int i3 = this.I$0;
                        ComparableTimeMark comparableTimeMark2 = (ComparableTimeMark) this.L$4;
                        httpClient3 = (HttpClient) this.L$3;
                        timeCardService = (TimeCardService) this.L$2;
                        Closeable closeable2 = (Closeable) this.L$1;
                        httpClient = (HttpClient) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objExecute = obj;
                            comparableTimeMark = comparableTimeMark2;
                            i = i3;
                            httpClient2 = closeable2;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient2 = closeable2;
                            throw th;
                        }
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        closeable = (Closeable) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objBodyNullable = obj;
                        } catch (Throwable th3) {
                            th = th3;
                            httpClient2 = closeable;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(httpClient2, th);
                                throw th4;
                            }
                        }
                    }
                    if (objBodyNullable != null) {
                        TimecardPunchCategoryResponse timecardPunchCategoryResponse = (TimecardPunchCategoryResponse) objBodyNullable;
                        CloseableKt.closeFinally(closeable, null);
                        return timecardPunchCategoryResponse;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse");
                }
                ResultKt.throwOnFailure(obj);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "GetPunchCategories: repairFacilityId=" + this.$repairFacilityId + ", punchCategoryType=" + this.$punchCategoryType + ", userId=" + this.$userId + ", workerId=" + this.$workerId + ", timeCardId=" + this.$timeCardId, null, 2, null);
                KoinComponent koinComponent = this.this$0;
                StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
                httpClient2 = httpClient;
                timeCardService = this.this$0;
                final int i4 = this.$repairFacilityId;
                final PunchCategoryType punchCategoryType = this.$punchCategoryType;
                final int i5 = this.$workerId;
                final int i6 = this.$userId;
                final Long l = this.$timeCardId;
                try {
                    HttpClient httpClient4 = httpClient2;
                    ComparableTimeMark comparableTimeMarkMarkNow = timeCardService.getTimeSource().markNow();
                    String str = timeCardService.timeManagementBaseUrl;
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, str);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getPunchCategories$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return TimeCardService.C08982.invokeSuspend$lambda$0$0$0(i4, punchCategoryType, i5, i6, l, (URLBuilder) obj2, (URLBuilder) obj3);
                        }
                    });
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$1 = httpClient2;
                    this.L$2 = timeCardService;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                    this.L$4 = comparableTimeMarkMarkNow;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
                    this.label = 1;
                    objExecute = httpStatement.execute(this);
                    if (objExecute != coroutine_suspended) {
                        comparableTimeMark = comparableTimeMarkMarkNow;
                        httpClient3 = httpClient4;
                        i = 0;
                    }
                    return coroutine_suspended;
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    throw th;
                }
                kTypeTypeOf = Reflection.typeOf(TimecardPunchCategoryResponse.class);
            } catch (Throwable unused) {
                kTypeTypeOf = null;
            }
            HttpResponse httpResponse = (HttpResponse) objExecute;
            timeCardService.observeServerDate(httpResponse.getHeaders().get("Date"), comparableTimeMark);
            HttpClientCall call = httpResponse.getCall();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TimecardPunchCategoryResponse.class);
            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
            this.L$1 = httpClient2;
            this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(comparableTimeMark);
            this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
            this.L$5 = SpillingKt.nullOutSpilledVariable(this);
            this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse);
            this.L$7 = null;
            this.L$8 = null;
            this.L$9 = null;
            this.L$10 = null;
            this.L$11 = null;
            this.L$12 = null;
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 2;
            objBodyNullable = call.bodyNullable(typeInfo, this);
            if (objBodyNullable != coroutine_suspended) {
                closeable = httpClient2;
                if (objBodyNullable != null) {
                    TimecardPunchCategoryResponse timecardPunchCategoryResponse2 = (TimecardPunchCategoryResponse) objBodyNullable;
                    CloseableKt.closeFinally(closeable, null);
                    return timecardPunchCategoryResponse2;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse");
            }
            return coroutine_suspended;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"timecard-punch-categories", String.valueOf(i)}, false, 2, (Object) null);
            uRLBuilder.getParameters().append("punchCategoryType", punchCategoryType.name());
            uRLBuilder.getParameters().append("workerId", String.valueOf(i2));
            uRLBuilder.getParameters().append("userId", String.valueOf(i3));
            if (l != null) {
                uRLBuilder.getParameters().append("timeCardId", String.valueOf(l.longValue()));
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getPunchCategories$suspendImpl(TimeCardService timeCardService, int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, Continuation<? super TimecardPunchCategoryResponse> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08982(i, punchCategoryType, i2, i3, l, timeCardService, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchIn$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchIn$2", f = "TimeCardService.kt", i = {0}, l = {238}, m = "invokeSuspend", n = {"httpClient"}, nl = {-1}, s = {"L$0"}, v = 2)
    static final class C09032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PunchInResponse>, Object> {
        final /* synthetic */ PunchInCommand $command;
        final /* synthetic */ int $userId;
        Object L$0;
        int label;
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09032(PunchInCommand punchInCommand, TimeCardService timeCardService, int i, Continuation<? super C09032> continuation) {
            super(2, continuation);
            this.$command = punchInCommand;
            this.this$0 = timeCardService;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09032(this.$command, this.this$0, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PunchInResponse> continuation) {
            return ((C09032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws TimeClockError, CCCHttpException {
            Scope rootScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "PunchIn: workerId=" + this.$command.getWorkerId(), null, 2, null);
            KoinComponent koinComponent = this.this$0;
            StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
            if (koinComponent instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) koinComponent).getScope();
            } else {
                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
            }
            HttpClient httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
            this.label = 1;
            Object objPunchCall = this.this$0.punchCall(new AnonymousClass1(httpClient, this.this$0, this.$userId, this.$command, null), this);
            return objPunchCall == coroutine_suspended ? coroutine_suspended : objPunchCall;
        }

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchIn$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TimeCardService.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchIn$2$1", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {436, 437}, m = "invokeSuspend", n = {"client", "requestSentAt", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$a$-use-TimeCardService$punchIn$2$1$1", "$i$f$post", "$i$f$post", "$i$f$request", "client", "requestSentAt", "$this$body$iv", "$completion$iv", "httpResponse", "$i$a$-use-TimeCardService$punchIn$2$1$1", "$i$f$body"}, nl = {435, 246}, s = {"L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super PunchInResponse>, Object> {
            final /* synthetic */ PunchInCommand $command;
            final /* synthetic */ HttpClient $httpClient;
            final /* synthetic */ int $userId;
            int I$0;
            int I$1;
            int I$2;
            int I$3;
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
            final /* synthetic */ TimeCardService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HttpClient httpClient, TimeCardService timeCardService, int i, PunchInCommand punchInCommand, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$httpClient = httpClient;
                this.this$0 = timeCardService;
                this.$userId = i;
                this.$command = punchInCommand;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$httpClient, this.this$0, this.$userId, this.$command, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super PunchInResponse> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:47:0x01bb A[Catch: all -> 0x002d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x0028, B:47:0x01bb, B:50:0x01c1, B:51:0x01c8), top: B:66:0x0028 }] */
            /* JADX WARN: Code duplicated, block: B:50:0x01c1 A[Catch: all -> 0x002d, TRY_ENTER, TryCatch #4 {all -> 0x002d, blocks: (B:7:0x0028, B:47:0x01bb, B:50:0x01c1, B:51:0x01c8), top: B:66:0x0028 }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                HttpClient httpClient;
                TimeCardService timeCardService;
                ComparableTimeMark comparableTimeMarkMarkNow;
                KType kTypeTypeOf;
                Object objExecute;
                int i;
                HttpClient httpClient2;
                KType kTypeTypeOf2;
                Throwable th;
                Closeable closeable;
                KType kTypeTypeOf3;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            int i3 = this.I$0;
                            ComparableTimeMark comparableTimeMark = (ComparableTimeMark) this.L$3;
                            httpClient2 = (HttpClient) this.L$2;
                            timeCardService = (TimeCardService) this.L$1;
                            Closeable closeable2 = (Closeable) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                comparableTimeMarkMarkNow = comparableTimeMark;
                                i = i3;
                                objExecute = obj;
                                httpClient = closeable2;
                            } catch (Throwable th2) {
                                th = th2;
                                closeable = closeable2;
                            }
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            closeable = (Closeable) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                if (obj != null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse");
                                }
                                PunchInResponse punchInResponse = (PunchInResponse) obj;
                                CloseableKt.closeFinally(closeable, null);
                                return punchInResponse;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th4;
                        }
                    }
                    ResultKt.throwOnFailure(obj);
                    httpClient = this.$httpClient;
                    timeCardService = this.this$0;
                    int i4 = this.$userId;
                    PunchInCommand punchInCommand = this.$command;
                    try {
                        HttpClient httpClient3 = httpClient;
                        comparableTimeMarkMarkNow = timeCardService.getTimeSource().markNow();
                        String str = timeCardService.timeManagementBaseUrl + "/" + i4 + "/timecard-punches/punch-in";
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        httpRequestBuilder.setMethod(HttpMethod.Post);
                        HttpRequestKt.url(httpRequestBuilder, str);
                        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                        if (punchInCommand == null) {
                            httpRequestBuilder.setBody(NullBody.INSTANCE);
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PunchInCommand.class);
                            try {
                                kTypeTypeOf2 = Reflection.typeOf(PunchInCommand.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf2 = null;
                            }
                            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf2));
                        } else if (punchInCommand instanceof OutgoingContent) {
                            httpRequestBuilder.setBody(punchInCommand);
                            httpRequestBuilder.setBodyType(null);
                        } else {
                            httpRequestBuilder.setBody(punchInCommand);
                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PunchInCommand.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(PunchInCommand.class);
                            } catch (Throwable unused2) {
                                kTypeTypeOf = null;
                            }
                            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf));
                        }
                        httpRequestBuilder.setMethod(HttpMethod.Post);
                        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient3);
                        this.L$0 = httpClient;
                        this.L$1 = timeCardService;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient3);
                        this.L$3 = comparableTimeMarkMarkNow;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient3);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient3);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient3);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.label = 1;
                        objExecute = httpStatement.execute(this);
                        if (objExecute != coroutine_suspended) {
                            i = 0;
                            httpClient2 = httpClient3;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th5) {
                        Closeable closeable3 = httpClient;
                        th = th5;
                        closeable = closeable3;
                    }
                    kTypeTypeOf3 = Reflection.typeOf(PunchInResponse.class);
                } catch (Throwable unused3) {
                    kTypeTypeOf3 = null;
                }
                HttpResponse httpResponse = (HttpResponse) objExecute;
                timeCardService.observeServerDate(httpResponse.getHeaders().get("Date"), comparableTimeMarkMarkNow);
                HttpClientCall call = httpResponse.getCall();
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(PunchInResponse.class);
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass3, kTypeTypeOf3);
                this.L$0 = httpClient;
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(comparableTimeMarkMarkNow);
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                this.L$5 = SpillingKt.nullOutSpilledVariable(httpResponse);
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.L$9 = null;
                this.L$10 = null;
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 2;
                Object objBodyNullable = call.bodyNullable(typeInfo, this);
                if (objBodyNullable != coroutine_suspended) {
                    Closeable closeable4 = httpClient;
                    obj = objBodyNullable;
                    closeable = closeable4;
                    if (obj != null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse");
                    }
                    PunchInResponse punchInResponse2 = (PunchInResponse) obj;
                    CloseableKt.closeFinally(closeable, null);
                    return punchInResponse2;
                }
                return coroutine_suspended;
            }
        }
    }

    static /* synthetic */ Object punchIn$suspendImpl(TimeCardService timeCardService, int i, PunchInCommand punchInCommand, Continuation<? super PunchInResponse> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09032(punchInCommand, timeCardService, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchOut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchOut$2", f = "TimeCardService.kt", i = {0}, l = {260}, m = "invokeSuspend", n = {"httpClient"}, nl = {270}, s = {"L$0"}, v = 2)
    static final class C09042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PunchOutCommand $command;
        final /* synthetic */ long $timecardPunchId;
        final /* synthetic */ int $userId;
        Object L$0;
        int label;
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09042(long j, TimeCardService timeCardService, int i, PunchOutCommand punchOutCommand, Continuation<? super C09042> continuation) {
            super(2, continuation);
            this.$timecardPunchId = j;
            this.this$0 = timeCardService;
            this.$userId = i;
            this.$command = punchOutCommand;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09042(this.$timecardPunchId, this.this$0, this.$userId, this.$command, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "PunchOut: timecardPunchId=" + this.$timecardPunchId, null, 2, null);
                KoinComponent koinComponent = this.this$0;
                StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                HttpClient httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                this.label = 1;
                if (this.this$0.punchCall(new AnonymousClass1(httpClient, this.this$0, this.$userId, this.$timecardPunchId, this.$command, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchOut$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TimeCardService.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$punchOut$2$1", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {436}, m = "invokeSuspend", n = {"client", "requestSentAt", "$this$put$iv", "urlString$iv", "$completion$iv", "$this$put$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$a$-use-TimeCardService$punchOut$2$1$1", "$i$f$put", "$i$f$put", "$i$f$request"}, nl = {435}, s = {"L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3"}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ PunchOutCommand $command;
            final /* synthetic */ HttpClient $httpClient;
            final /* synthetic */ long $timecardPunchId;
            final /* synthetic */ int $userId;
            int I$0;
            int I$1;
            int I$2;
            int I$3;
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
            final /* synthetic */ TimeCardService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HttpClient httpClient, TimeCardService timeCardService, int i, long j, PunchOutCommand punchOutCommand, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$httpClient = httpClient;
                this.this$0 = timeCardService;
                this.$userId = i;
                this.$timecardPunchId = j;
                this.$command = punchOutCommand;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$httpClient, this.this$0, this.$userId, this.$timecardPunchId, this.$command, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                TimeCardService timeCardService;
                Throwable th;
                Closeable closeable;
                KType kTypeTypeOf;
                ComparableTimeMark comparableTimeMark;
                KType kTypeTypeOf2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HttpClient httpClient = this.$httpClient;
                    timeCardService = this.this$0;
                    int i2 = this.$userId;
                    long j = this.$timecardPunchId;
                    PunchOutCommand punchOutCommand = this.$command;
                    try {
                        HttpClient httpClient2 = httpClient;
                        ComparableTimeMark comparableTimeMarkMarkNow = timeCardService.getTimeSource().markNow();
                        String str = timeCardService.timeManagementBaseUrl + "/" + i2 + "/timecard-punches/" + j + "/punch-out";
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        httpRequestBuilder.setMethod(HttpMethod.Put);
                        HttpRequestKt.url(httpRequestBuilder, str);
                        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                        if (punchOutCommand == null) {
                            httpRequestBuilder.setBody(NullBody.INSTANCE);
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PunchOutCommand.class);
                            try {
                                kTypeTypeOf2 = Reflection.typeOf(PunchOutCommand.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf2 = null;
                            }
                            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf2));
                        } else if (punchOutCommand instanceof OutgoingContent) {
                            httpRequestBuilder.setBody(punchOutCommand);
                            httpRequestBuilder.setBodyType(null);
                        } else {
                            httpRequestBuilder.setBody(punchOutCommand);
                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PunchOutCommand.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(PunchOutCommand.class);
                            } catch (Throwable unused2) {
                                kTypeTypeOf = null;
                            }
                            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf));
                        }
                        httpRequestBuilder.setMethod(HttpMethod.Put);
                        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient2);
                        this.L$0 = httpClient;
                        this.L$1 = timeCardService;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$3 = comparableTimeMarkMarkNow;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.label = 1;
                        Object objExecute = httpStatement.execute(this);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objExecute;
                        closeable = httpClient;
                        comparableTimeMark = comparableTimeMarkMarkNow;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = httpClient;
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    comparableTimeMark = (ComparableTimeMark) this.L$3;
                    timeCardService = (TimeCardService) this.L$1;
                    closeable = (Closeable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th4;
                        }
                    }
                }
                timeCardService.observeServerDate(((HttpResponse) obj).getHeaders().get("Date"), comparableTimeMark);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, null);
                return Unit.INSTANCE;
            }
        }
    }

    static /* synthetic */ Object punchOut$suspendImpl(TimeCardService timeCardService, int i, long j, PunchOutCommand punchOutCommand, Continuation<? super Unit> continuation) throws Exception {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09042(j, timeCardService, i, punchOutCommand, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:69:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0125, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x014a, please report this as an issue */
    public final <T> Object punchCall(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws TimeClockError, CCCHttpException {
        C09021 c09021;
        ComparableTimeMark comparableTimeMarkMarkNow;
        int httpStatusCode;
        ClientRequestException clientRequestException;
        CCCHttpException cCCHttpException;
        ComparableTimeMark comparableTimeMark;
        Throwable th;
        ClientRequestException clientRequestException2;
        Object objBodyAsText$default;
        String str;
        Object objM12054constructorimpl;
        PunchErrorReason punchErrorReasonClassifyPunchRejection;
        String str2;
        String message;
        HttpResponse response;
        Headers headers;
        if (continuation instanceof C09021) {
            c09021 = (C09021) continuation;
            if ((c09021.label & Integer.MIN_VALUE) != 0) {
                c09021.label -= Integer.MIN_VALUE;
            } else {
                c09021 = new C09021(continuation);
            }
        } else {
            c09021 = new C09021(continuation);
        }
        Object obj = c09021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09021.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                comparableTimeMarkMarkNow = getTimeSource().markNow();
                try {
                    c09021.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    c09021.L$1 = comparableTimeMarkMarkNow;
                    c09021.label = 1;
                    Object objInvoke = function1.invoke(c09021);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                } catch (CCCHttpException e) {
                    e = e;
                    httpStatusCode = e.getHttpStatusCode();
                    if (httpStatusCode == 400) {
                    }
                    clientRequestException = (ClientRequestException) Exception_ExtKt.getFirstExceptionOfType(e, Reflection.getOrCreateKotlinClass(ClientRequestException.class));
                    if (clientRequestException != null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            HttpResponse response2 = clientRequestException.getResponse();
                            c09021.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                            c09021.L$1 = comparableTimeMarkMarkNow;
                            c09021.L$2 = e;
                            c09021.L$3 = clientRequestException;
                            c09021.L$4 = SpillingKt.nullOutSpilledVariable(clientRequestException);
                            c09021.L$5 = SpillingKt.nullOutSpilledVariable(this);
                            c09021.I$0 = 0;
                            c09021.I$1 = 0;
                            c09021.label = 2;
                            objBodyAsText$default = HttpResponseKt.bodyAsText$default(response2, null, c09021, 1, null);
                            if (objBodyAsText$default != coroutine_suspended) {
                                cCCHttpException = e;
                                comparableTimeMark = comparableTimeMarkMarkNow;
                                obj = objBodyAsText$default;
                                clientRequestException2 = clientRequestException;
                                objM12054constructorimpl = Result.m12054constructorimpl((String) obj);
                                clientRequestException = clientRequestException2;
                                if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                                    objM12054constructorimpl = null;
                                }
                                str = (String) objM12054constructorimpl;
                            }
                        } catch (Throwable th2) {
                            cCCHttpException = e;
                            comparableTimeMark = comparableTimeMarkMarkNow;
                            th = th2;
                            clientRequestException2 = clientRequestException;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        cCCHttpException = e;
                        comparableTimeMark = comparableTimeMarkMarkNow;
                        str = null;
                    }
                    punchErrorReasonClassifyPunchRejection = TimeCardServiceKt.classifyPunchRejection(str);
                    if (punchErrorReasonClassifyPunchRejection == PunchErrorReason.ClockSkew) {
                        ServerClock.INSTANCE.invalidate();
                    }
                    if (clientRequestException != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    observeServerDate(str2, comparableTimeMark);
                    if (punchErrorReasonClassifyPunchRejection == PunchErrorReason.GenericError) {
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Punch request did not match a known rejection reason. Response body: " + str, null, 2, null);
                        throw cCCHttpException;
                    }
                    TracerKt.getTracerX().traceWarning("Punch request rejected with reason=" + punchErrorReasonClassifyPunchRejection);
                    message = cCCHttpException.getMessage();
                    if (message == null) {
                        message = "Punch rejected";
                    }
                    throw new TimeClockError(message, cCCHttpException, punchErrorReasonClassifyPunchRejection);
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = c09021.I$1;
                int i3 = c09021.I$0;
                clientRequestException2 = (ClientRequestException) c09021.L$3;
                cCCHttpException = (CCCHttpException) c09021.L$2;
                comparableTimeMark = (ComparableTimeMark) c09021.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    objM12054constructorimpl = Result.m12054constructorimpl((String) obj);
                } catch (Throwable th3) {
                    th = th3;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                }
                clientRequestException = clientRequestException2;
                if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                    objM12054constructorimpl = null;
                }
                str = (String) objM12054constructorimpl;
                punchErrorReasonClassifyPunchRejection = TimeCardServiceKt.classifyPunchRejection(str);
                if (punchErrorReasonClassifyPunchRejection == PunchErrorReason.ClockSkew) {
                    ServerClock.INSTANCE.invalidate();
                }
                if (clientRequestException != null || (response = clientRequestException.getResponse()) == null || (headers = response.getHeaders()) == null) {
                    str2 = null;
                } else {
                    str2 = headers.get("Date");
                }
                observeServerDate(str2, comparableTimeMark);
                if (punchErrorReasonClassifyPunchRejection == PunchErrorReason.GenericError) {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Punch request did not match a known rejection reason. Response body: " + str, null, 2, null);
                    throw cCCHttpException;
                }
                TracerKt.getTracerX().traceWarning("Punch request rejected with reason=" + punchErrorReasonClassifyPunchRejection);
                message = cCCHttpException.getMessage();
                if (message == null) {
                    message = "Punch rejected";
                }
                throw new TimeClockError(message, cCCHttpException, punchErrorReasonClassifyPunchRejection);
            }
            ComparableTimeMark comparableTimeMark2 = (ComparableTimeMark) c09021.L$1;
            Function1<? super Continuation<? super T>, ? extends Object> function2 = (Function1) c09021.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (CCCHttpException e2) {
                comparableTimeMarkMarkNow = comparableTimeMark2;
                function1 = function2;
                e = e2;
            }
            httpStatusCode = e.getHttpStatusCode();
            if (httpStatusCode == 400 && httpStatusCode != 403) {
                throw e;
            }
            clientRequestException = (ClientRequestException) Exception_ExtKt.getFirstExceptionOfType(e, Reflection.getOrCreateKotlinClass(ClientRequestException.class));
            if (clientRequestException != null) {
                Result.Companion companion4 = Result.INSTANCE;
                HttpResponse response3 = clientRequestException.getResponse();
                c09021.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                c09021.L$1 = comparableTimeMarkMarkNow;
                c09021.L$2 = e;
                c09021.L$3 = clientRequestException;
                c09021.L$4 = SpillingKt.nullOutSpilledVariable(clientRequestException);
                c09021.L$5 = SpillingKt.nullOutSpilledVariable(this);
                c09021.I$0 = 0;
                c09021.I$1 = 0;
                c09021.label = 2;
                objBodyAsText$default = HttpResponseKt.bodyAsText$default(response3, null, c09021, 1, null);
                if (objBodyAsText$default != coroutine_suspended) {
                    cCCHttpException = e;
                    comparableTimeMark = comparableTimeMarkMarkNow;
                    obj = objBodyAsText$default;
                    clientRequestException2 = clientRequestException;
                    objM12054constructorimpl = Result.m12054constructorimpl((String) obj);
                    clientRequestException = clientRequestException2;
                    if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                        objM12054constructorimpl = null;
                    }
                    str = (String) objM12054constructorimpl;
                }
            }
            cCCHttpException = e;
            comparableTimeMark = comparableTimeMarkMarkNow;
            str = null;
            punchErrorReasonClassifyPunchRejection = TimeCardServiceKt.classifyPunchRejection(str);
            if (punchErrorReasonClassifyPunchRejection == PunchErrorReason.ClockSkew) {
                ServerClock.INSTANCE.invalidate();
            }
            if (clientRequestException != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            observeServerDate(str2, comparableTimeMark);
            if (punchErrorReasonClassifyPunchRejection == PunchErrorReason.GenericError) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Punch request did not match a known rejection reason. Response body: " + str, null, 2, null);
                throw cCCHttpException;
            }
            TracerKt.getTracerX().traceWarning("Punch request rejected with reason=" + punchErrorReasonClassifyPunchRejection);
            message = cCCHttpException.getMessage();
            if (message == null) {
                message = "Punch rejected";
            }
            throw new TimeClockError(message, cCCHttpException, punchErrorReasonClassifyPunchRejection);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getRepairEligibility$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getRepairEligibility$2", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {418, 419}, m = "invokeSuspend", n = {"httpClient", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$a$-use-TimeCardService$getRepairEligibility$2$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "client", "$this$body$iv", "$completion$iv", "$i$a$-use-TimeCardService$getRepairEligibility$2$1", "$i$f$body"}, nl = {417, 327}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C08992 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RepairEligibilityResponse>, Object> {
        final /* synthetic */ int $repairFacilityId;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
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
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08992(int i, int i2, int i3, TimeCardService timeCardService, Continuation<? super C08992> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$workerId = i2;
            this.$repairFacilityId = i3;
            this.this$0 = timeCardService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08992(this.$userId, this.$workerId, this.$repairFacilityId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RepairEligibilityResponse> continuation) {
            return ((C08992) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:36:0x01c0 A[Catch: all -> 0x0029, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0029, blocks: (B:7:0x0024, B:36:0x01c0, B:39:0x01c6, B:40:0x01cd), top: B:53:0x0024 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x01c6 A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #3 {all -> 0x0029, blocks: (B:7:0x0024, B:36:0x01c0, B:39:0x01c6, B:40:0x01cd), top: B:53:0x0024 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            HttpClient httpClient;
            Closeable closeable;
            Closeable closeable2;
            int i;
            HttpClient httpClient2;
            KType kTypeTypeOf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    httpClient2 = (HttpClient) this.L$2;
                    closeable2 = (Closeable) this.L$1;
                    httpClient = (HttpClient) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        HttpResponse httpResponse = (HttpResponse) obj;
                        HttpClientCall call = httpResponse.getCall();
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RepairEligibilityResponse.class);
                        try {
                            kTypeTypeOf = Reflection.typeOf(RepairEligibilityResponse.class);
                        } catch (Throwable unused) {
                            kTypeTypeOf = null;
                        }
                        TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$1 = closeable2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.label = 2;
                        obj = call.bodyNullable(typeInfo, this);
                        if (obj != coroutine_suspended) {
                            closeable = closeable2;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        closeable = closeable2;
                        throw th;
                    }
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th3;
                    }
                }
                if (obj != null) {
                    RepairEligibilityResponse repairEligibilityResponse = (RepairEligibilityResponse) obj;
                    CloseableKt.closeFinally(closeable, null);
                    return repairEligibilityResponse;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse");
            }
            ResultKt.throwOnFailure(obj);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "GetRepairEligibility: userId=" + this.$userId + ", workerId=" + this.$workerId + ", repairFacilityId=" + this.$repairFacilityId, null, 2, null);
            KoinComponent koinComponent = this.this$0;
            StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
            if (koinComponent instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) koinComponent).getScope();
            } else {
                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
            }
            httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
            HttpClient httpClient3 = httpClient;
            TimeCardService timeCardService = this.this$0;
            int i3 = this.$userId;
            final int i4 = this.$workerId;
            final int i5 = this.$repairFacilityId;
            try {
                HttpClient httpClient4 = httpClient3;
                String str = timeCardService.onCoreBaseUrl + "/api/hr-payroll/v1/" + i3 + "/time-cards/repair-eligibility";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getRepairEligibility$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TimeCardService.C08992.invokeSuspend$lambda$0$0$0(i4, i5, (URLBuilder) obj2, (URLBuilder) obj3);
                    }
                });
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                this.L$1 = httpClient3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(str);
                this.L$5 = SpillingKt.nullOutSpilledVariable(this);
                this.L$6 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.I$4 = 0;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    closeable2 = httpClient3;
                    obj = objExecute;
                    i = 0;
                    httpClient2 = httpClient4;
                    HttpResponse httpResponse2 = (HttpResponse) obj;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(RepairEligibilityResponse.class);
                    kTypeTypeOf = Reflection.typeOf(RepairEligibilityResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$1 = closeable2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 2;
                    obj = call2.bodyNullable(typeInfo2, this);
                    if (obj != coroutine_suspended) {
                        closeable = closeable2;
                        if (obj != null) {
                            RepairEligibilityResponse repairEligibilityResponse2 = (RepairEligibilityResponse) obj;
                            CloseableKt.closeFinally(closeable, null);
                            return repairEligibilityResponse2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                closeable = httpClient3;
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, int i2, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            uRLBuilder.getParameters().append("workerId", String.valueOf(i));
            uRLBuilder.getParameters().append("repairFacilityId", String.valueOf(i2));
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getRepairEligibility$suspendImpl(TimeCardService timeCardService, int i, int i2, int i3, Continuation<? super RepairEligibilityResponse> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08992(i, i2, i3, timeCardService, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$searchRepairOrders$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$searchRepairOrders$2", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {445, 446}, m = "invokeSuspend", n = {"httpClient", "client", "requestSentAt", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$a$-use-TimeCardService$searchRepairOrders$2$1", "$i$f$post", "$i$f$post", "$i$f$request", "httpClient", "client", "requestSentAt", "$this$body$iv", "$completion$iv", "httpResponse", "$i$a$-use-TimeCardService$searchRepairOrders$2$1", "$i$f$body"}, nl = {444, 346}, s = {"L$0", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 2)
    static final class C09052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ROSearchResponse>, Object> {
        final /* synthetic */ ROSearchRequest $request;
        final /* synthetic */ int $userId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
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
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09052(int i, ROSearchRequest rOSearchRequest, TimeCardService timeCardService, Continuation<? super C09052> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$request = rOSearchRequest;
            this.this$0 = timeCardService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09052(this.$userId, this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ROSearchResponse> continuation) {
            return ((C09052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:49:0x022d  */
        /* JADX WARN: Code duplicated, block: B:51:0x0230 A[Catch: all -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:7:0x002c, B:51:0x0230, B:54:0x0236, B:55:0x023d), top: B:64:0x002c }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0236 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #1 {all -> 0x0031, blocks: (B:7:0x002c, B:51:0x0230, B:54:0x0236, B:55:0x023d), top: B:64:0x002c }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HttpClient httpClient;
            TimeCardService timeCardService;
            Closeable closeable;
            KType kTypeTypeOf;
            HttpClient httpClient2;
            ComparableTimeMark comparableTimeMark;
            Closeable closeable2;
            int i;
            KType kTypeTypeOf2;
            KType kTypeTypeOf3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    comparableTimeMark = (ComparableTimeMark) this.L$4;
                    httpClient2 = (HttpClient) this.L$3;
                    timeCardService = (TimeCardService) this.L$2;
                    closeable2 = (Closeable) this.L$1;
                    httpClient = (HttpClient) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        HttpResponse httpResponse = (HttpResponse) obj;
                        timeCardService.observeServerDate(httpResponse.getHeaders().get("Date"), comparableTimeMark);
                        HttpClientCall call = httpResponse.getCall();
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ROSearchResponse.class);
                        try {
                            kTypeTypeOf3 = Reflection.typeOf(ROSearchResponse.class);
                        } catch (Throwable unused) {
                            kTypeTypeOf3 = null;
                        }
                        TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf3);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$1 = closeable2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(comparableTimeMark);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse);
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.label = 2;
                        obj = call.bodyNullable(typeInfo, this);
                        if (obj != coroutine_suspended) {
                            closeable = closeable2;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        closeable = closeable2;
                        throw th;
                    }
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th3;
                    }
                }
                if (obj != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse");
                }
                ROSearchResponse rOSearchResponse = (ROSearchResponse) obj;
                CloseableKt.closeFinally(closeable, null);
                return rOSearchResponse;
            }
            ResultKt.throwOnFailure(obj);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "SearchRepairOrders: userId=" + this.$userId + ", workerId=" + this.$request.getWorkerId() + ", repairFacilityId=" + this.$request.getRepairFacilityId(), null, 2, null);
            KoinComponent koinComponent = this.this$0;
            httpClient = (HttpClient) (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(HttpClient.class), QualifierKt.qualifier("OneCore"), null);
            HttpClient httpClient3 = httpClient;
            timeCardService = this.this$0;
            int i3 = this.$userId;
            ROSearchRequest rOSearchRequest = this.$request;
            try {
                HttpClient httpClient4 = httpClient3;
                ComparableTimeMark comparableTimeMarkMarkNow = timeCardService.getTimeSource().markNow();
                String str = timeCardService.onCoreBaseUrl + "/api/hr-payroll/v1/" + i3 + "/time-cards/search-repair-orders";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpRequestKt.url(httpRequestBuilder, str);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                if (rOSearchRequest == null) {
                    httpRequestBuilder.setBody(NullBody.INSTANCE);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(ROSearchRequest.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(ROSearchRequest.class);
                    } catch (Throwable unused2) {
                        kTypeTypeOf2 = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf2));
                } else if (rOSearchRequest instanceof OutgoingContent) {
                    httpRequestBuilder.setBody(rOSearchRequest);
                    httpRequestBuilder.setBodyType(null);
                } else {
                    httpRequestBuilder.setBody(rOSearchRequest);
                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(ROSearchRequest.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(ROSearchRequest.class);
                    } catch (Throwable unused3) {
                        kTypeTypeOf = null;
                    }
                    httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass3, kTypeTypeOf));
                }
                httpRequestBuilder.setMethod(HttpMethod.Post);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                this.L$1 = httpClient3;
                this.L$2 = timeCardService;
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = comparableTimeMarkMarkNow;
                this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$6 = SpillingKt.nullOutSpilledVariable(str);
                this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    httpClient2 = httpClient4;
                    comparableTimeMark = comparableTimeMarkMarkNow;
                    closeable2 = httpClient3;
                    obj = objExecute;
                    i = 0;
                    HttpResponse httpResponse2 = (HttpResponse) obj;
                    timeCardService.observeServerDate(httpResponse2.getHeaders().get("Date"), comparableTimeMark);
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(ROSearchResponse.class);
                    kTypeTypeOf3 = Reflection.typeOf(ROSearchResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass4, kTypeTypeOf3);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$1 = closeable2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(comparableTimeMark);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.L$11 = null;
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 2;
                    obj = call2.bodyNullable(typeInfo2, this);
                    if (obj != coroutine_suspended) {
                        closeable = closeable2;
                        if (obj != null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse");
                        }
                        ROSearchResponse rOSearchResponse2 = (ROSearchResponse) obj;
                        CloseableKt.closeFinally(closeable, null);
                        return rOSearchResponse2;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                closeable = httpClient3;
                throw th;
            }
        }
    }

    static /* synthetic */ Object searchRepairOrders$suspendImpl(TimeCardService timeCardService, int i, ROSearchRequest rOSearchRequest, Continuation<? super ROSearchResponse> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09052(i, rOSearchRequest, timeCardService, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getGeofenceSettings$2, reason: invalid class name */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getGeofenceSettings$2", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {418, 419}, m = "invokeSuspend", n = {"httpClient", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$a$-use-TimeCardService$getGeofenceSettings$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "client", "$this$body$iv", "$completion$iv", "$i$a$-use-TimeCardService$getGeofenceSettings$2$response$1", "$i$f$body"}, nl = {417, 368}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetGeofenceSettingsByWorkerResponse>, Object> {
        final /* synthetic */ int $repairFacilityId;
        final /* synthetic */ int $userId;
        final /* synthetic */ int $workerId;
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
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, int i2, TimeCardService timeCardService, int i3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workerId = i;
            this.$repairFacilityId = i2;
            this.this$0 = timeCardService;
            this.$userId = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$workerId, this.$repairFacilityId, this.this$0, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x01b8, code lost:
        
            if (r3 == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v22, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r2v24 */
        /* JADX WARN: Type inference failed for: r2v27 */
        /* JADX WARN: Type inference failed for: r2v28 */
        /* JADX WARN: Type inference failed for: r2v29 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r8v22, types: [java.io.Closeable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 564
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, int i2, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            uRLBuilder.getParameters().append("workerId", String.valueOf(i));
            uRLBuilder.getParameters().append("repairFacilityId", String.valueOf(i2));
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object getGeofenceSettings$suspendImpl(TimeCardService timeCardService, int i, int i2, int i3, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, i3, timeCardService, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getTimeCard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TimeCardService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService$getTimeCard$2", f = "TimeCardService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {418, 419}, m = "invokeSuspend", n = {"httpClient", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$a$-use-TimeCardService$getTimeCard$2$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "client", "$this$body$iv", "$completion$iv", "$i$a$-use-TimeCardService$getTimeCard$2$1", "$i$f$body"}, nl = {417, 395}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C09002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimecardResponse>, Object> {
        final /* synthetic */ long $timecardId;
        final /* synthetic */ int $userId;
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
        final /* synthetic */ TimeCardService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09002(int i, long j, TimeCardService timeCardService, Continuation<? super C09002> continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$timecardId = j;
            this.this$0 = timeCardService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09002(this.$userId, this.$timecardId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimecardResponse> continuation) {
            return ((C09002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:36:0x01af A[Catch: all -> 0x0029, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0029, blocks: (B:7:0x0024, B:36:0x01af, B:39:0x01b5, B:40:0x01bc), top: B:53:0x0024 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x01b5 A[Catch: all -> 0x0029, TRY_ENTER, TryCatch #3 {all -> 0x0029, blocks: (B:7:0x0024, B:36:0x01af, B:39:0x01b5, B:40:0x01bc), top: B:53:0x0024 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            HttpClient httpClient;
            Closeable closeable;
            Closeable closeable2;
            int i;
            HttpClient httpClient2;
            KType kTypeTypeOf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    httpClient2 = (HttpClient) this.L$2;
                    closeable2 = (Closeable) this.L$1;
                    httpClient = (HttpClient) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        HttpResponse httpResponse = (HttpResponse) obj;
                        HttpClientCall call = httpResponse.getCall();
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TimecardResponse.class);
                        try {
                            kTypeTypeOf = Reflection.typeOf(TimecardResponse.class);
                        } catch (Throwable unused) {
                            kTypeTypeOf = null;
                        }
                        TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$1 = closeable2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.label = 2;
                        obj = call.bodyNullable(typeInfo, this);
                        if (obj != coroutine_suspended) {
                            closeable = closeable2;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        closeable = closeable2;
                        throw th;
                    }
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th3;
                    }
                }
                if (obj != null) {
                    TimecardResponse timecardResponse = (TimecardResponse) obj;
                    CloseableKt.closeFinally(closeable, null);
                    return timecardResponse;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse");
            }
            ResultKt.throwOnFailure(obj);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "GetTimeCard: userId=" + this.$userId + ", timecardId=" + this.$timecardId, null, 2, null);
            KoinComponent koinComponent = this.this$0;
            StringQualifier stringQualifierQualifier = QualifierKt.qualifier("OneCore");
            if (koinComponent instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) koinComponent).getScope();
            } else {
                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
            }
            httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
            HttpClient httpClient3 = httpClient;
            TimeCardService timeCardService = this.this$0;
            int i3 = this.$userId;
            long j = this.$timecardId;
            try {
                HttpClient httpClient4 = httpClient3;
                String str = timeCardService.timeManagementBaseUrl + "/" + i3 + "/timecards/" + j;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                this.L$1 = httpClient3;
                this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(str);
                this.L$5 = SpillingKt.nullOutSpilledVariable(this);
                this.L$6 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient4);
                this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.I$4 = 0;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    closeable2 = httpClient3;
                    obj = objExecute;
                    i = 0;
                    httpClient2 = httpClient4;
                    HttpResponse httpResponse2 = (HttpResponse) obj;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(TimecardResponse.class);
                    kTypeTypeOf = Reflection.typeOf(TimecardResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                    this.L$1 = closeable2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$5 = null;
                    this.L$6 = null;
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 2;
                    obj = call2.bodyNullable(typeInfo2, this);
                    if (obj != coroutine_suspended) {
                        closeable = closeable2;
                        if (obj != null) {
                            TimecardResponse timecardResponse2 = (TimecardResponse) obj;
                            CloseableKt.closeFinally(closeable, null);
                            return timecardResponse2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                closeable = httpClient3;
                throw th;
            }
        }
    }

    static /* synthetic */ Object getTimeCard$suspendImpl(TimeCardService timeCardService, int i, long j, Continuation<? super TimecardResponse> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09002(i, j, timeCardService, null), continuation);
    }
}
