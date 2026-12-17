package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FormFieldTextFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 176)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1", f = "FormFieldTextFieldView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ State<FormFieldProperty<T>> $property$delegate;
    final /* synthetic */ String $text;
    final /* synthetic */ MutableState<TextFieldValue> $textFieldValueState$delegate;
    final /* synthetic */ FormFieldPropertyViewModel<T> $viewModel;
    final /* synthetic */ VisualTransformation $visualTransformation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(String str, FocusManager focusManager, FormFieldPropertyViewModel<T> formFieldPropertyViewModel, VisualTransformation visualTransformation, State<FormFieldProperty<T>> state, MutableState<TextFieldValue> mutableState, Continuation<? super FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1> continuation) {
        super(2, continuation);
        this.$text = str;
        this.$focusManager = focusManager;
        this.$viewModel = formFieldPropertyViewModel;
        this.$visualTransformation = visualTransformation;
        this.$property$delegate = state;
        this.$textFieldValueState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(this.$text, this.$focusManager, this.$viewModel, this.$visualTransformation, this.$property$delegate, this.$textFieldValueState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextFieldValue textFieldValue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (StringsKt.isBlank(this.$text) && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(this.$property$delegate).isFocused()) {
            FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
        }
        FormFieldProperty formFieldProperty = (FormFieldProperty) this.$viewModel.getModel().getValue();
        String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(formFieldProperty, this.$visualTransformation);
        if (!Intrinsics.areEqual(strFormFieldText, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(this.$textFieldValueState$delegate).getText())) {
            MutableState<TextFieldValue> mutableState = this.$textFieldValueState$delegate;
            if (formFieldProperty.isFocused()) {
                textFieldValue = FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(this.$textFieldValueState$delegate), strFormFieldText);
            } else {
                textFieldValue = new TextFieldValue(strFormFieldText, FormFieldTextFieldViewKt.formFieldInitialSelection(formFieldProperty, strFormFieldText), (TextRange) null, 4, (DefaultConstructorMarker) null);
            }
            mutableState.setValue(textFieldValue);
        }
        return Unit.INSTANCE;
    }
}
