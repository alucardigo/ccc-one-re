package com.okta.authfoundation.client.internal;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.okta.authfoundation.client.OidcClient;
import com.okta.authfoundation.client.OidcClientResult;
import com.okta.authfoundation.client.OidcConfiguration;
import com.okta.authfoundation.credential.Credential;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.okio.OkioStreamsKt;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a^\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000e2\u001d\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002H\u000b0\u0011¢\u0006\u0002\b\u0013H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001aQ\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001ag\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00170\n\"\u0004\b\u0000\u0010\u0018\"\u0004\b\u0001\u0010\u0017*\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\u0018\u0012\u0004\u0012\u0002H\u00170\u000eH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\n*\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\n*\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a(\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0012H\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"await", "Lokhttp3/Response;", "Lokhttp3/Call;", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRequest", "Lcom/okta/authfoundation/client/OidcConfiguration;", "request", "Lokhttp3/Request;", "(Lcom/okta/authfoundation/client/OidcConfiguration;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "internalPerformRequest", "Lcom/okta/authfoundation/client/OidcClientResult;", "T", "Lcom/okta/authfoundation/client/OidcClient;", "shouldAttemptJsonDeserialization", "Lkotlin/Function1;", "", "responseHandler", "Lkotlin/Function2;", "Lokio/BufferedSource;", "Lkotlin/ExtensionFunctionType;", "(Lcom/okta/authfoundation/client/OidcClient;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/okta/authfoundation/client/OidcConfiguration;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performRequest", "Dto", "Raw", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "responseMapper", "(Lcom/okta/authfoundation/client/OidcClient;Lkotlinx/serialization/DeserializationStrategy;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/okta/authfoundation/client/OidcClient;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performRequestNonJson", "", "toOidcClientResultError", "configuration", "responseBody", "auth-foundation_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class NetworkUtilsKt {

    /* JADX INFO: renamed from: com.okta.authfoundation.client.internal.NetworkUtilsKt$executeRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.internal.NetworkUtilsKt", f = "NetworkUtils.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {136, 137}, m = "executeRequest", n = {"$this$executeRequest", "request", "retryCount", "requestToExecute", "rateLimitErrorCode", "$this$executeRequest", "request", "retryCount", "requestToExecute", "rateLimitErrorCode"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return NetworkUtilsKt.executeRequest(null, null, this);
        }
    }

    public static /* synthetic */ Object performRequest$default(OidcClient oidcClient, DeserializationStrategy deserializationStrategy, Request request, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1<Response, Boolean>() { // from class: com.okta.authfoundation.client.internal.NetworkUtilsKt.performRequest.2
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Response it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it.getIsSuccessful());
                }
            };
        }
        return performRequest(oidcClient, deserializationStrategy, request, function1, function2, continuation);
    }

    public static final <Raw, Dto> Object performRequest(final OidcClient oidcClient, final DeserializationStrategy<Raw> deserializationStrategy, Request request, Function1<? super Response, Boolean> function1, final Function1<? super Raw, ? extends Dto> function2, Continuation<? super OidcClientResult<Dto>> continuation) {
        if (request.header("accept") == null) {
            request = request.newBuilder().addHeader("accept", "application/json").build();
        }
        return internalPerformRequest(oidcClient, request, function1, new Function2<OidcConfiguration, BufferedSource, Dto>() { // from class: com.okta.authfoundation.client.internal.NetworkUtilsKt.performRequest.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.jvm.functions.Function2
            public final Dto invoke(OidcConfiguration internalPerformRequest, BufferedSource responseBody) {
                Intrinsics.checkNotNullParameter(internalPerformRequest, "$this$internalPerformRequest");
                Intrinsics.checkNotNullParameter(responseBody, "responseBody");
                return function2.invoke((Raw) OkioStreamsKt.decodeFromBufferedSource(oidcClient.getConfiguration().getJson(), deserializationStrategy, responseBody));
            }
        }, continuation);
    }

    /* JADX INFO: renamed from: com.okta.authfoundation.client.internal.NetworkUtilsKt$performRequest$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkUtils.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lokhttp3/Response;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.internal.NetworkUtilsKt$performRequest$5", f = "NetworkUtils.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class C13015 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OidcClientResult<Response>>, Object> {
        final /* synthetic */ Request $request;
        final /* synthetic */ OidcClient $this_performRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13015(OidcClient oidcClient, Request request, Continuation<? super C13015> continuation) {
            super(2, continuation);
            this.$this_performRequest = oidcClient;
            this.$request = request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13015(this.$this_performRequest, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OidcClientResult<Response>> continuation) {
            return ((C13015) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = NetworkUtilsKt.executeRequest(this.$this_performRequest.getConfiguration(), this.$request, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new OidcClientResult.Success((Response) obj);
            } catch (Exception e) {
                return new OidcClientResult.Error(e);
            }
        }
    }

    public static final Object performRequestNonJson(OidcClient oidcClient, Request request, Continuation<? super OidcClientResult<Unit>> continuation) {
        return internalPerformRequest$default(oidcClient, request, null, new Function2<OidcConfiguration, BufferedSource, Unit>() { // from class: com.okta.authfoundation.client.internal.NetworkUtilsKt.performRequestNonJson.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OidcConfiguration internalPerformRequest, BufferedSource it) {
                Intrinsics.checkNotNullParameter(internalPerformRequest, "$this$internalPerformRequest");
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(OidcConfiguration oidcConfiguration, BufferedSource bufferedSource) {
                invoke2(oidcConfiguration, bufferedSource);
                return Unit.INSTANCE;
            }
        }, continuation, 2, null);
    }

    public static /* synthetic */ Object internalPerformRequest$default(OidcClient oidcClient, Request request, Function1 function1, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1<Response, Boolean>() { // from class: com.okta.authfoundation.client.internal.NetworkUtilsKt.internalPerformRequest.2
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Response it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it.getIsSuccessful());
                }
            };
        }
        return internalPerformRequest(oidcClient, request, (Function1<? super Response, Boolean>) function1, function2, continuation);
    }

    public static final <T> Object internalPerformRequest(final OidcClient oidcClient, Request request, Function1<? super Response, Boolean> function1, final Function2<? super OidcConfiguration, ? super BufferedSource, ? extends T> function2, Continuation<? super OidcClientResult<T>> continuation) {
        Request requestBuild;
        Credential credential = oidcClient.getCredential();
        if (credential != null && (requestBuild = request.newBuilder().tag((Class<? super Credential>) Credential.class, credential).build()) != null) {
            request = requestBuild;
        }
        return internalPerformRequest(oidcClient.getConfiguration(), request, function1, new Function1<BufferedSource, T>() { // from class: com.okta.authfoundation.client.internal.NetworkUtilsKt.internalPerformRequest.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final T invoke(BufferedSource it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return function2.invoke(oidcClient.getConfiguration(), it);
            }
        }, continuation);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.okta.authfoundation.client.internal.NetworkUtilsKt$internalPerformRequest$5, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.authfoundation.client.internal.NetworkUtilsKt$internalPerformRequest$5", f = "NetworkUtils.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OidcClientResult<T>>, Object> {
        final /* synthetic */ Request $request;
        final /* synthetic */ Function1<BufferedSource, T> $responseHandler;
        final /* synthetic */ Function1<Response, Boolean> $shouldAttemptJsonDeserialization;
        final /* synthetic */ OidcConfiguration $this_internalPerformRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(OidcConfiguration oidcConfiguration, Request request, Function1<? super Response, Boolean> function1, Function1<? super BufferedSource, ? extends T> function2, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$this_internalPerformRequest = oidcConfiguration;
            this.$request = request;
            this.$shouldAttemptJsonDeserialization = function1;
            this.$responseHandler = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$this_internalPerformRequest, this.$request, this.$shouldAttemptJsonDeserialization, this.$responseHandler, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OidcClientResult<T>> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OidcClientResult.Success oidcClientResultError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = NetworkUtilsKt.executeRequest(this.$this_internalPerformRequest, this.$request, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                Response response2 = response;
                Function1<Response, Boolean> function1 = this.$shouldAttemptJsonDeserialization;
                Function1<BufferedSource, T> function2 = this.$responseHandler;
                OidcConfiguration oidcConfiguration = this.$this_internalPerformRequest;
                try {
                    ResponseBody responseBodyBody = response2.body();
                    Intrinsics.checkNotNull(responseBodyBody);
                    BufferedSource source = responseBodyBody.getSource();
                    if (!function1.invoke(response).booleanValue()) {
                        oidcClientResultError = NetworkUtilsKt.toOidcClientResultError(response, oidcConfiguration, source);
                    } else {
                        oidcClientResultError = new OidcClientResult.Success(function2.invoke(source));
                    }
                    CloseableKt.closeFinally(response2, null);
                    return oidcClientResultError;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(response2, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                return new OidcClientResult.Error(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bb, code lost:
    
        if (r0 == r2) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00bb -> B:13:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object executeRequest(com.okta.authfoundation.client.OidcConfiguration r21, okhttp3.Request r22, kotlin.coroutines.Continuation<? super okhttp3.Response> r23) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okta.authfoundation.client.internal.NetworkUtilsKt.executeRequest(com.okta.authfoundation.client.OidcConfiguration, okhttp3.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> OidcClientResult<T> toOidcClientResultError(Response response, OidcConfiguration oidcConfiguration, BufferedSource bufferedSource) {
        ErrorResponse errorResponse;
        try {
            Json json = oidcConfiguration.getJson();
            KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(json.getSerializersModule(), Reflection.typeOf(ErrorResponse.class));
            Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            errorResponse = (ErrorResponse) OkioStreamsKt.decodeFromBufferedSource(json, kSerializerSerializer, bufferedSource);
        } catch (Exception unused) {
            errorResponse = null;
        }
        return new OidcClientResult.Error(new OidcClientResult.Error.HttpResponseException(response.code(), errorResponse != null ? errorResponse.getError() : null, errorResponse != null ? errorResponse.getErrorDescription() : null));
    }

    public static final Object performRequest(OidcClient oidcClient, Request request, Continuation<? super OidcClientResult<Response>> continuation) {
        JobKt.ensureActive(continuation.get$context());
        return BuildersKt.withContext(oidcClient.getConfiguration().getIoDispatcher(), new C13015(oidcClient, request, null), continuation);
    }

    public static final <T> Object internalPerformRequest(OidcConfiguration oidcConfiguration, Request request, Function1<? super Response, Boolean> function1, Function1<? super BufferedSource, ? extends T> function2, Continuation<? super OidcClientResult<T>> continuation) {
        JobKt.ensureActive(continuation.get$context());
        return BuildersKt.withContext(oidcConfiguration.getIoDispatcher(), new AnonymousClass5(oidcConfiguration, request, function1, function2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object await(Call call, Continuation<? super Response> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        ContinuationCallback continuationCallback = new ContinuationCallback(call, cancellableContinuationImpl2);
        FirebasePerfOkHttpClient.enqueue(call, continuationCallback);
        cancellableContinuationImpl2.invokeOnCancellation(continuationCallback);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
