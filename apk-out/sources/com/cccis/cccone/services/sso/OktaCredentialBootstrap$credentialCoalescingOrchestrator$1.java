package com.cccis.cccone.services.sso;

import com.okta.authfoundation.credential.Credential;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: OktaCredentialBootstrap.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class OktaCredentialBootstrap$credentialCoalescingOrchestrator$1 extends FunctionReferenceImpl implements Function1<Continuation<? super Credential>, Object>, SuspendFunction {
    OktaCredentialBootstrap$credentialCoalescingOrchestrator$1(Object obj) {
        super(1, obj, OktaCredentialBootstrap.class, "realFetchCredential", "realFetchCredential(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Credential> continuation) {
        return ((OktaCredentialBootstrap) this.receiver).realFetchCredential(continuation);
    }
}
