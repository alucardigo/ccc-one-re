package com.cccis.cccone.views.logs;

import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.ui.views.logs.TraceLogViewModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/logs/RFTraceLogViewModel;", "Lcom/cccis/framework/ui/views/logs/TraceLogViewModel;", "errorWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "<init>", "(Lcom/cccis/framework/core/common/logs/ITraceWatcher;)V", "createLogFileName", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFTraceLogViewModel extends TraceLogViewModel {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFTraceLogViewModel(ITraceWatcher errorWatcher) {
        super(errorWatcher);
        Intrinsics.checkNotNullParameter(errorWatcher, "errorWatcher");
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public String createLogFileName() {
        return "tracelog_com.cccis.cccone_26.15-" + new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss", Locale.getDefault()).format(new Date()) + ".txt";
    }
}
