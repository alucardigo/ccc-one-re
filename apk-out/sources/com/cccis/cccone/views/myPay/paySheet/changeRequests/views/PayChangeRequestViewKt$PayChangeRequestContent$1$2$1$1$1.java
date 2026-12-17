package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.myPay.paySheet.NavPaths;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestViewModel;
import com.cccis.framework.core.common.objectmodel.Action;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PayChangeRequestView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1", f = "PayChangeRequestView.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, nl = {224}, s = {}, v = 2)
final class PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ PayChangeRequestViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1(LoadingViewController loadingViewController, PayChangeRequestViewModel payChangeRequestViewModel, NavHostController navHostController, Continuation<? super PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$vm = payChangeRequestViewModel;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1(this.$loadingView, this.$vm, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$loadingView.show();
                this.label = 1;
                if (this.$vm.onSubmitRequest(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LoadingViewController loadingViewController = this.$loadingView;
            final NavHostController navHostController = this.$navController;
            loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeRequestViewKt$PayChangeRequestContent$1$2$1$1$1$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    NavController.popBackStack$default((NavController) navHostController, NavPaths.PaySheetDetail, false, false, 4, (Object) null);
                }
            });
        } catch (Throwable th) {
            PayChangeRequestViewKt.PayChangeRequestContent$onError(this.$loadingView, this.$vm, th);
        }
        return Unit.INSTANCE;
    }
}
