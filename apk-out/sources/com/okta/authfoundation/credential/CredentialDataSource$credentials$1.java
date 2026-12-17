package com.okta.authfoundation.credential;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CredentialDataSource.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CredentialDataSource$credentials$1 extends FunctionReferenceImpl implements Function1<Continuation<? super List<Credential>>, Object>, SuspendFunction {
    CredentialDataSource$credentials$1(Object obj) {
        super(1, obj, CredentialDataSource.class, "fetchCredentialsFromStorage", "fetchCredentialsFromStorage(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<Credential>> continuation) {
        return ((CredentialDataSource) this.receiver).fetchCredentialsFromStorage(continuation);
    }
}
