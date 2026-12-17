package com.cccis.cccone.rfmobilex.parts.analytics;

import com.cccis.cccone.xrfmobile.core.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceAnalyticsEvent;", "Lcom/cccis/cccone/xrfmobile/core/analytics/AnalyticsEvent;", "name", "", "label", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceAnalyticsEvent extends AnalyticsEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvoiceAnalyticsEvent(String name, String str) {
        super("Invoice", name, str, null, null, 24, null);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public /* synthetic */ InvoiceAnalyticsEvent(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
