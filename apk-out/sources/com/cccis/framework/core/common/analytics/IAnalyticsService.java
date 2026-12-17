package com.cccis.framework.core.common.analytics;

import android.app.Activity;
import com.cccis.framework.core.android.objectModel.ChangeResult;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Analytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J1\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u000eJ,\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&J*\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0019H&J\u001c\u0010\u001a\u001a\u00020\u00032\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001c2\u0006\u0010\u0017\u001a\u00020\u0019H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0014H&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "", "trackScreen", "", "screenName", "", "activity", "Landroid/app/Activity;", "trackEvent", "category", "action", "label", "value", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "trackTiming", "intervalMs", "name", "newPerfTrace", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "traceName", "track", "event", "Lcom/cccis/framework/core/common/analytics/AnalyticsValueEvent;", "Lcom/cccis/framework/core/common/analytics/AnalyticsEvent;", "trackOnResult", "result", "Lcom/cccis/framework/core/android/objectModel/ChangeResult;", "trackPerfTrace", "trace", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAnalyticsService {
    IPerfTrace newPerfTrace(String traceName, String category, String label);

    /* JADX INFO: renamed from: track */
    void mo11315track(AnalyticsEvent event);

    /* JADX INFO: renamed from: track */
    void mo11316track(AnalyticsValueEvent event);

    /* JADX INFO: renamed from: trackEvent */
    void mo11317trackEvent(String category, String action, String label);

    /* JADX INFO: renamed from: trackEvent */
    void mo11318trackEvent(String category, String action, String label, Long value);

    /* JADX INFO: renamed from: trackEvent */
    void mo11319trackEvent(String category, String action, String label, String data);

    /* JADX INFO: renamed from: trackOnResult */
    void mo11320trackOnResult(ChangeResult<?> result, AnalyticsEvent event);

    /* JADX INFO: renamed from: trackPerfTrace */
    void mo11321trackPerfTrace(IPerfTrace trace);

    /* JADX INFO: renamed from: trackScreen */
    void mo11322trackScreen(String screenName, Activity activity);

    /* JADX INFO: renamed from: trackTiming */
    void mo11323trackTiming(String category, long intervalMs, String name, String label);

    /* JADX INFO: compiled from: Analytics.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ IPerfTrace newPerfTrace$default(IAnalyticsService iAnalyticsService, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newPerfTrace");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return iAnalyticsService.newPerfTrace(str, str2, str3);
    }
}
