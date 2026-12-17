package com.cccis.cccone.rfmobilex.parts.analytics;

import com.cccis.cccone.xrfmobile.common.analytics.ErrorAnalyticsLabelType;
import com.cccis.cccone.xrfmobile.core.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceErrorAnalyticsEvent;", "Lcom/cccis/cccone/xrfmobile/core/analytics/AnalyticsEvent;", "name", "", "label", "Lcom/cccis/cccone/xrfmobile/common/analytics/ErrorAnalyticsLabelType;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/common/analytics/ErrorAnalyticsLabelType;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceErrorAnalyticsEvent extends AnalyticsEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvoiceErrorAnalyticsEvent(String name, ErrorAnalyticsLabelType label) {
        super("Invoice", name, label.getLabel(), null, null, 24, null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(label, "label");
    }
}
