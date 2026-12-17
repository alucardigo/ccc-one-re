package com.cccis.cccone.views.myPay.dashboard.myInformation;

import android.content.Context;
import android.content.Intent;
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

/* JADX INFO: compiled from: MyInformationView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewKt$MyInfoItemView$1$1$1", f = "MyInformationView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class MyInformationViewKt$MyInfoItemView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MyInformationItemViewModel $itemVM;
    final /* synthetic */ MyInformationViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MyInformationViewKt$MyInfoItemView$1$1$1(MyInformationViewModel myInformationViewModel, MyInformationItemViewModel myInformationItemViewModel, Context context, Continuation<? super MyInformationViewKt$MyInfoItemView$1$1$1> continuation) {
        super(2, continuation);
        this.$vm = myInformationViewModel;
        this.$itemVM = myInformationItemViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyInformationViewKt$MyInfoItemView$1$1$1(this.$vm, this.$itemVM, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyInformationViewKt$MyInfoItemView$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$vm.trackAnalytics(this.$itemVM.getTitle());
        Context context = this.$context;
        Intent intent = new Intent(this.$context, (Class<?>) MyPayWebActivity.class);
        MyInformationItemViewModel myInformationItemViewModel = this.$itemVM;
        intent.putExtra(MyPayWebActivity.MyPayTitleKey, myInformationItemViewModel.getTitle());
        intent.putExtra(MyPayWebActivity.MyPayCheckCompponentTypeKey, myInformationItemViewModel.getType().name());
        context.startActivity(intent);
        return Unit.INSTANCE;
    }
}
