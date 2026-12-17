package com.cccis.cccone.xrfmobile.core.analytics;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAnalyticsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007H&J&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "", "trackEvent", "", "event", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsEvent;", "category", "", "action", "label", "value", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "createPerfTrace", "Lcom/cccis/cccone/xrfmobile/core/analytics/SharedPerfTrace;", "traceName", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAnalyticsService {
    SharedPerfTrace createPerfTrace(String traceName, String category, String label);

    void trackEvent(IAnalyticsEvent event);

    void trackEvent(String category, String action);

    void trackEvent(String category, String action, String label);

    void trackEvent(String category, String action, String label, long value);

    void trackEvent(String category, String action, String label, String data);

    /* JADX INFO: compiled from: IAnalyticsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ SharedPerfTrace createPerfTrace$default(IAnalyticsService iAnalyticsService, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPerfTrace");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return iAnalyticsService.createPerfTrace(str, str2, str3);
    }
}
