package com.cccis.cccone.xrfmobile.services;

import io.ktor.client.plugins.HttpCallValidatorConfig;
import io.ktor.client.request.HttpRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: RFHttpClientFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "exception", "", "request", "Lio/ktor/client/request/HttpRequest;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$configureCommon$1$1", f = "RFHttpClientFactory.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {125, 138}, m = "invokeSuspend", n = {"exception", "exceptionResponse", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-RFHttpClientFactoryKt$configureCommon$1$1$responseBody$1", "exception", "exceptionResponse", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-RFHttpClientFactoryKt$configureCommon$1$1$responseBody$2"}, nl = {125, 138}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
final class RFHttpClientFactoryKt$configureCommon$1$1 extends SuspendLambda implements Function3<Throwable, HttpRequest, Continuation<? super Unit>, Object> {
    final /* synthetic */ HttpCallValidatorConfig $this_HttpResponseValidator;
    int I$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RFHttpClientFactoryKt$configureCommon$1$1(HttpCallValidatorConfig httpCallValidatorConfig, Continuation<? super RFHttpClientFactoryKt$configureCommon$1$1> continuation) {
        super(3, continuation);
        this.$this_HttpResponseValidator = httpCallValidatorConfig;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Throwable th, HttpRequest httpRequest, Continuation<? super Unit> continuation) {
        RFHttpClientFactoryKt$configureCommon$1$1 rFHttpClientFactoryKt$configureCommon$1$1 = new RFHttpClientFactoryKt$configureCommon$1$1(this.$this_HttpResponseValidator, continuation);
        rFHttpClientFactoryKt$configureCommon$1$1.L$0 = th;
        return rFHttpClientFactoryKt$configureCommon$1$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
    
        if (r9 == r1) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws com.cccis.cccone.xrfmobile.core.exceptions.CCCNetworkException, com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.RFHttpClientFactoryKt$configureCommon$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
