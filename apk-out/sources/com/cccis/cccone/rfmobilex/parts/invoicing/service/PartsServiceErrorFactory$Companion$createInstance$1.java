package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: PartsServiceErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsServiceErrorFactory$Companion", f = "PartsServiceErrorFactory.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {31, 53}, m = "createInstance", n = {"ex", "message", "saveAsDraft", "serverResponseEx", "clientRequestEx", "$this$createInstance_u24lambda_u240", "$i$a$-runCatching-PartsServiceErrorFactory$Companion$createInstance$errorJson$1", "ex", "message", "saveAsDraft", "serverResponseEx", "clientRequestEx", "$this$createInstance_u24lambda_u242", "$i$a$-runCatching-PartsServiceErrorFactory$Companion$createInstance$errorJson$2"}, nl = {31, 53}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 2)
final class PartsServiceErrorFactory$Companion$createInstance$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PartsServiceErrorFactory.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PartsServiceErrorFactory$Companion$createInstance$1(PartsServiceErrorFactory.Companion companion, Continuation<? super PartsServiceErrorFactory$Companion$createInstance$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createInstance(null, null, null, this);
    }
}
