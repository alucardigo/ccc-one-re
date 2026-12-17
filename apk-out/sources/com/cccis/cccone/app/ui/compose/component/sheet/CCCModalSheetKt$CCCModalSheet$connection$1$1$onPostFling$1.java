package com.cccis.cccone.app.ui.compose.component.sheet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import sdk.pendo.io.actions.configurations.GuideCapping;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$CCCModalSheet$connection$1$1", f = "CCCModalSheet.kt", i = {0, 0}, l = {281}, m = "onPostFling-RZ2iAVY", n = {GuideCapping.INSERT_CAPPING_CONSUMED, "available"}, nl = {282}, s = {"J$0", "J$1"}, v = 2)
final class CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CCCModalSheetKt$CCCModalSheet$connection$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1(CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$1, Continuation<? super CCCModalSheetKt$CCCModalSheet$connection$1$1$onPostFling$1> continuation) {
        super(continuation);
        this.this$0 = cCCModalSheetKt$CCCModalSheet$connection$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo1798onPostFlingRZ2iAVY(0L, 0L, this);
    }
}
