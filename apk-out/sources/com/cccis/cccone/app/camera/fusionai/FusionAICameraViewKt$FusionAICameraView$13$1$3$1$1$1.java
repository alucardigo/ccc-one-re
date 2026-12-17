package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.window.core.layout.WindowSizeClass;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1", f = "FusionAICameraView.kt", i = {2, 3}, l = {831, 832, 839, WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND}, m = "invokeSuspend", n = {FirebaseAnalytics.Param.SUCCESS, FirebaseAnalytics.Param.SUCCESS}, nl = {832, 838, WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND, 841}, s = {"Z$0", "Z$0"}, v = 2)
final class FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionAICameraController $controller;
    final /* synthetic */ MutableState<FocusBoxState> $focusBox$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $focusBoxAlpha;
    final /* synthetic */ MutableState<FocusResult> $focusResult$delegate;
    final /* synthetic */ float $previewHeightPx;
    final /* synthetic */ float $previewWidthPx;
    final /* synthetic */ Offset $tapPosition;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1(Animatable<Float, AnimationVector1D> animatable, FusionAICameraController fusionAICameraController, Offset offset, float f, float f2, MutableState<FocusResult> mutableState, MutableState<FocusBoxState> mutableState2, Continuation<? super FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1> continuation) {
        super(2, continuation);
        this.$focusBoxAlpha = animatable;
        this.$controller = fusionAICameraController;
        this.$tapPosition = offset;
        this.$previewWidthPx = f;
        this.$previewHeightPx = f2;
        this.$focusResult$delegate = mutableState;
        this.$focusBox$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1(this.$focusBoxAlpha, this.$controller, this.$tapPosition, this.$previewWidthPx, this.$previewHeightPx, this.$focusResult$delegate, this.$focusBox$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b A[Catch: Exception -> 0x0035, CancellationException -> 0x00e5, TryCatch #2 {CancellationException -> 0x00e5, Exception -> 0x0035, blocks: (B:8:0x0017, B:36:0x00c8, B:13:0x0026, B:33:0x00a3, B:14:0x002b, B:26:0x0081, B:28:0x008b, B:30:0x0090, B:29:0x008e, B:15:0x0031, B:23:0x0050, B:20:0x003b), top: B:42:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008e A[Catch: Exception -> 0x0035, CancellationException -> 0x00e5, TryCatch #2 {CancellationException -> 0x00e5, Exception -> 0x0035, blocks: (B:8:0x0017, B:36:0x00c8, B:13:0x0026, B:33:0x00a3, B:14:0x002b, B:26:0x0081, B:28:0x008b, B:30:0x0090, B:29:0x008e, B:15:0x0031, B:23:0x0050, B:20:0x003b), top: B:42:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3 A[Catch: Exception -> 0x0035, CancellationException -> 0x00e5, PHI: r2
  0x00a3: PHI (r2v14 boolean) = (r2v13 boolean), (r2v17 boolean) binds: [B:31:0x00a0, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00e5, Exception -> 0x0035, blocks: (B:8:0x0017, B:36:0x00c8, B:13:0x0026, B:33:0x00a3, B:14:0x002b, B:26:0x0081, B:28:0x008b, B:30:0x0090, B:29:0x008e, B:15:0x0031, B:23:0x0050, B:20:0x003b), top: B:42:0x000d }] */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c5, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r16.$focusBoxAlpha, kotlin.coroutines.jvm.internal.Boxing.boxFloat(0.0f), androidx.compose.animation.core.AnimationSpecKt.tween$default(com.google.logging.type.LogSeverity.WARNING_VALUE, 0, null, 6, null), null, null, r16, 12, null) == r0) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt$FusionAICameraView$13$1$3$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
