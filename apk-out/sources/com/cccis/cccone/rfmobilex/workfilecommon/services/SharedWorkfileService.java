package com.cccis.cccone.rfmobilex.workfilecommon.services;

import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.GetContactsResponse;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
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
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: SharedWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/services/SharedWorkfileService;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/services/ISharedWorkfileService;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/services/WorkfileEstimatingService;", "eaasService", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "getContacts", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/GetContactsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setOtherContact", "", "contact", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "(Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInsuranceContact", "insuranceContact", "Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "(Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWorkfile", "setContactInternal", "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedWorkfileService extends WorkfileEstimatingService implements ISharedWorkfileService {

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$setContactInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedWorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService", f = "SharedWorkfileService.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {75, 137}, m = "setContactInternal", n = {"contact", "contact", "sessionId", "httpClient", "$this$use$iv", "httpClient", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-SharedWorkfileService$setContactInternal$2", "$i$f$post", "$i$f$post", "$i$f$request"}, nl = {76, 136}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedWorkfileService.this.setContactInternal(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedWorkfileService(IEaasService eaasService, IEnvironmentSettingsService environmentSettingsService) {
        super(eaasService, environmentSettingsService);
        Intrinsics.checkNotNullParameter(eaasService, "eaasService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$getContacts$2, reason: invalid class name */
    /* JADX INFO: compiled from: SharedWorkfileService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/GetContactsResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$getContacts$2", f = "SharedWorkfileService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {40, 110, 111}, m = "invokeSuspend", n = {"sessionId", "httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-SharedWorkfileService$getContacts$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sessionId", "httpClient", "$this$use$iv", "httpClient", "$this$body$iv", "$completion$iv", "$i$f$use", "$i$a$-use-SharedWorkfileService$getContacts$2$response$1", "$i$f$body"}, nl = {41, 109, 52}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetContactsResponse>, Object> {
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

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedWorkfileService.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetContactsResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:42:0x01e4 A[Catch: all -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0038, blocks: (B:8:0x0031, B:42:0x01e4, B:45:0x01ea, B:46:0x01f1), top: B:57:0x0031 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x01ea A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #2 {all -> 0x0038, blocks: (B:8:0x0031, B:42:0x01e4, B:45:0x01ea, B:46:0x01f1), top: B:57:0x0031 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objOpenEaasSession;
            final String str;
            Scope rootScope;
            HttpClient httpClient;
            HttpClient httpClient2;
            HttpClient httpClient3;
            Object objExecute;
            int i;
            String str2;
            HttpClient httpClient4;
            Closeable closeable;
            HttpClient httpClient5;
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
                    objOpenEaasSession = SharedWorkfileService.this.openEaasSession(this);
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
                        HttpClient httpClient6 = (HttpClient) this.L$4;
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.L$3;
                        Closeable closeable2 = (Closeable) this.L$2;
                        HttpClient httpClient7 = (HttpClient) this.L$1;
                        String str3 = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            str2 = str3;
                            httpClient4 = httpClient7;
                            closeable = closeable2;
                            httpClient5 = httpClient6;
                            httpClient3 = autoCloseable2;
                            i2 = i5;
                            i = i4;
                            objExecute = obj;
                            HttpResponse httpResponse = (HttpResponse) objExecute;
                            HttpClientCall call = httpResponse.getCall();
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GetContactsResponse.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(GetContactsResponse.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, kTypeTypeOf);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient4);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(closeable);
                            this.L$3 = httpClient3;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient5);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.L$12 = null;
                            this.I$0 = i2;
                            this.I$1 = i;
                            this.I$2 = 0;
                            this.label = 3;
                            objBodyNullable = call.bodyNullable(typeInfo, this);
                            if (objBodyNullable != coroutine_suspended) {
                                autoCloseable = httpClient3;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient3 = autoCloseable2;
                            throw th;
                        }
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    autoCloseable = (AutoCloseable) this.L$3;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        httpClient3 = autoCloseable;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            AutoCloseableKt.closeFinally(httpClient3, th);
                            throw th4;
                        }
                    }
                }
                if (objBodyNullable != null) {
                    GetContactsResponse getContactsResponse = (GetContactsResponse) objBodyNullable;
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    return getContactsResponse;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.GetContactsResponse");
                HttpClient httpClient8 = httpClient3;
                String str4 = SharedWorkfileService.this.getBaseUrl() + "/estimating/v1/";
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str4);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$getContacts$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return SharedWorkfileService.AnonymousClass2.invokeSuspend$lambda$0$0$0(str, (URLBuilder) obj2, (URLBuilder) obj3);
                    }
                });
                httpRequestBuilder.setMethod(HttpMethod.Get);
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient8);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                this.L$3 = httpClient3;
                this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient8);
                this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient8);
                this.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient8);
                this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient8);
                this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                this.L$11 = SpillingKt.nullOutSpilledVariable(httpClient8);
                this.L$12 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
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
                    httpClient4 = httpClient;
                    closeable = httpClient2;
                    httpClient5 = httpClient8;
                    i2 = 0;
                    HttpResponse httpResponse2 = (HttpResponse) objExecute;
                    HttpClientCall call2 = httpResponse2.getCall();
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(GetContactsResponse.class);
                    kTypeTypeOf = Reflection.typeOf(GetContactsResponse.class);
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, kTypeTypeOf);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient4);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(closeable);
                    this.L$3 = httpClient3;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$7 = null;
                    this.L$8 = null;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.L$11 = null;
                    this.L$12 = null;
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.I$2 = 0;
                    this.label = 3;
                    objBodyNullable = call2.bodyNullable(typeInfo2, this);
                    if (objBodyNullable != coroutine_suspended) {
                        autoCloseable = httpClient3;
                        if (objBodyNullable != null) {
                            GetContactsResponse getContactsResponse2 = (GetContactsResponse) objBodyNullable;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            return getContactsResponse2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.GetContactsResponse");
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                throw th;
            }
            str = (String) objOpenEaasSession;
            KoinComponent koinComponent = SharedWorkfileService.this;
            StringQualifier stringQualifierQualifier = QualifierKt.qualifier("EaaS");
            if (koinComponent instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) koinComponent).getScope();
            } else {
                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
            }
            httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
            httpClient2 = httpClient;
            httpClient3 = httpClient2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments(uRLBuilder, new String[]{str, "contacts"}, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService
    public Object getContacts(Continuation<? super GetContactsResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$setOtherContact$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedWorkfileService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$setOtherContact$2", f = "SharedWorkfileService.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, nl = {61}, s = {}, v = 2)
    static final class C09602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StandardContact $contact;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09602(StandardContact standardContact, Continuation<? super C09602> continuation) {
            super(2, continuation);
            this.$contact = standardContact;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedWorkfileService.this.new C09602(this.$contact, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SharedWorkfileService.this.setContactInternal(this.$contact, this) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService
    public Object setOtherContact(StandardContact standardContact, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09602(standardContact, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$setInsuranceContact$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedWorkfileService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$setInsuranceContact$2", f = "SharedWorkfileService.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, nl = {66}, s = {}, v = 2)
    static final class C09592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InsuranceContact $insuranceContact;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09592(InsuranceContact insuranceContact, Continuation<? super C09592> continuation) {
            super(2, continuation);
            this.$insuranceContact = insuranceContact;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedWorkfileService.this.new C09592(this.$insuranceContact, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SharedWorkfileService.this.setContactInternal(this.$insuranceContact, this) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService
    public Object setInsuranceContact(InsuranceContact insuranceContact, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09592(insuranceContact, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$saveWorkfile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedWorkfileService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$saveWorkfile$2", f = "SharedWorkfileService.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, nl = {71}, s = {}, v = 2)
    static final class C09582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09582(Continuation<? super C09582> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedWorkfileService.this.new C09582(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09582) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Saving workfile to EaaS...", null, 2, null);
                this.label = 1;
                if (SharedWorkfileService.this.getEaasService().saveSession(false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully saved workfile to EaaS.", null, 2, null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService
    public Object saveWorkfile(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09582(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object setContactInternal(Object obj, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        final String str;
        HttpClient httpClient;
        HttpClient httpClient2;
        HttpClient httpClient3;
        AutoCloseable autoCloseable;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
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
        Object objOpenEaasSession = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objOpenEaasSession);
                anonymousClass1.L$0 = obj;
                anonymousClass1.label = 1;
                objOpenEaasSession = openEaasSession(anonymousClass1);
                if (objOpenEaasSession != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = anonymousClass1.I$4;
                int i3 = anonymousClass1.I$3;
                int i4 = anonymousClass1.I$2;
                int i5 = anonymousClass1.I$1;
                int i6 = anonymousClass1.I$0;
                autoCloseable = (AutoCloseable) anonymousClass1.L$4;
                Object obj2 = anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objOpenEaasSession);
                    AutoCloseableKt.closeFinally(autoCloseable, null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(autoCloseable, th);
                        throw th2;
                    }
                }
            }
            obj = anonymousClass1.L$0;
            ResultKt.throwOnFailure(objOpenEaasSession);
            HttpClient httpClient4 = httpClient3;
            String str2 = getBaseUrl() + "/estimating/v1/";
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            httpRequestBuilder.setMethod(HttpMethod.Post);
            HttpRequestKt.url(httpRequestBuilder, str2);
            HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
            httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return SharedWorkfileService.setContactInternal$lambda$0$0$0(str, (URLBuilder) obj3, (URLBuilder) obj4);
                }
            });
            if (obj == null) {
                httpRequestBuilder.setBody(NullBody.INSTANCE);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                try {
                    kTypeTypeOf2 = Reflection.typeOf(Object.class);
                } catch (Throwable unused) {
                    kTypeTypeOf2 = null;
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf2));
            } else if (obj instanceof OutgoingContent) {
                httpRequestBuilder.setBody(obj);
                httpRequestBuilder.setBodyType(null);
            } else {
                httpRequestBuilder.setBody(obj);
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(Object.class);
                } catch (Throwable unused2) {
                    kTypeTypeOf = null;
                }
                httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass2, kTypeTypeOf));
            }
            httpRequestBuilder.setMethod(HttpMethod.Post);
            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(httpClient);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(httpClient2);
            anonymousClass1.L$4 = httpClient3;
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(httpClient4);
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(httpClient4);
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
            anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(httpClient4);
            anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            anonymousClass1.L$11 = SpillingKt.nullOutSpilledVariable(httpClient4);
            anonymousClass1.L$12 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            anonymousClass1.I$0 = 0;
            anonymousClass1.I$1 = 0;
            anonymousClass1.I$2 = 0;
            anonymousClass1.I$3 = 0;
            anonymousClass1.I$4 = 0;
            anonymousClass1.label = 2;
            objOpenEaasSession = httpStatement.execute(anonymousClass1);
            if (objOpenEaasSession != coroutine_suspended) {
                autoCloseable = httpClient3;
                AutoCloseableKt.closeFinally(autoCloseable, null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            autoCloseable = httpClient3;
            throw th;
        }
        str = (String) objOpenEaasSession;
        SharedWorkfileService sharedWorkfileService = this;
        httpClient = (HttpClient) (sharedWorkfileService instanceof KoinScopeComponent ? ((KoinScopeComponent) sharedWorkfileService).getScope() : sharedWorkfileService.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(HttpClient.class), QualifierKt.qualifier("EaaS"), null);
        httpClient2 = httpClient;
        httpClient3 = httpClient2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setContactInternal$lambda$0$0$0(String str, URLBuilder url, URLBuilder it) {
        Intrinsics.checkNotNullParameter(url, "$this$url");
        Intrinsics.checkNotNullParameter(it, "it");
        URLBuilderKt.appendPathSegments(url, new String[]{str, "contacts"}, true);
        return Unit.INSTANCE;
    }
}
