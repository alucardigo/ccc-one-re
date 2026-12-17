package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LateralBelief.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"panelLaterality", "", "panel", "fusionai"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LateralBeliefKt {
    public static final String panelLaterality(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        String str = "left";
        if (!Intrinsics.areEqual(panel, "left") && !StringsKt.startsWith$default(panel, "left_", false, 2, (Object) null)) {
            str = "right";
            if (!Intrinsics.areEqual(panel, "right") && !StringsKt.startsWith$default(panel, "right_", false, 2, (Object) null)) {
                return null;
            }
        }
        return str;
    }
}
