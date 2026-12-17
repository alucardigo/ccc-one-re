package com.cccis.cccone.services.analytics;

import com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.tools.HiResTimer;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.metrics.Trace;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerfTrace.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001d¨\u0006 "}, d2 = {"Lcom/cccis/cccone/services/analytics/PerfTrace;", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "Lcom/cccis/cccone/xrfmobile/core/analytics/SharedPerfTrace;", "traceName", "", "category", "label", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "getTraceName", "()Ljava/lang/String;", "getCategory", "getLabel", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "timer", "Lcom/cccis/framework/core/common/tools/HiResTimer;", "firebaseTrace", "Lcom/google/firebase/perf/metrics/Trace;", "durationMillis", "", "getDurationMillis", "()J", "start", "", "isRunning", "", "()Z", "isValid", "stop", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PerfTrace implements IPerfTrace, SharedPerfTrace {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final String category;
    private final Trace firebaseTrace;
    private final String label;
    private final HiResTimer timer;
    private final String traceName;

    public PerfTrace(String traceName, String category, String str, IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.traceName = traceName;
        this.category = category;
        this.label = str;
        this.analyticsService = analyticsService;
        this.timer = new HiResTimer();
        Trace traceNewTrace = FirebasePerformance.getInstance().newTrace(getTraceName());
        Intrinsics.checkNotNullExpressionValue(traceNewTrace, "newTrace(...)");
        this.firebaseTrace = traceNewTrace;
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace, com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace
    public String getTraceName() {
        return this.traceName;
    }

    public /* synthetic */ PerfTrace(String str, String str2, String str3, IAnalyticsService iAnalyticsService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, iAnalyticsService);
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace, com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace
    public String getCategory() {
        return this.category;
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace, com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace
    public String getLabel() {
        return this.label;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace
    public long getDurationMillis() {
        if (this.timer.isValid()) {
            return this.timer.elapsedMillis();
        }
        return -1L;
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace, com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace
    public void start() {
        this.timer.start();
        this.firebaseTrace.start();
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace
    public boolean isRunning() {
        return this.timer.isRunning();
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace
    public boolean isValid() {
        return this.timer.isValid();
    }

    @Override // com.cccis.framework.core.common.analytics.IPerfTrace, com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace
    public void stop() {
        this.timer.stop();
        this.firebaseTrace.stop();
        if (this.timer.isValid()) {
            this.analyticsService.mo11321trackPerfTrace(this);
        }
    }
}
