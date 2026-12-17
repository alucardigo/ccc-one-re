package com.cccis.cccone.views.diagnostic.history;

import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportViewModel;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScan;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DiagnosticViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010#\u001a\u00020$H&J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0019H&J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0019H&J\u0010\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020\u0019H&J\u0016\u0010*\u001a\u00020\u00032\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006H&J\u001a\u0010,\u001a\u00020$2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u0007H¦@¢\u0006\u0002\u00102J\u0016\u00103\u001a\u00020$2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0006H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0019X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u0018\u0010 \u001a\u00020\u0019X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR\"\u00106\u001a\u0012\u0012\u0004\u0012\u00020507j\b\u0012\u0004\u0012\u000205`8X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006;À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/IDiagnosticViewModel;", "", "isUserTechnician", "", "()Z", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "getItems", "()Ljava/util/List;", "phaseFlag", "", "getPhaseFlag", "()Ljava/lang/Integer;", "setPhaseFlag", "(Ljava/lang/Integer;)V", "typeFlag", "getTypeFlag", "setTypeFlag", "assignedToUser", "getAssignedToUser", "()Ljava/lang/Boolean;", "setAssignedToUser", "(Ljava/lang/Boolean;)V", "searchTerms", "", "getSearchTerms", "()Ljava/lang/String;", "setSearchTerms", "(Ljava/lang/String;)V", "filterList", "getFilterList", "currentKeyword", "getCurrentKeyword", "setCurrentKeyword", "resetFilters", "", "updateKeyword", "keyword", "addFilter", "txt", "removeFilter", "isDirty", "oldFilters", "loadScansAsync", "locationId", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadScanDetailsAsync", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticScanReportViewModel;", "scan", "(Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initWithFilters", "filters", "Lcom/cccis/cccone/views/diagnostic/history/ScanFilter;", "scanFilters", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getScanFilters", "()Ljava/util/ArrayList;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDiagnosticViewModel {
    void addFilter(String txt);

    Boolean getAssignedToUser();

    String getCurrentKeyword();

    List<String> getFilterList();

    List<DiagnosticScan> getItems();

    Integer getPhaseFlag();

    ArrayList<ScanFilter> getScanFilters();

    String getSearchTerms();

    Integer getTypeFlag();

    void initWithFilters(List<ScanFilter> filters);

    boolean isDirty(List<String> oldFilters);

    boolean isUserTechnician();

    Object loadScanDetailsAsync(DiagnosticScan diagnosticScan, Continuation<? super DiagnosticScanReportViewModel> continuation);

    Object loadScansAsync(Integer num, Continuation<? super Unit> continuation);

    void removeFilter(String txt);

    void resetFilters();

    void setAssignedToUser(Boolean bool);

    void setCurrentKeyword(String str);

    void setPhaseFlag(Integer num);

    void setSearchTerms(String str);

    void setTypeFlag(Integer num);

    void updateKeyword(String keyword);

    /* JADX INFO: compiled from: DiagnosticViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object loadScansAsync$default(IDiagnosticViewModel iDiagnosticViewModel, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadScansAsync");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        return iDiagnosticViewModel.loadScansAsync(num, continuation);
    }
}
