package com.cccis.cccone.app.ui.compose.component.form;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusManager;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldMonthYearPickerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1", f = "FormFieldMonthYearPickerView.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, nl = {106}, s = {}, v = 2)
final class FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ FocusManager $focusManager;
    final /* synthetic */ MutableState<Boolean> $showPicker$delegate;
    final /* synthetic */ FormFieldPropertyViewModel<LocalDateTime> $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1(Context context, FocusManager focusManager, FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel, MutableState<Boolean> mutableState, Continuation<? super FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$focusManager = focusManager;
        this.$viewModel = formFieldPropertyViewModel;
        this.$showPicker$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1(this.$context, this.$focusManager, this.$viewModel, this.$showPicker$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            KeyboardUtil.hide((Activity) context);
            FocusManager.clearFocus$default(this.$focusManager, false, 1, null);
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$viewModel.onFocusChanged(true);
        FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$3(this.$showPicker$delegate, true);
        return Unit.INSTANCE;
    }
}
