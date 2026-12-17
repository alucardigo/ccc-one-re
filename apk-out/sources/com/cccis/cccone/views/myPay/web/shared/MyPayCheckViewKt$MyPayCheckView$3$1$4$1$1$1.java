package com.cccis.cccone.views.myPay.web.shared;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.services.payroll.PayrollManagementServiceError;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.WebViewLoadingState;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MyPayCheckView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1", f = "MyPayCheckView.kt", i = {}, l = {Token.DEBUGGER}, m = "invokeSuspend", n = {}, nl = {Token.COMMENT}, s = {}, v = 2)
final class MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $allowRetry;
    final /* synthetic */ MutableState<String> $errorMessage;
    final /* synthetic */ MutableState<Boolean> $isEmployeeProfileMissingInfo;
    final /* synthetic */ Function2<Exception, String, Unit> $onError;
    final /* synthetic */ MyPayCheckViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MyPayCheckViewModel myPayCheckViewModel, Function2<? super Exception, ? super String, Unit> function2, MutableState<String> mutableState3, Continuation<? super MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1> continuation) {
        super(2, continuation);
        this.$allowRetry = mutableState;
        this.$isEmployeeProfileMissingInfo = mutableState2;
        this.$viewModel = myPayCheckViewModel;
        this.$onError = function2;
        this.$errorMessage = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1(this.$allowRetry, this.$isEmployeeProfileMissingInfo, this.$viewModel, this.$onError, this.$errorMessage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$allowRetry.setValue(Boxing.boxBoolean(true));
                this.$isEmployeeProfileMissingInfo.setValue(Boxing.boxBoolean(false));
                this.label = 1;
                Object objReloadPage = this.$viewModel.reloadPage(this);
                this = objReloadPage;
                if (objReloadPage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (PayrollManagementServiceError e) {
            MyPayCheckViewKt.MyPayCheckView_iHT_50w$onGetURLError(this.$viewModel, this.$allowRetry, this.$errorMessage, this.$isEmployeeProfileMissingInfo, this.$onError, e);
        } catch (Exception e2) {
            this.$viewModel.setLoadingState(WebViewLoadingState.LoadingError);
            this.$onError.invoke(e2, null);
        }
        return Unit.INSTANCE;
    }
}
