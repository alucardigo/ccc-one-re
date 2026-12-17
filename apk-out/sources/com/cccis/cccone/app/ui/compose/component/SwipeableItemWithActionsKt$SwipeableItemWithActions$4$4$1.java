package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SwipeableItemWithActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 implements PointerInputEventHandler {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $contentOffset;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Function0<Unit> $onCollapsed;
    final /* synthetic */ Function0<Unit> $onExpanded;
    final /* synthetic */ MutableFloatState $rowActionsWidth$delegate;

    SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(Animatable<Float, AnimationVector1D> animatable, CoroutineScope coroutineScope, MutableFloatState mutableFloatState, Function0<Unit> function0, Function0<Unit> function1) {
        this.$contentOffset = animatable;
        this.$coroutineScope = coroutineScope;
        this.$rowActionsWidth$delegate = mutableFloatState;
        this.$onExpanded = function0;
        this.$onCollapsed = function1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Unit.INSTANCE;
            }
        };
        final Animatable<Float, AnimationVector1D> animatable = this.$contentOffset;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        final MutableFloatState mutableFloatState = this.$rowActionsWidth$delegate;
        final Function0<Unit> function0 = this.$onExpanded;
        final Function0<Unit> function2 = this.$onCollapsed;
        Function0 function3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1.invoke$lambda$1(animatable, coroutineScope, mutableFloatState, function0, function2);
            }
        };
        Function0 function4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        final CoroutineScope coroutineScope2 = this.$coroutineScope;
        final Animatable<Float, AnimationVector1D> animatable2 = this.$contentOffset;
        final MutableFloatState mutableFloatState2 = this.$rowActionsWidth$delegate;
        Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures(pointerInputScope, function1, function3, function4, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1.invoke$lambda$3(coroutineScope2, animatable2, mutableFloatState2, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation);
        return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$3(CoroutineScope coroutineScope, Animatable animatable, MutableFloatState mutableFloatState, PointerInputChange pointerInputChange, float f) {
        Intrinsics.checkNotNullParameter(pointerInputChange, "<unused var>");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$4$1(animatable, f, mutableFloatState, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(Animatable animatable, CoroutineScope coroutineScope, MutableFloatState mutableFloatState, Function0 function0, Function0 function1) {
        if (((Number) animatable.getValue()).floatValue() >= SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$3(mutableFloatState) / 2.0f) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$2$1(animatable, function0, mutableFloatState, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1$2$2(animatable, function1, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
