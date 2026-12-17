package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAIZoomSlider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class FusionAIZoomSliderKt$FusionAIZoomSlider$1$1$1 implements PointerInputEventHandler {
    final /* synthetic */ Function1<Float, Unit> $onZoomChanged;
    final /* synthetic */ float $trackHeightPx;
    final /* synthetic */ float $trackTopPx;
    final /* synthetic */ float $zoomMin;
    final /* synthetic */ float $zoomRange;

    /* JADX WARN: Multi-variable type inference failed */
    FusionAIZoomSliderKt$FusionAIZoomSlider$1$1$1(float f, float f2, Function1<? super Float, Unit> function1, float f3, float f4) {
        this.$trackTopPx = f;
        this.$trackHeightPx = f2;
        this.$onZoomChanged = function1;
        this.$zoomMin = f3;
        this.$zoomRange = f4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final float f = this.$trackTopPx;
        final float f2 = this.$trackHeightPx;
        final Function1<Float, Unit> function1 = this.$onZoomChanged;
        final float f3 = this.$zoomMin;
        final float f4 = this.$zoomRange;
        Function1 function2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIZoomSliderKt$FusionAIZoomSlider$1$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAIZoomSliderKt$FusionAIZoomSlider$1$1$1.invoke$lambda$0(f, f2, function1, f3, f4, (Offset) obj);
            }
        };
        final float f5 = this.$trackTopPx;
        final float f6 = this.$trackHeightPx;
        final Function1<Float, Unit> function3 = this.$onZoomChanged;
        final float f7 = this.$zoomMin;
        final float f8 = this.$zoomRange;
        Object objDetectVerticalDragGestures$default = DragGestureDetectorKt.detectVerticalDragGestures$default(pointerInputScope, function2, null, null, new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIZoomSliderKt$FusionAIZoomSlider$1$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FusionAIZoomSliderKt$FusionAIZoomSlider$1$1$1.invoke$lambda$1(f5, f6, function3, f7, f8, (PointerInputChange) obj, ((Float) obj2).floatValue());
            }
        }, continuation, 6, null);
        return objDetectVerticalDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectVerticalDragGestures$default : Unit.INSTANCE;
    }

    static final Unit invoke$lambda$0(float f, float f2, Function1 function1, float f3, float f4, Offset offset) {
        FusionAIZoomSliderKt.FusionAIZoomSlider$lambda$0$updateZoomFromY(f, f2, function1, f3, f4, Float.intBitsToFloat((int) (offset.m6335unboximpl() & 4294967295L)));
        return Unit.INSTANCE;
    }

    static final Unit invoke$lambda$1(float f, float f2, Function1 function1, float f3, float f4, PointerInputChange change, float f5) {
        Intrinsics.checkNotNullParameter(change, "change");
        change.consume();
        FusionAIZoomSliderKt.FusionAIZoomSlider$lambda$0$updateZoomFromY(f, f2, function1, f3, f4, Float.intBitsToFloat((int) (change.getPosition() & 4294967295L)));
        return Unit.INSTANCE;
    }
}
