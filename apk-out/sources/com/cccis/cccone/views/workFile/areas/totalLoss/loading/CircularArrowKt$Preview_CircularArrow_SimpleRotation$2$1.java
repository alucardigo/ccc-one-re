package com.cccis.cccone.views.workFile.areas.totalLoss.loading;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.runtime.MutableFloatState;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CircularArrow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1", f = "CircularArrow.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, nl = {135}, s = {}, v = 2)
final class CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableFloatState $rotationDegrees$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1(MutableFloatState mutableFloatState, Continuation<? super CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1> continuation) {
        super(2, continuation);
        this.$rotationDegrees$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1(this.$rotationDegrees$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InfiniteRepeatableSpec infiniteRepeatableSpecM1363infiniteRepeatable9IiC70o$default = AnimationSpecKt.m1363infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(Constants.MAX_URL_LENGTH, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null);
            final MutableFloatState mutableFloatState = this.$rotationDegrees$delegate;
            this.label = 1;
            if (SuspendAnimationKt.animate$default(0.0f, 360.0f, 0.0f, infiniteRepeatableSpecM1363infiniteRepeatable9IiC70o$default, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1.invokeSuspend$lambda$0(mutableFloatState, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                }
            }, this, 4, null) == coroutine_suspended) {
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

    static final Unit invokeSuspend$lambda$0(MutableFloatState mutableFloatState, float f, float f2) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }
}
