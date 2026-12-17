package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TimeClockPunch.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch$Companion", f = "TimeClockPunch.kt", i = {0, 0, 0, 0, 0, 0}, l = {76}, m = "getPunchCategories", n = {"type", "timeCardService", "repairFacilityId", "timeCardId", "userId", "workerId"}, nl = {82}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 2)
final class TimeClockPunch$Companion$getPunchCategories$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TimeClockPunch.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunch$Companion$getPunchCategories$1(TimeClockPunch.Companion companion, Continuation<? super TimeClockPunch$Companion$getPunchCategories$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPunchCategories(null, null, null, 0, 0, null, this);
    }
}
