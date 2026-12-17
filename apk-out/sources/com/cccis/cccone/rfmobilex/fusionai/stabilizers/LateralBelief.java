package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LateralBelief.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\fJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LateralBelief;", "", "alpha", "", "threshold", "<init>", "(FF)V", "leftEma", "rightEma", "update", "", "segPanelAreas", "", "reset", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LateralBelief {
    private final float alpha;
    private float leftEma;
    private float rightEma;
    private final float threshold;

    /* JADX WARN: Illegal instructions before constructor call */
    public LateralBelief() {
        float f = 0.0f;
        this(f, f, 3, null);
    }

    public LateralBelief(float f, float f2) {
        this.alpha = f;
        this.threshold = f2;
    }

    public /* synthetic */ LateralBelief(float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.35f : f, (i & 2) != 0 ? 0.12f : f2);
    }

    public final String update(Map<String, Float> segPanelAreas) {
        Intrinsics.checkNotNullParameter(segPanelAreas, "segPanelAreas");
        float f = this.leftEma;
        float f2 = this.alpha;
        this.leftEma = f * (1.0f - f2);
        this.rightEma *= 1.0f - f2;
        for (Map.Entry<String, Float> entry : segPanelAreas.entrySet()) {
            String key = entry.getKey();
            float fFloatValue = entry.getValue().floatValue();
            String strPanelLaterality = LateralBeliefKt.panelLaterality(key);
            if (Intrinsics.areEqual(strPanelLaterality, "left")) {
                this.leftEma += this.alpha * fFloatValue;
            } else if (Intrinsics.areEqual(strPanelLaterality, "right")) {
                this.rightEma += this.alpha * fFloatValue;
            }
        }
        float f3 = this.leftEma;
        float f4 = this.rightEma;
        float f5 = f3 - f4;
        float f6 = this.threshold;
        if (f5 > f6) {
            return "left";
        }
        if (f4 - f3 > f6) {
            return "right";
        }
        return null;
    }

    public final void reset() {
        this.leftEma = 0.0f;
        this.rightEma = 0.0f;
    }
}
