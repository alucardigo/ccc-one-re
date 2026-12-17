package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PayChangeCurrencyFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1", f = "PayChangeCurrencyFieldView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ MutableState<String> $input$delegate;
    final /* synthetic */ State<Boolean> $isFocused$delegate;
    final /* synthetic */ State<String> $text$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1(FocusManager focusManager, State<String> state, MutableState<String> mutableState, State<Boolean> state2, Continuation<? super PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1> continuation) {
        super(2, continuation);
        this.$focusManager = focusManager;
        this.$text$delegate = state;
        this.$input$delegate = mutableState;
        this.$isFocused$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1(this.$focusManager, this.$text$delegate, this.$input$delegate, this.$isFocused$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$4(this.$text$delegate), "$0.00") || StringsKt.isBlank(PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$4(this.$text$delegate))) {
                this.$input$delegate.setValue("");
                if (!PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$3(this.$isFocused$delegate)) {
                    FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
