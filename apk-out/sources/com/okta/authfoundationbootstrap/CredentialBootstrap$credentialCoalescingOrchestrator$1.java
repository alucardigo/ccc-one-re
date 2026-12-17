package com.okta.authfoundationbootstrap;

import com.okta.authfoundation.credential.Credential;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CredentialBootstrap.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CredentialBootstrap$credentialCoalescingOrchestrator$1 extends FunctionReferenceImpl implements Function1<Continuation<? super Credential>, Object>, SuspendFunction {
    CredentialBootstrap$credentialCoalescingOrchestrator$1(Object obj) {
        super(1, obj, CredentialBootstrap.class, "realFetchCredential", "realFetchCredential(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Credential> continuation) {
        return ((CredentialBootstrap) this.receiver).realFetchCredential(continuation);
    }
}
