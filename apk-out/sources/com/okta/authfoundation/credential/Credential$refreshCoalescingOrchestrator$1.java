package com.okta.authfoundation.credential;

import com.okta.authfoundation.client.OidcClientResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Credential.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class Credential$refreshCoalescingOrchestrator$1 extends FunctionReferenceImpl implements Function1<Continuation<? super OidcClientResult<Token>>, Object>, SuspendFunction {
    Credential$refreshCoalescingOrchestrator$1(Object obj) {
        super(1, obj, Credential.class, "performRealRefresh", "performRealRefresh(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super OidcClientResult<Token>> continuation) {
        return ((Credential) this.receiver).performRealRefresh(continuation);
    }
}
