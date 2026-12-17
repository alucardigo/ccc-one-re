package com.cccis.framework.core.common.tools;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SamplingHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/framework/core/common/tools/SamplingHelper;", "", TypedValues.CycleType.S_WAVE_PERIOD, "", "<init>", "(I)V", "randNum", "trySample", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SamplingHelper {
    private final int period;

    public SamplingHelper(int i) {
        this.period = i;
    }

    private final int randNum() {
        return RangesKt.random(RangesKt.until(0, this.period), Random.INSTANCE);
    }

    public final boolean trySample() {
        return randNum() == 0;
    }
}
