package com.okta.authfoundation.client;

import com.okta.authfoundation.client.internal.NetworkUtilsKt;
import com.okta.authfoundation.credential.SerializableToken;
import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Request;

/* JADX INFO: compiled from: OidcClient.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/credential/Token;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.okta.authfoundation.client.OidcClient$tokenRequest$2$tokenDeferred$1", f = "OidcClient.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
final class OidcClient$tokenRequest$2$tokenDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OidcClientResult<Token>>, Object> {
    final /* synthetic */ Request $request;
    int label;
    final /* synthetic */ OidcClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OidcClient$tokenRequest$2$tokenDeferred$1(OidcClient oidcClient, Request request, Continuation<? super OidcClient$tokenRequest$2$tokenDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = oidcClient;
        this.$request = request;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OidcClient$tokenRequest$2$tokenDeferred$1(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OidcClientResult<Token>> continuation) {
        return ((OidcClient$tokenRequest$2$tokenDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        this.label = 1;
        Object objPerformRequest$default = NetworkUtilsKt.performRequest$default(this.this$0, SerializableToken.INSTANCE.serializer(), this.$request, null, new Function1<SerializableToken, Token>() { // from class: com.okta.authfoundation.client.OidcClient$tokenRequest$2$tokenDeferred$1.1
            @Override // kotlin.jvm.functions.Function1
            public final Token invoke(SerializableToken serializableToken) {
                Intrinsics.checkNotNullParameter(serializableToken, "serializableToken");
                return serializableToken.asToken();
            }
        }, this, 4, null);
        return objPerformRequest$default == coroutine_suspended ? coroutine_suspended : objPerformRequest$default;
    }
}
