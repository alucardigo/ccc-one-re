package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TimeClockPunchValidationErrorView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt", f = "TimeClockPunchValidationErrorView.kt", i = {0, 0, 0, 0}, l = {105}, m = "TimeClockPunchValidationErrorView$resolveRoute", n = {"$geoLocationService", "locationAccessData", NotificationCompat.CATEGORY_SERVICE, "locAccess"}, nl = {106}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
final class TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1(Continuation<? super TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$resolveRoute(null, null, this);
    }
}
