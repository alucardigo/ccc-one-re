package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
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

/* JADX INFO: compiled from: FormFieldNumericTextFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 176)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1", f = "FormFieldNumericTextFieldView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ State<NumericFormFieldProperty<T>> $property$delegate;
    final /* synthetic */ String $text;
    final /* synthetic */ MutableState<TextFieldValue> $textFieldValueState$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1(String str, FocusManager focusManager, State<NumericFormFieldProperty<T>> state, MutableState<TextFieldValue> mutableState, Continuation<? super FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$focusManager = focusManager;
        this.$property$delegate = state;
        this.$textFieldValueState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1(this.$text, this.$focusManager, this.$property$delegate, this.$textFieldValueState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (StringsKt.isBlank(this.$text) && !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(this.$property$delegate).isFocused()) {
            FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
        }
        MutableState<TextFieldValue> mutableState = this.$textFieldValueState$delegate;
        TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState);
        String str = this.$text;
        mutableState.setValue(TextFieldValue.m9093copy3r_uNRQ$default(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, str, TextRangeKt.TextRange(str.length(), this.$text.length()), (TextRange) null, 4, (Object) null));
        return Unit.INSTANCE;
    }
}
