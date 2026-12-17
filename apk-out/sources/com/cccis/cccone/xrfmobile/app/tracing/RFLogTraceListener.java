package com.cccis.cccone.xrfmobile.app.tracing;

import com.cccis.cccone.xrfmobile.core.tracing.ITraceListener;
import com.cccis.framework.core.common.logs.TraceWatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFLogTraceListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/tracing/RFLogTraceListener;", "Lcom/cccis/cccone/xrfmobile/core/tracing/ITraceListener;", "traceWatcher", "Lcom/cccis/framework/core/common/logs/TraceWatcher;", "<init>", "(Lcom/cccis/framework/core/common/logs/TraceWatcher;)V", "onTraceInfo", "", "message", "", "onTraceDebug", "category", "onTraceWarning", "onTraceError", "ex", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFLogTraceListener implements ITraceListener {
    public static final int $stable = 8;
    private final TraceWatcher traceWatcher;

    public RFLogTraceListener(TraceWatcher traceWatcher) {
        Intrinsics.checkNotNullParameter(traceWatcher, "traceWatcher");
        this.traceWatcher = traceWatcher;
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceInfo(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.traceWatcher.i(message, new Object[0]);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceDebug(String message, String category) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        this.traceWatcher.d("[" + category + "] " + message, new Object[0]);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceWarning(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.traceWatcher.w(message, new Object[0]);
    }

    @Override // com.cccis.cccone.xrfmobile.core.tracing.ITraceListener
    public void onTraceError(String message, Object ex) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.traceWatcher.e((Throwable) ex, message, new Object[0]);
    }
}
