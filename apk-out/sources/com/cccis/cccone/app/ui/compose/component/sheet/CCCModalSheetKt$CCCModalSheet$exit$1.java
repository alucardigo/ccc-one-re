package com.cccis.cccone.app.ui.compose.component.sheet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt", f = "CCCModalSheet.kt", i = {0, 0, 0, 0}, l = {195}, m = "CCCModalSheet_vBC9BWo$exit", n = {"$state", "$onDismissRequest", "dismissing$delegate", "initialVelocity"}, nl = {200}, s = {"L$0", "L$1", "L$2", "F$0"}, v = 2)
final class CCCModalSheetKt$CCCModalSheet$exit$1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    CCCModalSheetKt$CCCModalSheet$exit$1(Continuation<? super CCCModalSheetKt$CCCModalSheet$exit$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$exit(null, null, null, 0.0f, this);
    }
}
