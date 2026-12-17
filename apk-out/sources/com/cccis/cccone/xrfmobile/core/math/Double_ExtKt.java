package com.cccis.cccone.xrfmobile.core.math;

import kotlin.Metadata;

/* JADX INFO: compiled from: Double+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003¨\u0006\u0006"}, d2 = {"roundTo", "", "places", "", "pow", "n", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Double_ExtKt {
    public static final double pow(double d, int i) {
        double d2 = 1.0d;
        for (int i2 = 0; i2 < i; i2++) {
            d2 *= d;
        }
        return d2;
    }

    public static final double roundTo(double d, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        double dPow = pow(10.0d, i);
        return Math.rint(d * dPow) / dPow;
    }
}
