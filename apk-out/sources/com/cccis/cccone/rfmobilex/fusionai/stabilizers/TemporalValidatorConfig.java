package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TemporalValidatorConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/TemporalValidatorConfig;", "", "confidenceThreshold", "", "maxGraphDistance", "", "historyLength", "holdWindow", "zoomHoldCeiling", "<init>", "(FIIII)V", "getConfidenceThreshold", "()F", "getMaxGraphDistance", "()I", "getHistoryLength", "getHoldWindow", "getZoomHoldCeiling", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TemporalValidatorConfig {
    private final float confidenceThreshold;
    private final int historyLength;
    private final int holdWindow;
    private final int maxGraphDistance;
    private final int zoomHoldCeiling;

    public TemporalValidatorConfig() {
        this(0.0f, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ TemporalValidatorConfig copy$default(TemporalValidatorConfig temporalValidatorConfig, float f, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            f = temporalValidatorConfig.confidenceThreshold;
        }
        if ((i5 & 2) != 0) {
            i = temporalValidatorConfig.maxGraphDistance;
        }
        if ((i5 & 4) != 0) {
            i2 = temporalValidatorConfig.historyLength;
        }
        if ((i5 & 8) != 0) {
            i3 = temporalValidatorConfig.holdWindow;
        }
        if ((i5 & 16) != 0) {
            i4 = temporalValidatorConfig.zoomHoldCeiling;
        }
        int i6 = i4;
        int i7 = i2;
        return temporalValidatorConfig.copy(f, i, i7, i3, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getConfidenceThreshold() {
        return this.confidenceThreshold;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxGraphDistance() {
        return this.maxGraphDistance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHistoryLength() {
        return this.historyLength;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHoldWindow() {
        return this.holdWindow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getZoomHoldCeiling() {
        return this.zoomHoldCeiling;
    }

    public final TemporalValidatorConfig copy(float confidenceThreshold, int maxGraphDistance, int historyLength, int holdWindow, int zoomHoldCeiling) {
        return new TemporalValidatorConfig(confidenceThreshold, maxGraphDistance, historyLength, holdWindow, zoomHoldCeiling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemporalValidatorConfig)) {
            return false;
        }
        TemporalValidatorConfig temporalValidatorConfig = (TemporalValidatorConfig) other;
        return Float.compare(this.confidenceThreshold, temporalValidatorConfig.confidenceThreshold) == 0 && this.maxGraphDistance == temporalValidatorConfig.maxGraphDistance && this.historyLength == temporalValidatorConfig.historyLength && this.holdWindow == temporalValidatorConfig.holdWindow && this.zoomHoldCeiling == temporalValidatorConfig.zoomHoldCeiling;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.confidenceThreshold) * 31) + Integer.hashCode(this.maxGraphDistance)) * 31) + Integer.hashCode(this.historyLength)) * 31) + Integer.hashCode(this.holdWindow)) * 31) + Integer.hashCode(this.zoomHoldCeiling);
    }

    public String toString() {
        return "TemporalValidatorConfig(confidenceThreshold=" + this.confidenceThreshold + ", maxGraphDistance=" + this.maxGraphDistance + ", historyLength=" + this.historyLength + ", holdWindow=" + this.holdWindow + ", zoomHoldCeiling=" + this.zoomHoldCeiling + ")";
    }

    public TemporalValidatorConfig(float f, int i, int i2, int i3, int i4) {
        this.confidenceThreshold = f;
        this.maxGraphDistance = i;
        this.historyLength = i2;
        this.holdWindow = i3;
        this.zoomHoldCeiling = i4;
    }

    public /* synthetic */ TemporalValidatorConfig(float f, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0.35f : f, (i5 & 2) != 0 ? 2 : i, (i5 & 4) != 0 ? 5 : i2, (i5 & 8) != 0 ? 3 : i3, (i5 & 16) != 0 ? 45 : i4);
    }

    public final float getConfidenceThreshold() {
        return this.confidenceThreshold;
    }

    public final int getMaxGraphDistance() {
        return this.maxGraphDistance;
    }

    public final int getHistoryLength() {
        return this.historyLength;
    }

    public final int getHoldWindow() {
        return this.holdWindow;
    }

    public final int getZoomHoldCeiling() {
        return this.zoomHoldCeiling;
    }
}
