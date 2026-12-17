package com.okta.authfoundation.client;

import com.okta.authfoundation.jwt.Jwks;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OidcClient.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/jwt/Jwks;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.okta.authfoundation.client.OidcClient$tokenRequest$2$jwksDeferred$1", f = "OidcClient.kt", i = {}, l = {273, 274}, m = "invokeSuspend", n = {}, s = {})
final class OidcClient$tokenRequest$2$jwksDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OidcClientResult<Jwks>>, Object> {
    int label;
    final /* synthetic */ OidcClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OidcClient$tokenRequest$2$jwksDeferred$1(OidcClient oidcClient, Continuation<? super OidcClient$tokenRequest$2$jwksDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = oidcClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OidcClient$tokenRequest$2$jwksDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super OidcClientResult<Jwks>> continuation) {
        return ((OidcClient$tokenRequest$2$jwksDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.endpointsOrNull(this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        OidcEndpoints oidcEndpoints = (OidcEndpoints) obj;
        if (oidcEndpoints == null || oidcEndpoints.getJwksUri() == null) {
            return null;
        }
        this.label = 2;
        Object objJwks = this.this$0.jwks(this);
        return objJwks == coroutine_suspended ? coroutine_suspended : objJwks;
    }
}
