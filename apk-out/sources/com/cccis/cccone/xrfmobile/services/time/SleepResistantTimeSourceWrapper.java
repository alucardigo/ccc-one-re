package com.cccis.cccone.xrfmobile.services.time;

import android.os.SystemClock;
import com.cccis.cccone.xrfmobile.core.time.ISleepResistantTimeSource;
import kotlin.Metadata;
import kotlin.time.AbstractLongTimeSource;
import kotlin.time.ComparableTimeMark;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: SleepResistantTimeSourceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u00020\u0006H\u0094\u0080\u0004J\n\u0010\u0007\u001a\u00020\bH\u0096\u0080\u0004¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/time/SleepResistantTimeSourceWrapper;", "Lkotlin/time/AbstractLongTimeSource;", "Lcom/cccis/cccone/xrfmobile/core/time/ISleepResistantTimeSource;", "<init>", "()V", "read", "", "markNow", "Lkotlin/time/ComparableTimeMark;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SleepResistantTimeSourceWrapper extends AbstractLongTimeSource implements ISleepResistantTimeSource {
    public static final int $stable = 8;

    public SleepResistantTimeSourceWrapper() {
        super(DurationUnit.NANOSECONDS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.time.AbstractLongTimeSource
    public long read() {
        return SystemClock.elapsedRealtimeNanos();
    }

    @Override // kotlin.time.AbstractLongTimeSource, kotlin.time.TimeSource, com.cccis.cccone.xrfmobile.core.time.ISleepResistantTimeSource
    public ComparableTimeMark markNow() {
        return super.markNow();
    }
}
