package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/MaxSelectedRepairOrdersReachedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "max", "", "<init>", "(I)V", "getMax", "()I", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxSelectedRepairOrdersReachedException extends Exception {
    private final int max;

    public final int getMax() {
        return this.max;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaxSelectedRepairOrdersReachedException(int i) {
        String str;
        if (i == 1) {
            str = "You can only select a single repair order at a time";
        } else {
            str = "You can only select up to " + i + " repair orders at a time";
        }
        super(str);
        this.max = i;
    }
}
