package com.cccis.cccone.services.jumpstart;

import android.content.res.AssetManager;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.estimating.MockEstimatingService;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.io.IOUtil;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MockJumpStartService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JN\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0014H\u0096@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\""}, d2 = {"Lcom/cccis/cccone/services/jumpstart/MockJumpStartService;", "Lcom/cccis/cccone/services/jumpstart/IJumpStartService;", "assetManager", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "getEstimatingService", "()Lcom/cccis/cccone/services/estimating/IEstimatingService;", "jumpStartBegin", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "userId", "", "repairerId", "", "repairFacilityId", "vin", "", "onBeforeJumpStartBegin", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "(JIILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDisambiguationQuestions", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "request", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileIdString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockJumpStartService implements IJumpStartService {
    public static final int $stable = 8;
    private final AssetManager assetManager;
    private final IEstimatingService estimatingService;

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.MockJumpStartService$buildEstimate$1, reason: invalid class name */
    /* JADX INFO: compiled from: MockJumpStartService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.MockJumpStartService", f = "MockJumpStartService.kt", i = {0}, l = {86}, m = "buildEstimate", n = {"request"}, nl = {87}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockJumpStartService.this.buildEstimate(null, this);
        }
    }

    public MockJumpStartService(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.assetManager = assetManager;
        this.estimatingService = new MockEstimatingService();
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public IEstimatingService getEstimatingService() {
        return this.estimatingService;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.MockJumpStartService$jumpStartBegin$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockJumpStartService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.MockJumpStartService$jumpStartBegin$2", f = "MockJumpStartService.kt", i = {}, l = {29, 31}, m = "invokeSuspend", n = {}, nl = {31, 35}, s = {}, v = 2)
    static final class C09902 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JumpStartBeginResponse>, Object> {
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $onBeforeJumpStartBegin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09902(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super C09902> continuation) {
            super(2, continuation);
            this.$onBeforeJumpStartBegin = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MockJumpStartService.this.new C09902(this.$onBeforeJumpStartBegin, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JumpStartBeginResponse> continuation) {
            return ((C09902) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.services.jumpstart.MockJumpStartService.C09902.AnonymousClass1(r6.$onBeforeJumpStartBegin, null), r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.io.IOException {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4b
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L30
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r4
                r4 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
                if (r7 != r0) goto L30
                goto L4a
            L30:
                kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
                kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
                com.cccis.cccone.services.jumpstart.MockJumpStartService$jumpStartBegin$2$1 r1 = new com.cccis.cccone.services.jumpstart.MockJumpStartService$jumpStartBegin$2$1
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r4 = r6.$onBeforeJumpStartBegin
                r1.<init>(r4, r2)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r4)
                if (r7 != r0) goto L4b
            L4a:
                return r0
            L4b:
                com.cccis.cccone.services.jumpstart.MockJumpStartService r6 = com.cccis.cccone.services.jumpstart.MockJumpStartService.this
                android.content.res.AssetManager r6 = com.cccis.cccone.services.jumpstart.MockJumpStartService.access$getAssetManager$p(r6)
                java.lang.String r7 = "universalKeys.json"
                java.io.InputStream r6 = r6.open(r7)
                java.io.Closeable r6 = (java.io.Closeable) r6
                r7 = r6
                java.io.InputStream r7 = (java.io.InputStream) r7     // Catch: java.lang.Throwable -> La1
                byte[] r7 = com.cccis.framework.core.common.io.IOUtil.getBytesFromStream(r7)     // Catch: java.lang.Throwable -> La1
                java.lang.String r0 = "getBytesFromStream(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> La1
                java.nio.charset.Charset r0 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> La1
                java.lang.String r1 = "defaultCharset(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> La1
                java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> La1
                r1.<init>(r7, r0)     // Catch: java.lang.Throwable -> La1
                r7 = r1
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Throwable -> La1
                int r7 = r7.length()     // Catch: java.lang.Throwable -> La1
                if (r7 <= 0) goto L99
                com.cccis.framework.core.common.serialization.JsonSerializer r7 = new com.cccis.framework.core.common.serialization.JsonSerializer     // Catch: com.google.gson.JsonSyntaxException -> L8e java.lang.Throwable -> La1
                r7.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L8e java.lang.Throwable -> La1
                java.lang.Class<com.cccis.cccone.domainobjects.jumpstart.JumpStartBeginResponse> r0 = com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse.class
                java.lang.Object r7 = r7.deserialize(r1, r0)     // Catch: com.google.gson.JsonSyntaxException -> L8e java.lang.Throwable -> La1
                com.cccis.cccone.domainobjects.jumpstart.JumpStartBeginResponse r7 = (com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse) r7     // Catch: com.google.gson.JsonSyntaxException -> L8e java.lang.Throwable -> La1
                kotlin.io.CloseableKt.closeFinally(r6, r2)
                return r7
            L8e:
                r7 = move-exception
                com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException r0 = new com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException     // Catch: java.lang.Throwable -> La1
                java.lang.Class<com.cccis.cccone.domainobjects.jumpstart.JumpStartBeginResponse> r2 = com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse.class
                java.lang.Throwable r7 = (java.lang.Throwable) r7     // Catch: java.lang.Throwable -> La1
                r0.<init>(r1, r2, r7)     // Catch: java.lang.Throwable -> La1
                throw r0     // Catch: java.lang.Throwable -> La1
            L99:
                java.lang.Exception r7 = new java.lang.Exception     // Catch: java.lang.Throwable -> La1
                java.lang.String r0 = "Unable to read universal keys json"
                r7.<init>(r0)     // Catch: java.lang.Throwable -> La1
                throw r7     // Catch: java.lang.Throwable -> La1
            La1:
                r7 = move-exception
                throw r7     // Catch: java.lang.Throwable -> La3
            La3:
                r0 = move-exception
                kotlin.io.CloseableKt.closeFinally(r6, r7)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.jumpstart.MockJumpStartService.C09902.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.MockJumpStartService$jumpStartBegin$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MockJumpStartService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.MockJumpStartService$jumpStartBegin$2$1", f = "MockJumpStartService.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $onBeforeJumpStartBegin;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onBeforeJumpStartBegin = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onBeforeJumpStartBegin, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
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
                Function1<Continuation<? super Boolean>, Object> function1 = this.$onBeforeJumpStartBegin;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }
        }
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public Object jumpStartBegin(long j, int i, int i2, String str, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super JumpStartBeginResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09902(function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.MockJumpStartService$getDisambiguationQuestions$2, reason: invalid class name */
    /* JADX INFO: compiled from: MockJumpStartService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.MockJumpStartService$getDisambiguationQuestions$2", f = "MockJumpStartService.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, nl = {61}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DisambiguationResponse>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MockJumpStartService.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DisambiguationResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            InputStream inputStreamOpen = MockJumpStartService.this.assetManager.open("jumpstart_questions.json");
            try {
                byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
                Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
                String str = new String(bytesFromStream, charsetDefaultCharset);
                if (str.length() > 0) {
                    try {
                        Object objDeserialize = new JsonSerializer().deserialize(str, (Class<Object>) DisambiguationResponse.class);
                        Intrinsics.checkNotNull(objDeserialize);
                        DisambiguationResponse disambiguationResponse = (DisambiguationResponse) objDeserialize;
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        return disambiguationResponse;
                    } catch (JsonSyntaxException e) {
                        throw new CCCJsonDeserializationException(str, DisambiguationResponse.class, e);
                    }
                }
                throw new Exception("Unable to read jumpstart questions json");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        }
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public Object getDisambiguationQuestions(DisambiguationRequest disambiguationRequest, String str, Continuation<? super DisambiguationResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public Object buildEstimate(BuildEstimateRequest buildEstimateRequest, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(buildEstimateRequest);
            anonymousClass1.label = 1;
            if (DelayKt.delay(4000L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public String workfileIdString() {
        return "WF=null";
    }
}
