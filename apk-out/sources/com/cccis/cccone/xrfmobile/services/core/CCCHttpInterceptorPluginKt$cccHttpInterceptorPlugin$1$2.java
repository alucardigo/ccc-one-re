package com.cccis.cccone.xrfmobile.services.core;

import com.google.firebase.messaging.Constants;
import io.ktor.client.plugins.api.TransformResponseBodyContext;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: CCCHttpInterceptorPlugin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lio/ktor/client/plugins/api/TransformResponseBodyContext;", "response", "Lio/ktor/client/statement/HttpResponse;", "content", "Lio/ktor/utils/io/ByteReadChannel;", "requestedType", "Lio/ktor/util/reflect/TypeInfo;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2", f = "CCCHttpInterceptorPlugin.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, l = {97, 94, 113, 127, 133}, m = "invokeSuspend", n = {"response", "content", "requestedType", "contentType", "mimeType", "response", "content", "requestedType", "contentType", "mimeType", "response", "content", "requestedType", "contentType", "mimeType", "resultData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "responseInfo", "response", "content", "requestedType", "contentType", "mimeType", "resultData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "response", "content", "requestedType", "contentType", "mimeType", "resultData"}, nl = {98, 105, 119, 128, 134}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
final class CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2 extends SuspendLambda implements Function5<TransformResponseBodyContext, HttpResponse, ByteReadChannel, TypeInfo, Continuation<? super Object>, Object> {
    final /* synthetic */ IHttpInterceptorClient $interceptorClient;
    final /* synthetic */ AttributeKey<String> $requestGuid;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2(IHttpInterceptorClient iHttpInterceptorClient, AttributeKey<String> attributeKey, Continuation<? super CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2> continuation) {
        super(5, continuation);
        this.$interceptorClient = iHttpInterceptorClient;
        this.$requestGuid = attributeKey;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(TransformResponseBodyContext transformResponseBodyContext, HttpResponse httpResponse, ByteReadChannel byteReadChannel, TypeInfo typeInfo, Continuation<Object> continuation) {
        CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2 cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2 = new CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2(this.$interceptorClient, this.$requestGuid, continuation);
        cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2.L$0 = httpResponse;
        cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2.L$1 = byteReadChannel;
        cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2.L$2 = typeInfo;
        return cCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(TransformResponseBodyContext transformResponseBodyContext, HttpResponse httpResponse, ByteReadChannel byteReadChannel, TypeInfo typeInfo, Continuation<? super Object> continuation) {
        return invoke2(transformResponseBodyContext, httpResponse, byteReadChannel, typeInfo, (Continuation<Object>) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x016e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0189  */
    /* JADX WARN: Code duplicated, block: B:46:0x0219  */
    /* JADX WARN: Code duplicated, block: B:48:0x0222  */
    /* JADX WARN: Code duplicated, block: B:50:0x022b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0279  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x026b, code lost:
    
        if (r0 == r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x02a7, code lost:
    
        if (r0 == r4) goto L57;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0189, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.core.CCCHttpInterceptorPluginKt$cccHttpInterceptorPlugin$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
