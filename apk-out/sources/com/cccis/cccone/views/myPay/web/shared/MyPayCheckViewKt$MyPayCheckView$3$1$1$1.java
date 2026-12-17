package com.cccis.cccone.views.myPay.web.shared;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MyPayCheckView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$MyPayCheckView$3$1$1$1", f = "MyPayCheckView.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, nl = {110}, s = {}, v = 2)
final class MyPayCheckViewKt$MyPayCheckView$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $allowRetry;
    final /* synthetic */ MutableState<String> $errorMessage;
    final /* synthetic */ MutableState<Boolean> $isEmployeeProfileMissingInfo;
    final /* synthetic */ Function2<Exception, String, Unit> $onError;
    final /* synthetic */ MutableState<String> $url;
    final /* synthetic */ MyPayCheckViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MyPayCheckViewKt$MyPayCheckView$3$1$1$1(MutableState<String> mutableState, MyPayCheckViewModel myPayCheckViewModel, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, Function2<? super Exception, ? super String, Unit> function2, Continuation<? super MyPayCheckViewKt$MyPayCheckView$3$1$1$1> continuation) {
        super(2, continuation);
        this.$url = mutableState;
        this.$viewModel = myPayCheckViewModel;
        this.$allowRetry = mutableState2;
        this.$errorMessage = mutableState3;
        this.$isEmployeeProfileMissingInfo = mutableState4;
        this.$onError = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyPayCheckViewKt$MyPayCheckView$3$1$1$1(this.$url, this.$viewModel, this.$allowRetry, this.$errorMessage, this.$isEmployeeProfileMissingInfo, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyPayCheckViewKt$MyPayCheckView$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableState<String> mutableState2 = this.$url;
                this.L$0 = mutableState2;
                this.label = 1;
                Object url = this.$viewModel.getURL(this);
                if (url == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState = mutableState2;
                obj = url;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableState.setValue(obj);
        } catch (Exception e) {
            MyPayCheckViewKt.MyPayCheckView_iHT_50w$onGetURLError(this.$viewModel, this.$allowRetry, this.$errorMessage, this.$isEmployeeProfileMissingInfo, this.$onError, e);
        }
        return Unit.INSTANCE;
    }
}
