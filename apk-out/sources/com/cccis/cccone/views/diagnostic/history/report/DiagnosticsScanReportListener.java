package com.cccis.cccone.views.diagnostic.history.report;

import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.core.android.tools.ResourceResolver;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "", "provideResourceResolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getDiagnosticsReport", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navToCodesTab", "", "moduleName", "", "canNav", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DiagnosticsScanReportListener {
    Object getDiagnosticsReport(Continuation<? super DiagnosticsScanReport> continuation);

    void navToCodesTab(String moduleName, boolean canNav);

    ResourceResolver provideResourceResolver();

    /* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navToCodesTab$default(DiagnosticsScanReportListener diagnosticsScanReportListener, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navToCodesTab");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        diagnosticsScanReportListener.navToCodesTab(str, z);
    }
}
