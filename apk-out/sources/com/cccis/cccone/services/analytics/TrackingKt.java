package com.cccis.cccone.services.analytics;

import com.cccis.cccone.constants.EventNames;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"AlwaysSendEventOverrides", "", "", "getAlwaysSendEventOverrides", "()Ljava/util/List;", "allowEventOverride", "", "action", "label", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TrackingKt {
    private static final List<String> AlwaysSendEventOverrides = CollectionsKt.listOf((Object[]) new String[]{EventNames.EVENT_NAME_REVIEW_POSTPONED, EventNames.EVENT_NAME_REVIEW_SATISFACTION_RESULT});

    public static final List<String> getAlwaysSendEventOverrides() {
        return AlwaysSendEventOverrides;
    }

    public static final boolean allowEventOverride(String action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<String> list = AlwaysSendEventOverrides;
        if (list.contains(action)) {
            return true;
        }
        if (str != null) {
            return list.contains(str);
        }
        return false;
    }
}
