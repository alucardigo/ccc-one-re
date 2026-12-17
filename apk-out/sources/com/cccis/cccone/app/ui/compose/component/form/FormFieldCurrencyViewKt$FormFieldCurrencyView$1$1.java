package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FormFieldCurrencyView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1", f = "FormFieldCurrencyView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ State<FormFieldProperty<CurrencyModel>> $property$delegate;
    final /* synthetic */ String $text;
    final /* synthetic */ MutableState<TextFieldValue> $textFieldValueState$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1(String str, FocusManager focusManager, State<FormFieldProperty<CurrencyModel>> state, MutableState<TextFieldValue> mutableState, Continuation<? super FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$focusManager = focusManager;
        this.$property$delegate = state;
        this.$textFieldValueState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1(this.$text, this.$focusManager, this.$property$delegate, this.$textFieldValueState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (StringsKt.isBlank(this.$text) && !FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$1(this.$property$delegate).isFocused()) {
            FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
        }
        MutableState<TextFieldValue> mutableState = this.$textFieldValueState$delegate;
        TextFieldValue textFieldValueFormFieldCurrencyView_lD080Zs$lambda$3 = FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$3(mutableState);
        String str = this.$text;
        mutableState.setValue(TextFieldValue.m9093copy3r_uNRQ$default(textFieldValueFormFieldCurrencyView_lD080Zs$lambda$3, str, TextRangeKt.TextRange(str.length(), this.$text.length()), (TextRange) null, 4, (Object) null));
        return Unit.INSTANCE;
    }
}
