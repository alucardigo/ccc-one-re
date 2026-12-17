package com.cccis.cccone.app.ui.compose.component;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SwipeableItemWithActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt", f = "SwipeableItemWithActions.kt", i = {0, 0}, l = {65}, m = "SwipeableItemWithActions$collapse", n = {"contentOffset", "$onCollapsed"}, nl = {66}, s = {"L$0", "L$1"}, v = 2)
final class SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1(Continuation<? super SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SwipeableItemWithActionsKt.SwipeableItemWithActions$collapse(null, null, this);
    }
}
