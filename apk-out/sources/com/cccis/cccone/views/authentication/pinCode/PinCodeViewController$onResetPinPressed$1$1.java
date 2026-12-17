package com.cccis.cccone.views.authentication.pinCode;

import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewFactory;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.authentication.LoginActivity;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PinCodeViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.authentication.pinCode.PinCodeViewController$onResetPinPressed$1$1", f = "PinCodeViewController.kt", i = {}, l = {Token.TAGGED_TEMPLATE_LITERAL}, m = "invokeSuspend", n = {}, nl = {174}, s = {}, v = 2)
final class PinCodeViewController$onResetPinPressed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseActivity $act;
    int label;
    final /* synthetic */ PinCodeViewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PinCodeViewController$onResetPinPressed$1$1(PinCodeViewController pinCodeViewController, BaseActivity baseActivity, Continuation<? super PinCodeViewController$onResetPinPressed$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pinCodeViewController;
        this.$act = baseActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PinCodeViewController$onResetPinPressed$1$1(this.this$0, this.$act, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PinCodeViewController$onResetPinPressed$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getViewModel().resetPinAsync(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PinCodeViewController pinCodeViewController = this.this$0;
        if (zBooleanValue) {
            pinCodeViewController.getActivityNavigator().setNextUI(LoginActivity.class).setExitTransitionResourceId(R.anim.slide_out_right).setEnterTransitionResourceId(R.anim.slide_in_left).showNextUI();
            this.$act.finishAfterTransition();
            this.this$0.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_APPLICATION, EventNames.EVENT_NAME_PIN_RESET, "");
            this.this$0.eventBus.post(new PinResetEvent());
        } else {
            pinCodeViewController.appDialog.displayAlertViewController(ErrorAlertViewFactory.create(this.$act, ErrorAlertType.Login, "", PinCodeViewModelKt.PIN_RESET_ERROR_MESSAGE, this.this$0.appDialog));
        }
        return Unit.INSTANCE;
    }
}
