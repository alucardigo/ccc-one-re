package com.okta.authfoundation.client;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OidcClient.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/client/OidcClientResult;", "Lcom/okta/authfoundation/client/OidcEndpoints;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.okta.authfoundation.client.OidcClient$Companion$create$1", f = "OidcClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OidcClient$Companion$create$1 extends SuspendLambda implements Function1<Continuation<? super OidcClientResult<OidcEndpoints>>, Object> {
    final /* synthetic */ OidcEndpoints $endpoints;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OidcClient$Companion$create$1(OidcEndpoints oidcEndpoints, Continuation<? super OidcClient$Companion$create$1> continuation) {
        super(1, continuation);
        this.$endpoints = oidcEndpoints;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new OidcClient$Companion$create$1(this.$endpoints, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super OidcClientResult<OidcEndpoints>> continuation) {
        return ((OidcClient$Companion$create$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new OidcClientResult.Success(this.$endpoints);
    }
}
