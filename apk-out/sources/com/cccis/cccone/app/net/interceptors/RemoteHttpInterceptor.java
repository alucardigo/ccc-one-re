package com.cccis.cccone.app.net.interceptors;

import com.cccis.cccone.services.interceptor.InterceptorClient;
import com.cccis.cccone.xrfmobile.services.core.HttpInterceptorConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: RemoteHttpInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/net/interceptors/RemoteHttpInterceptor;", "Lokhttp3/Interceptor;", "config", "Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;)V", "client", "Lcom/cccis/cccone/services/interceptor/InterceptorClient;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RemoteHttpInterceptor implements Interceptor {
    public static final int $stable = 8;
    private final InterceptorClient client;

    public RemoteHttpInterceptor(HttpInterceptorConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.client = new InterceptorClient(config);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return (Response) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(chain, chain.request(), new Ref.ObjectRef(), null), 1, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.net.interceptors.RemoteHttpInterceptor$intercept$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteHttpInterceptor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lokhttp3/Response;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.net.interceptors.RemoteHttpInterceptor$intercept$1", f = "RemoteHttpInterceptor.kt", i = {1, 2}, l = {36, 59, 63}, m = "invokeSuspend", n = {"requestCommand", "requestCommand"}, nl = {37, 61, 80}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Response>, Object> {
        final /* synthetic */ Interceptor.Chain $chain;
        final /* synthetic */ Request $request;
        final /* synthetic */ Ref.ObjectRef<Response> $response;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Interceptor.Chain chain, Request request, Ref.ObjectRef<Response> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$chain = chain;
            this.$request = request;
            this.$response = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RemoteHttpInterceptor.this.new AnonymousClass1(this.$chain, this.$request, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Response> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:26:0x00de  */
        /* JADX WARN: Code duplicated, block: B:29:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:30:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:33:0x010c  */
        /* JADX WARN: Code duplicated, block: B:34:0x0111  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0162, code lost:
        
            if (r2 == r0) goto L37;
         */
        /* JADX WARN: Type inference failed for: r9v9, types: [T, okhttp3.Response] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 519
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.net.interceptors.RemoteHttpInterceptor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
