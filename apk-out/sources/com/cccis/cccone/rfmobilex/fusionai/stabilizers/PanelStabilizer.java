package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PanelStabilizer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/PanelStabilizer;", "", "holdWindow", "", "<init>", "(I)V", "lastClass", "", "holdCount", "step", "confirmedClass", "reset", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PanelStabilizer {
    private int holdCount;
    private final int holdWindow;
    private String lastClass;

    public PanelStabilizer() {
        this(0, 1, null);
    }

    public PanelStabilizer(int i) {
        this.holdWindow = i;
    }

    public /* synthetic */ PanelStabilizer(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i);
    }

    public final String step(String confirmedClass) {
        int i;
        if (confirmedClass != null) {
            this.lastClass = confirmedClass;
            this.holdCount = 0;
            return confirmedClass;
        }
        String str = this.lastClass;
        if (str != null && (i = this.holdCount) < this.holdWindow) {
            this.holdCount = i + 1;
            return str;
        }
        this.lastClass = null;
        return null;
    }

    public final void reset() {
        this.lastClass = null;
        this.holdCount = 0;
    }
}
