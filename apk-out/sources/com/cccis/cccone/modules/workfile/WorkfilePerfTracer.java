package com.cccis.cccone.modules.workfile;

import android.util.SparseArray;
import com.cccis.cccone.constants.PerfTraceNames;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePerfTracer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/modules/workfile/WorkfilePerfTracer;", "", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/util/SparseArray;", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "getData", "()Landroid/util/SparseArray;", "start", "", "workfileId", "", "isRunning", "", "stop", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePerfTracer {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final SparseArray<IPerfTrace> data;

    public WorkfilePerfTracer(IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.analyticsService = analyticsService;
        this.data = new SparseArray<>();
    }

    public final SparseArray<IPerfTrace> getData() {
        return this.data;
    }

    public final void start(long workfileId) {
        int size = this.data.size();
        if (size > 0) {
            this.data.removeAtRange(0, size - 1);
        }
        IPerfTrace iPerfTraceNewPerfTrace$default = IAnalyticsService.newPerfTrace$default(this.analyticsService, PerfTraceNames.WORKFILE_FULL_LOAD, "Workfile", null, 4, null);
        try {
            iPerfTraceNewPerfTrace$default.start();
            this.data.append((int) workfileId, iPerfTraceNewPerfTrace$default);
        } catch (IllegalStateException e) {
            Tracer.traceError(e, "Workfile PerfTrace start failed", new Object[0]);
        }
    }

    public final boolean isRunning(long workfileId) {
        IPerfTrace iPerfTrace = this.data.get((int) workfileId);
        return iPerfTrace != null && iPerfTrace.isRunning();
    }

    public final void stop(long workfileId) {
        int i = (int) workfileId;
        IPerfTrace iPerfTrace = this.data.get(i);
        if (iPerfTrace != null) {
            try {
                iPerfTrace.stop();
                this.data.remove(i);
                return;
            } catch (IllegalStateException e) {
                Tracer.traceError(e, "Workfile PerfTrace stop failed", new Object[0]);
                return;
            }
        }
        Tracer.traceError(new IllegalStateException("missing WorkfilePerfTrace"), "missing WorkfilePerfTrace", new Object[0]);
    }
}
