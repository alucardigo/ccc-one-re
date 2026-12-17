package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class FusionAICameraViewKt$FusionAICameraView$13$1$3$1 implements PointerInputEventHandler {
    final /* synthetic */ FusionAICameraController $controller;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<FocusBoxState> $focusBox$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $focusBoxAlpha;
    final /* synthetic */ MutableState<FocusResult> $focusResult$delegate;
    final /* synthetic */ float $previewHeightPx;
    final /* synthetic */ float $previewWidthPx;

    FusionAICameraViewKt$FusionAICameraView$13$1$3$1(float f, float f2, CoroutineScope coroutineScope, MutableState<FocusBoxState> mutableState, MutableState<FocusResult> mutableState2, Animatable<Float, AnimationVector1D> animatable, FusionAICameraController fusionAICameraController) {
        this.$previewWidthPx = f;
        this.$previewHeightPx = f2;
        this.$coroutineScope = coroutineScope;
        this.$focusBox$delegate = mutableState;
        this.$focusResult$delegate = mutableState2;
        this.$focusBoxAlpha = animatable;
        this.$controller = fusionAICameraController;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final float f = this.$previewWidthPx;
        final float f2 = this.$previewHeightPx;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        final MutableState<FocusBoxState> mutableState = this.$focusBox$delegate;
        final MutableState<FocusResult> mutableState2 = this.$focusResult$delegate;
        final Animatable<Float, AnimationVector1D> animatable = this.$focusBoxAlpha;
        final FusionAICameraController fusionAICameraController = this.$controller;
        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$13$1$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewKt$FusionAICameraView$13$1$3$1.invoke$lambda$0(f, f2, coroutineScope, mutableState, mutableState2, animatable, fusionAICameraController, (Offset) obj);
            }
        }, continuation, 7, null);
        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(float f, float f2, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Animatable animatable, FusionAICameraController fusionAICameraController, Offset offset) {
        mutableState.setValue(new FocusBoxState(offset.m6335unboximpl(), f, f2, null));
        mutableState2.setValue(FocusResult.FOCUSING);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1(animatable, fusionAICameraController, offset, f, f2, mutableState2, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }
}
