package com.cccis.cccone.app.ui.compose.component.form;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusManager;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: FormFieldDropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1", f = "FormFieldDropDownView.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, nl = {83}, s = {}, v = 2)
final class FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ State<DropDownFieldProperty<T>> $model$delegate;
    final /* synthetic */ Function0<Unit> $onEmptyMenu;
    final /* synthetic */ MutableState<Boolean> $showPicker$delegate;
    final /* synthetic */ DropDownFormFieldPropertyViewModel<T> $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1(Context context, FocusManager focusManager, Function0<Unit> function0, DropDownFormFieldPropertyViewModel<T> dropDownFormFieldPropertyViewModel, State<DropDownFieldProperty<T>> state, MutableState<Boolean> mutableState, Continuation<? super FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$focusManager = focusManager;
        this.$onEmptyMenu = function0;
        this.$viewModel = dropDownFormFieldPropertyViewModel;
        this.$model$delegate = state;
        this.$showPicker$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1(this.$context, this.$focusManager, this.$onEmptyMenu, this.$viewModel, this.$model$delegate, this.$showPicker$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = Context_ExtKt.activity(this.$context);
            if (activity != null) {
                KeyboardUtil.hide(activity);
            }
            FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$0(this.$model$delegate).getItems().isEmpty()) {
            Function0<Unit> function0 = this.$onEmptyMenu;
            if (function0 != null) {
                function0.invoke();
            }
            FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$3(this.$showPicker$delegate, false);
        } else {
            this.$viewModel.onFocusChanged(true);
            FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$3(this.$showPicker$delegate, true);
        }
        return Unit.INSTANCE;
    }
}
