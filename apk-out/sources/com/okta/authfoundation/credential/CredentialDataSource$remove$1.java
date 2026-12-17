package com.okta.authfoundation.credential;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CredentialDataSource.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.okta.authfoundation.credential.CredentialDataSource", f = "CredentialDataSource.kt", i = {0}, l = {110}, m = "remove$auth_foundation_release", n = {"credential"}, s = {"L$0"})
final class CredentialDataSource$remove$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CredentialDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CredentialDataSource$remove$1(CredentialDataSource credentialDataSource, Continuation<? super CredentialDataSource$remove$1> continuation) {
        super(continuation);
        this.this$0 = credentialDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.remove$auth_foundation_release(null, this);
    }
}
