package com.cccis.cccone.services.analytics;

import android.content.Context;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.framework.core.android.objectModel.ChangeResult;
import com.cccis.framework.core.common.analytics.AnalyticsEvent;
import com.cccis.framework.core.common.analytics.AnalyticsValueEvent;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IAnalyticsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0006H\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0016J,\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0016J\u001c\u0010\u0017\u001a\u00020\r2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u000e\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010%\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0014J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0013H\u0002J\u0010\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020-H\u0014J$\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\u00132\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001304H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/cccis/cccone/services/analytics/AnalyticsServiceKt;", "Lcom/cccis/cccone/services/analytics/AnalyticsService;", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "context", "Landroid/content/Context;", "_appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/app/IAppViewModelProvider;)V", "getAppViewModelProvider", "getFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "track", "", "event", "Lcom/cccis/framework/core/common/analytics/AnalyticsValueEvent;", "Lcom/cccis/framework/core/common/analytics/AnalyticsEvent;", "trackEvent", "category", "", "action", "label", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "trackOnResult", "result", "Lcom/cccis/framework/core/android/objectModel/ChangeResult;", "trackPerfTrace", "trace", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "newPerfTrace", "Lcom/cccis/cccone/services/analytics/PerfTrace;", "traceName", "trackerIdName", "getTrackerIdName", "()Ljava/lang/String;", "trackerIdName$delegate", "Lkotlin/Lazy;", "shouldNotSendEvent", "", "formatForFirebase", "originalName", "isNumeric", "strNum", "trackers", "Ljava/util/TreeMap;", "Lcom/cccis/cccone/services/analytics/TrackerName;", "Lcom/google/android/gms/analytics/Tracker;", "getTracker", "trackerId", "logAnalytics", "logMessage", "paramsMap", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AnalyticsServiceKt extends AnalyticsService implements IAnalyticsService {
    public static final int $stable = 8;
    private final IAppViewModelProvider _appViewModelProvider;
    private final Context context;

    /* JADX INFO: renamed from: trackerIdName$delegate, reason: from kotlin metadata */
    private final Lazy trackerIdName;
    private final TreeMap<TrackerName, Tracker> trackers;

    public AnalyticsServiceKt(Context context, IAppViewModelProvider _appViewModelProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_appViewModelProvider, "_appViewModelProvider");
        this.context = context;
        this._appViewModelProvider = _appViewModelProvider;
        this.trackerIdName = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.services.analytics.AnalyticsServiceKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IAnalyticsServiceKt.PRODUCTION_GOOGLE_ANALYTICS_TRACKING_ID;
            }
        });
        this.trackers = new TreeMap<>();
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService
    /* JADX INFO: renamed from: getAppViewModelProvider, reason: from getter */
    protected IAppViewModelProvider get_appViewModelProvider() {
        return this._appViewModelProvider;
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService
    protected FirebaseAnalytics getFirebaseAnalytics() {
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this.context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        return firebaseAnalytics;
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: track */
    public void mo11316track(AnalyticsValueEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        mo11318trackEvent(event.getCategory().getName(), event.getAction(), event.getLabel(), Long.valueOf(event.getValue()));
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: track */
    public void mo11315track(AnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        mo11317trackEvent(event.getCategory().getName(), event.getAction(), event.getLabel());
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackEvent */
    public void mo11317trackEvent(String category, String action, String label) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        mo11319trackEvent(category, action, label, (String) null);
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService, com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackEvent */
    public void mo11319trackEvent(String category, String action, String label, String data) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.cccis.cccone.services.analytics.AnalyticsService");
        trackEvent(category, action, label, data, null);
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackOnResult */
    public void mo11320trackOnResult(ChangeResult<?> result, AnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(event, "event");
        if (result.hasChanged()) {
            mo11315track(event);
        }
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    /* JADX INFO: renamed from: trackPerfTrace */
    public void mo11321trackPerfTrace(IPerfTrace trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (trace.isValid()) {
            mo11323trackTiming(trace.getCategory(), trace.getDurationMillis(), trace.getTraceName(), trace.getLabel());
        }
    }

    @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
    public PerfTrace newPerfTrace(String traceName, String category, String label) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        Intrinsics.checkNotNullParameter(category, "category");
        return new PerfTrace(traceName, category, label, this);
    }

    private final String getTrackerIdName() {
        return (String) this.trackerIdName.getValue();
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService
    protected boolean shouldNotSendEvent(String action, String label) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (TrackingKt.allowEventOverride(action, label) || new Random().nextInt(10) == 1) ? false : true;
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService
    protected String formatForFirebase(String originalName) {
        Intrinsics.checkNotNullParameter(originalName, "originalName");
        StringBuilder sb = new StringBuilder();
        String str = originalName;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            } else {
                sb.append("_");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (isNumeric(string)) {
            string = "number_" + string;
        }
        if (string.length() > 0 && isNumeric(String.valueOf(string.charAt(0)))) {
            string = "number_" + string;
        }
        if (string.length() <= 40) {
            return string;
        }
        String strSubstring = string.substring(0, 40);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final boolean isNumeric(String strNum) {
        try {
            Double.parseDouble(strNum);
            return true;
        } catch (NullPointerException | NumberFormatException unused) {
            return false;
        }
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService
    protected synchronized Tracker getTracker(TrackerName trackerId) {
        Tracker trackerNewTracker;
        Intrinsics.checkNotNullParameter(trackerId, "trackerId");
        trackerNewTracker = this.trackers.get(trackerId);
        if (trackerNewTracker == null) {
            trackerNewTracker = GoogleAnalytics.getInstance(this.context).newTracker(getTrackerIdName());
            this.trackers.put(trackerId, trackerNewTracker);
            Intrinsics.checkNotNullExpressionValue(trackerNewTracker, "also(...)");
        }
        return trackerNewTracker;
    }

    @Override // com.cccis.cccone.services.analytics.AnalyticsService
    protected void logAnalytics(String logMessage, Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        StringBuilder sb = new StringBuilder(logMessage);
        sb.append(ServerSentEventKt.SPACE);
        for (String str : paramsMap.keySet()) {
            sb.append(str);
            sb.append(": `");
            sb.append(paramsMap.get(str));
            sb.append("` ");
        }
        Tracer.traceDebug(sb.toString(), new Object[0]);
    }
}
