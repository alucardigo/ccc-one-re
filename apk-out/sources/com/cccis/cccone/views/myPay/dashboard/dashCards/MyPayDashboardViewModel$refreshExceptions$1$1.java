package com.cccis.cccone.views.myPay.dashboard.dashCards;

import com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewModel;
import com.cccis.framework.core.common.api.Tracer;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MyPayDashboardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel$refreshExceptions$1$1", f = "MyPayDashboardViewModel.kt", i = {}, l = {460}, m = "invokeSuspend", n = {}, nl = {461}, s = {}, v = 2)
final class MyPayDashboardViewModel$refreshExceptions$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MyInformationViewModel $myInfoViewModel;
    int label;
    final /* synthetic */ MyPayDashboardViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MyPayDashboardViewModel$refreshExceptions$1$1(MyPayDashboardViewModel myPayDashboardViewModel, MyInformationViewModel myInformationViewModel, Continuation<? super MyPayDashboardViewModel$refreshExceptions$1$1> continuation) {
        super(2, continuation);
        this.this$0 = myPayDashboardViewModel;
        this.$myInfoViewModel = myInformationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyPayDashboardViewModel$refreshExceptions$1$1(this.this$0, this.$myInfoViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyPayDashboardViewModel$refreshExceptions$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.this$0.payrollService.getEmployeeExceptions(this.this$0.appViewModel.getRepairer().id, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$myInfoViewModel.processExceptions((List) obj);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to refresh employee exceptions", new Object[0]);
        }
        return Unit.INSTANCE;
    }
}
