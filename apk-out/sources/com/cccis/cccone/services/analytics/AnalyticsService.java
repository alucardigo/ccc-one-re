package com.cccis.cccone.services.analytics;

import android.app.Activity;
import android.os.Bundle;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.analytics.Tracker;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AnalyticsService implements IAnalyticsService {
    protected abstract String formatForFirebase(String str);

    protected abstract IAppViewModelProvider getAppViewModelProvider();

    protected abstract FirebaseAnalytics getFirebaseAnalytics();

    protected abstract Tracker getTracker(TrackerName trackerName);

    protected abstract void logAnalytics(String str, Map<String, String> map);

    protected abstract boolean shouldNotSendEvent(String str, String str2);

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackScreen */
    public void mo11322trackScreen(String str, Activity activity) {
        String str2;
        AppViewModel appViewModel = getAppViewModelProvider().getAppViewModel();
        if (appViewModel != null) {
            str2 = appViewModel.getCurrentUserType().description;
        } else {
            str2 = "";
        }
        mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_SCREENS, str, str2);
        getFirebaseAnalytics().setCurrentScreen(activity, str, null);
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackEvent */
    public void mo11319trackEvent(String str, String str2, String str3, String str4) {
        trackEvent(str, str2, str3, str4, null);
    }

    public void trackEvent(String str, String str2, String str3, String str4, Long l) {
        Bundle bundle = new Bundle();
        String forFirebase = formatForFirebase(str + "_" + str2);
        bundle.putString("event_category", formatForFirebase(str));
        if (str4 != null && !str4.isEmpty()) {
            bundle.putString("event_data", formatForFirebase(str4));
        }
        if (str3 != null && !str3.isEmpty()) {
            bundle.putString("event_label", formatForFirebase(str3));
        }
        getFirebaseAnalytics().logEvent(forFirebase, bundle);
        if (shouldNotSendEvent(str2, str3)) {
            return;
        }
        try {
            Tracker tracker = getTracker(TrackerName.APP_TRACKER);
            tracker.setScreenName(null);
            Map<String, String> mapCreateInstance = HitBuilderFactory.createInstance(str, str2, str3, l);
            if (str4 != null && !str4.isEmpty()) {
                mapCreateInstance.put("event_data", str4);
            }
            if (str3 != null && !str3.isEmpty()) {
                mapCreateInstance.put("event_label", str3);
            }
            logAnalytics("AnalyticsService::trackEvent", mapCreateInstance);
            tracker.send(mapCreateInstance);
        } catch (Throwable th) {
            if (str3 == null) {
                str3 = "(not set)";
            }
            if (str4 == null) {
                str4 = "(not set)";
            }
            Tracer.traceError(th, "Failed to TrackEvent [Cat=%s, Action=%s, Label=%s, Data=%s]", str, str2, str3, str4);
        }
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackEvent */
    public void mo11318trackEvent(String str, String str2, String str3, Long l) {
        trackEvent(str, str2, str3, null, l);
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackTiming */
    public void mo11323trackTiming(String str, long j, String str2, String str3) {
        if (shouldNotSendEvent(str2, str3)) {
            return;
        }
        try {
            Tracker tracker = getTracker(TrackerName.APP_TRACKER);
            tracker.setScreenName(null);
            Map<String, String> mapCreateTimingEvent = HitBuilderFactory.createTimingEvent(str, j, str2, str3);
            logAnalytics("AnalyticsService::trackTiming", mapCreateTimingEvent);
            tracker.send(mapCreateTimingEvent);
        } catch (Throwable th) {
            Long lValueOf = Long.valueOf(j);
            if (str3 == null) {
                str3 = "(not set)";
            }
            Tracer.traceError(th, "Failed to TrackTiming [Cat=%s, Interval=%d, Name=%s], Label=%s]", str, lValueOf, str2, str3);
        }
    }
}
