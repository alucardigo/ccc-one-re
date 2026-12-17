package com.google.firebase.perf.util;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class Rate {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private long numTimeUnits;
    private long numTokensPerTotalTimeUnit;
    private TimeUnit timeUnit;

    public Rate(long j, long j2, TimeUnit timeUnit) {
        this.numTokensPerTotalTimeUnit = j;
        this.numTimeUnits = j2;
        this.timeUnit = timeUnit;
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.util.Rate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$util$concurrent$TimeUnit;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            $SwitchMap$java$util$concurrent$TimeUnit = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$util$concurrent$TimeUnit[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public double getTokensPerSeconds() {
        int i = AnonymousClass1.$SwitchMap$java$util$concurrent$TimeUnit[this.timeUnit.ordinal()];
        if (i == 1) {
            double d = this.numTokensPerTotalTimeUnit / this.numTimeUnits;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return d * 1.0E9d;
        }
        if (i == 2) {
            double d2 = this.numTokensPerTotalTimeUnit / this.numTimeUnits;
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            return d2 * 1000000.0d;
        }
        long j = this.numTokensPerTotalTimeUnit;
        if (i == 3) {
            double d3 = j / this.numTimeUnits;
            TimeUnit timeUnit3 = TimeUnit.SECONDS;
            return d3 * 1000.0d;
        }
        return j / this.timeUnit.toSeconds(this.numTimeUnits);
    }
}
