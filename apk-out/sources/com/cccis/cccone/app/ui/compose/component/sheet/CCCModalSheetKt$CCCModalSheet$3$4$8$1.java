package com.cccis.cccone.app.ui.compose.component.sheet;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "velocity", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$CCCModalSheet$3$4$8$1", f = "CCCModalSheet.kt", i = {0}, l = {367}, m = "invokeSuspend", n = {"velocity"}, nl = {368}, s = {"F$0"}, v = 2)
final class CCCModalSheetKt$CCCModalSheet$3$4$8$1 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $dismissing$delegate;
    final /* synthetic */ boolean $dragEnabled;
    final /* synthetic */ MutableState<Boolean> $dragging$delegate;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ CCCModalSheetState $state;
    /* synthetic */ float F$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCModalSheetKt$CCCModalSheet$3$4$8$1(MutableState<Boolean> mutableState, CCCModalSheetState cCCModalSheetState, boolean z, MutableState<Boolean> mutableState2, Function0<Unit> function0, Continuation<? super CCCModalSheetKt$CCCModalSheet$3$4$8$1> continuation) {
        super(3, continuation);
        this.$dragging$delegate = mutableState;
        this.$state = cCCModalSheetState;
        this.$dragEnabled = z;
        this.$dismissing$delegate = mutableState2;
        this.$onDismissRequest = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Float f, Continuation<? super Unit> continuation) {
        return invoke(coroutineScope, f.floatValue(), continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, float f, Continuation<? super Unit> continuation) {
        CCCModalSheetKt$CCCModalSheet$3$4$8$1 cCCModalSheetKt$CCCModalSheet$3$4$8$1 = new CCCModalSheetKt$CCCModalSheet$3$4$8$1(this.$dragging$delegate, this.$state, this.$dragEnabled, this.$dismissing$delegate, this.$onDismissRequest, continuation);
        cCCModalSheetKt$CCCModalSheet$3$4$8$1.F$0 = f;
        return cCCModalSheetKt$CCCModalSheet$3$4$8$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$9(this.$dragging$delegate, false);
            this.F$0 = f;
            this.label = 1;
            if (CCCModalSheetKt.CCCModalSheet_vBC9BWo$settle(this.$state, this.$dragEnabled, this.$dismissing$delegate, this.$onDismissRequest, f, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
