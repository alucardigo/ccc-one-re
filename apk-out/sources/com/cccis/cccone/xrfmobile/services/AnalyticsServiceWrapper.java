package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnalyticsServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/AnalyticsServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "wrappedValue", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "trackEvent", "", "event", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsEvent;", "category", "", "action", "label", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "value", "", "createPerfTrace", "Lcom/cccis/cccone/xrfmobile/core/analytics/SharedPerfTrace;", "traceName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnalyticsServiceWrapper implements IAnalyticsService {
    public static final int $stable = 8;
    private final com.cccis.framework.core.common.analytics.IAnalyticsService wrappedValue;

    public AnalyticsServiceWrapper(com.cccis.framework.core.common.analytics.IAnalyticsService wrappedValue) {
        Intrinsics.checkNotNullParameter(wrappedValue, "wrappedValue");
        this.wrappedValue = wrappedValue;
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService
    public void trackEvent(IAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getValue() != null) {
            this.wrappedValue.mo11318trackEvent(event.getCategory(), event.getName(), event.getLabel(), event.getValue());
            return;
        }
        String data = event.getData();
        com.cccis.framework.core.common.analytics.IAnalyticsService iAnalyticsService = this.wrappedValue;
        if (data != null) {
            iAnalyticsService.mo11319trackEvent(event.getCategory(), event.getName(), event.getLabel(), event.getData());
        } else {
            iAnalyticsService.mo11317trackEvent(event.getCategory(), event.getName(), event.getLabel());
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService
    public void trackEvent(String category, String action, String label, String data) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        this.wrappedValue.mo11319trackEvent(category, action, label, data);
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService
    public void trackEvent(String category, String action) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        this.wrappedValue.mo11317trackEvent(category, action, null);
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService
    public void trackEvent(String category, String action, String label) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        this.wrappedValue.mo11317trackEvent(category, action, label);
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService
    public void trackEvent(String category, String action, String label, long value) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        this.wrappedValue.mo11318trackEvent(category, action, label, Long.valueOf(value));
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService
    public SharedPerfTrace createPerfTrace(String traceName, String category, String label) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        Intrinsics.checkNotNullParameter(category, "category");
        IPerfTrace iPerfTraceNewPerfTrace = this.wrappedValue.newPerfTrace(traceName, category, label);
        Intrinsics.checkNotNull(iPerfTraceNewPerfTrace, "null cannot be cast to non-null type com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace");
        return (SharedPerfTrace) iPerfTraceNewPerfTrace;
    }
}
