package com.cccis.cccone.views.diagnostic.history.report;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticTroubleCode;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModuleData;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsScanReportViewModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportCodesViewModel;", "Landroidx/lifecycle/ViewModel;", "modules", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModule;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Lcom/cccis/framework/core/android/tools/ResourceResolver;Landroidx/lifecycle/SavedStateHandle;)V", "scanModules", "", "shouldDisplayEmptyState", "", "getShouldDisplayEmptyState", "()Z", "dtcViewModels", "Lcom/cccis/cccone/views/diagnostic/history/report/DTCViewModel;", "getDtcViewModels", "()Ljava/util/List;", "indexOfModuleName", "", "name", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsScanReportCodesViewModel extends ViewModel {
    public static final int $stable = 8;
    private final List<DTCViewModel> dtcViewModels;
    private final DiagnosticsScanReport report;
    private final SavedStateHandle savedStateHandle;
    private final List<DiagnosticsScanModule> scanModules;
    private final boolean shouldDisplayEmptyState;

    public DiagnosticsScanReportCodesViewModel(List<DiagnosticsScanModule> modules, DiagnosticsScanReport diagnosticsScanReport, ResourceResolver resourceResolver, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.report = diagnosticsScanReport;
        this.savedStateHandle = savedStateHandle;
        ArrayList arrayList = new ArrayList();
        for (Object obj : modules) {
            List<DiagnosticTroubleCode> dtc = ((DiagnosticsScanModule) obj).getDtc();
            if (!(dtc == null || dtc.isEmpty())) {
                arrayList.add(obj);
            }
        }
        List<DiagnosticsScanModule> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportCodesViewModel$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String moduleName = ((DiagnosticsScanModule) t).getModuleName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = moduleName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String moduleName2 = ((DiagnosticsScanModule) t2).getModuleName();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = moduleName2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(lowerCase, lowerCase2);
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (DiagnosticsScanModule diagnosticsScanModule : listSortedWith) {
            List<DiagnosticTroubleCode> dtc2 = diagnosticsScanModule.getDtc();
            diagnosticsScanModule.setDtc(dtc2 != null ? CollectionsKt.sortedWith(dtc2, new Comparator() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportCodesViewModel$scanModules$lambda$2$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String code = ((DiagnosticTroubleCode) t).getCode();
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = code.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String code2 = ((DiagnosticTroubleCode) t2).getCode();
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = code2.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            }) : null);
            arrayList2.add(diagnosticsScanModule);
        }
        List<DiagnosticsScanModule> mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        this.scanModules = mutableList;
        this.shouldDisplayEmptyState = mutableList.isEmpty();
        this.dtcViewModels = new ArrayList();
        for (DiagnosticsScanModule diagnosticsScanModule2 : mutableList) {
            this.dtcViewModels.add(new DTCViewModel(null, diagnosticsScanModule2.getModuleName(), null, null, this.savedStateHandle, null, DiagnosticDetailViewType.CodesGroupHeader.ordinal(), 45, null));
            List<DiagnosticsScanModuleData> datalist = diagnosticsScanModule2.getDatalist();
            if (datalist != null && !datalist.isEmpty()) {
                this.dtcViewModels.add(new DTCViewModel(null, null, null, null, this.savedStateHandle, diagnosticsScanModule2.getDatalist(), DiagnosticDetailViewType.ScanDataCellType.ordinal(), 15, null));
            }
            List<DiagnosticTroubleCode> dtc3 = diagnosticsScanModule2.getDtc();
            if (dtc3 != null) {
                Iterator<T> it = dtc3.iterator();
                while (it.hasNext()) {
                    this.dtcViewModels.add(new DTCViewModel(this.report, null, (DiagnosticTroubleCode) it.next(), resourceResolver, this.savedStateHandle, null, DiagnosticDetailViewType.CodesCell.ordinal(), 34, null));
                }
            }
            this.dtcViewModels.add(new DTCViewModel(null, null, null, null, this.savedStateHandle, null, DiagnosticDetailViewType.CodesGroupFooter.ordinal(), 47, null));
        }
    }

    public final boolean getShouldDisplayEmptyState() {
        return this.shouldDisplayEmptyState;
    }

    public final List<DTCViewModel> getDtcViewModels() {
        return this.dtcViewModels;
    }

    public final int indexOfModuleName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int lastIndex = CollectionsKt.getLastIndex(this.dtcViewModels);
        if (lastIndex >= 0) {
            int i = 0;
            while (!Intrinsics.areEqual(this.dtcViewModels.get(i).getHeaderTitle(), name)) {
                if (i != lastIndex) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }
}
