package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.runtime.State;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PayChangeRequestHoursFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1", f = "PayChangeRequestHoursFieldView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Double> $selectedLaborTime$delegate;
    final /* synthetic */ PayChangeRequestHoursFieldVM $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1(PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM, State<Double> state, Continuation<? super PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1> continuation) {
        super(2, continuation);
        this.$vm = payChangeRequestHoursFieldVM;
        this.$selectedLaborTime$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1(this.$vm, this.$selectedLaborTime$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PayChangeRequestHoursFieldViewKt$HoursFieldView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM = this.$vm;
        Object objHoursFieldView$lambda$0 = PayChangeRequestHoursFieldViewKt.HoursFieldView$lambda$0(this.$selectedLaborTime$delegate);
        if (objHoursFieldView$lambda$0 == null) {
            objHoursFieldView$lambda$0 = "";
        }
        payChangeRequestHoursFieldVM.setText(objHoursFieldView$lambda$0.toString());
        return Unit.INSTANCE;
    }
}
