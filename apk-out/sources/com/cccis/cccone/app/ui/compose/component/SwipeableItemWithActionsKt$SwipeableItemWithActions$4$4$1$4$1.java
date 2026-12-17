package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableFloatState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SwipeableItemWithActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1", f = "SwipeableItemWithActions.kt", i = {0}, l = {99}, m = "invokeSuspend", n = {"newOffset"}, nl = {100}, s = {"F$0"}, v = 2)
final class SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $contentOffset;
    final /* synthetic */ float $dragAmount;
    final /* synthetic */ MutableFloatState $rowActionsWidth$delegate;
    float F$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1(Animatable<Float, AnimationVector1D> animatable, float f, MutableFloatState mutableFloatState, Continuation<? super SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1> continuation) {
        super(2, continuation);
        this.$contentOffset = animatable;
        this.$dragAmount = f;
        this.$rowActionsWidth$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1(this.$contentOffset, this.$dragAmount, this.$rowActionsWidth$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float fCoerceIn = RangesKt.coerceIn(this.$contentOffset.getValue().floatValue() + this.$dragAmount, 0.0f, SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$3(this.$rowActionsWidth$delegate));
            this.F$0 = fCoerceIn;
            this.label = 1;
            if (this.$contentOffset.snapTo(Boxing.boxFloat(fCoerceIn), this) == coroutine_suspended) {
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
