package com.cccis.cccone.app.ui.compose.component;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.CCCBottomSheetState$preUpPostDownNestedScrollConnection$1", f = "TwoLayerCCCBottomSheetScaffold.kt", i = {0, 0}, l = {155}, m = "onPreFling-QWom1Mo", n = {"available", "toFling"}, nl = {157}, s = {"J$0", "F$0"}, v = 2)
final class CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1 extends ContinuationImpl {
    float F$0;
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CCCBottomSheetState$preUpPostDownNestedScrollConnection$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1(CCCBottomSheetState$preUpPostDownNestedScrollConnection$1 cCCBottomSheetState$preUpPostDownNestedScrollConnection$1, Continuation<? super CCCBottomSheetState$preUpPostDownNestedScrollConnection$1$onPreFling$1> continuation) {
        super(continuation);
        this.this$0 = cCCBottomSheetState$preUpPostDownNestedScrollConnection$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo2121onPreFlingQWom1Mo(0L, this);
    }
}
