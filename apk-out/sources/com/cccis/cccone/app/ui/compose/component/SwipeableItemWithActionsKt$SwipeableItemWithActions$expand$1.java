package com.cccis.cccone.app.ui.compose.component;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SwipeableItemWithActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt", f = "SwipeableItemWithActions.kt", i = {0, 0, 0}, l = {60}, m = "SwipeableItemWithActions$expand", n = {"contentOffset", "$onExpanded", "rowActionsWidth$delegate"}, nl = {61}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1(Continuation<? super SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SwipeableItemWithActionsKt.SwipeableItemWithActions$expand(null, null, null, this);
    }
}
