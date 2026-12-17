package com.cccis.cccone.app.ui.compose.component.sheet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState", f = "CCCModalSheet.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {139, 143}, m = "animateTo$androidApp", n = {"spec", "queued", "value", "velocity", "spec", "queued", "value", "velocity"}, nl = {140, 144}, s = {"L$0", "L$1", "F$0", "F$1", "L$0", "L$1", "F$0", "F$1"}, v = 2)
final class CCCModalSheetState$animateTo$1 extends ContinuationImpl {
    float F$0;
    float F$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CCCModalSheetState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCModalSheetState$animateTo$1(CCCModalSheetState cCCModalSheetState, Continuation<? super CCCModalSheetState$animateTo$1> continuation) {
        super(continuation);
        this.this$0 = cCCModalSheetState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.animateTo$androidApp(0.0f, null, 0.0f, this);
    }
}
