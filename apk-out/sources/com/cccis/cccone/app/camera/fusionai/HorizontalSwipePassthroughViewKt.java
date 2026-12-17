package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HorizontalSwipePassthroughView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a@\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"horizontalSwipePassthrough", "Landroidx/compose/ui/Modifier;", "swipeThreshold", "Landroidx/compose/ui/unit/Dp;", "onSwipe", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isNext", "", "horizontalSwipePassthrough-lG28NQ4", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HorizontalSwipePassthroughViewKt {
    /* JADX INFO: renamed from: horizontalSwipePassthrough-lG28NQ4, reason: not valid java name */
    public static final Modifier m10626horizontalSwipePassthroughlG28NQ4(Modifier horizontalSwipePassthrough, final float f, final Function1<? super Boolean, Unit> onSwipe) {
        Intrinsics.checkNotNullParameter(horizontalSwipePassthrough, "$this$horizontalSwipePassthrough");
        Intrinsics.checkNotNullParameter(onSwipe, "onSwipe");
        return ComposedModifierKt.composed$default(horizontalSwipePassthrough, null, new Function3() { // from class: com.cccis.cccone.app.camera.fusionai.HorizontalSwipePassthroughViewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HorizontalSwipePassthroughViewKt.horizontalSwipePassthrough_lG28NQ4$lambda$0(f, onSwipe, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    static final Modifier horizontalSwipePassthrough_lG28NQ4$lambda$0(float f, final Function1 function1, Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(427845653);
        ComposerKt.sourceInformation(composer, "C19@808L7,21@886L1172:HorizontalSwipePassthroughView.kt#taq6j");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(427845653, i, -1, "com.cccis.cccone.app.camera.fusionai.horizontalSwipePassthrough.<anonymous> (HorizontalSwipePassthroughView.kt:19)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final float fMo1631toPx0680j_4 = ((Density) objConsume).mo1631toPx0680j_4(f);
        Dp dpM9422boximpl = Dp.m9422boximpl(f);
        ComposerKt.sourceInformationMarkerStart(composer, -1157182711, "CC(remember):HorizontalSwipePassthroughView.kt#9igjgp");
        boolean zChanged = composer.changed(fMo1631toPx0680j_4) | composer.changed(function1);
        PointerInputEventHandler pointerInputEventHandlerRememberedValue = composer.rememberedValue();
        if (zChanged || pointerInputEventHandlerRememberedValue == Composer.INSTANCE.getEmpty()) {
            pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.app.camera.fusionai.HorizontalSwipePassthroughViewKt$horizontalSwipePassthrough$1$1$1

                /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.HorizontalSwipePassthroughViewKt$horizontalSwipePassthrough$1$1$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: HorizontalSwipePassthroughView.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.HorizontalSwipePassthroughViewKt$horizontalSwipePassthrough$1$1$1$1", f = "HorizontalSwipePassthroughView.kt", i = {0, 1, 1, 1, 1, 1}, l = {24, 30}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", "totalDragX", "totalDragY", "hasHorizontalIntent"}, nl = {25, 31}, s = {"L$0", "L$0", "L$1", "F$0", "F$1", "I$0"}, v = 2)
                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Function1<Boolean, Unit> $onSwipe;
                    final /* synthetic */ float $swipeThresholdPx;
                    float F$0;
                    float F$1;
                    int I$0;
                    private /* synthetic */ Object L$0;
                    Object L$1;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(float f, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$swipeThresholdPx = f;
                        this.$onSwipe = function1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$swipeThresholdPx, this.$onSwipe, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
                    
                        if (r3 == r1) goto L16;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
                    
                        if (r7 == r1) goto L16;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
                    
                        return r1;
                     */
                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0064 -> B:17:0x0067). Please report as a decompilation issue!!! */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                        /*
                            Method dump skipped, instruction units count: 330
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.HorizontalSwipePassthroughViewKt$horizontalSwipePassthrough$1$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                    }
                }

                @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                    Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(fMo1631toPx0680j_4, function1, null), continuation);
                    return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                }
            };
            composer.updateRememberedValue(pointerInputEventHandlerRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(composed, dpM9422boximpl, function1, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierPointerInput;
    }

    /* JADX INFO: renamed from: horizontalSwipePassthrough-lG28NQ4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m10627horizontalSwipePassthroughlG28NQ4$default(Modifier modifier, float f, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m9424constructorimpl(40.0f);
        }
        return m10626horizontalSwipePassthroughlG28NQ4(modifier, f, function1);
    }
}
