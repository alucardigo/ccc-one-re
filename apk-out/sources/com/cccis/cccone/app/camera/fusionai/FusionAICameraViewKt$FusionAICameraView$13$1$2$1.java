package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.foundation.gestures.TransformGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function4;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class FusionAICameraViewKt$FusionAICameraView$13$1$2$1 implements PointerInputEventHandler {
    final /* synthetic */ FusionAICameraController $controller;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ State<Float> $currentZoomValueState;
    final /* synthetic */ MutableState<Float> $zoomMax$delegate;
    final /* synthetic */ MutableState<Float> $zoomMin$delegate;
    final /* synthetic */ MutableState<Float> $zoomValue$delegate;

    FusionAICameraViewKt$FusionAICameraView$13$1$2$1(State<Float> state, CoroutineScope coroutineScope, MutableState<Float> mutableState, MutableState<Float> mutableState2, MutableState<Float> mutableState3, FusionAICameraController fusionAICameraController) {
        this.$currentZoomValueState = state;
        this.$coroutineScope = coroutineScope;
        this.$zoomMin$delegate = mutableState;
        this.$zoomMax$delegate = mutableState2;
        this.$zoomValue$delegate = mutableState3;
        this.$controller = fusionAICameraController;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final State<Float> state = this.$currentZoomValueState;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        final MutableState<Float> mutableState = this.$zoomMin$delegate;
        final MutableState<Float> mutableState2 = this.$zoomMax$delegate;
        final MutableState<Float> mutableState3 = this.$zoomValue$delegate;
        final FusionAICameraController fusionAICameraController = this.$controller;
        Object objDetectTransformGestures$default = TransformGestureDetectorKt.detectTransformGestures$default(pointerInputScope, false, new Function4() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$13$1$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return FusionAICameraViewKt$FusionAICameraView$13$1$2$1.invoke$lambda$0(state, coroutineScope, mutableState, mutableState2, mutableState3, fusionAICameraController, (Offset) obj, (Offset) obj2, ((Float) obj3).floatValue(), ((Float) obj4).floatValue());
            }
        }, continuation, 1, null);
        return objDetectTransformGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTransformGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(State state, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, FusionAICameraController fusionAICameraController, Offset offset, Offset offset2, float f, float f2) {
        if (f != 1.0f) {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(((f - 1.0f) * 2.2f) + 1.0f, 0.1f);
            float fFloatValue = ((Number) state.getValue()).floatValue();
            float fCoerceIn = RangesKt.coerceIn(fCoerceAtLeast * fFloatValue, FusionAICameraViewKt.FusionAICameraView$lambda$26(mutableState), FusionAICameraViewKt.FusionAICameraView$lambda$29(mutableState2));
            if (Math.abs(fCoerceIn - fFloatValue) > 0.001f) {
                FusionAICameraViewKt.FusionAICameraView$lambda$24(mutableState3, fCoerceIn);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FusionAICameraViewKt$FusionAICameraView$13$1$2$1$1$1(fusionAICameraController, fCoerceIn, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }
}
