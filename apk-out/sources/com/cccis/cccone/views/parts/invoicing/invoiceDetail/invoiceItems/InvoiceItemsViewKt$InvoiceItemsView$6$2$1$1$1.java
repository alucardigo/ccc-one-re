package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InvoiceItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1", f = "InvoiceItemsView.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, nl = {372}, s = {}, v = 2)
final class InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Function1<Continuation<? super Unit>, Object>> $flagPartCompletion$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1(MutableState<Function1<Continuation<? super Unit>, Object>> mutableState, Continuation<? super InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1> continuation) {
        super(2, continuation);
        this.$flagPartCompletion$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1(this.$flagPartCompletion$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1 function1InvoiceItemsView$lambda$6 = InvoiceItemsViewKt.InvoiceItemsView$lambda$6(this.$flagPartCompletion$delegate);
            if (function1InvoiceItemsView$lambda$6 != null) {
                this.label = 1;
                if (function1InvoiceItemsView$lambda$6.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$flagPartCompletion$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
