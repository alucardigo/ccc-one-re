package com.cccis.cccone.app.ui.compose.component.sheet;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$CCCModalSheet$3$3$1", f = "CCCModalSheet.kt", i = {0, 1, 2}, l = {335, 337, 339}, m = "invokeSuspend", n = {"height", "height", "height"}, nl = {336, 338, 341}, s = {"I$0", "I$0", "I$0"}, v = 2)
final class CCCModalSheetKt$CCCModalSheet$3$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $dismissing$delegate;
    final /* synthetic */ MutableState<Boolean> $dragging$delegate;
    final /* synthetic */ MutableState<Boolean> $entered$delegate;
    final /* synthetic */ CCCModalSheetState $state;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCModalSheetKt$CCCModalSheet$3$3$1(CCCModalSheetState cCCModalSheetState, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super CCCModalSheetKt$CCCModalSheet$3$3$1> continuation) {
        super(2, continuation);
        this.$state = cCCModalSheetState;
        this.$entered$delegate = mutableState;
        this.$dismissing$delegate = mutableState2;
        this.$dragging$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CCCModalSheetKt$CCCModalSheet$3$3$1(this.$state, this.$entered$delegate, this.$dismissing$delegate, this.$dragging$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CCCModalSheetKt$CCCModalSheet$3$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState.animateTo$androidApp$default(r12.$state, 0.0f, com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults.INSTANCE.getEnterSpec(), 0.0f, r12, 4, null) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b9, code lost:
    
        if (com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState.animateTo$androidApp$default(r12.$state, 0.0f, com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults.INSTANCE.getEnterSpec(), 0.0f, r12, 4, null) == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1f
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            goto L1a
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1a:
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lbc
        L1f:
            int r1 = r12.I$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5e
        L25:
            kotlin.ResultKt.throwOnFailure(r13)
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState r13 = r12.$state
            int r1 = r13.getHeightPx$androidApp()
            if (r1 > 0) goto L33
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L33:
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState r13 = r12.$state
            androidx.compose.animation.core.Animatable r13 = r13.getOffsetY$androidApp()
            r5 = 0
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            float r7 = (float) r1
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            r13.updateBounds(r6, r8)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r13 = r12.$entered$delegate
            boolean r13 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt.access$CCCModalSheet_vBC9BWo$lambda$2(r13)
            if (r13 != 0) goto L7d
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState r13 = r12.$state
            r2 = r12
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r12.I$0 = r1
            r12.label = r4
            java.lang.Object r13 = r13.snapTo$androidApp(r7, r2)
            if (r13 != r0) goto L5e
            goto Lbb
        L5e:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r13 = r12.$entered$delegate
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt.access$CCCModalSheet_vBC9BWo$lambda$3(r13, r4)
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState r5 = r12.$state
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults r13 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults.INSTANCE
            androidx.compose.animation.core.AnimationSpec r7 = r13.getEnterSpec()
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.I$0 = r1
            r12.label = r3
            r6 = 0
            r8 = 0
            r10 = 4
            r11 = 0
            java.lang.Object r12 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState.animateTo$androidApp$default(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto Lbc
            goto Lbb
        L7d:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r13 = r12.$dismissing$delegate
            boolean r13 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt.access$CCCModalSheet_vBC9BWo$lambda$5(r13)
            if (r13 != 0) goto Lbc
            androidx.compose.runtime.MutableState<java.lang.Boolean> r13 = r12.$dragging$delegate
            boolean r13 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt.access$CCCModalSheet_vBC9BWo$lambda$8(r13)
            if (r13 != 0) goto Lbc
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState r13 = r12.$state
            androidx.compose.animation.core.Animatable r13 = r13.getOffsetY$androidApp()
            java.lang.Object r13 = r13.getValue()
            java.lang.Number r13 = (java.lang.Number) r13
            float r13 = r13.floatValue()
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r13 != 0) goto La2
            goto Lbc
        La2:
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState r3 = r12.$state
            com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults r13 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetDefaults.INSTANCE
            androidx.compose.animation.core.AnimationSpec r5 = r13.getEnterSpec()
            r7 = r12
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r12.I$0 = r1
            r12.label = r2
            r4 = 0
            r6 = 0
            r8 = 4
            r9 = 0
            java.lang.Object r12 = com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState.animateTo$androidApp$default(r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto Lbc
        Lbb:
            return r0
        Lbc:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$CCCModalSheet$3$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
