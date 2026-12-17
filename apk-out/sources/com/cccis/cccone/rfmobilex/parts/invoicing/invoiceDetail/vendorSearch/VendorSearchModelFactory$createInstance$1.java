package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VendorSearchModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModelFactory", f = "VendorSearchModelFactory.kt", i = {}, l = {13, 16}, m = "createInstance$parts", n = {}, nl = {14, 12}, s = {}, v = 2)
final class VendorSearchModelFactory$createInstance$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VendorSearchModelFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorSearchModelFactory$createInstance$1(VendorSearchModelFactory vendorSearchModelFactory, Continuation<? super VendorSearchModelFactory$createInstance$1> continuation) {
        super(continuation);
        this.this$0 = vendorSearchModelFactory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createInstance$parts(this);
    }
}
