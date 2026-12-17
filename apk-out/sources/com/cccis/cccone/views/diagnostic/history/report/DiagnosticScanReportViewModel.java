package com.cccis.cccone.views.diagnostic.history.report;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.core.android.tools.ResourceResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsScanReportViewModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticScanReportViewModel;", "Landroidx/lifecycle/ViewModel;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "getReport", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanReportViewModel extends ViewModel {
    public static final int $stable = 8;
    private final DiagnosticsScanReport report;
    private final ResourceResolver resources;

    public DiagnosticScanReportViewModel(DiagnosticsScanReport report, ResourceResolver resources) {
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.report = report;
        this.resources = resources;
    }

    public final DiagnosticsScanReport getReport() {
        return this.report;
    }

    public final ResourceResolver getResources() {
        return this.resources;
    }
}
