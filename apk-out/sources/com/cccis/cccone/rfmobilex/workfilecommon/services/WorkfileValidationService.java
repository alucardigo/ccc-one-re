package com.cccis.cccone.rfmobilex.workfilecommon.services;

import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.util.reflect.TypeInfo;
import java.io.Closeable;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkfileValidationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000fR\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/services/WorkfileValidationService;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/services/IWorkfileValidationService;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/services/WorkfileEstimatingService;", "eaasService", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "value", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "cachedResponse", "getCachedResponse", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "getMandatoryFields", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileValidationService extends WorkfileEstimatingService implements IWorkfileValidationService {
    private MandatoryFieldsResponse cachedResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileValidationService(IEaasService eaasService, IEnvironmentSettingsService environmentSettingsService) {
        super(eaasService, environmentSettingsService);
        Intrinsics.checkNotNullParameter(eaasService, "eaasService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.services.IWorkfileValidationService
    public MandatoryFieldsResponse getCachedResponse() {
        return this.cachedResponse;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileValidationService$getMandatoryFields$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileValidationService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileValidationService$getMandatoryFields$2", f = "WorkfileValidationService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {29, 52, 53}, m = "invokeSuspend", n = {"sessionId", "$this$use$iv", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-WorkfileValidationService$getMandatoryFields$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sessionId", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-WorkfileValidationService$getMandatoryFields$2$response$1", "$i$f$body"}, nl = {30, 51, 38}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MandatoryFieldsResponse>, Object> {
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
            return WorkfileValidationService.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MandatoryFieldsResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0194  */
        /* JADX WARN: Code duplicated, block: B:38:0x0197 A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x0197, B:41:0x01a2, B:42:0x01a9), top: B:53:0x002d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x01a2 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #2 {all -> 0x0034, blocks: (B:8:0x002d, B:38:0x0197, B:41:0x01a2, B:42:0x01a9), top: B:53:0x002d }] */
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
                    objOpenEaasSession = WorkfileValidationService.this.openEaasSession(this);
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
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MandatoryFieldsResponse.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(MandatoryFieldsResponse.class);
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
                    MandatoryFieldsResponse mandatoryFieldsResponse = (MandatoryFieldsResponse) objBodyNullable;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    WorkfileValidationService.this.cachedResponse = mandatoryFieldsResponse;
                    return mandatoryFieldsResponse;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse");
                HttpClient httpClient4 = httpClient;
                String str4 = WorkfileValidationService.this.getBaseUrl() + "/estimating/v1/";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str4);
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileValidationService$getMandatoryFields$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfileValidationService.AnonymousClass2.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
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
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(MandatoryFieldsResponse.class);
                    kTypeTypeOf = Reflection.typeOf(MandatoryFieldsResponse.class);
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
                            MandatoryFieldsResponse mandatoryFieldsResponse2 = (MandatoryFieldsResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            WorkfileValidationService.this.cachedResponse = mandatoryFieldsResponse2;
                            return mandatoryFieldsResponse2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
            str = (String) objOpenEaasSession;
            httpClientNewHttpClient = WorkfileValidationService.this.newHttpClient();
            httpClient = httpClientNewHttpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "mandatory-fields"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.services.IWorkfileValidationService
    public Object getMandatoryFields(Continuation<? super MandatoryFieldsResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }
}
