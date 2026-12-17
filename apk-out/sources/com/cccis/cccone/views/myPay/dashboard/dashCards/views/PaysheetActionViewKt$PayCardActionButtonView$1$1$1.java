package com.cccis.cccone.views.myPay.dashboard.dashCards.views;

import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PaysheetActionView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$PayCardActionButtonView$1$1$1", f = "PaysheetActionView.kt", i = {2}, l = {58, 59, 63}, m = "invokeSuspend", n = {"e"}, nl = {59, 60, 64}, s = {"L$0"}, v = 2)
final class PaysheetActionViewKt$PayCardActionButtonView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IPayCardAction $action;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ Function0<Unit> $onViewPayDetails;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaysheetActionViewKt$PayCardActionButtonView$1$1$1(LoadingViewController loadingViewController, IPayCardAction iPayCardAction, Function0<Unit> function0, Continuation<? super PaysheetActionViewKt$PayCardActionButtonView$1$1$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$action = iPayCardAction;
        this.$onViewPayDetails = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaysheetActionViewKt$PayCardActionButtonView$1$1$1(this.$loadingView, this.$action, this.$onViewPayDetails, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaysheetActionViewKt$PayCardActionButtonView$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$loadingView.show();
                this.label = 1;
                if (this.$action.onAction(this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.$action.onError(exc);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$onViewPayDetails.invoke();
            return Unit.INSTANCE;
            this.label = 2;
            if (this.$loadingView.hideAsync(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.$onViewPayDetails.invoke();
        } catch (Exception e) {
            this.L$0 = e;
            this.label = 3;
            if (this.$loadingView.hideAsync(this) != coroutine_suspended) {
                exc = e;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
