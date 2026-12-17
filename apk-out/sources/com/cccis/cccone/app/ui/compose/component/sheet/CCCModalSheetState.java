package com.cccis.cccone.app.ui.compose.component.sheet;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b#\u0010$J0\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060'2\b\b\u0002\u0010(\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b)\u0010*R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006+"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/sheet/CCCModalSheetState;", "", "<init>", "()V", "offsetY", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "getOffsetY$androidApp", "()Landroidx/compose/animation/core/Animatable;", "targetY", "getTargetY$androidApp", "()F", "setTargetY$androidApp", "(F)V", "<set-?>", "", "heightPx", "getHeightPx$androidApp", "()I", "setHeightPx$androidApp", "(I)V", "heightPx$delegate", "Landroidx/compose/runtime/MutableIntState;", "progress", "getProgress", "pendingSnap", "Lkotlinx/coroutines/Job;", "getPendingSnap$androidApp", "()Lkotlinx/coroutines/Job;", "setPendingSnap$androidApp", "(Lkotlinx/coroutines/Job;)V", "snapTo", "", "value", "snapTo$androidApp", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateTo", "spec", "Landroidx/compose/animation/core/AnimationSpec;", "velocity", "animateTo$androidApp", "(FLandroidx/compose/animation/core/AnimationSpec;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCModalSheetState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: heightPx$delegate, reason: from kotlin metadata */
    private final MutableIntState heightPx;
    private final Animatable<Float, AnimationVector1D> offsetY;
    private Job pendingSnap;
    private float targetY;

    public CCCModalSheetState() {
        Animatable<Float, AnimationVector1D> animatableAnimatable$default = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
        Animatable.updateBounds$default(animatableAnimatable$default, Float.valueOf(0.0f), null, 2, null);
        this.offsetY = animatableAnimatable$default;
        this.heightPx = SnapshotIntStateKt.mutableIntStateOf(0);
    }

    public final Animatable<Float, AnimationVector1D> getOffsetY$androidApp() {
        return this.offsetY;
    }

    /* JADX INFO: renamed from: getTargetY$androidApp, reason: from getter */
    public final float getTargetY() {
        return this.targetY;
    }

    public final void setTargetY$androidApp(float f) {
        this.targetY = f;
    }

    public final int getHeightPx$androidApp() {
        return this.heightPx.getIntValue();
    }

    public final void setHeightPx$androidApp(int i) {
        this.heightPx.setIntValue(i);
    }

    public final float getProgress() {
        if (getHeightPx$androidApp() <= 0) {
            return 0.0f;
        }
        return RangesKt.coerceIn(1.0f - (this.offsetY.getValue().floatValue() / getHeightPx$androidApp()), 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: getPendingSnap$androidApp, reason: from getter */
    public final Job getPendingSnap() {
        return this.pendingSnap;
    }

    public final void setPendingSnap$androidApp(Job job) {
        this.pendingSnap = job;
    }

    public final Object snapTo$androidApp(float f, Continuation<? super Unit> continuation) {
        this.targetY = f;
        Object objSnapTo = this.offsetY.snapTo(Boxing.boxFloat(f), continuation);
        return objSnapTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }

    public static /* synthetic */ Object animateTo$androidApp$default(CCCModalSheetState cCCModalSheetState, float f, AnimationSpec animationSpec, float f2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return cCCModalSheetState.animateTo$androidApp(f, animationSpec, f2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r1, r2, r3, r4, null, r6, 8, null) == r0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateTo$androidApp(float r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, float r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState$animateTo$1
            if (r0 == 0) goto L14
            r0 = r13
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState$animateTo$1 r0 = (com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState$animateTo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 - r2
            r0.label = r13
            goto L19
        L14:
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState$animateTo$1 r0 = new com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState$animateTo$1
            r0.<init>(r9, r13)
        L19:
            r6 = r0
            java.lang.Object r13 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L52
            if (r1 == r3) goto L42
            if (r1 != r2) goto L3a
            float r10 = r6.F$1
            float r10 = r6.F$0
            java.lang.Object r10 = r6.L$1
            kotlinx.coroutines.Job r10 = (kotlinx.coroutines.Job) r10
            java.lang.Object r10 = r6.L$0
            androidx.compose.animation.core.AnimationSpec r10 = (androidx.compose.animation.core.AnimationSpec) r10
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.util.concurrent.CancellationException -> Lb0
            goto L9f
        L3a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L42:
            float r12 = r6.F$1
            float r10 = r6.F$0
            java.lang.Object r11 = r6.L$1
            kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
            java.lang.Object r1 = r6.L$0
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6c
        L52:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlinx.coroutines.Job r13 = r9.pendingSnap
            if (r13 == 0) goto L76
            r6.L$0 = r11
            r6.L$1 = r13
            r6.F$0 = r10
            r6.F$1 = r12
            r6.label = r3
            java.lang.Object r1 = r13.join(r6)
            if (r1 != r0) goto L6a
            goto L9e
        L6a:
            r1 = r11
            r11 = r13
        L6c:
            kotlinx.coroutines.Job r13 = r9.pendingSnap
            if (r13 != r11) goto L73
            r13 = 0
            r9.pendingSnap = r13
        L73:
            r13 = r11
            r3 = r1
            goto L77
        L76:
            r3 = r11
        L77:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r1 = r9.offsetY     // Catch: java.util.concurrent.CancellationException -> Lb0
            r11 = r2
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)     // Catch: java.util.concurrent.CancellationException -> Lb0
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)     // Catch: java.util.concurrent.CancellationException -> Lb0
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)     // Catch: java.util.concurrent.CancellationException -> Lb0
            r6.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> Lb0
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)     // Catch: java.util.concurrent.CancellationException -> Lb0
            r6.L$1 = r13     // Catch: java.util.concurrent.CancellationException -> Lb0
            r6.F$0 = r10     // Catch: java.util.concurrent.CancellationException -> Lb0
            r6.F$1 = r12     // Catch: java.util.concurrent.CancellationException -> Lb0
            r6.label = r11     // Catch: java.util.concurrent.CancellationException -> Lb0
            r5 = 0
            r7 = 8
            r8 = 0
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.animateTo$default(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.util.concurrent.CancellationException -> Lb0
            if (r10 != r0) goto L9f
        L9e:
            return r0
        L9f:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r10 = r9.offsetY     // Catch: java.util.concurrent.CancellationException -> Lb0
            java.lang.Object r10 = r10.getValue()     // Catch: java.util.concurrent.CancellationException -> Lb0
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.util.concurrent.CancellationException -> Lb0
            float r10 = r10.floatValue()     // Catch: java.util.concurrent.CancellationException -> Lb0
            r9.targetY = r10     // Catch: java.util.concurrent.CancellationException -> Lb0
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        Lb0:
            r0 = move-exception
            r10 = r0
            kotlinx.coroutines.Job r11 = r9.pendingSnap
            if (r11 != 0) goto Lc4
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r11 = r9.offsetY
            java.lang.Object r11 = r11.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            r9.targetY = r11
        Lc4:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState.animateTo$androidApp(float, androidx.compose.animation.core.AnimationSpec, float, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
