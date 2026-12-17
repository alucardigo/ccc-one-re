package com.cccis.cccone.diagnostics.service;

import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IDiagnosticsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;", "", "getDiagnosticsScansAsync", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "repairerId", "", "phaseFlag", "typeFlag", "assignedToUser", "", "searchTerms", "", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDiagnosticsScanReportAsync", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", DiagnosticScanReportActivity.reportIdKey, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "diagnostics"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDiagnosticsService {
    Object getDiagnosticsScanReportAsync(int i, Continuation<? super DiagnosticsScanReport> continuation) throws Exception;

    Object getDiagnosticsScansAsync(int i, Integer num, Integer num2, Boolean bool, String str, Continuation<? super List<DiagnosticSearchResult>> continuation) throws Exception;

    /* JADX INFO: compiled from: IDiagnosticsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getDiagnosticsScansAsync$default(IDiagnosticsService iDiagnosticsService, int i, Integer num, Integer num2, Boolean bool, String str, Continuation continuation, int i2, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDiagnosticsScansAsync");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) != 0) {
            bool = null;
        }
        if ((i2 & 16) != 0) {
            str = null;
        }
        return iDiagnosticsService.getDiagnosticsScansAsync(i, num, num2, bool, str, continuation);
    }
}
