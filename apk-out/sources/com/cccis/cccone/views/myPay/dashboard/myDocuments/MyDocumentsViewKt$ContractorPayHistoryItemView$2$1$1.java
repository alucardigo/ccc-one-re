package com.cccis.cccone.views.myPay.dashboard.myDocuments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.p002domainobjects.payroll.PayStatementsResponse;
import com.cccis.cccone.views.myPay.web.MyPayWebActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MyDocumentsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.myDocuments.MyDocumentsViewKt$ContractorPayHistoryItemView$2$1$1", f = "MyDocumentsView.kt", i = {1, 2}, l = {101, 103, 112}, m = "invokeSuspend", n = {"response", "ex"}, nl = {103, 105, 113}, s = {"L$0", "L$0"}, v = 2)
final class MyDocumentsViewKt$ContractorPayHistoryItemView$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ContractorPayHistoryItemViewModel $itemVM;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ MyDocumentsViewModel $vm;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MyDocumentsViewKt$ContractorPayHistoryItemView$2$1$1(LoadingViewController loadingViewController, ContractorPayHistoryItemViewModel contractorPayHistoryItemViewModel, MyDocumentsViewModel myDocumentsViewModel, Context context, Continuation<? super MyDocumentsViewKt$ContractorPayHistoryItemView$2$1$1> continuation) {
        super(2, continuation);
        this.$loadingView = loadingViewController;
        this.$itemVM = contractorPayHistoryItemViewModel;
        this.$vm = myDocumentsViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyDocumentsViewKt$ContractorPayHistoryItemView$2$1$1(this.$loadingView, this.$itemVM, this.$vm, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyDocumentsViewKt$ContractorPayHistoryItemView$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        PayStatementsResponse payStatementsResponse;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$loadingView.show();
                this.label = 1;
                obj = this.$itemVM.loadPayHistory(this);
                if (obj == coroutine_suspended) {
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
                    this.$vm.onLoadContractorPayHistoryError(exc);
                    return Unit.INSTANCE;
                }
                payStatementsResponse = (PayStatementsResponse) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.$vm.trackContractorHistoryEvent();
            Activity activity = (Activity) this.$context;
            Intent intent = new Intent(this.$context, (Class<?>) MyPayWebActivity.class);
            ContractorPayHistoryItemViewModel contractorPayHistoryItemViewModel = this.$itemVM;
            intent.putExtra(MyPayWebActivity.MyPayTitleKey, contractorPayHistoryItemViewModel.getTitle());
            intent.putExtra(MyPayWebActivity.MyPayCheckCompponentTypeKey, contractorPayHistoryItemViewModel.getType().name());
            intent.putExtra(MyPayWebActivity.ContractorPaymentsResponse, payStatementsResponse);
            activity.startActivity(intent);
            return Unit.INSTANCE;
            payStatementsResponse = (PayStatementsResponse) obj;
            this.L$0 = payStatementsResponse;
            this.label = 2;
            if (this.$loadingView.hideAsync(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.$vm.trackContractorHistoryEvent();
            Activity activity2 = (Activity) this.$context;
            Intent intent2 = new Intent(this.$context, (Class<?>) MyPayWebActivity.class);
            ContractorPayHistoryItemViewModel contractorPayHistoryItemViewModel2 = this.$itemVM;
            intent2.putExtra(MyPayWebActivity.MyPayTitleKey, contractorPayHistoryItemViewModel2.getTitle());
            intent2.putExtra(MyPayWebActivity.MyPayCheckCompponentTypeKey, contractorPayHistoryItemViewModel2.getType().name());
            intent2.putExtra(MyPayWebActivity.ContractorPaymentsResponse, payStatementsResponse);
            activity2.startActivity(intent2);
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
