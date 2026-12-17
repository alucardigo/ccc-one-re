package com.cccis.cccone.views.home.timeclock.punchFlow;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeClockVinCaptureController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/ZoomBounds;", "", "minRatio", "", "maxRatio", "<init>", "(FF)V", "getMinRatio", "()F", "getMaxRatio", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ZoomBounds {
    public static final int $stable = 0;
    private final float maxRatio;
    private final float minRatio;

    public static /* synthetic */ ZoomBounds copy$default(ZoomBounds zoomBounds, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = zoomBounds.minRatio;
        }
        if ((i & 2) != 0) {
            f2 = zoomBounds.maxRatio;
        }
        return zoomBounds.copy(f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getMinRatio() {
        return this.minRatio;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getMaxRatio() {
        return this.maxRatio;
    }

    public final ZoomBounds copy(float minRatio, float maxRatio) {
        return new ZoomBounds(minRatio, maxRatio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZoomBounds)) {
            return false;
        }
        ZoomBounds zoomBounds = (ZoomBounds) other;
        return Float.compare(this.minRatio, zoomBounds.minRatio) == 0 && Float.compare(this.maxRatio, zoomBounds.maxRatio) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.minRatio) * 31) + Float.hashCode(this.maxRatio);
    }

    public String toString() {
        return "ZoomBounds(minRatio=" + this.minRatio + ", maxRatio=" + this.maxRatio + ")";
    }

    public ZoomBounds(float f, float f2) {
        this.minRatio = f;
        this.maxRatio = f2;
    }

    public final float getMaxRatio() {
        return this.maxRatio;
    }

    public final float getMinRatio() {
        return this.minRatio;
    }
}
