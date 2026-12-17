package com.cccis.cccone.tools;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003¨\u0006\u0004"}, d2 = {"toAnalyticsLabel", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ErrorAnalyticsKt {
    public static final String toAnalyticsLabel(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        return ErrorAnalytics.analyticsLabelFor(exc);
    }
}
