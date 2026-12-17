package com.cccis.cccone.views.home.timeclock;

import com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TimeClockHomeCardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TimeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    TimeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1(Object obj) {
        super(0, obj, TimeClockPunchActions.class, "retryLastPunch", "retryLastPunch()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((TimeClockPunchActions) this.receiver).retryLastPunch();
    }
}
