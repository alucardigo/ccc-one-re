package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.material.SwipeableState;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RevealSwipe.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1", f = "RevealSwipe.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, nl = {130}, s = {}, v = 2)
final class RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PartUkViewModel $partUkVM;
    final /* synthetic */ SwipeableState<RevealValue> $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1(PartUkViewModel partUkViewModel, SwipeableState<RevealValue> swipeableState, Continuation<? super RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1> continuation) {
        super(2, continuation);
        this.$partUkVM = partUkViewModel;
        this.$state = swipeableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1(this.$partUkVM, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StateFlow<Boolean> shouldCloseLaborHourPicker;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PartUkViewModel partUkViewModel = this.$partUkVM;
            if (partUkViewModel == null || (shouldCloseLaborHourPicker = partUkViewModel.getShouldCloseLaborHourPicker()) == null) {
                return Unit.INSTANCE;
            }
            final SwipeableState<RevealValue> swipeableState = this.$state;
            this.label = 1;
            if (shouldCloseLaborHourPicker.collect(new FlowCollector() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                    if (z) {
                        Object objReset = RevealSwipeKt.reset(swipeableState, continuation);
                        return objReset == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objReset : Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
