package com.cccis.cccone.views.home.timeclock.content;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TimeClockLocationErrorContentView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt", f = "TimeClockLocationErrorContentView.kt", i = {0, 0, 0}, l = {63}, m = "TimeClockLocationErrorContentView$resolveRoute", n = {"locationAccessData", "geoLocationService", "locAccess"}, nl = {64}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1(Continuation<? super TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$resolveRoute(null, null, this);
    }
}
