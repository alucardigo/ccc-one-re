package com.cccis.cccone.views.diagnostic.history.report.summary;

import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.savedstate.SavedStateRegistryOwner;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.summary.overview.DiagnosticsReportSummaryOverviewViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.requestDetails.DiagnosticsReportSummaryRequestDetailsViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.scanInfo.DiagnosticsReportSummaryScanInfoViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.snapshot.DiagnosticsReportSummarySnapShotViewModel;
import com.cccis.cccone.views.diagnostic.history.report.summary.techInfo.DiagnosticsReportSummaryTechViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsScanReportSummaryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u00010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J'\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00061"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel;", "Landroidx/lifecycle/ViewModel;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;Landroidx/lifecycle/SavedStateHandle;)V", "getReport", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getSavedStateHandle", "()Landroidx/lifecycle/SavedStateHandle;", "overviewViewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel;", "getOverviewViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/overview/DiagnosticsReportSummaryOverviewViewModel;", "scanViewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel;", "getScanViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/scanInfo/DiagnosticsReportSummaryScanInfoViewModel;", "techViewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel;", "getTechViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/techInfo/DiagnosticsReportSummaryTechViewModel;", "snapShotViewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/snapshot/DiagnosticsReportSummarySnapShotViewModel;", "getSnapShotViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/snapshot/DiagnosticsReportSummarySnapShotViewModel;", "requestDetailsViewModel", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel;", "getRequestDetailsViewModel", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiagnosticsScanReportSummaryViewModel extends ViewModel {
    public static final int $stable = 8;
    private final DiagnosticsReportSummaryOverviewViewModel overviewViewModel;
    private final DiagnosticsScanReport report;
    private final DiagnosticsReportSummaryRequestDetailsViewModel requestDetailsViewModel;
    private final ResourceResolver resources;
    private final SavedStateHandle savedStateHandle;
    private final DiagnosticsReportSummaryScanInfoViewModel scanViewModel;
    private final DiagnosticsReportSummarySnapShotViewModel snapShotViewModel;
    private final DiagnosticsReportSummaryTechViewModel techViewModel;

    public static /* synthetic */ DiagnosticsScanReportSummaryViewModel copy$default(DiagnosticsScanReportSummaryViewModel diagnosticsScanReportSummaryViewModel, DiagnosticsScanReport diagnosticsScanReport, ResourceResolver resourceResolver, SavedStateHandle savedStateHandle, int i, Object obj) {
        if ((i & 1) != 0) {
            diagnosticsScanReport = diagnosticsScanReportSummaryViewModel.report;
        }
        if ((i & 2) != 0) {
            resourceResolver = diagnosticsScanReportSummaryViewModel.resources;
        }
        if ((i & 4) != 0) {
            savedStateHandle = diagnosticsScanReportSummaryViewModel.savedStateHandle;
        }
        return diagnosticsScanReportSummaryViewModel.copy(diagnosticsScanReport, resourceResolver, savedStateHandle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DiagnosticsScanReport getReport() {
        return this.report;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourceResolver getResources() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SavedStateHandle getSavedStateHandle() {
        return this.savedStateHandle;
    }

    public final DiagnosticsScanReportSummaryViewModel copy(DiagnosticsScanReport report, ResourceResolver resources, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        return new DiagnosticsScanReportSummaryViewModel(report, resources, savedStateHandle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticsScanReportSummaryViewModel)) {
            return false;
        }
        DiagnosticsScanReportSummaryViewModel diagnosticsScanReportSummaryViewModel = (DiagnosticsScanReportSummaryViewModel) other;
        return Intrinsics.areEqual(this.report, diagnosticsScanReportSummaryViewModel.report) && Intrinsics.areEqual(this.resources, diagnosticsScanReportSummaryViewModel.resources) && Intrinsics.areEqual(this.savedStateHandle, diagnosticsScanReportSummaryViewModel.savedStateHandle);
    }

    public int hashCode() {
        return (((this.report.hashCode() * 31) + this.resources.hashCode()) * 31) + this.savedStateHandle.hashCode();
    }

    public String toString() {
        return "DiagnosticsScanReportSummaryViewModel(report=" + this.report + ", resources=" + this.resources + ", savedStateHandle=" + this.savedStateHandle + ")";
    }

    public DiagnosticsScanReportSummaryViewModel(DiagnosticsScanReport report, ResourceResolver resources, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.report = report;
        this.resources = resources;
        this.savedStateHandle = savedStateHandle;
        this.overviewViewModel = new DiagnosticsReportSummaryOverviewViewModel(report, resources, savedStateHandle);
        this.scanViewModel = new DiagnosticsReportSummaryScanInfoViewModel(report, savedStateHandle);
        this.techViewModel = new DiagnosticsReportSummaryTechViewModel(report, resources, null, savedStateHandle, 4, null);
        this.snapShotViewModel = new DiagnosticsReportSummarySnapShotViewModel(report, savedStateHandle);
        this.requestDetailsViewModel = new DiagnosticsReportSummaryRequestDetailsViewModel(report, savedStateHandle);
    }

    public final DiagnosticsScanReport getReport() {
        return this.report;
    }

    public final ResourceResolver getResources() {
        return this.resources;
    }

    public final SavedStateHandle getSavedStateHandle() {
        return this.savedStateHandle;
    }

    public final DiagnosticsReportSummaryOverviewViewModel getOverviewViewModel() {
        return this.overviewViewModel;
    }

    public final DiagnosticsReportSummaryScanInfoViewModel getScanViewModel() {
        return this.scanViewModel;
    }

    public final DiagnosticsReportSummaryTechViewModel getTechViewModel() {
        return this.techViewModel;
    }

    public final DiagnosticsReportSummarySnapShotViewModel getSnapShotViewModel() {
        return this.snapShotViewModel;
    }

    public final DiagnosticsReportSummaryRequestDetailsViewModel getRequestDetailsViewModel() {
        return this.requestDetailsViewModel;
    }

    /* JADX INFO: compiled from: DiagnosticsScanReportSummaryViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ5\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticsScanReportSummaryViewModel$Factory;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "scanReport", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Landroidx/savedstate/SavedStateRegistryOwner;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "key", "", "modelClass", "Ljava/lang/Class;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory extends AbstractSavedStateViewModelFactory {
        public static final int $stable = 8;
        private final ResourceResolver resources;
        private final DiagnosticsScanReport scanReport;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Factory(SavedStateRegistryOwner savedStateRegistryOwner, DiagnosticsScanReport scanReport, ResourceResolver resources) {
            super(savedStateRegistryOwner, null);
            Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "savedStateRegistryOwner");
            Intrinsics.checkNotNullParameter(scanReport, "scanReport");
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.scanReport = scanReport;
            this.resources = resources;
        }

        @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
        protected <T extends ViewModel> T create(String key, Class<T> modelClass, SavedStateHandle handle) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(handle, "handle");
            return new DiagnosticsScanReportSummaryViewModel(this.scanReport, this.resources, handle);
        }
    }
}
