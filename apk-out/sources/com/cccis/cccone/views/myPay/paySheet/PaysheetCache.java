package com.cccis.cccone.views.myPay.paySheet;

import android.content.Context;
import com.cccis.cccone.p002domainobjects.payroll.GetPaysheetByIdResponse;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PaysheetCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\nR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/PaysheetCache;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "cache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "", "savePaysheetAndPayRequests", "", "response", "Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "requests", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "paysheetId", "", "(Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaysheetAndPayRequests", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetPlusPayRequests;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAll", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetCache {
    public static final int $stable = 8;
    private final SecureFileSystemCache<String> cache;

    public PaysheetCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.cache = new SecureFileSystemCache<>(context, "paysheet_response_json_cache");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.PaysheetCache$savePaysheetAndPayRequests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaysheetCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.PaysheetCache$savePaysheetAndPayRequests$2", f = "PaysheetCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $paysheetId;
        final /* synthetic */ List<PayRequest> $requests;
        final /* synthetic */ GetPaysheetByIdResponse $response;
        int label;
        final /* synthetic */ PaysheetCache this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11012(GetPaysheetByIdResponse getPaysheetByIdResponse, List<PayRequest> list, PaysheetCache paysheetCache, int i, Continuation<? super C11012> continuation) {
            super(2, continuation);
            this.$response = getPaysheetByIdResponse;
            this.$requests = list;
            this.this$0 = paysheetCache;
            this.$paysheetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11012(this.$response, this.$requests, this.this$0, this.$paysheetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.cache.put(String.valueOf(this.$paysheetId), new JsonSerializer().serialize(new PaysheetPlusPayRequests(this.$response, this.$requests)))) {
                Tracer.traceDebug("Successfully cached GetPaysheetByIdResponse id=" + this.$paysheetId, new Object[0]);
                return Unit.INSTANCE;
            }
            throw new CCCException("Failed to cache GetPaysheetByIdResponse id=" + this.$paysheetId, null, 2, null);
        }
    }

    public final Object savePaysheetAndPayRequests(GetPaysheetByIdResponse getPaysheetByIdResponse, List<PayRequest> list, int i, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C11012(getPaysheetByIdResponse, list, this, i, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.PaysheetCache$getPaysheetAndPayRequests$2, reason: invalid class name */
    /* JADX INFO: compiled from: PaysheetCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetPlusPayRequests;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.PaysheetCache$getPaysheetAndPayRequests$2", f = "PaysheetCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PaysheetPlusPayRequests>, Object> {
        final /* synthetic */ int $paysheetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$paysheetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaysheetCache.this.new AnonymousClass2(this.$paysheetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PaysheetPlusPayRequests> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = (String) PaysheetCache.this.cache.get(String.class, String.valueOf(this.$paysheetId));
                if (str != null) {
                    return new JsonSerializer().deserialize(str, PaysheetPlusPayRequests.class);
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object getPaysheetAndPayRequests(int i, Continuation<? super PaysheetPlusPayRequests> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
    }

    public final void removeAll() {
        this.cache.clear();
    }
}
