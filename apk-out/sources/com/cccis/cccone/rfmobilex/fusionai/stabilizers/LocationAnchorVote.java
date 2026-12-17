package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationAnchorVote.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationAnchorVote;", "", "requiredAgreement", "", "<init>", "(I)V", "pendingClass", "", "pendingCount", "vote", "rawClass", "reset", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationAnchorVote {
    private String pendingClass;
    private int pendingCount;
    private final int requiredAgreement;

    public LocationAnchorVote() {
        this(0, 1, null);
    }

    public LocationAnchorVote(int i) {
        this.requiredAgreement = i;
    }

    public /* synthetic */ LocationAnchorVote(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2 : i);
    }

    public final String vote(String rawClass) {
        Intrinsics.checkNotNullParameter(rawClass, "rawClass");
        if (Intrinsics.areEqual(this.pendingClass, rawClass)) {
            this.pendingCount++;
        } else {
            this.pendingClass = rawClass;
            this.pendingCount = 1;
        }
        if (this.pendingCount >= this.requiredAgreement) {
            return rawClass;
        }
        return null;
    }

    public final void reset() {
        this.pendingClass = null;
        this.pendingCount = 0;
    }
}
