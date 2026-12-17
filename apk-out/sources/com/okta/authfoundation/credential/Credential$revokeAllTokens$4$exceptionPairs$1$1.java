package com.okta.authfoundation.credential;

import com.okta.authfoundation.client.OidcClientResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Credential.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0018\u00010\u0001*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/okta/authfoundation/credential/RevokeTokenType;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.okta.authfoundation.credential.Credential$revokeAllTokens$4$exceptionPairs$1$1", f = "Credential.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
final class Credential$revokeAllTokens$4$exceptionPairs$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends RevokeTokenType, ? extends Exception>>, Object> {
    final /* synthetic */ Map.Entry<RevokeTokenType, String> $entry;
    int label;
    final /* synthetic */ Credential this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    Credential$revokeAllTokens$4$exceptionPairs$1$1(Credential credential, Map.Entry<? extends RevokeTokenType, String> entry, Continuation<? super Credential$revokeAllTokens$4$exceptionPairs$1$1> continuation) {
        super(2, continuation);
        this.this$0 = credential;
        this.$entry = entry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Credential$revokeAllTokens$4$exceptionPairs$1$1(this.this$0, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends RevokeTokenType, ? extends Exception>> continuation) {
        return ((Credential$revokeAllTokens$4$exceptionPairs$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exception;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getOidcClient().revokeToken(this.$entry.getValue(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        OidcClientResult.Error error = obj instanceof OidcClientResult.Error ? (OidcClientResult.Error) obj : null;
        if (error == null || (exception = error.getException()) == null) {
            return null;
        }
        return TuplesKt.to(this.$entry.getKey(), exception);
    }
}
