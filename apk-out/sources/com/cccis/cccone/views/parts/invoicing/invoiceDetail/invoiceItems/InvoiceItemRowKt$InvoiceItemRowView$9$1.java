package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InvoiceItemRow.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$InvoiceItemRowView$9$1", f = "InvoiceItemRow.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, nl = {289}, s = {}, v = 2)
final class InvoiceItemRowKt$InvoiceItemRowView$9$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ SwipeToDismissBoxState $swipeState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InvoiceItemRowKt$InvoiceItemRowView$9$1(SwipeToDismissBoxState swipeToDismissBoxState, Continuation<? super InvoiceItemRowKt$InvoiceItemRowView$9$1> continuation) {
        super(1, continuation);
        this.$swipeState = swipeToDismissBoxState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InvoiceItemRowKt$InvoiceItemRowView$9$1(this.$swipeState, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InvoiceItemRowKt$InvoiceItemRowView$9$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$swipeState.snapTo(SwipeToDismissBoxValue.Settled, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
